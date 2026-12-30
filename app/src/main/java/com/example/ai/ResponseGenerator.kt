package com.example.ai

import com.example.model.*
import java.util.concurrent.atomic.AtomicLong

/**
 * Generates refined, natural, grade-aware educational and conversational answers
 * for Basirah AI while preserving factual accuracy from verified app courses.
 */
object ResponseGenerator {
    private val messageIdSeq = AtomicLong(0L)

    private fun nextAiId(timestamp: Long): String = "ai_${timestamp}_${messageIdSeq.incrementAndGet()}"

    private fun smartExcerpt(raw: String, maxChars: Int = 950): String {
        val cleaned = raw.trim()
        if (cleaned.length <= maxChars) return cleaned
        val window = cleaned.substring(0, maxChars)
        val sentenceBreak = maxOf(window.lastIndexOf(". "), window.lastIndexOf("\n"))
        val cut = if (sentenceBreak > maxChars / 2) sentenceBreak + 1 else window.lastIndexOf(' ').coerceAtLeast(maxChars - 40)
        return cleaned.substring(0, cut).trimEnd() + " …\n*(Open the lesson or notes tab to read the full unabridged textbook section.)*"
    }

    private fun extractDirectLessonAnswer(
        queryTokens: List<String>,
        lesson: CourseLesson,
        maxSentences: Int = 3,
    ): String {
        val tokens = queryTokens.filter { it.length >= 3 }
        if (lesson.subLessons.isNotEmpty() && tokens.isNotEmpty()) {
            val bestSub = lesson.subLessons
                .map { sub ->
                    val subBlob = "${sub.title} ${sub.content} ${sub.keyPoints.joinToString(" ")}".lowercase()
                    val hits = tokens.count { subBlob.contains(it) }
                    sub to hits
                }
                .maxByOrNull { it.second }
            if (bestSub != null && bestSub.second > 0) {
                val sub = bestSub.first
                val direct = AiReasoningEngine.extractDirectSentences(tokens, sub.content, maxSentences)
                val extras = if (sub.formulas.isNotEmpty()) "\n**Key Formula:** ${sub.formulas.first()}" else ""
                return "**${sub.title}:** $direct$extras".trim()
            }
        }
        val sourceText = lesson.lessonText.ifBlank { lesson.subtitle }
        return AiReasoningEngine.extractDirectSentences(tokens, sourceText, maxSentences)
    }

    fun generateComparisonResponse(
        comparison: AiReasoningEngine.ComparisonResult,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage = AiChatMessage(
        id = nextAiId(timestamp),
        role = AiMessageRole.ASSISTANT,
        text = comparison.answerMarkdown,
        timestampMillis = timestamp,
        intent = AiIntent.GENERAL_QA,
        sourceType = comparison.citations.firstOrNull()?.sourceType ?: KnowledgeSourceType.GENERAL_KNOWLEDGE,
        citations = comparison.citations,
        confidenceLabel = "Comparative Reasoning",
        suggestedFollowUps = emptyList(),
        isOfflineAnswer = isOffline,
        activeTopicHint = "${comparison.topicA} vs ${comparison.topicB}",
    )

    fun generateCourseResponse(
        intent: AiIntent,
        analysis: LanguageAnalysis,
        state: ConversationState,
        match: RankedCourseMatch,
        allCourseMatches: List<RankedCourseMatch>,
        exams: List<ExamItem>,
        studentGrade: GradeLevel?,
        isOffline: Boolean,
        isAdminUser: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val course = match.course
        val lesson = match.lesson
        val note = match.note
        val video = match.video
        val flashcard = match.flashcard
        val depth = state.requestedDepth
        val targetGradeLabel = (analysis.detectedGrade ?: studentGrade ?: course.grade).label

        val body = buildString {
            when {
                lesson != null -> {
                    when (intent) {
                        AiIntent.FIND_FORMULA -> {
                            append("**Key Formula(s) — ${lesson.title}**\n\n")
                            val formulas = (listOf(lesson.equationBadge) + lesson.formulas)
                                .filter { it.isNotBlank() }
                                .distinct()
                            if (formulas.isNotEmpty()) {
                                formulas.forEach { append("• **$it**\n") }
                            } else {
                                append(smartExcerpt(lesson.lessonText.ifBlank { lesson.subtitle }))
                                append("\n")
                            }
                            if (lesson.workedExamples.isNotEmpty() && depth != ResponseDepth.SHORT) {
                                append("\n**How It Applies:**\n${lesson.workedExamples.first()}")
                            }
                        }

                        AiIntent.SUMMARIZE_CHAPTER -> {
                            val chapterLessons = course.lessons.filter { it.unitTitle == lesson.unitTitle }
                            append("**Chapter Summary — ${lesson.unitTitle}** (${course.title})\n\n")
                            chapterLessons.forEach { chLesson ->
                                val summaryLine = smartExcerpt(chLesson.lessonText.ifBlank { chLesson.objectives.joinToString("; ") }, 450)
                                append("• **${chLesson.number}. ${chLesson.title}:** $summaryLine\n")
                                if (chLesson.formulas.isNotEmpty() && depth != ResponseDepth.SHORT) {
                                    append("  Key formula: ${chLesson.formulas.first()}\n")
                                }
                            }
                        }

                        AiIntent.GENERATE_NOTES -> {
                            append("**Study Notes — ${lesson.title}** (${course.grade.label})\n\n")
                            if (lesson.lessonText.isNotBlank()) {
                                append("**Core Concept:**\n${smartExcerpt(lesson.lessonText)}\n\n")
                            }
                            if (lesson.objectives.isNotEmpty()) {
                                append("**Key Objectives:**\n")
                                lesson.objectives.forEach { append("• $it\n") }
                                append("\n")
                            }
                            val formulas = (lesson.formulas + listOfNotNull(lesson.equationBadge.takeIf { it.isNotBlank() })).distinct()
                            if (formulas.isNotEmpty()) {
                                append("**Formulas to Remember:**\n")
                                formulas.forEach { append("• $it\n") }
                                append("\n")
                            }
                            if (lesson.workedExamples.isNotEmpty()) {
                                append("**Worked Example:**\n${lesson.workedExamples.first()}")
                            }
                        }

                        AiIntent.FLASHCARD_REQUEST -> {
                            append("**Flashcard Review — ${course.title}**\n\n")
                            val cards = course.flashcards.take(5)
                            if (cards.isNotEmpty()) {
                                cards.forEachIndexed { idx, fc ->
                                    append("**Card ${idx + 1}**\n• **Front:** ${fc.front}\n• **Back:** ${fc.back}\n\n")
                                }
                            } else {
                                append("**Card 1**\n• **Front:** What is ${lesson.title}?\n• **Back:** ${smartExcerpt(lesson.lessonText.ifBlank { lesson.subtitle }, 360)}\n")
                                if (lesson.formulas.isNotEmpty()) {
                                    append("\n**Card 2**\n• **Front:** Key formula for ${lesson.title}\n• **Back:** ${lesson.formulas.first()}")
                                }
                            }
                        }

                        AiIntent.GENERATE_PRACTICE, AiIntent.EXAM_PREP -> {
                            append("**Practice Questions — ${lesson.title}**\n\n")
                            val safeExercises = lesson.exercises.filter { !it.isRestrictedKey || isAdminUser }
                            when (analysis.practiceType) {
                                PracticeQuestionType.TRUE_FALSE -> {
                                    append("Decide whether each statement from **${lesson.title}** is **True** or **False**:\n\n")
                                    lesson.objectives.take(3).forEachIndexed { idx, obj ->
                                        append("${idx + 1}. *(True / False)* This lesson focuses on how to $obj.\n")
                                    }
                                    if (lesson.formulas.isNotEmpty()) {
                                        append("${lesson.objectives.take(3).size + 1}. *(True / False)* The key relationship here is `${lesson.formulas.first()}`.\n")
                                    }
                                }
                                else -> {
                                    if (safeExercises.isNotEmpty()) {
                                        safeExercises.forEachIndexed { idx, ex ->
                                            append("${idx + 1}. ${ex.question}\n")
                                            if (ex.options.isNotEmpty() && analysis.practiceType != PracticeQuestionType.SHORT_ANSWER) {
                                                ex.options.forEachIndexed { optIdx, opt ->
                                                    append("   ${'A' + optIdx}) $opt\n")
                                                }
                                            }
                                        }
                                    } else {
                                        append("Review these targeted questions from **${lesson.title}**:\n")
                                        lesson.objectives.forEachIndexed { idx, obj ->
                                            append("${idx + 1}. In your own words, how would you $obj?\n")
                                        }
                                        if (lesson.formulas.isNotEmpty()) {
                                            append("${lesson.objectives.size + 1}. Write down and apply: ${lesson.formulas.first()}\n")
                                        }
                                    }
                                }
                            }
                            val examCount = exams.count { it.grade == course.grade && it.subject.equals(course.subject, ignoreCase = true) }
                            if (examCount > 0) {
                                append("\nYou also have $examCount ${course.grade.label} ${course.subject} exam paper(s) available in the Exam tab (official answer keys unlock after you submit).")
                            }
                        }

                        AiIntent.FOLLOW_UP_CLARIFY -> {
                            val asksExample = analysis.correctedText.contains("example")
                            val asksSimple = state.isConfusionFollowUp || analysis.correctedText.contains("simpl")
                            when {
                                asksExample -> {
                                    append("**Example — ${lesson.title}**\n\n")
                                    if (lesson.workedExamples.isNotEmpty()) {
                                        lesson.workedExamples.forEach { append("• $it\n") }
                                    } else {
                                        append("Think of **${lesson.title}** in action: ${smartExcerpt(lesson.lessonText.ifBlank { lesson.subtitle }, 600)}\n")
                                    }
                                    val formulas = (lesson.formulas + listOfNotNull(lesson.equationBadge.takeIf { it.isNotBlank() })).distinct()
                                    if (formulas.isNotEmpty()) {
                                        append("\n**Key Equation:** ${formulas.first()}\n")
                                    }
                                    if (lesson.lessonText.isNotBlank()) {
                                        append("\n**Connection:** ${smartExcerpt(lesson.lessonText, 600)}")
                                    }
                                }
                                asksSimple -> {
                                    append("Let's make **${lesson.title}** super clear and simple:\n\n")
                                    append("**In Simple Words:** ${smartExcerpt(lesson.lessonText.ifBlank { lesson.subtitle }, 700)}\n\n")
                                    if (lesson.objectives.isNotEmpty()) {
                                        append("**Main Idea to Remember:** ${lesson.objectives.first()}\n")
                                    }
                                    val formulas = (lesson.formulas + listOfNotNull(lesson.equationBadge.takeIf { it.isNotBlank() })).distinct()
                                    if (formulas.isNotEmpty()) {
                                        append("\n**Core Formula:** ${formulas.first()}\n")
                                    }
                                    if (lesson.workedExamples.isNotEmpty()) {
                                        append("\n**Real-Life Example:** ${lesson.workedExamples.first()}")
                                    }
                                }
                                else -> {
                                    append("**Deeper Look — ${lesson.title}** (${course.grade.label} ${course.subject})\n\n")
                                    append("${smartExcerpt(lesson.lessonText.ifBlank { lesson.subtitle }, 900)}\n\n")
                                    if (lesson.objectives.isNotEmpty()) {
                                        append("**Step-by-Step Takeaways:**\n")
                                        lesson.objectives.forEachIndexed { idx, obj ->
                                            append("${idx + 1}. $obj\n")
                                        }
                                        append("\n")
                                    }
                                    val formulas = (lesson.formulas + listOfNotNull(lesson.equationBadge.takeIf { it.isNotBlank() })).distinct()
                                    if (formulas.isNotEmpty()) {
                                        append("**Formulas:** ${formulas.joinToString(" | ")}\n\n")
                                    }
                                    if (lesson.workedExamples.isNotEmpty()) {
                                        append("**Worked Example:** ${lesson.workedExamples.first()}")
                                    }
                                }
                            }
                        }

                        else -> {
                            val directAnswer = extractDirectLessonAnswer(
                                queryTokens = analysis.contentTokens,
                                lesson = lesson,
                                maxSentences = when (depth) {
                                    ResponseDepth.SHORT -> 2
                                    ResponseDepth.MEDIUM -> 3
                                    ResponseDepth.DETAILED -> 4
                                },
                            )
                            append("**Direct Answer — ${lesson.title}** *(${course.grade.label} ${course.subject})*\n\n")
                            append("$directAnswer\n")
                            val formulas = (lesson.formulas + listOfNotNull(lesson.equationBadge.takeIf { it.isNotBlank() })).distinct()
                            val queryLower = analysis.correctedText.lowercase()
                            if (formulas.isNotEmpty() && (depth == ResponseDepth.DETAILED || queryLower.contains("formula") || queryLower.contains("equation"))) {
                                append("\n**Key Formula:** ${formulas.first()}\n")
                            }
                            if (lesson.workedExamples.isNotEmpty() && (depth == ResponseDepth.DETAILED || queryLower.contains("example"))) {
                                append("\n**Example:** ${lesson.workedExamples.first()}")
                            }
                        }
                    }
                }

                note != null -> {
                    if (intent == AiIntent.FLASHCARD_REQUEST) {
                        append("**Flashcard Review — ${course.title}**\n\n")
                        val matchingCards = course.flashcards
                            .filter { it.category.equals(note.chapter, ignoreCase = true) }
                            .ifEmpty { course.flashcards }
                            .take(5)
                        if (matchingCards.isNotEmpty()) {
                            matchingCards.forEachIndexed { idx, fc ->
                                append("**Card ${idx + 1}**\n• **Front:** ${fc.front}\n• **Back:** ${fc.back}\n\n")
                            }
                        } else {
                            append("**Card 1**\n• **Front:** What is ${note.title}?\n• **Back:** ${smartExcerpt(note.definition.ifBlank { note.explanation }, 360)}\n")
                        }
                    } else if (
                        (intent == AiIntent.GENERATE_PRACTICE || intent == AiIntent.EXAM_PREP) &&
                        analysis.practiceType == PracticeQuestionType.TRUE_FALSE
                    ) {
                        append("**Practice Questions — ${note.title}**\n\n")
                        append("Decide whether each statement from **${note.title}** is **True** or **False**:\n\n")
                        val items = note.keyTakeaways.take(3).ifEmpty { listOf(note.definition.ifBlank { note.explanation }) }
                        items.forEachIndexed { idx, point ->
                            append("${idx + 1}. *(True / False)* $point\n")
                        }
                        if (note.formula.isNotBlank()) {
                            append("${items.size + 1}. *(True / False)* The key relationship here is `${note.formula}`.\n")
                        }
                    } else {
                        val directNoteAnswer = AiReasoningEngine.extractDirectSentences(
                            queryTokens = analysis.contentTokens,
                            fullText = "${note.definition} ${note.explanation}".trim(),
                            maxSentences = if (depth == ResponseDepth.SHORT) 2 else 3,
                        )
                        append("**Direct Answer — ${note.title}** *(${course.grade.label} ${course.subject})*\n\n")
                        append("$directNoteAnswer\n")
                        if (note.formula.isNotBlank()) {
                            append("\n**Key Formula:** ${note.formula}\n")
                        }
                        if (note.example.isNotBlank() && depth != ResponseDepth.SHORT) {
                            append("\n**Example:** ${note.example}")
                        }
                    }
                }

                flashcard != null -> {
                    if (intent == AiIntent.FLASHCARD_REQUEST) {
                        append("**Flashcard Review — ${course.title}**\n\n")
                        val cards = (
                            listOf(flashcard) +
                                course.flashcards.filter {
                                    it.id != flashcard.id && it.category.equals(flashcard.category, ignoreCase = true)
                                }
                            ).take(5)
                        cards.forEachIndexed { idx, fc ->
                            append("**Card ${idx + 1}**\n• **Front:** ${fc.front}\n• **Back:** ${fc.back}\n\n")
                        }
                    } else if (
                        (intent == AiIntent.GENERATE_PRACTICE || intent == AiIntent.EXAM_PREP) &&
                        analysis.practiceType == PracticeQuestionType.TRUE_FALSE
                    ) {
                        append("**Practice Questions — ${flashcard.category}**\n\n")
                        append("Decide whether each statement from **${flashcard.category}** is **True** or **False**:\n\n")
                        val cards = (
                            listOf(flashcard) +
                                course.flashcards.filter {
                                    it.id != flashcard.id && it.category.equals(flashcard.category, ignoreCase = true)
                                }
                            ).take(3)
                        cards.forEachIndexed { idx, fc ->
                            append("${idx + 1}. *(True / False)* ${fc.front}: ${fc.back}\n")
                        }
                    } else {
                        append("**Flashcard Insight — ${flashcard.category}**\n\n")
                        append("**Prompt:** ${flashcard.front}\n\n")
                        append("**Answer:** ${flashcard.back}")
                    }
                }

                video != null -> {
                    append("**Video Lesson: ${video.title}**\n\n")
                    if (video.description.isNotBlank()) {
                        append("**Overview:** ${video.description}\n\n")
                    }
                    if (video.transcript.isNotBlank()) {
                        append("**Verified Transcript Summary:**\n${video.transcript}")
                    }
                }

                else -> {
                    append("**${course.title}**\n\n${course.overviewSummary.ifBlank { course.description }}")
                }
            }
        }.trim()

        val citation = AiCitation(
            sourceType = KnowledgeSourceType.COURSE_CONTENT,
            courseId = course.id,
            lessonId = lesson?.id,
            gradeLabel = course.grade.label,
            subject = course.subject,
            courseTitle = course.title,
            chapterTitle = lesson?.unitTitle ?: note?.chapter ?: flashcard?.category ?: video?.let { "Video ${it.number}" } ?: "Course Overview",
            lessonTitle = lesson?.title ?: note?.title ?: flashcard?.front ?: video?.title ?: course.title,
            detailLabel = course.title,
        )

        val secondaryCitations = allCourseMatches
            .drop(1)
            .take(2)
            .mapNotNull { alt ->
                val l = alt.lesson
                val n = alt.note
                when {
                    l != null && l.id != lesson?.id -> AiCitation(
                        sourceType = KnowledgeSourceType.COURSE_CONTENT,
                        courseId = alt.course.id,
                        lessonId = l.id,
                        gradeLabel = alt.course.grade.label,
                        subject = alt.course.subject,
                        courseTitle = alt.course.title,
                        chapterTitle = l.unitTitle,
                        lessonTitle = l.title,
                    )
                    n != null && n.id != note?.id -> AiCitation(
                        sourceType = KnowledgeSourceType.COURSE_CONTENT,
                        courseId = alt.course.id,
                        gradeLabel = alt.course.grade.label,
                        subject = alt.course.subject,
                        courseTitle = alt.course.title,
                        chapterTitle = n.chapter,
                        lessonTitle = n.title,
                    )
                    else -> null
                }
            }

        val nextLesson = course.lessons.firstOrNull { !it.isCompleted && !it.isLocked && it.id != lesson?.id }
            ?: course.lessons.firstOrNull { !it.isLocked && it.id != lesson?.id }

        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = intent,
            sourceType = KnowledgeSourceType.COURSE_CONTENT,
            citations = listOf(citation) + secondaryCitations,
            confidenceLabel = if (match.score >= 50.0) "Verified Curriculum Match" else "Course Match",
            suggestedFollowUps = emptyList(),
            continueLearningCourseId = course.id,
            continueLearningLessonId = nextLesson?.id,
            isOfflineAnswer = isOffline,
            activeTopicHint = lesson?.title ?: note?.title ?: flashcard?.category ?: video?.title ?: course.title,
        )
    }

    fun generateAdditionalKnowledgeResponse(
        intent: AiIntent,
        match: RankedAdditionalMatch,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val item = match.item
        val body = buildString {
            append("**${item.title}**\n\n")
            append("${item.content}\n")
            if (item.keyPoints.isNotBlank()) {
                append("\n**Key Points:**\n${item.keyPoints}\n")
            }
            if (item.exampleOrFormula.isNotBlank()) {
                append("\n**Formula / Example:**\n${item.exampleOrFormula}")
            }
        }.trim()

        val citation = AiCitation(
            sourceType = KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE,
            additionalId = item.id,
            gradeLabel = item.grade.label,
            subject = item.subject,
            courseTitle = item.sourceTypeLabel,
            chapterTitle = item.topic,
            lessonTitle = item.title,
            detailLabel = "${item.sourceTypeLabel}: ${item.title}",
        )

        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = intent,
            sourceType = KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE,
            citations = listOf(citation),
            confidenceLabel = "Supplemental Reference",
            suggestedFollowUps = emptyList(),
            isOfflineAnswer = isOffline,
            activeTopicHint = item.topic,
        )
    }

    fun generateMathCalculationResponse(
        mathSolution: MathSolution,
        relatedCourseMatch: RankedCourseMatch?,
        variantSeed: Int,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val intros = listOf(
            "Let's work through this calculation step by step:",
            "Here is the complete step-by-step solution:",
            "I've solved that for you offline step by step:",
        )
        val intro = intros[((variantSeed % intros.size) + intros.size) % intros.size]

        val body = buildString {
            append("$intro\n\n")
            append("**Expression:** `${mathSolution.expression}`\n\n")
            mathSolution.steps.forEachIndexed { idx, step ->
                append("${idx + 1}. $step\n")
            }
            append("\n**Final Answer:** **${mathSolution.finalAnswer}**")
        }.trim()

        val citations = mutableListOf(
            AiCitation(
                sourceType = KnowledgeSourceType.MATHEMATICAL_CALCULATION,
                detailLabel = "Basirah Local Math Engine",
            ),
        )
        relatedCourseMatch?.let { rm ->
            citations.add(
                AiCitation(
                    sourceType = KnowledgeSourceType.COURSE_CONTENT,
                    courseId = rm.course.id,
                    lessonId = rm.lesson?.id,
                    gradeLabel = rm.course.grade.label,
                    subject = rm.course.subject,
                    courseTitle = rm.course.title,
                    chapterTitle = rm.lesson?.unitTitle ?: rm.note?.chapter ?: "Related Reference",
                    lessonTitle = rm.lesson?.title ?: rm.note?.title ?: rm.course.title,
                ),
            )
        }

        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = AiIntent.SOLVE_MATH,
            sourceType = KnowledgeSourceType.MATHEMATICAL_CALCULATION,
            citations = citations,
            confidenceLabel = "Exact Calculation",
            suggestedFollowUps = emptyList(),
            continueLearningCourseId = relatedCourseMatch?.course?.id,
            continueLearningLessonId = relatedCourseMatch?.lesson?.id,
            isOfflineAnswer = isOffline,
            activeTopicHint = mathSolution.expression,
        )
    }

    fun generateGeneralKnowledgeResponse(
        entry: GeneralKnowledgeEntry,
        analysis: LanguageAnalysis,
        state: ConversationState,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val isExampleFollowUp = state.isFollowUpTurn && analysis.correctedText.contains("example")
        val isSimpleFollowUp = state.isFollowUpTurn &&
            (state.isConfusionFollowUp || analysis.correctedText.contains("simpl") || analysis.correctedText.contains("again"))
        val depth = state.requestedDepth

        val body = buildString {
            when {
                isExampleFollowUp -> {
                    append("**Practical Example(s) — ${entry.title}**\n\n")
                    if (entry.examples.isNotEmpty()) {
                        entry.examples.forEachIndexed { idx, ex ->
                            append("${idx + 1}. $ex\n")
                        }
                    } else {
                        append("• ${entry.definition}\n")
                    }
                    append("\n**Core Idea:** ${entry.definition}\n")
                    if (entry.keyFacts.isNotEmpty()) {
                        append("\n**Remember:** ${entry.keyFacts.first()}")
                    }
                }
                isSimpleFollowUp -> {
                    val warmLead = if (state.isConfusionFollowUp) {
                        "No problem at all—let's explain **${entry.title}** again in super clear, everyday words!\n\n"
                    } else {
                        "Here is a fresh, crystal-clear look at **${entry.title}**:\n\n"
                    }
                    append(warmLead)
                    append("**The Big Idea:** ${entry.definition}\n\n")
                    if (entry.examples.isNotEmpty()) {
                        append("**Think of It Like This (Example):**\n• ${entry.examples.first()}\n\n")
                    }
                    append("**How It Works:**\n${entry.explanation}\n\n")
                    if (entry.keyFacts.isNotEmpty()) {
                        append("**Quick Takeaway:** ${entry.keyFacts.first()}")
                    }
                }
                depth == ResponseDepth.SHORT -> {
                    append("**${entry.title}**\n\n")
                    append("${entry.definition}\n")
                    if (entry.examples.isNotEmpty()) {
                        append("\n**Example:** ${entry.examples.first()}")
                    }
                }
                else -> {
                    append("**${entry.title}** *(${entry.domain})*\n\n")
                    append("**Definition:** ${entry.definition}\n\n")
                    append("**Explanation:**\n${entry.explanation}\n\n")
                    if (entry.examples.isNotEmpty()) {
                        append("**Examples:**\n")
                        entry.examples.forEach { append("• $it\n") }
                        append("\n")
                    }
                    if (entry.relationships.isNotBlank()) {
                        append("**Connections:** ${entry.relationships}\n\n")
                    }
                    if (entry.keyFacts.isNotEmpty()) {
                        append("**Key Facts:**\n")
                        entry.keyFacts.forEach { append("• $it\n") }
                        append("\n")
                    }
                    append("**Quick Check:** *${entry.quickCheckQuestion}*")
                }
            }
        }.trim()

        val citation = AiCitation(
            sourceType = KnowledgeSourceType.GENERAL_KNOWLEDGE,
            additionalId = "gk:${entry.id}",
            gradeLabel = "Basirah Knowledge",
            subject = entry.domain,
            chapterTitle = entry.domain,
            lessonTitle = entry.title,
            detailLabel = "Basirah Offline Knowledge • ${entry.domain}",
        )

        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = if (state.isFollowUpTurn) AiIntent.FOLLOW_UP_CLARIFY else analysis.intent,
            sourceType = KnowledgeSourceType.GENERAL_KNOWLEDGE,
            citations = listOf(citation),
            confidenceLabel = "Basirah General Knowledge",
            suggestedFollowUps = emptyList(),
            isOfflineAnswer = isOffline,
            activeTopicHint = entry.title,
        )
    }

    fun generateEnglishCoachResponse(
        lesson: EnglishLessonEntry,
        analysis: LanguageAnalysis,
        state: ConversationState,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val body = buildString {
            if (state.isConfusionFollowUp) {
                append("Let's make **${lesson.title}** simple and easy to remember:\n\n")
            } else {
                append("**${lesson.title}** *(${lesson.category})*\n\n")
            }
            append("${lesson.explanation}\n\n")
            if (state.requestedDepth != ResponseDepth.SHORT && lesson.rules.isNotEmpty()) {
                append("**Key Rules:**\n")
                lesson.rules.forEach { append("• $it\n") }
                append("\n")
            }
            if (lesson.examples.isNotEmpty()) {
                append("**Examples:**\n")
                lesson.examples.forEach { append("• $it\n") }
                append("\n")
            }
            append("**Basirah's Tip:** ${lesson.quickTip}")
        }.trim()

        val citation = AiCitation(
            sourceType = KnowledgeSourceType.GENERAL_KNOWLEDGE,
            additionalId = "eng:${lesson.id}",
            gradeLabel = "Basirah English Coach",
            subject = "English",
            chapterTitle = lesson.category,
            lessonTitle = lesson.title,
            detailLabel = "Basirah English Knowledge • ${lesson.category}",
        )

        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = AiIntent.ENGLISH_COACH,
            sourceType = KnowledgeSourceType.GENERAL_KNOWLEDGE,
            citations = listOf(citation),
            confidenceLabel = "English Language Coach",
            suggestedFollowUps = emptyList(),
            isOfflineAnswer = isOffline,
            activeTopicHint = lesson.title,
        )
    }

    fun generateStudyPlanResponse(
        studentName: String,
        studentGrade: GradeLevel?,
        recommendations: List<CourseKnowledgeRetriever.StudyPlanRecommendation>,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val gradeLabel = studentGrade?.label ?: "Your Grade"
        val namePrefix = if (studentName.isNotBlank() && studentName != "Student") "$studentName's" else "Your"

        if (recommendations.isEmpty()) {
            return AiChatMessage(
                id = nextAiId(timestamp),
                role = AiMessageRole.ASSISTANT,
                text = "You don't have any downloaded courses available in offline mode right now. Download a course first, or switch off Offline-Only mode so I can build a study plan from your full $gradeLabel curriculum!",
                timestampMillis = timestamp,
                intent = AiIntent.STUDY_PLAN,
                sourceType = KnowledgeSourceType.UNAVAILABLE,
                isOfflineAnswer = isOffline,
            )
        }

        val body = buildString {
            append("**$namePrefix Personalized Study Plan — $gradeLabel**\n\n")
            append("Based on your active courses, uncompleted lessons, and upcoming exams, here is a focused 3-step plan for today:\n\n")
            recommendations.forEachIndexed { idx, rec ->
                val lessonPart = rec.nextLesson?.let { "Next lesson: **${it.title}** (${it.durationMinutes} min)" }
                    ?: "Review course summary & flashcards"
                val examPart = if (rec.pendingExamsCount > 0) " • ${rec.pendingExamsCount} practice exam(s) waiting" else ""
                append("${idx + 1}. **${rec.course.title}** (${rec.course.progressPercent}% done)\n   • $lessonPart$examPart\n")
            }
            append("\n**Basirah Study Rhythm:** Spend 25 focused minutes on **#${1}** above, then ask me for flashcards or 3 quick review questions to lock it in!")
        }.trim()

        val citations = recommendations.take(3).map { rec ->
            AiCitation(
                sourceType = KnowledgeSourceType.COURSE_CONTENT,
                courseId = rec.course.id,
                lessonId = rec.nextLesson?.id,
                gradeLabel = rec.course.grade.label,
                subject = rec.course.subject,
                courseTitle = rec.course.title,
                chapterTitle = rec.nextLesson?.unitTitle ?: "Study Plan",
                lessonTitle = rec.nextLesson?.title ?: rec.course.title,
            )
        }

        val firstRec = recommendations.first()
        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = body,
            timestampMillis = timestamp,
            intent = AiIntent.STUDY_PLAN,
            sourceType = KnowledgeSourceType.COURSE_CONTENT,
            citations = citations,
            confidenceLabel = "Personalized Study Guidance",
            suggestedFollowUps = emptyList(),
            continueLearningCourseId = firstRec.course.id,
            continueLearningLessonId = firstRec.nextLesson?.id,
            isOfflineAnswer = isOffline,
            activeTopicHint = firstRec.nextLesson?.title ?: firstRec.course.title,
        )
    }

    fun generateConversationalResponse(
        subIntent: ConversationSubIntent,
        intent: AiIntent,
        studentName: String,
        state: ConversationState,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage {
        val text = EnglishKnowledgeBase.generateConversationalReply(
            subIntent = subIntent,
            studentName = studentName,
            variantSeed = state.variantSeed,
            previousResponseHint = state.lastAssistantText,
        )
        return AiChatMessage(
            id = nextAiId(timestamp),
            role = AiMessageRole.ASSISTANT,
            text = text,
            timestampMillis = timestamp,
            intent = intent,
            sourceType = KnowledgeSourceType.CONVERSATIONAL,
            citations = emptyList(),
            confidenceLabel = "Conversational AI",
            suggestedFollowUps = emptyList(),
            isOfflineAnswer = isOffline,
            activeTopicHint = null,
        )
    }

    fun generateUnavailableResponse(
        text: String,
        isOffline: Boolean,
        timestamp: Long,
        topicHint: String? = null,
    ): AiChatMessage = AiChatMessage(
        id = nextAiId(timestamp),
        role = AiMessageRole.ASSISTANT,
        text = text,
        timestampMillis = timestamp,
        intent = AiIntent.GENERAL_QA,
        sourceType = KnowledgeSourceType.UNAVAILABLE,
        citations = emptyList(),
        confidenceLabel = "Not Verified Locally",
        suggestedFollowUps = emptyList(),
        isOfflineAnswer = isOffline,
        activeTopicHint = topicHint,
    )
}
