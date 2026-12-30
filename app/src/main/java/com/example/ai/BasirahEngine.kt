package com.example.ai

import com.example.model.*

/**
 * Basirah AI — Complete Offline-First Conversational & Educational Intelligence Engine.
 *
 * Processing Pipeline:
 * 1. Security, Visibility & Offline Course Download Guards
 * 2. English Language Understanding (Normalization, Guarded Spelling Correction, Entities, Intents)
 * 3. Multi-Turn Context & Follow-up Resolution
 * 4. Offline Math Solver & Study Plan Recommendation
 * 5. Natural Conversational Intelligence (Greetings, Identity, Social, Emotions, Everyday Chat)
 * 6. Verified Course Content Retrieval (highest academic priority)
 * 7. General Knowledge (16 domains) & English Language Coaching
 * 8. Honest Unavailable Fallback (zero fabricated claims or citations)
 */
object BasirahEngine {

    fun answerQuestion(request: SmartStudentAiEngine.QueryRequest): AiChatMessage {
        val raw = request.rawQuestion.trim()
        val now = System.currentTimeMillis()
        if (raw.isBlank()) {
            return ResponseGenerator.generateUnavailableResponse(
                text = "Hi! I'm Basirah, your offline AI assistant. Type any question, math expression, or topic from your courses to get started.",
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        val scopedCourses = if (request.isAdminUser || request.studentGrade == null) {
            request.courses
        } else {
            request.courses.filter { it.isAccessibleTo(request.studentGrade, request.studentStream, false) }
        }
        val scopedExams = if (request.isAdminUser || request.studentGrade == null) {
            request.exams
        } else {
            request.exams.filter { it.isAccessibleTo(request.studentGrade, request.studentStream, false) }
        }

        val vocab = OfflineAIRepository.getCourseVocabulary(scopedCourses)
        val analysis = LanguageUnderstanding.analyze(raw, extraVocabulary = vocab)
        val state = ContextManager.resolveTurnContext(
            analysis = analysis,
            explicitContext = request.context,
            scope = request.scope,
            recentMessages = request.recentMessages,
            courses = scopedCourses,
        )
        val effectiveContext = state.effectiveContext

        // 1. Offline Download Guard when targeting an explicit undownloaded course/lesson
        if (request.isOfflineMode) {
            val targetedCourse = CourseKnowledgeRetriever.findExplicitlyTargetedCourse(
                raw = raw,
                context = effectiveContext,
                scope = request.scope,
                courses = scopedCourses,
                isAdminUser = request.isAdminUser,
            )
            if (targetedCourse != null && !targetedCourse.isDownloaded) {
                return ResponseGenerator.generateUnavailableResponse(
                    text = "Offline Access Notice: \"${targetedCourse.title}\" (${targetedCourse.grade.label}) is not downloaded on this device yet.\n\nTo study and ask questions about this course offline, tap the Download button inside the course header while online.",
                    isOffline = true,
                    timestamp = now,
                    topicHint = targetedCourse.title,
                )
            }
        }

        // 2. Visibility / Admin-Private / Stream & Grade Course Guard
        if (!request.isAdminUser && effectiveContext.courseId != null) {
            val ctxCourse = request.courses.firstOrNull { it.id == effectiveContext.courseId }
            if (ctxCourse != null && !ctxCourse.isAccessibleTo(request.studentGrade, request.studentStream, false)) {
                return ResponseGenerator.generateUnavailableResponse(
                    text = "This course is outside your registered class or stream and is not available in your view.",
                    isOffline = request.isOfflineMode,
                    timestamp = now,
                )
            }
        }

        // 3. Restricted Exam Answer Key Guard
        if (CourseKnowledgeRetriever.isRequestingRestrictedExamAnswerKey(raw, request.isAdminUser)) {
            return ResponseGenerator.generateUnavailableResponse(
                text = "For academic integrity, official Mid, Final, Model, and Entrance Exam answer keys are restricted until you complete and submit the exam.\n\nI can still explain the underlying course concepts, formulas, or walk through practice problems!",
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        // 4. Follow-up Continuation for Active General Knowledge / English Coach Topics
        if (state.isFollowUpTurn && state.activeCourseIdOrNull(effectiveContext) == null) {
            if (state.activeGeneralEntryId != null) {
                val priorEntry = GeneralKnowledgeBase.entries.firstOrNull { it.id == state.activeGeneralEntryId }
                if (priorEntry != null) {
                    return ResponseGenerator.generateGeneralKnowledgeResponse(
                        entry = priorEntry,
                        analysis = analysis,
                        state = state,
                        isOffline = request.isOfflineMode,
                        timestamp = now,
                    )
                }
            }
            if (state.activeEnglishLessonId != null) {
                val priorEng = EnglishKnowledgeBase.englishLessons.firstOrNull { it.id == state.activeEnglishLessonId }
                if (priorEng != null) {
                    return ResponseGenerator.generateEnglishCoachResponse(
                        lesson = priorEng,
                        analysis = analysis,
                        state = state,
                        isOffline = request.isOfflineMode,
                        timestamp = now,
                    )
                }
            }
        }

        // 5. Mathematical Calculations (Exact Step-by-Step Local Engine)
        val mathSolution = if (analysis.looksLikeMath ||
            analysis.intent == AiIntent.SOLVE_MATH ||
            analysis.intent == AiIntent.CHECK_ANSWER
        ) {
            OfflineMathSolver.trySolve(analysis.normalizedText) ?: OfflineMathSolver.trySolve(raw)
        } else null

        // 6. Pure Conversational Exchanges (Greetings, Identity, Social, Emotions, Everyday)
        if (mathSolution == null && analysis.isPureConversational && !state.isConfusionFollowUp) {
            return ResponseGenerator.generateConversationalResponse(
                subIntent = analysis.conversationSubIntent,
                intent = analysis.intent,
                studentName = request.studentName,
                state = state,
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        // 7. Personalized Study Plan Guidance ("What should I study today?")
        if (analysis.intent == AiIntent.STUDY_PLAN) {
            val recs = CourseKnowledgeRetriever.buildStudyPlanRecommendations(
                studentGrade = if (request.isAdminUser) (analysis.detectedGrade ?: request.studentGrade) else request.studentGrade,
                courses = scopedCourses,
                exams = scopedExams,
                isOfflineMode = request.isOfflineMode,
                isAdminUser = request.isAdminUser,
                studentStream = request.studentStream,
            )
            return ResponseGenerator.generateStudyPlanResponse(
                studentName = request.studentName,
                studentGrade = if (request.isAdminUser) (analysis.detectedGrade ?: request.studentGrade) else request.studentGrade,
                recommendations = recs,
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        // 8. Retrieve Course Matches & Additional Knowledge Matches
        val courseMatches = CourseKnowledgeRetriever.rankCourseMatches(
            rawQuery = state.resolvedQuery,
            correctedQuery = state.correctedQuery,
            context = effectiveContext,
            scope = request.scope,
            studentGrade = request.studentGrade,
            detectedGrade = if (request.isAdminUser) analysis.detectedGrade else null,
            detectedSubject = analysis.detectedSubject,
            courses = scopedCourses,
            isOfflineMode = request.isOfflineMode,
            isAdminUser = request.isAdminUser,
            intent = state.effectiveIntent,
            indexStore = request.indexStore,
            studentStream = request.studentStream,
        )

        if (mathSolution != null) {
            return ResponseGenerator.generateMathCalculationResponse(
                mathSolution = mathSolution,
                relatedCourseMatch = courseMatches.firstOrNull(),
                variantSeed = state.variantSeed,
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        // 8b. Scientific / Quantitative Word-Problem Reasoning (Physics, Chemistry, Percent)
        val wordProblemReply = AiReasoningEngine.trySolveScientificWordProblem(
            rawQuery = raw,
            correctedQuery = state.correctedQuery,
            relatedCourse = courseMatches.firstOrNull(),
            isOffline = request.isOfflineMode,
            timestamp = now,
        )
        if (wordProblemReply != null) {
            return wordProblemReply
        }

        // 8c. Multi-Concept Comparative Reasoning ("Compare X and Y", "Difference between X and Y")
        val lowerResolved = state.resolvedQuery.lowercase()
        if (lowerResolved.contains("compare") ||
            lowerResolved.contains("contrast") ||
            lowerResolved.contains("difference between") ||
            lowerResolved.contains("differences between") ||
            lowerResolved.contains(" vs ") ||
            lowerResolved.contains(" versus ")
        ) {
            val comparison = AiReasoningEngine.tryReasonCompare(
                rawQuery = state.resolvedQuery,
                courses = scopedCourses,
                additionalItems = request.additionalKnowledge,
                studentGrade = request.studentGrade,
                studentStream = request.studentStream,
                isAdminUser = request.isAdminUser,
                isOfflineMode = request.isOfflineMode,
                indexStore = request.indexStore,
            )
            if (comparison != null) {
                return ResponseGenerator.generateComparisonResponse(
                    comparison = comparison,
                    isOffline = request.isOfflineMode,
                    timestamp = now,
                )
            }
        }

        val additionalMatches = if (request.scope == AiQuestionScope.CURRENT_LESSON) {
            emptyList()
        } else {
            CourseKnowledgeRetriever.rankAdditionalMatches(
                rawQuery = state.resolvedQuery,
                correctedQuery = state.correctedQuery,
                context = effectiveContext,
                studentGrade = request.studentGrade,
                additionalItems = request.additionalKnowledge,
                isAdminUser = request.isAdminUser,
                isOfflineMode = request.isOfflineMode,
                indexStore = request.indexStore,
                studentStream = request.studentStream,
            )
        }

        val topCourse = if (state.effectiveIntent == AiIntent.FLASHCARD_REQUEST) {
            courseMatches.firstOrNull()
        } else {
            courseMatches.firstOrNull { it.lesson != null || it.note != null || it.video != null }
                ?: courseMatches.firstOrNull()
        }
        val topAdditional = additionalMatches.firstOrNull()

        // Evaluate General Knowledge & English Language Coaching candidates
        val gkMatch = GeneralKnowledgeBase.findBestMatch(
            query = state.correctedQuery,
            detectedSubject = analysis.detectedSubject,
        )
        val engMatch = EnglishKnowledgeBase.findBestEnglishLesson(state.correctedQuery)

        val gkScore = gkMatch?.second ?: 0.0
        val engScore = engMatch?.second ?: 0.0
        val bestNonCourseScore = maxOf(gkScore, engScore)

        val isSubstantiveCourseItem = topCourse?.lesson != null || topCourse?.note != null ||
            (state.effectiveIntent == AiIntent.FLASHCARD_REQUEST && topCourse?.flashcard != null)
        val matchedItemTitleLower = if (isSubstantiveCourseItem) {
            (
                topCourse?.lesson?.title
                    ?: topCourse?.note?.title
                    ?: topCourse?.video?.title
                    ?: topCourse?.flashcard?.front
                    ?: ""
                ).lowercase()
        } else {
            ""
        }
        val matchedTitleTokenCount = if (topCourse != null && isSubstantiveCourseItem) {
            analysis.contentTokens.count { tok -> tok.length >= 3 && matchedItemTitleLower.contains(tok) }
        } else 0
        val explicitSubjectAndTitleGrounded = topCourse != null &&
            isSubstantiveCourseItem &&
            analysis.intent != AiIntent.ENGLISH_COACH &&
            !analysis.detectedSubject.isNullOrBlank() &&
            topCourse.course.subject.equals(analysis.detectedSubject, ignoreCase = true) &&
            topCourse.tokenCoverage >= 0.50 &&
            matchedTitleTokenCount >= 2

        // Course Content ALWAYS wins over Additional Knowledge when comparable, and beats General/English
        // whenever a substantive course lesson/note genuinely covers the topic.
        val hasStrongCourse = topCourse != null && (
            state.isFollowUpTurn ||
                (effectiveContext.lessonId != null && request.scope == AiQuestionScope.CURRENT_LESSON) ||
                explicitSubjectAndTitleGrounded ||
                (isSubstantiveCourseItem && topCourse.tokenCoverage >= 0.50 && (topCourse.score + 12.0) >= bestNonCourseScore)
            )
        val hasStrongGkOrEng = gkScore >= 48.0 ||
            engScore >= 45.0 ||
            (analysis.intent == AiIntent.ENGLISH_COACH && engMatch != null)

        val useCoursePrimary = when {
            topCourse == null -> false
            hasStrongGkOrEng && !hasStrongCourse -> false
            topAdditional == null -> topCourse.score >= 16.0
            else -> topCourse.score >= 16.0 && (topCourse.score + 18.0) >= topAdditional.score
        }

        if (useCoursePrimary && topCourse != null) {
            return ResponseGenerator.generateCourseResponse(
                intent = state.effectiveIntent,
                analysis = analysis,
                state = state,
                match = topCourse,
                allCourseMatches = courseMatches,
                exams = scopedExams,
                studentGrade = request.studentGrade,
                isOffline = request.isOfflineMode,
                isAdminUser = request.isAdminUser,
                timestamp = now,
            )
        }

        if (topAdditional != null && topAdditional.score >= 16.0 &&
            !(hasStrongGkOrEng && topAdditional.score < 32.0)
        ) {
            return ResponseGenerator.generateAdditionalKnowledgeResponse(
                intent = state.effectiveIntent,
                match = topAdditional,
                isOffline = request.isOfflineMode,
                timestamp = now,
            )
        }

        // Check General Knowledge vs English Coach (when not strictly locked to CURRENT_LESSON)
        if (request.scope != AiQuestionScope.CURRENT_LESSON) {
            val engScore = engMatch?.second ?: 0.0
            val gkScore = gkMatch?.second ?: 0.0
            if (engMatch != null && (analysis.intent == AiIntent.ENGLISH_COACH || engScore >= gkScore) && engScore >= 24.0) {
                return ResponseGenerator.generateEnglishCoachResponse(
                    lesson = engMatch.first,
                    analysis = analysis,
                    state = state,
                    isOffline = request.isOfflineMode,
                    timestamp = now,
                )
            }
            if (gkMatch != null && gkScore >= 24.0) {
                return ResponseGenerator.generateGeneralKnowledgeResponse(
                    entry = gkMatch.first,
                    analysis = analysis,
                    state = state,
                    isOffline = request.isOfflineMode,
                    timestamp = now,
                )
            }
        }

        // Honest Out-of-Data Fallback
        val unavailableText = if (request.isOfflineMode) {
            val undownloadedHint = scopedCourses.firstOrNull { course ->
                !course.isDownloaded &&
                    tokenizeSearchTerms(raw).any { tok ->
                        course.title.lowercase().contains(tok) ||
                            course.subject.lowercase().contains(tok) ||
                            course.lessons.any { it.title.lowercase().contains(tok) || it.lessonText.lowercase().contains(tok) }
                    }
            }
            if (undownloadedHint != null) {
                "This is out of my data locally because \"${undownloadedHint.title}\" (${undownloadedHint.grade.label}) isn't downloaded yet. Please download the course first."
            } else {
                "This is out of my data. I couldn't find verified information on \"$raw\" in your downloaded courses or offline knowledge base."
            }
        } else {
            "This is out of my data. I couldn't find verified information on \"$raw\" in your courses or knowledge base."
        }

        return ResponseGenerator.generateUnavailableResponse(
            text = unavailableText,
            isOffline = request.isOfflineMode,
            timestamp = now,
        )
    }

    private fun ConversationState.activeCourseIdOrNull(ctx: AiLearningContext): String? =
        ctx.courseId
}
