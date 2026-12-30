package com.example.ai

import com.example.model.*

data class RankedCourseMatch(
    val course: Course,
    val lesson: CourseLesson? = null,
    val note: NoteArticle? = null,
    val video: VideoLesson? = null,
    val flashcard: FlashcardItem? = null,
    val score: Double,
    val tokenCoverage: Double = 1.0,
)

data class RankedAdditionalMatch(
    val item: AdditionalKnowledgeItem,
    val score: Double,
)

/**
 * Offline retriever grounded strictly in the Smart Student Course hierarchy
 * (Grade -> Stream -> Course -> Chapter -> Lesson -> Notes / Flashcards / Videos)
 * and Admin-managed Additional AI Knowledge, plus dynamic Study Plan assembly.
 */
object CourseKnowledgeRetriever {

    fun findExplicitlyTargetedCourse(
        raw: String,
        context: AiLearningContext,
        scope: AiQuestionScope,
        courses: List<Course>,
        isAdminUser: Boolean,
    ): Course? {
        if ((scope == AiQuestionScope.CURRENT_COURSE || scope == AiQuestionScope.CURRENT_LESSON) && context.courseId != null) {
            return courses.firstOrNull { it.id == context.courseId }
        }
        val qLower = raw.lowercase()
        return courses
            .filter { isAdminUser || (it.isPublished && !it.isAdminPrivate) }
            .firstOrNull { c ->
                qLower.contains(c.title.lowercase()) ||
                    c.lessons.any { l -> l.title.length > 4 && qLower.contains(l.title.lowercase()) }
            }
    }

    fun isRequestingRestrictedExamAnswerKey(raw: String, isAdminUser: Boolean): Boolean {
        if (isAdminUser) return false
        val q = raw.lowercase()
        val asksKey = q.contains("answer key") || q.contains("all answers") || q.contains("exam answers") ||
            q.contains("solution key") || q.contains("leak")
        val mentionsExam = q.contains("mid exam") || q.contains("final exam") ||
            q.contains("model exam") || q.contains("entrance exam")
        return asksKey && mentionsExam
    }

    fun rankCourseMatches(
        rawQuery: String,
        correctedQuery: String,
        context: AiLearningContext,
        scope: AiQuestionScope,
        studentGrade: GradeLevel?,
        detectedGrade: GradeLevel?,
        detectedSubject: String?,
        courses: List<Course>,
        isOfflineMode: Boolean,
        isAdminUser: Boolean,
        intent: AiIntent,
        indexStore: AiIndexStore,
        studentStream: AcademicStream? = null,
    ): List<RankedCourseMatch> {
        val visibleCourses = courses.filter { course ->
            val allowedByVisibility = course.isAccessibleTo(studentGrade, studentStream, isAdminUser)
            val allowedByOffline = !isOfflineMode || course.isDownloaded
            val allowedByScope = when (scope) {
                AiQuestionScope.AUTO -> true
                AiQuestionScope.CURRENT_COURSE, AiQuestionScope.CURRENT_LESSON ->
                    context.courseId == null || course.id == context.courseId
            }
            allowedByVisibility && allowedByOffline && allowedByScope
        }
        val visibleCourseIds = visibleCourses.mapTo(HashSet()) { it.id }

        val rawHits = indexStore.searchEntries(
            query = rawQuery,
            gradeFilter = if (isAdminUser) null else studentGrade,
            subjectFilter = null,
            includeUnpublishedOrPrivate = isAdminUser,
            offlineOnly = isOfflineMode,
            limit = 24,
        )
        val correctedHits = if (!correctedQuery.equals(rawQuery, ignoreCase = true)) {
            indexStore.searchEntries(
                query = correctedQuery,
                gradeFilter = if (isAdminUser) null else studentGrade,
                subjectFilter = null,
                includeUnpublishedOrPrivate = isAdminUser,
                offlineOnly = isOfflineMode,
                limit = 24,
            )
        } else emptyList()

        val hitScoreByCourseLesson = mutableMapOf<String, IndexedSearchHit>()
        (rawHits + correctedHits)
            .filter { it.entry.sourceKind == "COURSE" && it.entry.courseId in visibleCourseIds }
            .forEach { hit ->
                val key = "${hit.entry.courseId}:${hit.entry.lessonId}:${hit.entry.noteId}"
                val prev = hitScoreByCourseLesson[key]
                if (prev == null || hit.score > prev.score) {
                    hitScoreByCourseLesson[key] = hit
                }
            }

        val rawTokens = tokenizeSearchTerms(rawQuery)
        val corrTokens = tokenizeSearchTerms(correctedQuery)
        val effectiveGrade = detectedGrade ?: studentGrade
        val effectiveSubject = detectedSubject ?: context.subject

        val matches = mutableListOf<RankedCourseMatch>()

        visibleCourses.forEach { course ->
            val gradeBonus = when {
                detectedGrade != null && course.grade == detectedGrade -> 14.0
                effectiveGrade != null && course.grade == effectiveGrade -> 8.0
                else -> 0.0
            }
            val subjectBonus = if (!effectiveSubject.isNullOrBlank() && course.subject.equals(effectiveSubject, ignoreCase = true)) {
                12.0
            } else 0.0
            val activeCourseBonus = if (context.courseId == course.id) 60.0 else 0.0

            val candidateLessons = if (scope == AiQuestionScope.CURRENT_LESSON && context.lessonId != null) {
                course.lessons.filter { it.id == context.lessonId }
            } else {
                course.lessons
            }

            candidateLessons.forEach { lesson ->
                val ftsHit = hitScoreByCourseLesson["${course.id}:${lesson.id}:"]
                val directEntry = CourseSyncEngine.buildLessonEntry(course, lesson)
                val rawLexical = scoreEntryMatch(directEntry, rawQuery, rawTokens)
                val corrLexical = if (correctedQuery != rawQuery) {
                    scoreEntryMatch(directEntry, correctedQuery, corrTokens)
                } else 0.0
                val lexicalScore = maxOf(rawLexical, corrLexical, ftsHit?.score ?: 0.0)

                val activeLessonBonus = if (context.lessonId == lesson.id) 130.0 else 0.0
                val chapterBonus = if (!context.chapterTitle.isNullOrBlank() && lesson.unitTitle.equals(context.chapterTitle, ignoreCase = true)) 18.0 else 0.0

                val contextualTrigger = (scope == AiQuestionScope.CURRENT_LESSON && context.lessonId == lesson.id) ||
                    (scope == AiQuestionScope.CURRENT_COURSE && context.courseId == course.id &&
                        intent in setOf(
                            AiIntent.SUMMARIZE_CHAPTER,
                            AiIntent.GENERATE_NOTES,
                            AiIntent.GENERATE_PRACTICE,
                            AiIntent.FLASHCARD_REQUEST,
                            AiIntent.FOLLOW_UP_CLARIFY,
                        ))

                if (lexicalScore >= 16.0 || contextualTrigger) {
                    val subBlob = lesson.subLessons.joinToString(" ") { "${it.title} ${it.content} ${it.keyPoints.joinToString(" ")}" }
                    val textBlob = "${lesson.title} ${lesson.unitTitle} ${lesson.subtitle} ${lesson.lessonText} $subBlob ${lesson.formulas.joinToString(" ")} ${lesson.workedExamples.joinToString(" ")} ${course.subject} ${course.title}".lowercase()
                    val cov = computeTokenCoverage(corrTokens, textBlob)
                    matches.add(
                        RankedCourseMatch(
                            course = course,
                            lesson = lesson,
                            score = lexicalScore + gradeBonus + subjectBonus + activeCourseBonus + activeLessonBonus + chapterBonus,
                            tokenCoverage = cov,
                        ),
                    )
                }
            }

            // Course Notes
            if (scope != AiQuestionScope.CURRENT_LESSON) {
                course.notes.forEach { note ->
                    val ftsHit = hitScoreByCourseLesson["${course.id}::${note.id}"]
                    val entry = IndexedKnowledgeEntry(
                        docKey = "note:${course.id}:${note.id}",
                        sourceKind = "COURSE",
                        courseId = course.id,
                        noteId = note.id,
                        gradeNumber = course.grade.number,
                        subject = course.subject,
                        courseTitle = course.title,
                        chapterTitle = note.chapter,
                        lessonTitle = note.title,
                        formulaText = note.formula,
                        exampleText = note.example,
                        bodyText = "${note.definition} ${note.explanation} ${note.keyTakeaways.joinToString(" ")}",
                        keywordsText = "${note.title} ${note.chapter} ${course.subject}",
                    )
                    val lexicalScore = maxOf(
                        scoreEntryMatch(entry, rawQuery, rawTokens),
                        scoreEntryMatch(entry, correctedQuery, corrTokens),
                        ftsHit?.score ?: 0.0,
                    )
                    if (lexicalScore >= 16.0) {
                        val cov = computeTokenCoverage(corrTokens, "${note.title} ${note.chapter} ${entry.bodyText} ${course.subject}".lowercase())
                        matches.add(
                            RankedCourseMatch(
                                course = course,
                                note = note,
                                score = lexicalScore + gradeBonus + subjectBonus + activeCourseBonus - 2.0,
                                tokenCoverage = cov,
                            ),
                        )
                    }
                }
            }

            // Course Flashcards (especially boosted when student asks for flashcards/definitions)
            if (scope != AiQuestionScope.CURRENT_LESSON) {
                course.flashcards.forEach { card ->
                    val entry = IndexedKnowledgeEntry(
                        docKey = "card:${course.id}:${card.id}",
                        sourceKind = "COURSE",
                        courseId = course.id,
                        gradeNumber = course.grade.number,
                        subject = course.subject,
                        courseTitle = course.title,
                        chapterTitle = card.category,
                        lessonTitle = card.front,
                        bodyText = "${card.front} ${card.back}",
                        keywordsText = "${card.category} ${course.subject} flashcard",
                    )
                    val lexicalScore = maxOf(
                        scoreEntryMatch(entry, rawQuery, rawTokens),
                        scoreEntryMatch(entry, correctedQuery, corrTokens),
                    )
                    val flashOffset = if (intent == AiIntent.FLASHCARD_REQUEST) 16.0 else -12.0
                    if (lexicalScore >= 18.0) {
                        val cov = computeTokenCoverage(corrTokens, "${card.front} ${card.back} ${card.category} ${course.subject}".lowercase())
                        matches.add(
                            RankedCourseMatch(
                                course = course,
                                flashcard = card,
                                score = lexicalScore + flashOffset + gradeBonus + subjectBonus + activeCourseBonus,
                                tokenCoverage = cov,
                            ),
                        )
                    }
                }
            }

            // Video lessons strictly from existing description and transcript
            if (scope != AiQuestionScope.CURRENT_LESSON) {
                course.videos.forEach { video ->
                    if (video.description.isNotBlank() || video.transcript.isNotBlank()) {
                        val entry = IndexedKnowledgeEntry(
                            docKey = "video:${course.id}:${video.id}",
                            sourceKind = "COURSE",
                            courseId = course.id,
                            gradeNumber = course.grade.number,
                            subject = course.subject,
                            courseTitle = course.title,
                            chapterTitle = "Video Lesson ${video.number}",
                            lessonTitle = video.title,
                            bodyText = "${video.description} ${video.transcript}".trim(),
                            keywordsText = "${video.title} ${course.subject}",
                        )
                        val lexicalScore = maxOf(
                            scoreEntryMatch(entry, rawQuery, rawTokens),
                            scoreEntryMatch(entry, correctedQuery, corrTokens),
                        )
                        if (lexicalScore >= 16.0) {
                            val cov = computeTokenCoverage(corrTokens, "${video.title} ${video.description} ${video.transcript} ${course.subject}".lowercase())
                            matches.add(
                                RankedCourseMatch(
                                    course = course,
                                    video = video,
                                    score = lexicalScore + gradeBonus + subjectBonus + activeCourseBonus - 4.0,
                                    tokenCoverage = cov,
                                ),
                            )
                        }
                    }
                }
            }
        }

        return matches.sortedByDescending { it.score }
    }

    private fun computeTokenCoverage(tokens: List<String>, lowerText: String): Double {
        if (tokens.isEmpty()) return 1.0
        val hits = tokens.count { tok -> lowerText.contains(tok) }
        return hits.toDouble() / tokens.size.toDouble()
    }

    fun rankAdditionalMatches(
        rawQuery: String,
        correctedQuery: String,
        context: AiLearningContext,
        studentGrade: GradeLevel?,
        additionalItems: List<AdditionalKnowledgeItem>,
        isAdminUser: Boolean,
        isOfflineMode: Boolean,
        indexStore: AiIndexStore,
        studentStream: AcademicStream? = null,
    ): List<RankedAdditionalMatch> {
        val scopedAdditional = if (isAdminUser || studentGrade == null) {
            additionalItems
        } else {
            val effectiveStream = AcademicStream.effectiveFor(studentGrade, studentStream)
            additionalItems.filter { item ->
                item.grade == studentGrade &&
                    (item.stream == null || item.stream == AcademicStream.GENERAL || item.stream == effectiveStream)
            }
        }
        val allowedIds = scopedAdditional.mapTo(HashSet()) { it.id }
        val searchHits = indexStore.searchEntries(
            query = correctedQuery,
            gradeFilter = if (isAdminUser) null else studentGrade,
            subjectFilter = null,
            includeUnpublishedOrPrivate = isAdminUser,
            offlineOnly = isOfflineMode,
            limit = 16,
        )
        val ftsById = searchHits
            .filter { it.entry.sourceKind == "ADDITIONAL" && it.entry.additionalId in allowedIds }
            .associateBy { it.entry.additionalId }
        val rawTokens = tokenizeSearchTerms(rawQuery)
        val corrTokens = tokenizeSearchTerms(correctedQuery)

        return scopedAdditional.mapNotNull { item ->
            val entry = CourseSyncEngine.buildAdditionalEntry(item)
            val lexical = maxOf(
                scoreEntryMatch(entry, rawQuery, rawTokens),
                scoreEntryMatch(entry, correctedQuery, corrTokens),
                ftsById[item.id]?.score ?: 0.0,
            )
            if (lexical < 16.0) return@mapNotNull null
            val gradeBonus = if (studentGrade != null && item.grade == studentGrade) 8.0 else 0.0
            val subjectBonus = if (!context.subject.isNullOrBlank() && item.subject.equals(context.subject, ignoreCase = true)) 12.0 else 0.0
            RankedAdditionalMatch(item, lexical + gradeBonus + subjectBonus)
        }.sortedByDescending { it.score }
    }

    data class StudyPlanRecommendation(
        val course: Course,
        val nextLesson: CourseLesson?,
        val pendingExamsCount: Int,
    )

    fun buildStudyPlanRecommendations(
        studentGrade: GradeLevel?,
        courses: List<Course>,
        exams: List<ExamItem>,
        isOfflineMode: Boolean,
        isAdminUser: Boolean,
        studentStream: AcademicStream? = null,
    ): List<StudyPlanRecommendation> {
        val visible = courses.filter { course ->
            val vis = course.isAccessibleTo(studentGrade, studentStream, isAdminUser)
            val off = !isOfflineMode || course.isDownloaded
            vis && off
        }
        val prioritized = visible.sortedWith(
            compareByDescending<Course> { studentGrade != null && it.grade == studentGrade }
                .thenByDescending { it.isEnrolled }
                .thenBy { it.progressPercent },
        )

        return prioritized.take(4).map { course ->
            val nextLesson = course.lessons.firstOrNull { !it.isCompleted && !it.isLocked }
                ?: course.lessons.firstOrNull { !it.isLocked }
                ?: course.lessons.firstOrNull()
            val pendingExams = exams.count { exam ->
                exam.isAccessibleTo(studentGrade, studentStream, isAdminUser) &&
                    exam.grade == course.grade &&
                    exam.subject.equals(course.subject, ignoreCase = true) &&
                    exam.status != ExamStatus.COMPLETED
            }
            StudyPlanRecommendation(course, nextLesson, pendingExams)
        }
    }
}
