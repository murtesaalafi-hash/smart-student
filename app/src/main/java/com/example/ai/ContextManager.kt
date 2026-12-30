package com.example.ai

import com.example.model.*

data class ConversationState(
    val effectiveContext: AiLearningContext,
    val resolvedQuery: String,
    val correctedQuery: String,
    val effectiveIntent: AiIntent,
    val requestedDepth: ResponseDepth,
    val isFollowUpTurn: Boolean,
    val isConfusionFollowUp: Boolean,
    val activeTopicHint: String?,
    val activeGeneralEntryId: String?,
    val activeEnglishLessonId: String?,
    val activeSourceType: KnowledgeSourceType?,
    val variantSeed: Int,
    val lastAssistantText: String?,
)

/**
 * Persists conversation sessions and non-repetitive response variation state locally via AiIndexStore.
 */
class LocalMemoryManager(
    private val indexStore: AiIndexStore,
) {
    fun saveSession(session: AiConversationSession) {
        indexStore.saveConversation(session)
    }

    fun loadSessions(): List<AiConversationSession> = indexStore.loadConversations()

    fun deleteSession(conversationId: String) {
        indexStore.deleteConversation(conversationId)
    }

    fun nextVariantSeed(recentMessages: List<AiChatMessage>, userPrompt: String): Int {
        val assistantCount = recentMessages.count { it.role == AiMessageRole.ASSISTANT }
        return assistantCount * 31 + userPrompt.trim().length
    }
}

/**
 * Manages conversation lifecycle, session titles, and active topic extraction across turns.
 */
object ConversationManager {

    fun deriveConversationTitle(
        existingTitle: String,
        isFirstMessage: Boolean,
        prompt: String,
        courseTitle: String? = null,
    ): String {
        if (!isFirstMessage) return existingTitle
        val cleaned = prompt.trim().replace(Regex("\\s+"), " ")
        if (cleaned.isBlank()) return courseTitle ?: "Basirah AI"
        return if (cleaned.length <= 42) cleaned else cleaned.take(39).trimEnd() + "..."
    }

    fun findLastSubstantiveAssistant(recentMessages: List<AiChatMessage>): AiChatMessage? =
        recentMessages.lastOrNull { msg ->
            msg.role == AiMessageRole.ASSISTANT &&
                msg.sourceType != KnowledgeSourceType.UNAVAILABLE &&
                msg.sourceType != KnowledgeSourceType.CONVERSATIONAL
        }

    fun findLastAssistant(recentMessages: List<AiChatMessage>): AiChatMessage? =
        recentMessages.lastOrNull { it.role == AiMessageRole.ASSISTANT }
}

/**
 * Tracks conversational context across multi-turn chats, resolves referential follow-ups
 * ("explain it more", "explain it again", "give me an example", "i don't understand"),
 * and detects clean topic switches.
 */
object ContextManager {

    fun resolveTurnContext(
        analysis: LanguageAnalysis,
        explicitContext: AiLearningContext,
        scope: AiQuestionScope,
        recentMessages: List<AiChatMessage>,
        courses: List<Course>,
    ): ConversationState {
        val lastAssistant = ConversationManager.findLastAssistant(recentMessages)
        val lastSubstantive = ConversationManager.findLastSubstantiveAssistant(recentMessages)

        val confusionWithPriorTopic =
            analysis.conversationSubIntent == ConversationSubIntent.EMOTION_DONT_UNDERSTAND &&
                lastSubstantive != null

        val isFollowUp = analysis.isFollowUp || confusionWithPriorTopic

        val lastCite = lastSubstantive?.citations?.firstOrNull()
        val lastMarker = lastCite?.additionalId
        val priorGeneralId = when {
            lastMarker?.startsWith("gk:") == true -> lastMarker.removePrefix("gk:")
            lastSubstantive?.sourceType == KnowledgeSourceType.GENERAL_KNOWLEDGE -> {
                GeneralKnowledgeBase.entries.firstOrNull { entry ->
                    entry.title.equals(lastCite?.lessonTitle, ignoreCase = true) ||
                        entry.title.equals(lastSubstantive.activeTopicHint, ignoreCase = true)
                }?.id
            }
            else -> null
        }
        val priorEnglishId = when {
            lastMarker?.startsWith("eng:") == true -> lastMarker.removePrefix("eng:")
            else -> EnglishKnowledgeBase.englishLessons.firstOrNull { lesson ->
                lesson.title.equals(lastCite?.lessonTitle, ignoreCase = true) ||
                    lesson.title.equals(lastSubstantive?.activeTopicHint, ignoreCase = true)
            }?.id
        }

        // Resolve effective course/lesson context:
        // 1) Explicit course/lesson context from the UI takes precedence unless user clearly asked an unrelated new topic in AUTO scope
        // 2) On referential follow-ups, bind back to the last substantive topic's course/lesson or knowledge ID
        val effectiveContext = when {
            explicitContext.lessonId != null || explicitContext.courseId != null -> {
                if (isFollowUp || scope != AiQuestionScope.AUTO || analysis.detectedSubject == null) {
                    explicitContext
                } else {
                    val ctxCourse = courses.firstOrNull { it.id == explicitContext.courseId }
                    if (ctxCourse != null && !ctxCourse.subject.equals(analysis.detectedSubject, ignoreCase = true)) {
                        AiLearningContext(grade = analysis.detectedGrade ?: explicitContext.grade)
                    } else {
                        explicitContext
                    }
                }
            }
            isFollowUp && lastCite != null && !lastCite.courseId.isNullOrBlank() -> {
                val course = courses.firstOrNull { it.id == lastCite.courseId }
                AiLearningContext(
                    grade = course?.grade ?: explicitContext.grade,
                    courseId = lastCite.courseId,
                    subject = lastCite.subject.ifBlank { null },
                    chapterTitle = lastCite.chapterTitle.ifBlank { null },
                    lessonId = lastCite.lessonId,
                )
            }
            else -> AiLearningContext(
                grade = analysis.detectedGrade ?: explicitContext.grade,
                subject = analysis.detectedSubject ?: explicitContext.subject,
            )
        }

        val topicHint = if (isFollowUp) {
            lastSubstantive?.activeTopicHint ?: lastCite?.lessonTitle?.takeIf { it.isNotBlank() }
        } else {
            null
        }

        val expandedRaw = if (isFollowUp && !topicHint.isNullOrBlank()) {
            "${analysis.rawText} $topicHint ${effectiveContext.subject.orEmpty()}".trim()
        } else {
            analysis.rawText
        }
        val expandedCorrected = if (isFollowUp && !topicHint.isNullOrBlank()) {
            "${analysis.correctedText} $topicHint ${effectiveContext.subject.orEmpty()}".trim()
        } else {
            analysis.correctedText
        }

        val requestedDepth = when {
            confusionWithPriorTopic -> ResponseDepth.SHORT
            analysis.correctedText.contains("simply") || analysis.correctedText.contains("simpler") -> ResponseDepth.SHORT
            isFollowUp && (analysis.correctedText.contains("again") || analysis.correctedText.contains("more") || analysis.correctedText.contains("detail")) -> ResponseDepth.DETAILED
            else -> analysis.depth
        }

        val effectiveIntent = when {
            confusionWithPriorTopic -> AiIntent.FOLLOW_UP_CLARIFY
            analysis.isFollowUp && analysis.intent in setOf(
                AiIntent.GENERAL_QA,
                AiIntent.EXPLAIN_TOPIC,
                AiIntent.FOLLOW_UP_CLARIFY,
            ) -> AiIntent.FOLLOW_UP_CLARIFY
            else -> analysis.intent
        }

        val seed = recentMessages.count { it.role == AiMessageRole.ASSISTANT } * 31 + analysis.rawText.length

        return ConversationState(
            effectiveContext = effectiveContext,
            resolvedQuery = expandedRaw,
            correctedQuery = expandedCorrected,
            effectiveIntent = effectiveIntent,
            requestedDepth = requestedDepth,
            isFollowUpTurn = isFollowUp,
            isConfusionFollowUp = confusionWithPriorTopic,
            activeTopicHint = topicHint,
            activeGeneralEntryId = if (isFollowUp) priorGeneralId else null,
            activeEnglishLessonId = if (isFollowUp) priorEnglishId else null,
            activeSourceType = if (isFollowUp) lastSubstantive?.sourceType else null,
            variantSeed = seed,
            lastAssistantText = lastAssistant?.text,
        )
    }
}
