package com.example.data

import com.example.ai.EnglishLessonEntry
import com.example.ai.GeneralKnowledgeEntry
import com.example.model.*
import com.example.util.YouTubeUtils

data class CourseContentChunk(
    val id: String,
    val courseId: String,
    val grade: Int,
    val stream: String,
    val chunkIndex: Int,
    val lessons: List<CourseLesson>,
    val notes: List<NoteArticle>,
    val flashcards: List<FlashcardItem>,
)

data class ExamQuestionChunk(
    val id: String,
    val examId: String,
    val grade: Int,
    val stream: String,
    val examType: String,
    val chunkIndex: Int,
    val questions: List<ExamQuestion>,
)

data class CatalogMeta(
    val catalogVersion: Int = 1,
    val motivationalQuotes: List<String> = listOf("Dream Big, Study Hard, Achieve More!"),
    val achievements: List<AchievementBadge> = emptyList(),
)

/**
 * Lossless pure-Kotlin mapper & JSON codec shared between Firestore documents,
 * offline file persistence, and JVM unit tests.
 */
object CurriculumMapper {

    const val MAX_CHUNK_BYTES = 320_000

    fun asInt(raw: Any?, fallback: Int = 0): Int = when (raw) {
        is Number -> raw.toInt()
        is String -> raw.toIntOrNull() ?: fallback
        else -> fallback
    }

    fun asLong(raw: Any?, fallback: Long = 0L): Long = when (raw) {
        is Number -> raw.toLong()
        is String -> raw.toLongOrNull() ?: fallback
        else -> fallback
    }

    fun asDouble(raw: Any?, fallback: Double = 0.0): Double = when (raw) {
        is Number -> raw.toDouble()
        is String -> raw.toDoubleOrNull() ?: fallback
        else -> fallback
    }

    fun asBool(raw: Any?, fallback: Boolean = false): Boolean = when (raw) {
        is Boolean -> raw
        is String -> raw.equals("true", ignoreCase = true)
        else -> fallback
    }

    @Suppress("UNCHECKED_CAST")
    fun asMap(raw: Any?): Map<String, Any?>? = raw as? Map<String, Any?>

    @Suppress("UNCHECKED_CAST")
    fun asList(raw: Any?): List<Any?> = (raw as? List<Any?>).orEmpty()

    fun asStringList(raw: Any?): List<String> =
        asList(raw).mapNotNull { it as? String }

    fun lessonToMap(l: CourseLesson): Map<String, Any?> = linkedMapOf(
        "id" to l.id,
        "number" to l.number,
        "unitTitle" to l.unitTitle,
        "title" to l.title,
        "subtitle" to l.subtitle,
        "objectives" to l.objectives,
        "durationMinutes" to l.durationMinutes,
        "equationBadge" to l.equationBadge,
        "lessonText" to l.lessonText,
        "formulas" to l.formulas,
        "workedExamples" to l.workedExamples,
        "updatedAtMillis" to l.updatedAtMillis,
        "youtubeUrl" to l.youtubeUrl,
        "exercises" to l.exercises.map { ex ->
            linkedMapOf(
                "id" to ex.id,
                "question" to ex.question,
                "options" to ex.options,
                "correctOptionIndex" to ex.correctOptionIndex,
                "answerExplanation" to ex.answerExplanation,
                "isRestrictedKey" to ex.isRestrictedKey,
            )
        },
        "subLessons" to l.subLessons.map { s ->
            linkedMapOf(
                "id" to s.id,
                "number" to s.number,
                "title" to s.title,
                "content" to s.content,
                "keyPoints" to s.keyPoints,
                "formulas" to s.formulas,
                "workedExamples" to s.workedExamples,
            )
        },
    )

    fun lessonFromMap(m: Map<String, Any?>, fallbackIndex: Int = 0): CourseLesson {
        val exercises = asList(m["exercises"]).mapIndexedNotNull { idx, raw ->
            val ex = asMap(raw) ?: return@mapIndexedNotNull null
            LessonExercise(
                id = ex["id"] as? String ?: "ex_${idx + 1}",
                question = ex["question"] as? String ?: "",
                options = asStringList(ex["options"]),
                correctOptionIndex = asInt(ex["correctOptionIndex"], 0),
                answerExplanation = ex["answerExplanation"] as? String ?: "",
                isRestrictedKey = asBool(ex["isRestrictedKey"], false),
            )
        }
        val subLessons = asList(m["subLessons"]).mapIndexedNotNull { idx, raw ->
            val s = asMap(raw) ?: return@mapIndexedNotNull null
            SubLesson(
                id = s["id"] as? String ?: "sub_${idx + 1}",
                number = asInt(s["number"], idx + 1),
                title = s["title"] as? String ?: "Sub-lesson ${idx + 1}",
                content = s["content"] as? String ?: "",
                keyPoints = asStringList(s["keyPoints"]),
                formulas = asStringList(s["formulas"]),
                workedExamples = asStringList(s["workedExamples"]),
            )
        }
        return CourseLesson(
            id = m["id"] as? String ?: "l_${fallbackIndex + 1}",
            number = asInt(m["number"], fallbackIndex + 1),
            unitTitle = m["unitTitle"] as? String ?: "Unit ${fallbackIndex + 1}",
            title = m["title"] as? String ?: "Lesson ${fallbackIndex + 1}",
            subtitle = m["subtitle"] as? String ?: "",
            objectives = asStringList(m["objectives"]),
            durationMinutes = asInt(m["durationMinutes"], 20),
            isCompleted = asBool(m["isCompleted"], false),
            isLocked = asBool(m["isLocked"], false),
            equationBadge = m["equationBadge"] as? String ?: "",
            lessonText = m["lessonText"] as? String ?: "",
            formulas = asStringList(m["formulas"]),
            workedExamples = asStringList(m["workedExamples"]),
            exercises = exercises,
            updatedAtMillis = asLong(m["updatedAtMillis"], 1700000000000L),
            youtubeUrl = m["youtubeUrl"] as? String ?: "",
            subLessons = subLessons,
        )
    }

    fun noteToMap(n: NoteArticle): Map<String, Any?> = linkedMapOf(
        "id" to n.id,
        "title" to n.title,
        "chapter" to n.chapter,
        "readTimeMinutes" to n.readTimeMinutes,
        "definition" to n.definition,
        "formula" to n.formula,
        "explanation" to n.explanation,
        "example" to n.example,
        "keyTakeaways" to n.keyTakeaways,
        "category" to n.category.name,
    )

    fun noteFromMap(m: Map<String, Any?>, fallbackIndex: Int = 0): NoteArticle {
        val cat = runCatching {
            NoteCategory.valueOf(m["category"] as? String ?: NoteCategory.STUDY_GUIDE.name)
        }.getOrDefault(NoteCategory.STUDY_GUIDE)
        return NoteArticle(
            id = m["id"] as? String ?: "note_${fallbackIndex + 1}",
            title = m["title"] as? String ?: "Study Note ${fallbackIndex + 1}",
            chapter = m["chapter"] as? String ?: "",
            readTimeMinutes = asInt(m["readTimeMinutes"], 5),
            definition = m["definition"] as? String ?: "",
            formula = m["formula"] as? String ?: "",
            explanation = m["explanation"] as? String ?: "",
            example = m["example"] as? String ?: "",
            keyTakeaways = asStringList(m["keyTakeaways"]),
            isBookmarked = asBool(m["isBookmarked"], false),
            isRead = asBool(m["isRead"], false),
            category = cat,
        )
    }

    fun flashcardToMap(fc: FlashcardItem): Map<String, Any?> = linkedMapOf(
        "id" to fc.id,
        "category" to fc.category,
        "front" to fc.front,
        "back" to fc.back,
    )

    fun flashcardFromMap(m: Map<String, Any?>, fallbackIndex: Int = 0): FlashcardItem =
        FlashcardItem(
            id = m["id"] as? String ?: "fc_${fallbackIndex + 1}",
            category = m["category"] as? String ?: "General",
            front = m["front"] as? String ?: "",
            back = m["back"] as? String ?: "",
            isKnown = asBool(m["isKnown"], false),
            needsRevision = asBool(m["needsRevision"], false),
        )

    fun videoToMap(v: VideoLesson): Map<String, Any?> = linkedMapOf(
        "id" to v.id,
        "number" to v.number,
        "title" to v.title,
        "description" to v.description,
        "durationText" to v.durationText,
        "youtubeId" to v.youtubeId,
        "transcript" to v.transcript,
    )

    fun videoFromMap(m: Map<String, Any?>, fallbackIndex: Int = 0): VideoLesson =
        VideoLesson(
            id = m["id"] as? String ?: "v_${fallbackIndex + 1}",
            number = asInt(m["number"], fallbackIndex + 1),
            title = m["title"] as? String ?: "Video ${fallbackIndex + 1}",
            description = m["description"] as? String ?: "",
            durationText = m["durationText"] as? String ?: "15 min",
            youtubeId = m["youtubeId"] as? String ?: "",
            watchProgress = asDouble(m["watchProgress"], 0.0).toFloat(),
            isCompleted = asBool(m["isCompleted"], false),
            transcript = m["transcript"] as? String ?: "",
        )

    fun courseToMetadataMap(course: Course, chunkCount: Int): Map<String, Any?> = linkedMapOf(
        "id" to course.id,
        "title" to course.title,
        "subject" to course.subject,
        "levelBadge" to course.levelBadge,
        "grade" to course.grade.number,
        "stream" to course.stream.name,
        "curriculumOrder" to course.curriculumOrder,
        "coverTag" to course.coverTag,
        "description" to course.description,
        "instructor" to course.instructor,
        "durationText" to course.durationText,
        "totalLessonsLabel" to course.totalLessonsLabel,
        "rating" to course.rating,
        "overviewSummary" to course.overviewSummary,
        "theme" to course.theme.name,
        "isPublished" to course.isPublished,
        "isAdminPrivate" to course.isAdminPrivate,
        "updatedAtMillis" to course.updatedAtMillis,
        "videos" to course.videos.map { videoToMap(it) },
        "lessonCount" to course.lessons.size,
        "noteCount" to course.notes.size,
        "flashcardCount" to course.flashcards.size,
        "chunkCount" to chunkCount,
        "isEnrolled" to course.isEnrolled,
        "isFavorite" to course.isFavorite,
        "isDownloaded" to course.isDownloaded,
    )

    fun courseToContentChunks(
        course: Course,
        maxChunkBytes: Int = MAX_CHUNK_BYTES,
    ): List<CourseContentChunk> {
        val result = mutableListOf<CourseContentChunk>()
        var chunkIndex = 0
        var curLessons = mutableListOf<CourseLesson>()
        var curNotes = mutableListOf<NoteArticle>()
        var curFlashcards = mutableListOf<FlashcardItem>()
        var curBytes = 256

        fun flush() {
            if (curLessons.isEmpty() && curNotes.isEmpty() && curFlashcards.isEmpty()) return
            result.add(
                CourseContentChunk(
                    id = "${course.id}_chunk_$chunkIndex",
                    courseId = course.id,
                    grade = course.grade.number,
                    stream = course.stream.name,
                    chunkIndex = chunkIndex,
                    lessons = curLessons.toList(),
                    notes = curNotes.toList(),
                    flashcards = curFlashcards.toList(),
                ),
            )
            chunkIndex++
            curLessons = mutableListOf()
            curNotes = mutableListOf()
            curFlashcards = mutableListOf()
            curBytes = 256
        }

        course.lessons.forEach { lesson ->
            val size = toJson(lessonToMap(lesson)).toByteArray(Charsets.UTF_8).size + 8
            if (curBytes + size > maxChunkBytes && (curLessons.isNotEmpty() || curNotes.isNotEmpty() || curFlashcards.isNotEmpty())) {
                flush()
            }
            curLessons.add(lesson)
            curBytes += size
        }
        course.notes.forEach { note ->
            val size = toJson(noteToMap(note)).toByteArray(Charsets.UTF_8).size + 8
            if (curBytes + size > maxChunkBytes && (curLessons.isNotEmpty() || curNotes.isNotEmpty() || curFlashcards.isNotEmpty())) {
                flush()
            }
            curNotes.add(note)
            curBytes += size
        }
        course.flashcards.forEach { card ->
            val size = toJson(flashcardToMap(card)).toByteArray(Charsets.UTF_8).size + 8
            if (curBytes + size > maxChunkBytes && (curLessons.isNotEmpty() || curNotes.isNotEmpty() || curFlashcards.isNotEmpty())) {
                flush()
            }
            curFlashcards.add(card)
            curBytes += size
        }
        flush()
        return result
    }

    fun chunkToFirestoreMap(chunk: CourseContentChunk): Map<String, Any?> = linkedMapOf(
        "id" to chunk.id,
        "courseId" to chunk.courseId,
        "grade" to chunk.grade,
        "stream" to chunk.stream,
        "chunkIndex" to chunk.chunkIndex,
        "lessons" to chunk.lessons.map { lessonToMap(it) },
        "notes" to chunk.notes.map { noteToMap(it) },
        "flashcards" to chunk.flashcards.map { flashcardToMap(it) },
    )

    fun courseChunkFromMap(m: Map<String, Any?>): CourseContentChunk {
        val lessons = asList(m["lessons"]).mapIndexedNotNull { idx, raw ->
            asMap(raw)?.let { lessonFromMap(it, idx) }
        }
        val notes = asList(m["notes"]).mapIndexedNotNull { idx, raw ->
            asMap(raw)?.let { noteFromMap(it, idx) }
        }
        val flashcards = asList(m["flashcards"]).mapIndexedNotNull { idx, raw ->
            asMap(raw)?.let { flashcardFromMap(it, idx) }
        }
        return CourseContentChunk(
            id = m["id"] as? String ?: "",
            courseId = m["courseId"] as? String ?: "",
            grade = asInt(m["grade"], 12),
            stream = m["stream"] as? String ?: "GENERAL",
            chunkIndex = asInt(m["chunkIndex"], 0),
            lessons = lessons,
            notes = notes,
            flashcards = flashcards,
        )
    }

    fun assembleCourse(
        meta: Map<String, Any?>,
        chunks: List<CourseContentChunk> = emptyList(),
    ): Course {
        val grade = resolveGrade(meta["grade"])
        val stream = runCatching {
            AcademicStream.valueOf(meta["stream"] as? String ?: AcademicStream.GENERAL.name)
        }.getOrDefault(AcademicStream.availableFor(grade).first())
        val subject = meta["subject"] as? String ?: (meta["title"] as? String ?: "General")
        val theme = runCatching {
            SubjectTheme.valueOf(meta["theme"] as? String ?: SubjectTheme.forSubject(subject).name)
        }.getOrDefault(SubjectTheme.forSubject(subject))

        val sortedChunks = chunks.sortedBy { it.chunkIndex }
        val inlineLessons = asList(meta["lessons"]).mapIndexedNotNull { i, r -> asMap(r)?.let { lessonFromMap(it, i) } }
        val inlineNotes = asList(meta["notes"]).mapIndexedNotNull { i, r -> asMap(r)?.let { noteFromMap(it, i) } }
        val inlineCards = asList(meta["flashcards"]).mapIndexedNotNull { i, r -> asMap(r)?.let { flashcardFromMap(it, i) } }

        val lessons = if (sortedChunks.isNotEmpty()) sortedChunks.flatMap { it.lessons } else inlineLessons
        val notes = if (sortedChunks.isNotEmpty()) sortedChunks.flatMap { it.notes } else inlineNotes
        val flashcards = if (sortedChunks.isNotEmpty()) sortedChunks.flatMap { it.flashcards } else inlineCards

        val parsedVideos = asList(meta["videos"]).mapIndexedNotNull { i, r ->
            asMap(r)?.let { videoFromMap(it, i) }
        }
        val lessonVideos = lessons.mapNotNull { l ->
            val ytId = YouTubeUtils.extractVideoId(l.youtubeUrl) ?: return@mapNotNull null
            VideoLesson(
                id = "vid_${l.id}",
                number = l.number,
                title = l.title,
                description = l.subtitle.ifBlank { l.unitTitle },
                durationText = "${l.durationMinutes} min",
                youtubeId = ytId,
                watchProgress = 0f,
                isCompleted = false,
            )
        }
        val videos = (parsedVideos + lessonVideos).distinctBy { it.youtubeId.ifBlank { it.id } }

        val id = meta["id"] as? String ?: ""
        val lessonCountHint = asInt(meta["lessonCount"], lessons.size)
        val totalLessonsLabel = (meta["totalLessonsLabel"] as? String)?.takeIf { it.isNotBlank() }
            ?: if (lessonCountHint > 0) "$lessonCountHint Lessons" else "0 Lessons"

        return Course(
            id = id,
            title = meta["title"] as? String ?: subject,
            subject = subject,
            levelBadge = meta["levelBadge"] as? String ?: grade.label,
            grade = grade,
            description = meta["description"] as? String ?: "",
            instructor = meta["instructor"] as? String ?: "Smart Student Academy",
            durationText = meta["durationText"] as? String ?: "${lessonCountHint.coerceAtLeast(1) * 4}+ hrs",
            totalLessonsLabel = totalLessonsLabel,
            rating = asDouble(meta["rating"], 4.9),
            progressPercent = asInt(meta["progressPercent"], 0),
            isEnrolled = asBool(meta["isEnrolled"], true),
            isFavorite = asBool(meta["isFavorite"], false),
            isDownloaded = asBool(meta["isDownloaded"], true),
            theme = theme,
            overviewSummary = meta["overviewSummary"] as? String ?: (meta["description"] as? String ?: ""),
            lessons = lessons,
            notes = notes,
            flashcards = flashcards,
            videos = videos,
            isPublished = asBool(meta["isPublished"], true),
            isAdminPrivate = asBool(meta["isAdminPrivate"], false),
            updatedAtMillis = asLong(meta["updatedAtMillis"], 1700000000000L),
            stream = stream,
            curriculumOrder = asInt(meta["curriculumOrder"], 0),
            coverTag = meta["coverTag"] as? String ?: "",
        )
    }

    fun questionToMap(q: ExamQuestion): Map<String, Any?> = linkedMapOf(
        "id" to q.id,
        "prompt" to q.prompt,
        "format" to q.format.name,
        "options" to q.options,
        "correctOptionIndex" to q.correctOptionIndex,
        "marks" to q.marks,
        "explanation" to q.explanation,
        "topicTag" to q.topicTag,
        "diagramId" to q.diagramId,
        "contextPassage" to q.contextPassage,
    )

    fun questionFromMap(m: Map<String, Any?>, fallbackIndex: Int = 0): ExamQuestion {
        val options = asStringList(m["options"]).ifEmpty { listOf("Option A", "Option B", "Option C", "Option D") }
        val fmt = runCatching {
            QuestionFormat.valueOf(m["format"] as? String ?: QuestionFormat.MULTIPLE_CHOICE.name)
        }.getOrDefault(QuestionFormat.MULTIPLE_CHOICE)
        return ExamQuestion(
            id = m["id"] as? String ?: "q_${fallbackIndex + 1}",
            prompt = m["prompt"] as? String ?: "Question ${fallbackIndex + 1}",
            format = fmt,
            options = options,
            correctOptionIndex = asInt(m["correctOptionIndex"], 0).coerceIn(0, options.lastIndex),
            marks = asInt(m["marks"], 1),
            explanation = m["explanation"] as? String ?: "",
            topicTag = m["topicTag"] as? String ?: "",
            diagramId = m["diagramId"] as? String,
            contextPassage = m["contextPassage"] as? String,
        )
    }

    fun examToMetadataMap(exam: ExamItem, chunkCount: Int): Map<String, Any?> = linkedMapOf(
        "id" to exam.id,
        "title" to exam.title,
        "grade" to exam.grade.number,
        "examType" to exam.examType.name,
        "semester" to exam.semester?.name,
        "setLabel" to exam.setLabel,
        "subject" to exam.subject,
        "theme" to exam.theme.name,
        "durationMinutes" to exam.durationMinutes,
        "difficulty" to exam.difficulty.name,
        "isAnswerKeyRestricted" to exam.isAnswerKeyRestricted,
        "examYear" to exam.examYear,
        "subjectCode" to exam.subjectCode,
        "bookletCode" to exam.bookletCode,
        "stream" to exam.stream?.name,
        "courseId" to exam.courseId,
        "questionCount" to exam.questions.size,
        "chunkCount" to chunkCount,
        "updatedAtMillis" to System.currentTimeMillis(),
    )

    fun examToQuestionChunks(
        exam: ExamItem,
        maxQuestionsPerChunk: Int = 40,
        maxChunkBytes: Int = MAX_CHUNK_BYTES,
    ): List<ExamQuestionChunk> {
        val result = mutableListOf<ExamQuestionChunk>()
        var chunkIdx = 0
        var cur = mutableListOf<ExamQuestion>()
        var curBytes = 256

        fun flush() {
            if (cur.isEmpty()) return
            result.add(
                ExamQuestionChunk(
                    id = "${exam.id}_chunk_$chunkIdx",
                    examId = exam.id,
                    grade = exam.grade.number,
                    stream = exam.stream?.name ?: "GENERAL",
                    examType = exam.examType.name,
                    chunkIndex = chunkIdx,
                    questions = cur.toList(),
                ),
            )
            chunkIdx++
            cur = mutableListOf()
            curBytes = 256
        }

        exam.questions.forEach { q ->
            val sz = toJson(questionToMap(q)).toByteArray(Charsets.UTF_8).size + 8
            if ((curBytes + sz > maxChunkBytes || cur.size >= maxQuestionsPerChunk) && cur.isNotEmpty()) {
                flush()
            }
            cur.add(q)
            curBytes += sz
        }
        flush()
        return result
    }

    fun examChunkToFirestoreMap(chunk: ExamQuestionChunk): Map<String, Any?> = linkedMapOf(
        "id" to chunk.id,
        "examId" to chunk.examId,
        "grade" to chunk.grade,
        "stream" to chunk.stream,
        "examType" to chunk.examType,
        "chunkIndex" to chunk.chunkIndex,
        "questions" to chunk.questions.map { questionToMap(it) },
    )

    fun examChunkFromMap(m: Map<String, Any?>): ExamQuestionChunk {
        val questions = asList(m["questions"]).mapIndexedNotNull { idx, raw ->
            asMap(raw)?.let { questionFromMap(it, idx) }
        }
        return ExamQuestionChunk(
            id = m["id"] as? String ?: "",
            examId = m["examId"] as? String ?: "",
            grade = asInt(m["grade"], 12),
            stream = m["stream"] as? String ?: "GENERAL",
            examType = m["examType"] as? String ?: ExamType.MODEL.name,
            chunkIndex = asInt(m["chunkIndex"], 0),
            questions = questions,
        )
    }

    fun assembleExam(
        meta: Map<String, Any?>,
        chunks: List<ExamQuestionChunk> = emptyList(),
    ): ExamItem {
        val grade = resolveGrade(meta["grade"])
        val examType = runCatching {
            ExamType.valueOf(meta["examType"] as? String ?: ExamType.MODEL.name)
        }.getOrDefault(ExamType.MODEL)
        val semester = (meta["semester"] as? String)?.takeIf { it.isNotBlank() }?.let {
            runCatching { Semester.valueOf(it) }.getOrNull()
        }
        val stream = (meta["stream"] as? String)?.takeIf { it.isNotBlank() }?.let {
            runCatching { AcademicStream.valueOf(it) }.getOrNull()
        }
        val subject = meta["subject"] as? String ?: "Mathematics"
        val theme = runCatching {
            SubjectTheme.valueOf(meta["theme"] as? String ?: SubjectTheme.forSubject(subject).name)
        }.getOrDefault(SubjectTheme.forSubject(subject))
        val difficulty = runCatching {
            ExamDifficulty.valueOf(meta["difficulty"] as? String ?: ExamDifficulty.MEDIUM.name)
        }.getOrDefault(ExamDifficulty.MEDIUM)
        val status = runCatching {
            ExamStatus.valueOf(meta["status"] as? String ?: ExamStatus.NOT_STARTED.name)
        }.getOrDefault(ExamStatus.NOT_STARTED)

        val inlineQuestions = asList(meta["questions"]).mapIndexedNotNull { i, r ->
            asMap(r)?.let { questionFromMap(it, i) }
        }
        val questions = if (chunks.isNotEmpty()) {
            chunks.sortedBy { it.chunkIndex }.flatMap { it.questions }
        } else {
            inlineQuestions
        }
        val yearVal = (meta["examYear"] as? Number)?.toInt()?.takeIf { it in 1990..2030 }

        return ExamItem(
            id = meta["id"] as? String ?: "",
            title = meta["title"] as? String ?: "",
            grade = grade,
            examType = examType,
            semester = semester,
            setLabel = (meta["setLabel"] as? String)?.ifBlank { null },
            subject = subject,
            theme = theme,
            durationMinutes = asInt(meta["durationMinutes"], 45),
            difficulty = difficulty,
            status = status,
            questions = questions,
            isAnswerKeyRestricted = asBool(meta["isAnswerKeyRestricted"], true),
            examYear = yearVal,
            subjectCode = (meta["subjectCode"] as? String)?.ifBlank { null },
            bookletCode = (meta["bookletCode"] as? String)?.ifBlank { null },
            stream = stream,
            courseId = (meta["courseId"] as? String)?.ifBlank { null },
            expectedQuestionCount = asInt(meta["questionCount"], questions.size),
        )
    }

    fun textbookToMap(book: TextbookItem): Map<String, Any?> = linkedMapOf(
        "id" to book.id,
        "title" to book.title,
        "subject" to book.subject,
        "grade" to book.grade.number,
        "stream" to book.stream.name,
        "author" to book.author,
        "editionLabel" to book.editionLabel,
        "pageCount" to book.pageCount,
        "fileUri" to book.fileUri,
        "fileName" to book.fileName,
        "downloadUrl" to book.downloadUrl,
        "summary" to book.summary,
        "assetBookSlug" to book.assetBookSlug,
        "updatedAtMillis" to book.updatedAtMillis,
    )

    fun textbookFromMap(m: Map<String, Any?>): TextbookItem {
        val grade = resolveGrade(m["grade"])
        val stream = runCatching {
            AcademicStream.valueOf(m["stream"] as? String ?: AcademicStream.GENERAL.name)
        }.getOrDefault(AcademicStream.availableFor(grade).first())
        return TextbookItem(
            id = m["id"] as? String ?: "",
            title = m["title"] as? String ?: "",
            subject = m["subject"] as? String ?: "General",
            grade = grade,
            stream = stream,
            author = m["author"] as? String ?: "Ministry of Education",
            editionLabel = m["editionLabel"] as? String ?: "New Curriculum Edition",
            pageCount = asInt(m["pageCount"], 180),
            fileUri = m["fileUri"] as? String ?: "",
            fileName = m["fileName"] as? String ?: "",
            downloadUrl = m["downloadUrl"] as? String ?: "",
            summary = m["summary"] as? String ?: "",
            assetBookSlug = m["assetBookSlug"] as? String ?: "",
            updatedAtMillis = asLong(m["updatedAtMillis"], 1700000000000L),
        )
    }

    fun textbookBooksFromUnitMaps(unitDocs: List<Map<String, Any?>>): List<TextbookBookData> {
        val grouped = unitDocs.groupBy { it["bookSlug"] as? String ?: "" }.filterKeys { it.isNotBlank() }
        return grouped.map { (slug, docs) ->
            val first = docs.first()
            val units = docs.map { d ->
                TextbookUnitData(
                    unitNumber = asInt(d["unitNumber"], 1),
                    pageStart = asInt(d["pageStart"], 1),
                    pageEnd = asInt(d["pageEnd"], 1),
                    wordCount = asInt(d["wordCount"], 0),
                    fullText = d["fullText"] as? String ?: "",
                    keyPoints = asStringList(d["keyPoints"]),
                    formulas = asStringList(d["formulas"]),
                )
            }.sortedBy { it.unitNumber }
            TextbookBookData(
                slug = slug,
                title = first["bookTitle"] as? String ?: "",
                subject = first["subject"] as? String ?: "",
                grade = first["grade"] as? String ?: "Grade 12",
                totalPages = asInt(first["totalPages"], 0),
                totalWords = asInt(first["totalWords"], units.sumOf { it.wordCount }),
                units = units,
            )
        }
    }

    fun textbookBookToUnitMaps(book: TextbookBookData): List<Map<String, Any?>> =
        book.units.map { u ->
            linkedMapOf(
                "id" to "${book.slug}_u${u.unitNumber}",
                "bookSlug" to book.slug,
                "bookTitle" to book.title,
                "subject" to book.subject,
                "grade" to book.grade,
                "totalPages" to book.totalPages,
                "totalWords" to book.totalWords,
                "unitNumber" to u.unitNumber,
                "pageStart" to u.pageStart,
                "pageEnd" to u.pageEnd,
                "wordCount" to u.wordCount,
                "fullText" to u.fullText,
                "keyPoints" to u.keyPoints,
                "formulas" to u.formulas,
            )
        }

    fun generalKnowledgeFromMap(m: Map<String, Any?>): GeneralKnowledgeEntry? {
        if ((m["kind"] as? String)?.equals("GENERAL", ignoreCase = true) == false) return null
        val id = m["id"] as? String ?: return null
        return GeneralKnowledgeEntry(
            id = id,
            domain = m["domain"] as? String ?: "General",
            title = m["title"] as? String ?: "",
            aliases = asStringList(m["aliases"]),
            definition = m["definition"] as? String ?: "",
            explanation = m["explanation"] as? String ?: "",
            examples = asStringList(m["examples"]),
            relationships = m["relationships"] as? String ?: "",
            keyFacts = asStringList(m["keyFacts"]),
            quickCheckQuestion = m["quickCheckQuestion"] as? String ?: "",
        )
    }

    fun generalKnowledgeToMap(e: GeneralKnowledgeEntry): Map<String, Any?> = linkedMapOf(
        "id" to e.id,
        "kind" to "GENERAL",
        "domain" to e.domain,
        "title" to e.title,
        "aliases" to e.aliases,
        "definition" to e.definition,
        "explanation" to e.explanation,
        "examples" to e.examples,
        "relationships" to e.relationships,
        "keyFacts" to e.keyFacts,
        "quickCheckQuestion" to e.quickCheckQuestion,
    )

    fun englishLessonFromMap(m: Map<String, Any?>): EnglishLessonEntry? {
        if (!(m["kind"] as? String).equals("ENGLISH", ignoreCase = true)) return null
        val id = m["id"] as? String ?: return null
        return EnglishLessonEntry(
            id = id,
            category = m["category"] as? String ?: "Grammar",
            title = m["title"] as? String ?: "",
            aliases = asStringList(m["aliases"]),
            explanation = m["explanation"] as? String ?: "",
            rules = asStringList(m["rules"]),
            examples = asStringList(m["examples"]),
            quickTip = m["quickTip"] as? String ?: "",
        )
    }

    fun englishLessonToMap(l: EnglishLessonEntry): Map<String, Any?> = linkedMapOf(
        "id" to l.id,
        "kind" to "ENGLISH",
        "category" to l.category,
        "title" to l.title,
        "aliases" to l.aliases,
        "explanation" to l.explanation,
        "rules" to l.rules,
        "examples" to l.examples,
        "quickTip" to l.quickTip,
    )

    fun catalogMetaFromMap(m: Map<String, Any?>): CatalogMeta {
        val quotes = asStringList(m["motivationalQuotes"]).ifEmpty {
            listOf("Dream Big, Study Hard, Achieve More!")
        }
        val achievements = asList(m["achievements"]).mapIndexedNotNull { idx, raw ->
            val a = asMap(raw) ?: return@mapIndexedNotNull null
            AchievementBadge(
                id = a["id"] as? String ?: "a_${idx + 1}",
                title = a["title"] as? String ?: "",
                description = a["description"] as? String ?: "",
                isUnlocked = asBool(a["isUnlocked"], false),
                tierColorHex = asLong(a["tierColorHex"], 0xFF94A3B8L),
            )
        }
        return CatalogMeta(
            catalogVersion = asInt(m["catalogVersion"], 1),
            motivationalQuotes = quotes,
            achievements = achievements,
        )
    }

    fun catalogMetaToMap(meta: CatalogMeta): Map<String, Any?> = linkedMapOf(
        "id" to "catalog_meta",
        "catalogVersion" to meta.catalogVersion,
        "motivationalQuotes" to meta.motivationalQuotes,
        "achievements" to meta.achievements.map { a ->
            linkedMapOf(
                "id" to a.id,
                "title" to a.title,
                "description" to a.description,
                "isUnlocked" to a.isUnlocked,
                "tierColorHex" to a.tierColorHex,
            )
        },
    )

    private fun resolveGrade(raw: Any?): GradeLevel = when (raw) {
        is Number -> GradeLevel.fromNumber(raw.toInt())
        is String -> runCatching { GradeLevel.valueOf(raw) }.getOrElse {
            GradeLevel.fromNumber(raw.toIntOrNull() ?: 12)
        }
        else -> GradeLevel.GRADE_12
    }

    fun parseJson(raw: String): Any? = PureJsonParser(raw).parseValue()

    fun toJson(value: Any?): String = buildString { writeJsonTo(value, this) }

    fun writeJsonTo(value: Any?, writer: Appendable) {
        when (value) {
            null -> writer.append("null")
            is Boolean -> writer.append(value.toString())
            is Int, is Long, is Float, is Double -> writer.append(value.toString())
            is String -> writeEscapedString(value, writer)
            is Map<*, *> -> {
                writer.append('{')
                var first = true
                value.forEach { (k, v) ->
                    if (!first) writer.append(',')
                    first = false
                    writeEscapedString(k.toString(), writer)
                    writer.append(':')
                    writeJsonTo(v, writer)
                }
                writer.append('}')
            }
            is Iterable<*> -> {
                writer.append('[')
                var first = true
                value.forEach { item ->
                    if (!first) writer.append(',')
                    first = false
                    writeJsonTo(item, writer)
                }
                writer.append(']')
            }
            else -> writeEscapedString(value.toString(), writer)
        }
    }

    private fun writeEscapedString(s: String, writer: Appendable) {
        writer.append('"')
        for (c in s) {
            when (c) {
                '\\' -> writer.append("\\\\")
                '"' -> writer.append("\\\"")
                '\b' -> writer.append("\\b")
                '\u000C' -> writer.append("\\f")
                '\n' -> writer.append("\\n")
                '\r' -> writer.append("\\r")
                '\t' -> writer.append("\\t")
                else -> {
                    if (c.code < 0x20) {
                        writer.append(String.format("\\u%04x", c.code))
                    } else {
                        writer.append(c)
                    }
                }
            }
        }
        writer.append('"')
    }

    private class PureJsonParser(private val s: String) {
        private var pos = 0
        private val len = s.length
        private val keyCache = arrayOfNulls<String>(128)

        fun parseValue(): Any? {
            skipWhitespace()
            if (pos >= len) error("Unexpected EOF")
            return when (s[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't' -> { pos += 4; true }
                'f' -> { pos += 5; false }
                'n' -> { pos += 4; null }
                else -> parseNumber()
            }
        }

        private fun parseObject(): Map<String, Any?> {
            pos++
            val map = LinkedHashMap<String, Any?>()
            skipWhitespace()
            if (pos < len && s[pos] == '}') {
                pos++
                return map
            }
            while (pos < len) {
                skipWhitespace()
                val key = parseKeyString()
                skipWhitespace()
                if (pos < len && s[pos] == ':') pos++
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                if (pos < len && s[pos] == ',') {
                    pos++
                } else if (pos < len && s[pos] == '}') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return map
        }

        private fun parseKeyString(): String {
            pos++
            val start = pos
            var hash = 0
            while (pos < len) {
                val c = s[pos]
                if (c == '"') {
                    val keyLen = pos - start
                    if (keyLen in 1..40) {
                        val slot = hash and 127
                        val cached = keyCache[slot]
                        if (cached != null && cached.length == keyLen && s.regionMatches(start, cached, 0, keyLen)) {
                            pos++
                            return cached
                        }
                        val created = s.substring(start, pos)
                        keyCache[slot] = created
                        pos++
                        return created
                    }
                    val result = s.substring(start, pos)
                    pos++
                    return result
                }
                if (c == '\\') {
                    pos = start - 1
                    return parseString()
                }
                hash = 31 * hash + c.code
                pos++
            }
            return s.substring(start, len)
        }

        private fun parseArray(): List<Any?> {
            pos++
            val list = ArrayList<Any?>()
            skipWhitespace()
            if (pos < len && s[pos] == ']') {
                pos++
                return list
            }
            while (pos < len) {
                list.add(parseValue())
                skipWhitespace()
                if (pos < len && s[pos] == ',') {
                    pos++
                } else if (pos < len && s[pos] == ']') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return list
        }

        private fun parseString(): String {
            pos++
            val start = pos
            while (pos < len) {
                val c = s[pos]
                if (c == '"') {
                    val result = s.substring(start, pos)
                    pos++
                    return result
                }
                if (c == '\\') break
                pos++
            }
            if (pos >= len) return s.substring(start, len)
            val sb = StringBuilder(pos - start + 16)
            sb.append(s, start, pos)
            while (pos < len) {
                val c = s[pos++]
                if (c == '"') return sb.toString()
                if (c == '\\' && pos < len) {
                    when (val esc = s[pos++]) {
                        '"', '\\', '/' -> sb.append(esc)
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            if (pos + 4 <= len) {
                                sb.append(s.substring(pos, pos + 4).toInt(16).toChar())
                                pos += 4
                            }
                        }
                        else -> sb.append(esc)
                    }
                } else {
                    sb.append(c)
                }
            }
            return sb.toString()
        }

        private fun parseNumber(): Number {
            val start = pos
            if (pos < len && s[pos] == '-') pos++
            var isFloat = false
            while (pos < len) {
                val c = s[pos]
                if (c in '0'..'9') {
                    pos++
                } else if (c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') {
                    if (c == '-' && pos > start && s[pos - 1] != 'e' && s[pos - 1] != 'E') break
                    isFloat = isFloat || c == '.' || c == 'e' || c == 'E'
                    pos++
                } else {
                    break
                }
            }
            val raw = s.substring(start, pos)
            return if (isFloat) {
                raw.toDoubleOrNull() ?: 0.0
            } else {
                raw.toLongOrNull() ?: raw.toDoubleOrNull() ?: 0L
            }
        }

        private fun skipWhitespace() {
            while (pos < len && s[pos] <= ' ') pos++
        }
    }
}
