package com.example.ai

import com.example.model.*
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Event-driven background indexer that synchronizes the existing Course system
 * and Additional AI Knowledge into the compact SQLite FTS index.
 * Runs off the main UI thread, is strictly idempotent, and queues retries on failure.
 */
class CourseSyncEngine(
    private val indexStore: AiIndexStore,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    private val scope = CoroutineScope(SupervisorJob() + ioDispatcher)
    private val syncMutex = Mutex()
    @Volatile
    private var isShutDown: Boolean = false

    private val _syncStatus = MutableStateFlow(indexStore.getSyncStatus())
    val syncStatus: StateFlow<AiSyncStatus> = _syncStatus.asStateFlow()

    // Hook for automated testing of retry recovery on indexing failure
    var simulateFailuresRemaining: Int = 0

    // Stores snapshots for pending retry replay
    private val retryPayloads = linkedMapOf<String, CourseSyncEvent>()

    fun enqueue(event: CourseSyncEvent) {
        if (isShutDown) return
        scope.launch {
            processEventNow(event)
        }
    }

    suspend fun processEventNow(event: CourseSyncEvent): Boolean = withContext(ioDispatcher) {
        if (isShutDown) return@withContext false
        syncMutex.withLock {
            if (isShutDown) return@withContext false
            try {
                if (simulateFailuresRemaining > 0) {
                    simulateFailuresRemaining -= 1
                    throw IllegalStateException("Simulated indexing failure for retry verification")
                }

                when (event) {
                    is CourseSyncEvent.CourseCreated -> {
                        indexStore.replaceCourseEntries(event.course.id, buildCourseIndexEntries(event.course))
                    }
                    is CourseSyncEvent.CourseUpdated -> {
                        indexStore.replaceCourseEntries(event.course.id, buildCourseIndexEntries(event.course))
                    }
                    is CourseSyncEvent.CourseDownloadChanged -> {
                        indexStore.replaceCourseEntries(event.course.id, buildCourseIndexEntries(event.course))
                    }
                    is CourseSyncEvent.CourseDeleted -> {
                        indexStore.deleteByCourseId(event.courseId)
                    }
                    is CourseSyncEvent.LessonCreated -> {
                        val entry = buildLessonEntry(event.course, event.lesson)
                        indexStore.upsertEntriesTransactional(listOf(entry))
                    }
                    is CourseSyncEvent.LessonUpdated -> {
                        val entry = buildLessonEntry(event.course, event.lesson)
                        indexStore.upsertEntriesTransactional(listOf(entry))
                    }
                    is CourseSyncEvent.LessonDeleted -> {
                        indexStore.deleteByLessonId(event.courseId, event.lessonId)
                    }
                    is CourseSyncEvent.AdditionalKnowledgeSaved -> {
                        indexStore.upsertEntriesTransactional(listOf(buildAdditionalEntry(event.item)))
                    }
                    is CourseSyncEvent.AdditionalKnowledgeDeleted -> {
                        indexStore.deleteByAdditionalId(event.itemId)
                    }
                    is CourseSyncEvent.FullRebuildRequested -> {
                        // Caller invokes rebuildAll(courses, additional) directly
                    }
                }

                if (isShutDown) return@withContext false
                val taskId = taskKeyFor(event)
                retryPayloads.remove(taskId)
                indexStore.removePendingSyncTask(taskId)
                refreshStatusLocked()
                true
            } catch (ex: kotlinx.coroutines.CancellationException) {
                throw ex
            } catch (ex: Exception) {
                if (isShutDown) return@withContext false
                val taskId = taskKeyFor(event)
                retryPayloads[taskId] = event
                val existingAttempts = indexStore.getPendingSyncTasks()
                    .firstOrNull { it.taskId == taskId }?.attempts ?: 0
                indexStore.recordPendingSyncTask(
                    PendingSyncTaskRecord(
                        taskId = taskId,
                        eventType = event::class.simpleName ?: "SyncEvent",
                        payloadId = event.payloadId,
                        attempts = existingAttempts + 1,
                        lastError = ex.message ?: "Unknown sync error",
                        createdAtMillis = System.currentTimeMillis(),
                    ),
                )
                refreshStatusLocked()
                false
            }
        }
    }

    suspend fun rebuildAll(
        courses: List<Course>,
        additional: List<AdditionalKnowledgeItem>,
    ) = withContext(ioDispatcher) {
        if (isShutDown) return@withContext
        syncMutex.withLock {
            if (isShutDown) return@withContext
            val allEntries = buildList {
                courses.forEach { addAll(buildCourseIndexEntries(it)) }
                additional.forEach { add(buildAdditionalEntry(it)) }
            }
            if (isShutDown) return@withContext
            indexStore.replaceAllEntries(allEntries)
            if (isShutDown) return@withContext
            retryPayloads.clear()
            indexStore.getPendingSyncTasks().forEach { indexStore.removePendingSyncTask(it.taskId) }
            refreshStatusLocked()
        }
    }

    suspend fun retryPendingTasks(
        currentCoursesProvider: () -> List<Course>,
        currentAdditionalProvider: () -> List<AdditionalKnowledgeItem>,
    ): Int {
        if (isShutDown) return 0
        val pending = indexStore.getPendingSyncTasks()
        if (pending.isEmpty()) return 0
        var resolvedCount = 0

        for (task in pending) {
            if (isShutDown) break
            val storedEvent = retryPayloads[task.taskId]
            val ok = if (storedEvent != null) {
                processEventNow(storedEvent)
            } else {
                // Reconstruct idempotent sync from live source data when restarting after prior process death
                val fallbackEvent = reconstructEvent(
                    task = task,
                    courses = currentCoursesProvider(),
                    additional = currentAdditionalProvider(),
                )
                if (fallbackEvent != null) {
                    processEventNow(fallbackEvent)
                } else {
                    syncMutex.withLock {
                        if (!isShutDown) {
                            indexStore.removePendingSyncTask(task.taskId)
                            refreshStatusLocked()
                        }
                    }
                    true
                }
            }
            if (ok) resolvedCount += 1
        }
        return resolvedCount
    }

    fun refreshStatus() {
        if (isShutDown) return
        _syncStatus.value = indexStore.getSyncStatus()
    }

    private fun refreshStatusLocked() {
        if (isShutDown) return
        _syncStatus.value = indexStore.getSyncStatus()
    }

    private fun taskKeyFor(event: CourseSyncEvent): String =
        "${event::class.simpleName}:${event.payloadId}"

    private fun reconstructEvent(
        task: PendingSyncTaskRecord,
        courses: List<Course>,
        additional: List<AdditionalKnowledgeItem>,
    ): CourseSyncEvent? {
        return when {
            task.eventType.startsWith("Course") -> {
                val c = courses.firstOrNull { it.id == task.payloadId }
                if (c != null) CourseSyncEvent.CourseUpdated(c) else CourseSyncEvent.CourseDeleted(task.payloadId)
            }
            task.eventType.startsWith("Lesson") -> {
                val parts = task.payloadId.split(":")
                if (parts.size == 2) {
                    val c = courses.firstOrNull { it.id == parts[0] }
                    val l = c?.lessons?.firstOrNull { it.id == parts[1] }
                    if (c != null && l != null) CourseSyncEvent.LessonUpdated(c, l)
                    else CourseSyncEvent.LessonDeleted(parts[0], parts[1])
                } else null
            }
            task.eventType.startsWith("Additional") -> {
                val item = additional.firstOrNull { it.id == task.payloadId }
                if (item != null) CourseSyncEvent.AdditionalKnowledgeSaved(item)
                else CourseSyncEvent.AdditionalKnowledgeDeleted(task.payloadId)
            }
            else -> null
        }
    }

    fun shutdown() {
        isShutDown = true
        scope.cancel()
    }

    companion object {
        fun buildCourseIndexEntries(course: Course): List<IndexedKnowledgeEntry> {
            val list = mutableListOf<IndexedKnowledgeEntry>()

            // Course overview document
            list.add(
                IndexedKnowledgeEntry(
                    docKey = "course:${course.id}",
                    sourceKind = "COURSE",
                    courseId = course.id,
                    lessonId = "",
                    gradeNumber = course.grade.number,
                    subject = course.subject,
                    courseTitle = course.title,
                    chapterTitle = "Course Overview",
                    lessonTitle = course.title,
                    formulaText = "",
                    exampleText = "",
                    bodyText = "${course.description} ${course.overviewSummary}".trim(),
                    keywordsText = "${course.title} ${course.subject} ${course.grade.label} ${course.levelBadge} ${course.instructor}",
                    isPublished = course.isPublished,
                    isAdminPrivate = course.isAdminPrivate,
                    isDownloaded = course.isDownloaded,
                    updatedAtMillis = course.updatedAtMillis,
                ),
            )

            // Every lesson inside the course
            course.lessons.forEach { lesson ->
                list.add(buildLessonEntry(course, lesson))
            }

            // Course notes
            course.notes.forEach { note ->
                list.add(
                    IndexedKnowledgeEntry(
                        docKey = "note:${course.id}:${note.id}",
                        sourceKind = "COURSE",
                        courseId = course.id,
                        lessonId = "",
                        noteId = note.id,
                        gradeNumber = course.grade.number,
                        subject = course.subject,
                        courseTitle = course.title,
                        chapterTitle = note.chapter,
                        lessonTitle = note.title,
                        formulaText = note.formula,
                        exampleText = note.example,
                        bodyText = "${note.definition} ${note.explanation} ${note.keyTakeaways.joinToString(" ")}".trim(),
                        keywordsText = "${note.title} ${note.chapter} ${course.subject} ${course.grade.label} notes formula",
                        isPublished = course.isPublished,
                        isAdminPrivate = course.isAdminPrivate,
                        isDownloaded = course.isDownloaded,
                        updatedAtMillis = course.updatedAtMillis,
                    ),
                )
            }

            // Flashcards grouped concisely per chapter to keep AI index fast and storage-light
            course.flashcards
                .groupBy { it.category.ifBlank { course.title } }
                .forEach { (category, groupCards) ->
                    val sampleText = groupCards.take(3).joinToString(" ") { "${it.front} ${it.back}" }.trim()
                    list.add(
                        IndexedKnowledgeEntry(
                            docKey = "flashcards:${course.id}:${category.lowercase().hashCode()}",
                            sourceKind = "COURSE",
                            courseId = course.id,
                            gradeNumber = course.grade.number,
                            subject = course.subject,
                            courseTitle = course.title,
                            chapterTitle = category,
                            lessonTitle = "$category (${groupCards.size} Flashcards)",
                            bodyText = sampleText,
                            keywordsText = "$category ${course.subject} ${course.grade.label} flashcards",
                            isPublished = course.isPublished,
                            isAdminPrivate = course.isAdminPrivate,
                            isDownloaded = course.isDownloaded,
                            updatedAtMillis = course.updatedAtMillis,
                        ),
                    )
                }

            // Videos: strictly index title, admin description, and existing transcript ONLY (never fabricate video contents)
            course.videos.forEach { vid ->
                val vidBody = buildString {
                    if (vid.description.isNotBlank()) append(vid.description).append(" ")
                    if (vid.transcript.isNotBlank()) append(vid.transcript)
                }.trim()
                if (vidBody.isNotBlank()) {
                    list.add(
                        IndexedKnowledgeEntry(
                            docKey = "video:${course.id}:${vid.id}",
                            sourceKind = "COURSE",
                            courseId = course.id,
                            gradeNumber = course.grade.number,
                            subject = course.subject,
                            courseTitle = course.title,
                            chapterTitle = "Video Lesson ${vid.number}",
                            lessonTitle = vid.title,
                            bodyText = vidBody,
                            keywordsText = "${vid.title} ${course.subject} ${course.grade.label} video",
                            isPublished = course.isPublished,
                            isAdminPrivate = course.isAdminPrivate,
                            isDownloaded = course.isDownloaded,
                            updatedAtMillis = course.updatedAtMillis,
                        ),
                    )
                }
            }

            return list
        }

        fun buildLessonEntry(course: Course, lesson: CourseLesson): IndexedKnowledgeEntry {
            val exerciseText = lesson.exercises.joinToString(" ") { ex ->
                if (ex.isRestrictedKey) ex.question else "${ex.question} ${ex.answerExplanation}"
            }
            val subLessonText = lesson.subLessons.joinToString("\n") { sub ->
                listOf(
                    sub.title,
                    sub.content,
                    sub.keyPoints.joinToString(". "),
                    sub.formulas.joinToString(" "),
                    sub.workedExamples.joinToString(" "),
                ).filter { it.isNotBlank() }.joinToString(" ")
            }
            val body = listOf(
                lesson.subtitle,
                lesson.lessonText,
                subLessonText,
                lesson.objectives.joinToString(". "),
                exerciseText,
            ).filter { it.isNotBlank() }.joinToString("\n").trim()

            return IndexedKnowledgeEntry(
                docKey = "lesson:${course.id}:${lesson.id}",
                sourceKind = "COURSE",
                courseId = course.id,
                lessonId = lesson.id,
                gradeNumber = course.grade.number,
                subject = course.subject,
                courseTitle = course.title,
                chapterTitle = lesson.unitTitle,
                lessonTitle = lesson.title,
                formulaText = (listOf(lesson.equationBadge) + lesson.formulas + lesson.subLessons.flatMap { it.formulas })
                    .filter { it.isNotBlank() }
                    .distinct()
                    .joinToString(" | "),
                exampleText = (lesson.workedExamples + lesson.subLessons.flatMap { it.workedExamples }).joinToString("\n"),
                bodyText = body,
                keywordsText = "${lesson.title} ${lesson.subtitle} ${lesson.unitTitle} ${lesson.subLessons.joinToString(" ") { it.title }} ${course.title} ${course.subject} ${course.grade.label}",
                isPublished = course.isPublished,
                isAdminPrivate = course.isAdminPrivate,
                isDownloaded = course.isDownloaded,
                updatedAtMillis = maxOf(course.updatedAtMillis, lesson.updatedAtMillis),
            )
        }

        fun buildAdditionalEntry(item: AdditionalKnowledgeItem): IndexedKnowledgeEntry =
            IndexedKnowledgeEntry(
                docKey = "additional:${item.id}",
                sourceKind = "ADDITIONAL",
                additionalId = item.id,
                gradeNumber = item.grade.number,
                subject = item.subject,
                courseTitle = item.sourceTypeLabel,
                chapterTitle = item.topic,
                lessonTitle = item.title,
                formulaText = item.exampleOrFormula,
                exampleText = item.keyPoints,
                bodyText = "${item.content} ${item.keyPoints}".trim(),
                keywordsText = (listOf(item.title, item.topic, item.subject, item.grade.label) + item.keywords)
                    .filter { it.isNotBlank() }
                    .joinToString(" "),
                isPublished = true,
                isAdminPrivate = false,
                isDownloaded = true,
                updatedAtMillis = item.updatedAtMillis,
            )
    }
}
