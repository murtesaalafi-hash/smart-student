package com.example.data

import com.example.model.*

internal data class LessonBlueprint(
    val idSuffix: String,
    val unitTitle: String,
    val title: String,
    val subtitle: String,
    val equationBadge: String,
    val durationMinutes: Int,
    val isCompleted: Boolean = false,
    val objectives: List<String>,
    val lessonText: String,
    val formulas: List<String>,
    val workedExamples: List<String>,
    val exerciseQuestion: String,
    val exerciseOptions: List<String>,
    val exerciseCorrectIndex: Int,
    val exerciseExplanation: String,
)

internal data class NoteBlueprint(
    val title: String,
    val chapter: String,
    val definition: String,
    val formula: String,
    val explanation: String,
    val example: String,
    val takeaways: List<String>,
    val isBookmarked: Boolean = false,
    val category: NoteCategory = NoteCategory.STUDY_GUIDE,
)

internal data class CourseBlueprint(
    val id: String,
    val subject: String,
    val title: String = subject,
    val grade: GradeLevel,
    val stream: AcademicStream,
    val order: Int,
    val coverTag: String,
    val instructor: String,
    val description: String,
    val overviewSummary: String,
    val durationText: String = "8h 30m",
    val totalLessonsLabel: String = "24 Lessons",
    val rating: Double = 4.8,
    val progressPercent: Int = 0,
    val isEnrolled: Boolean = true,
    val isFavorite: Boolean = false,
    val isDownloaded: Boolean = true,
    val lessons: List<LessonBlueprint>,
    val notes: List<NoteBlueprint>,
    val flashcards: List<Triple<String, String, String>>,
    val videoTopics: List<Pair<String, String>>,
)

internal object CurriculumCatalogBuilder {

    fun buildCourse(bp: CourseBlueprint): Course {
        val prefix = bp.id.removePrefix("course_")
        val builtLessons = bp.lessons.mapIndexed { idx, l ->
            CourseLesson(
                id = "${prefix}_${l.idSuffix}",
                number = idx + 1,
                unitTitle = l.unitTitle,
                title = l.title,
                subtitle = l.subtitle,
                objectives = l.objectives,
                durationMinutes = l.durationMinutes,
                isCompleted = l.isCompleted,
                isLocked = false,
                equationBadge = l.equationBadge,
                lessonText = l.lessonText,
                formulas = l.formulas,
                workedExamples = l.workedExamples,
                exercises = listOf(
                    LessonExercise(
                        id = "${prefix}_ex_${idx + 1}",
                        question = l.exerciseQuestion,
                        options = l.exerciseOptions,
                        correctOptionIndex = l.exerciseCorrectIndex,
                        answerExplanation = l.exerciseExplanation,
                    ),
                ),
            )
        }
        val builtNotes = bp.notes.mapIndexed { idx, n ->
            NoteArticle(
                id = "note_${prefix}_${idx + 1}",
                title = n.title,
                chapter = n.chapter,
                readTimeMinutes = 5 + idx,
                definition = n.definition,
                formula = n.formula,
                explanation = n.explanation,
                example = n.example,
                keyTakeaways = n.takeaways,
                isBookmarked = n.isBookmarked,
                isRead = idx == 0 && bp.progressPercent > 0,
                category = n.category,
            )
        }
        val builtFlashcards = bp.flashcards.mapIndexed { idx, (cat, front, back) ->
            FlashcardItem(
                id = "fc_${prefix}_${idx + 1}",
                category = cat,
                front = front,
                back = back,
                isKnown = idx == 0 && bp.progressPercent >= 40,
            )
        }
        val builtVideos = bp.videoTopics.mapIndexed { idx, (vTitle, vDesc) ->
            VideoLesson(
                id = "vid_${prefix}_${idx + 1}",
                number = idx + 1,
                title = vTitle,
                description = vDesc,
                durationText = if (idx == 0) "13:40" else "16:15",
                youtubeId = "smart_${prefix}_${idx + 1}",
                watchProgress = if (idx == 0 && bp.progressPercent >= 50) 1.0f else 0.0f,
                isCompleted = idx == 0 && bp.progressPercent >= 50,
                transcript = "${bp.grade.label} ${bp.stream.label} ${bp.subject}: $vTitle. $vDesc",
            )
        }

        return Course(
            id = bp.id,
            title = bp.title,
            subject = bp.subject,
            levelBadge = "${bp.grade.label} • ${bp.stream.shortLabel}",
            grade = bp.grade,
            description = bp.description,
            instructor = bp.instructor,
            durationText = bp.durationText,
            totalLessonsLabel = bp.totalLessonsLabel,
            rating = bp.rating,
            progressPercent = bp.progressPercent,
            isEnrolled = bp.isEnrolled,
            isFavorite = bp.isFavorite,
            isDownloaded = bp.isDownloaded,
            theme = SubjectTheme.forSubject(bp.subject),
            overviewSummary = bp.overviewSummary,
            lessons = builtLessons,
            notes = builtNotes,
            flashcards = builtFlashcards,
            videos = builtVideos,
            isPublished = true,
            isAdminPrivate = false,
            stream = bp.stream,
            curriculumOrder = bp.order,
            coverTag = bp.coverTag,
        )
    }

    fun makeGenericTrackCourse(
        id: String,
        subject: String,
        grade: GradeLevel,
        stream: AcademicStream,
        order: Int,
        coverTag: String,
        instructor: String,
        focusArea: String,
        unit1Title: String,
        unit1Subtitle: String,
        unit1Badge: String,
        unit1Text: String,
        unit1Formula: String,
        unit1Example: String,
        unit1Question: String,
        unit1Options: List<String>,
        unit1Correct: Int,
        unit1Explanation: String,
        unit2Title: String,
        unit2Subtitle: String,
        unit2Badge: String,
        unit2Text: String,
        unit2Formula: String,
        unit2Example: String,
        unit2Question: String? = null,
        unit2Options: List<String>? = null,
        unit2Correct: Int = 0,
        unit2Explanation: String? = null,
        progressPercent: Int = 0,
        isFavorite: Boolean = false,
    ): Course = buildCourse(
        CourseBlueprint(
            id = id,
            subject = subject,
            title = subject,
            grade = grade,
            stream = stream,
            order = order,
            coverTag = coverTag,
            instructor = instructor,
            description = focusArea,
            overviewSummary = "Structured ${grade.label} ${stream.label} curriculum for $subject covering $unit1Title, $unit2Title, worked examples, study notes, and flashcards.",
            durationText = if (grade == GradeLevel.GRADE_11 || grade == GradeLevel.GRADE_12) "10h 30m" else "7h 45m",
            totalLessonsLabel = if (grade == GradeLevel.GRADE_11 || grade == GradeLevel.GRADE_12) "28 Lessons" else "22 Lessons",
            progressPercent = progressPercent,
            isFavorite = isFavorite,
            isDownloaded = true,
            lessons = listOf(
                LessonBlueprint(
                    idSuffix = "l1",
                    unitTitle = "Unit 1 • Core Foundations",
                    title = unit1Title,
                    subtitle = unit1Subtitle,
                    equationBadge = unit1Badge,
                    durationMinutes = 35,
                    isCompleted = progressPercent >= 35,
                    objectives = listOf(
                        "Master foundational concepts in $unit1Title",
                        "Apply key principles to exam-style problems",
                    ),
                    lessonText = unit1Text,
                    formulas = listOf(unit1Formula),
                    workedExamples = listOf(unit1Example),
                    exerciseQuestion = unit1Question,
                    exerciseOptions = unit1Options,
                    exerciseCorrectIndex = unit1Correct,
                    exerciseExplanation = unit1Explanation,
                ),
                LessonBlueprint(
                    idSuffix = "l2",
                    unitTitle = "Unit 2 • Applied Mastery",
                    title = unit2Title,
                    subtitle = unit2Subtitle,
                    equationBadge = unit2Badge,
                    durationMinutes = 40,
                    isCompleted = progressPercent >= 75,
                    objectives = listOf(
                        "Connect $unit2Title with real Ethiopian curriculum applications",
                        "Analyze structured examples and avoid common mistakes",
                    ),
                    lessonText = unit2Text,
                    formulas = listOf(unit2Formula),
                    workedExamples = listOf(unit2Example),
                    exerciseQuestion = unit2Question
                        ?: "Which core rule or expression directly defines $unit2Title in ${grade.label} $subject?",
                    exerciseOptions = unit2Options ?: listOf(
                        unit2Formula,
                        unit1Formula,
                        "Only $unit1Subtitle applies without quantitative or structural criteria",
                        "Reverse the core relationship in $unit2Subtitle under all conditions",
                    ).distinct().let { opts ->
                        if (opts.size >= 4) opts.take(4) else opts + List(4 - opts.size) { idx ->
                            "Alternative condition #${idx + 1} unrelated to $unit2Title"
                        }
                    },
                    exerciseCorrectIndex = unit2Correct,
                    exerciseExplanation = unit2Explanation
                        ?: "$unit2Title applies ($unit2Formula). Worked example: $unit2Example",
                ),
            ),
            notes = listOf(
                NoteBlueprint(
                    title = "$unit1Title — Study Guide",
                    chapter = "Unit 1 • ${grade.label} $subject",
                    definition = unit1Text,
                    formula = unit1Formula,
                    explanation = "$unit1Text\n\n### Core Exam Focus\n• Key Principle: $unit1Formula\n• Application Scope: ${grade.label} ${stream.label} $subject\n• Strategy: Connect definitions with step-by-step worked reasoning.",
                    example = unit1Example,
                    takeaways = listOf(
                        "Understand $unit1Title conceptually before memorizing details.",
                        "Practice worked example: $unit1Example",
                    ),
                    isBookmarked = isFavorite,
                ),
                NoteBlueprint(
                    title = "$unit2Title — Key Summary",
                    chapter = "Unit 2 • ${grade.label} $subject",
                    definition = unit2Text,
                    formula = unit2Formula,
                    explanation = "$unit2Text\n\n### Analytical Checklist\n• Framework: $unit2Formula\n• Practice Tip: Review flashcards and solve end-of-unit checks cleanly.",
                    example = unit2Example,
                    takeaways = listOf(
                        "Link Unit 1 foundations to $unit2Title problems.",
                        "Verify units, terminology, and logical justification in answers.",
                    ),
                ),
            ),
            flashcards = listOf(
                Triple(unit1Title, "What is the key formula or rule in $unit1Title?", unit1Formula),
                Triple(unit1Title, "Give an applied example for $unit1Title.", unit1Example),
                Triple(unit2Title, "What is the main focus of $unit2Title?", unit2Text),
            ),
            videoTopics = listOf(
                "$unit1Title Walkthrough" to "Clear conceptual breakdown and worked problems for ${grade.label} $subject.",
                "$unit2Title Exam Review" to "High-yield revision strategies and common pitfalls in $unit2Title.",
            ),
        ),
    )
}
