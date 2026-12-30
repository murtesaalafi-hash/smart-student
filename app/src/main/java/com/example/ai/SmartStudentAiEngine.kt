package com.example.ai

import com.example.model.*

/**
 * Primary facade for the Smart Student offline AI assistant, powered by **Basirah AI**.
 * Preserves full QueryRequest compatibility across ViewModel and automated Robolectric tests.
 */
object SmartStudentAiEngine {

    data class QueryRequest(
        val rawQuestion: String,
        val studentGrade: GradeLevel?,
        val context: AiLearningContext,
        val scope: AiQuestionScope,
        val recentMessages: List<AiChatMessage>,
        val courses: List<Course>,
        val additionalKnowledge: List<AdditionalKnowledgeItem>,
        val exams: List<ExamItem>,
        val isOfflineMode: Boolean,
        val isAdminUser: Boolean,
        val indexStore: AiIndexStore,
        val studentName: String = "Student",
        val studentStream: AcademicStream? = null,
    )

    fun answerQuestion(request: QueryRequest): AiChatMessage =
        BasirahEngine.answerQuestion(request)
}
