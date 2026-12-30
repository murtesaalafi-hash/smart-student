package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.ai.AiKnowledgeIndexDb
import com.example.ai.OfflineAIRepository
import com.example.data.SharedPreferencesCourseStorage
import com.example.data.SharedPreferencesCredentialStore
import com.example.model.*
import com.example.ui.SmartStudentViewModel
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BasirahIntelligenceRobolectricTest {

    private lateinit var context: Context
    private lateinit var credStore: SharedPreferencesCredentialStore
    private lateinit var courseStorage: SharedPreferencesCourseStorage
    private lateinit var indexDb: AiKnowledgeIndexDb
    private lateinit var viewModel: SmartStudentViewModel

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences("smart_student_credentials_v1", Context.MODE_PRIVATE).edit().clear().commit()
        context.getSharedPreferences("smart_student_courses_v1", Context.MODE_PRIVATE).edit().clear().commit()
        context.deleteDatabase("smart_student_ai_index.db")

        credStore = SharedPreferencesCredentialStore(context)
        courseStorage = SharedPreferencesCourseStorage(context)
        SeedTestFixtureLoader.populateStorage(courseStorage)
        indexDb = AiKnowledgeIndexDb(context)

        viewModel = SmartStudentViewModel()
        viewModel.attachLocalStorage(credStore)
        viewModel.attachAiInfrastructure(courseStorage, indexDb, initialOfflineMode = true)
        viewModel.toggleAdminMode(true, "admin123")

        runBlocking {
            viewModel.syncEngineForTest().rebuildAll(
                viewModel.uiState.value.courses,
                viewModel.uiState.value.additionalKnowledge,
            )
        }
    }

    @After
    fun tearDown() {
        try {
            indexDb.close()
        } catch (_: Throwable) {
        }
    }

    @Test
    fun all17RequiredOfflineConversationAndStudyPromptsWorkEndToEnd() = runBlocking {
        viewModel.setOfflineMode(true)
        viewModel.clearAiContext()

        // 1. Hello!
        val r1 = viewModel.sendAiMessageSuspend("Hello!")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r1.sourceType)
        assertTrue(r1.isOfflineAnswer)
        assertTrue(r1.text.contains("Basirah", ignoreCase = true))

        // 2. How are you?
        val r2 = viewModel.sendAiMessageSuspend("How are you?")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r2.sourceType)
        assertTrue(r2.text.contains("great", ignoreCase = true) || r2.text.contains("wonderful", ignoreCase = true) || r2.text.contains("well", ignoreCase = true) || r2.text.contains("happy", ignoreCase = true))

        // 3. What is your name?
        val r3 = viewModel.sendAiMessageSuspend("What is your name?")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r3.sourceType)
        assertTrue(r3.text.contains("Basirah", ignoreCase = true))

        // 4. Who are you?
        val r4 = viewModel.sendAiMessageSuspend("Who are you?")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r4.sourceType)
        assertTrue(r4.text.contains("Basirah", ignoreCase = true))

        // 5. What can you do?
        val r5 = viewModel.sendAiMessageSuspend("What can you do?")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r5.sourceType)
        assertTrue(r5.text.contains("explain", ignoreCase = true) || r5.text.contains("practice", ignoreCase = true))

        // 6. Can we talk?
        val r6 = viewModel.sendAiMessageSuspend("Can we talk?")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r6.sourceType)
        assertTrue(r6.text.contains("talk", ignoreCase = true) || r6.text.contains("listening", ignoreCase = true))

        // 7. Tell me something interesting.
        val r7 = viewModel.sendAiMessageSuspend("Tell me something interesting.")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r7.sourceType)
        assertTrue(r7.text.contains("Interesting Fact", ignoreCase = true))

        // 8. Thank you.
        val r8 = viewModel.sendAiMessageSuspend("Thank you.")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r8.sourceType)
        assertTrue(r8.text.contains("welcome", ignoreCase = true) || r8.text.contains("pleasure", ignoreCase = true) || r8.text.contains("Anytime", ignoreCase = true))

        // 9. What is artificial intelligence? (Matches Grade 12 IT "Artificial Intelligence & Machine Learning Foundations" with Course Priority!)
        val r9 = viewModel.sendAiMessageSuspend("What is artificial intelligence?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, r9.sourceType)
        assertTrue(r9.text.contains("Artificial Intelligence", ignoreCase = true) || r9.text.contains("Machine Learning", ignoreCase = true))

        // 10. Explain photosynthesis. (App Course Priority)
        val r10 = viewModel.sendAiMessageSuspend("Explain photosynthesis.")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, r10.sourceType)
        assertTrue(r10.citations.any { it.courseId == "course_g10_bio" })

        // 11. What is 25 × 16?
        val r11 = viewModel.sendAiMessageSuspend("What is 25 × 16?")
        assertEquals(KnowledgeSourceType.MATHEMATICAL_CALCULATION, r11.sourceType)
        assertTrue(r11.text.contains("400"))

        // 12. Explain Newton's first law.
        val r12 = viewModel.sendAiMessageSuspend("Explain Newton's first law.")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, r12.sourceType)
        assertTrue(r12.text.contains("Inertia", ignoreCase = true))

        // 13. Explain it again. (Follow-up keeps Newton's Laws active!)
        val r13 = viewModel.sendAiMessageSuspend("Explain it again.")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, r13.sourceType)
        assertTrue(r13.text.contains("Newton", ignoreCase = true) || r13.text.contains("Inertia", ignoreCase = true))

        // 14. Give me an example. (Follow-up keeps Newton's Laws active!)
        val r14 = viewModel.sendAiMessageSuspend("Give me an example.")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, r14.sourceType)
        assertTrue(r14.text.contains("Newton", ignoreCase = true))
        assertTrue(r14.text.contains("bus", ignoreCase = true) || r14.text.contains("Example", ignoreCase = true))

        // 15. I don't understand. (Simplifies active Newton's Laws topic!)
        val r15 = viewModel.sendAiMessageSuspend("I don't understand.")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, r15.sourceType)
        assertTrue(r15.text.contains("Newton", ignoreCase = true))
        assertTrue(r15.text.contains("clear", ignoreCase = true) || r15.text.contains("simple", ignoreCase = true) || r15.text.contains("Big Idea", ignoreCase = true))

        // 16. What should I study today?
        val r16 = viewModel.sendAiMessageSuspend("What should I study today?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, r16.sourceType)
        assertEquals(AiIntent.STUDY_PLAN, r16.intent)
        assertTrue(r16.text.contains("Study Plan", ignoreCase = true))

        // 17. Goodbye.
        val r17 = viewModel.sendAiMessageSuspend("Goodbye.")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, r17.sourceType)
        assertTrue(r17.text.contains("Goodbye", ignoreCase = true) || r17.text.contains("later", ignoreCase = true) || r17.text.contains("Take care", ignoreCase = true))
    }

    @Test
    fun typosSlangNonRepetitionEnglishCoachAndEmpathyWorkOffline() = runBlocking {
        viewModel.setOfflineMode(true)

        // Misspelled curriculum query
        val typoCourse = viewModel.sendAiMessageSuspend("Explian photosinthesis")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, typoCourse.sourceType)
        assertTrue(typoCourse.citations.any { it.courseId == "course_g10_bio" })

        // Misspelled curriculum query ("artifical inteligence" -> "artificial intelligence")
        val typoAi = viewModel.sendAiMessageSuspend("What is artifical inteligence?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, typoAi.sourceType)
        assertTrue(typoAi.text.contains("Artificial Intelligence", ignoreCase = true) || typoAi.text.contains("Machine Learning", ignoreCase = true))

        // Pure general knowledge domain query not in curriculum courses
        val gkComm = viewModel.sendAiMessageSuspend("Explain active listening and public speaking")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, gkComm.sourceType)
        assertTrue(gkComm.text.contains("Communication", ignoreCase = true) || gkComm.text.contains("listening", ignoreCase = true))

        // Informal SMS slang
        val slangThx = viewModel.sendAiMessageSuspend("thx")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, slangThx.sourceType)
        assertTrue(slangThx.text.contains("welcome", ignoreCase = true) || slangThx.text.contains("pleasure", ignoreCase = true) || slangThx.text.contains("Anytime", ignoreCase = true))

        val slangHru = viewModel.sendAiMessageSuspend("hru")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, slangHru.sourceType)

        // Repeated greetings rotate variations without duplicating identical text back-to-back
        viewModel.startNewAiConversation()
        val g1 = viewModel.sendAiMessageSuspend("Hello")
        val g2 = viewModel.sendAiMessageSuspend("Hello")
        assertNotEquals("Consecutive greetings must vary naturally", g1.text, g2.text)

        // Emotional exam worry support
        val examWorry = viewModel.sendAiMessageSuspend("I'm worried about my exam")
        assertEquals(KnowledgeSourceType.CONVERSATIONAL, examWorry.sourceType)
        assertTrue(examWorry.text.contains("exam", ignoreCase = true) || examWorry.text.contains("breath", ignoreCase = true))

        // English coaching
        val passive = viewModel.sendAiMessageSuspend("Explain active and passive voice")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, passive.sourceType)
        assertEquals(AiIntent.ENGLISH_COACH, passive.intent)
        assertTrue(passive.text.contains("Passive", ignoreCase = true))

        val syn = viewModel.sendAiMessageSuspend("Give me synonyms for happy")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, syn.sourceType)
        assertEquals(AiIntent.ENGLISH_COACH, syn.intent)
        assertTrue(syn.text.contains("joyful", ignoreCase = true))

        // Flashcards & True/False practice
        val flashcards = viewModel.sendAiMessageSuspend("Generate flashcards for photosynthesis")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, flashcards.sourceType)
        assertTrue(flashcards.text.contains("Card 1", ignoreCase = true))

        val tfQuiz = viewModel.sendAiMessageSuspend("Give me true or false questions on photosynthesis")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, tfQuiz.sourceType)
        assertTrue(tfQuiz.text.contains("True", ignoreCase = true) && tfQuiz.text.contains("False", ignoreCase = true))

        // Unknown / unverified topic honestly refuses without fake citations
        val unknown = viewModel.sendAiMessageSuspend("Explain XyloQuantumZebra999")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, unknown.sourceType)
        assertTrue(unknown.text.contains("This is out of my data.", ignoreCase = true))
        assertTrue(unknown.citations.isEmpty())
    }

    @Test
    fun quantitativeReasoningComparisonDirectAnswersAndSubLessonsWorkOffline() = runBlocking {
        viewModel.setOfflineMode(true)
        viewModel.clearAiContext()

        // 1. Quantitative word problem (Newton's 2nd law F = m * a)
        val forceReply = viewModel.sendAiMessageSuspend("A 5 kg mass accelerates at 3 m/s^2. What is the force?")
        assertEquals(KnowledgeSourceType.MATHEMATICAL_CALCULATION, forceReply.sourceType)
        assertTrue("Expected F=15 N in reasoning reply: ${forceReply.text}", forceReply.text.contains("15"))

        // 2. Quantitative kinetic energy word problem
        val keReply = viewModel.sendAiMessageSuspend("Find the kinetic energy of a 4 kg object moving at 6 m/s")
        assertEquals(KnowledgeSourceType.MATHEMATICAL_CALCULATION, keReply.sourceType)
        assertTrue("Expected KE=72 J in reasoning reply: ${keReply.text}", keReply.text.contains("72"))

        // 3. Multi-concept comparison synthesis
        val compareReply = viewModel.sendAiMessageSuspend("Compare photosynthesis and cellular respiration")
        assertTrue(
            compareReply.text.contains("Photosynthesis", ignoreCase = true) &&
                compareReply.text.contains("Respiration", ignoreCase = true),
        )

        // 4. Out-of-data message when nothing matches
        val oodReply = viewModel.sendAiMessageSuspend("What is BlorgonZetaQuantum9999?")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, oodReply.sourceType)
        assertTrue(oodReply.text.startsWith("This is out of my data."))

        // 5. SubLesson indexing & retrieval
        viewModel.adminSaveSubLessons(
            courseId = "course_g12_phys",
            lessonId = viewModel.uiState.value.courses.first { it.id == "course_g12_phys" }.lessons.first().id,
            subLessons = listOf(
                SubLesson(
                    id = "sub_unique_gauss_flux",
                    number = 1,
                    title = "UniqueSubLessonFlux900",
                    content = "UniqueSubLessonFlux900 establishes that total electric flux through a closed surface equals Q_enc / epsilon_0.",
                    keyPoints = listOf("Electric flux equals charge enclosed divided by permittivity."),
                    formulas = listOf("ΦE = Q_enc / ε₀"),
                ),
            ),
        )
        viewModel.syncEngineForTest().processEventNow(
            CourseSyncEvent.CourseUpdated(viewModel.uiState.value.courses.first { it.id == "course_g12_phys" }),
        )
        val subReply = viewModel.sendAiMessageSuspend("Explain UniqueSubLessonFlux900")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, subReply.sourceType)
        assertTrue(subReply.text.contains("Q_enc", ignoreCase = true) || subReply.text.contains("UniqueSubLessonFlux900", ignoreCase = true))
    }

    @Test
    fun appRestartPersistsConversationHistoryAndContextRetention() = runBlocking {
        viewModel.sendAiMessageSuspend("Explain Newton's first law.")
        indexDb.close()

        val freshDb = AiKnowledgeIndexDb(context)
        val freshVm = SmartStudentViewModel()
        freshVm.attachLocalStorage(SharedPreferencesCredentialStore(context))
        freshVm.attachAiInfrastructure(SharedPreferencesCourseStorage(context), freshDb, initialOfflineMode = true)

        assertTrue(freshVm.uiState.value.aiConversations.flatMap { it.messages }.size >= 2)

        // Follow-up immediately after restart must resolve prior General Knowledge topic from persisted messages!
        val followUpAfterRestart = freshVm.sendAiMessageSuspend("Give me an example.")
        assertEquals(KnowledgeSourceType.GENERAL_KNOWLEDGE, followUpAfterRestart.sourceType)
        assertTrue(followUpAfterRestart.text.contains("Newton", ignoreCase = true))

        val metrics = OfflineAIRepository.measureStorageMetrics(freshDb)
        assertTrue(metrics.sqliteDatabaseBytes > 0L)
        assertTrue(metrics.packagedKnowledgeBytes > 0L)
        assertTrue(metrics.totalOfflineBytes < 50L * 1024L * 1024L)
        println(
            "BASIRAH_METRICS sqliteBytes=${metrics.sqliteDatabaseBytes} " +
                "knowledgeBytes=${metrics.packagedKnowledgeBytes} " +
                "totalBytes=${metrics.totalOfflineBytes} " +
                "gkTopics=${metrics.generalKnowledgeTopicsCount} " +
                "engModules=${metrics.englishModulesCount} " +
                "indexedCourses=${metrics.indexedCourseCount} " +
                "indexedLessons=${metrics.indexedLessonCount} " +
                "ftsMode=${metrics.ftsMode}",
        )
        freshDb.close()
    }
}
