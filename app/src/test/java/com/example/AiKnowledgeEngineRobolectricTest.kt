package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.ai.AiKnowledgeIndexDb
import com.example.ai.CourseSyncEngine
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
class AiKnowledgeEngineRobolectricTest {

    private lateinit var context: Context
    private lateinit var credStore: SharedPreferencesCredentialStore
    private lateinit var courseStorage: SharedPreferencesCourseStorage
    private lateinit var indexDb: AiKnowledgeIndexDb
    private lateinit var viewModel: SmartStudentViewModel

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        // Clear any leftover SharedPreferences and SQLite DB between tests
        context.getSharedPreferences("smart_student_credentials_v1", Context.MODE_PRIVATE).edit().clear().commit()
        context.getSharedPreferences("smart_student_courses_v1", Context.MODE_PRIVATE).edit().clear().commit()
        context.deleteDatabase("smart_student_ai_index.db")

        credStore = SharedPreferencesCredentialStore(context)
        courseStorage = SharedPreferencesCourseStorage(context)
        SeedTestFixtureLoader.populateStorage(courseStorage)
        indexDb = AiKnowledgeIndexDb(context)

        viewModel = SmartStudentViewModel()
        viewModel.attachLocalStorage(credStore)
        viewModel.attachAiInfrastructure(courseStorage, indexDb, initialOfflineMode = false)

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

    private fun buildSampleCourse(
        id: String = "course_custom_bio_eco",
        title: String = "Grade 10 Ecology",
        subject: String = "Biology",
        grade: GradeLevel = GradeLevel.GRADE_10,
        isPublished: Boolean = true,
        isAdminPrivate: Boolean = false,
        isDownloaded: Boolean = true,
        lessonId: String = "eco_l1",
        lessonTitle: String = "Nitrogen Cycle",
        lessonText: String = "Nitrogen fixation converts atmospheric nitrogen gas into ammonia using Rhizobium bacteria in legume root nodules.",
        formulas: List<String> = listOf("N2 + 8H+ + 8e- -> 2NH3 + H2"),
        workedExamples: List<String> = listOf("Example: Legumes like beans host Rhizobium bacteria that enrich soil nitrates naturally."),
    ): Course {
        return Course(
            id = id,
            title = title,
            subject = subject,
            levelBadge = "Curriculum Standard",
            grade = grade,
            description = "Structured lessons on $title.",
            instructor = "Admin Educator",
            durationText = "2h 15m",
            totalLessonsLabel = "1 Lesson",
            rating = 4.9,
            progressPercent = 0,
            isEnrolled = true,
            isFavorite = false,
            isDownloaded = isDownloaded,
            theme = SubjectTheme.forSubject(subject),
            overviewSummary = "$title overview",
            lessons = listOf(
                CourseLesson(
                    id = lessonId,
                    number = 1,
                    unitTitle = "Biogeochemical Cycles",
                    title = lessonTitle,
                    subtitle = "Atmospheric & soil transformations",
                    objectives = listOf("Explain nitrogen fixation and nitrification."),
                    durationMinutes = 30,
                    isCompleted = false,
                    isLocked = false,
                    equationBadge = "N₂→NH₃",
                    lessonText = lessonText,
                    formulas = formulas,
                    workedExamples = workedExamples,
                    exercises = listOf(
                        LessonExercise(
                            id = "${lessonId}_ex1",
                            question = "Which bacteria convert atmospheric N2 into ammonia in root nodules?",
                            options = listOf("Rhizobium", "E. coli", "Streptococcus", "Lactobacillus"),
                            correctOptionIndex = 0,
                            answerExplanation = "Rhizobium lives symbiotically inside legume root nodules to fix nitrogen.",
                        ),
                    ),
                ),
            ),
            notes = emptyList(),
            flashcards = emptyList(),
            videos = emptyList(),
            isPublished = isPublished,
            isAdminPrivate = isAdminPrivate,
        )
    }

    @Test
    fun scenario01_createNewCourseAndAiAnswersFromIt() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val course = buildSampleCourse()
        viewModel.adminSaveCourseSuspend(course)

        val reply = viewModel.sendAiMessageSuspend("Explain Nitrogen Cycle and Rhizobium")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, reply.sourceType)
        assertTrue(reply.text.contains("Nitrogen", ignoreCase = true) || reply.text.contains("Rhizobium", ignoreCase = true))
        assertTrue(reply.citations.any { it.courseId == "course_custom_bio_eco" && it.lessonId == "eco_l1" })
    }

    @Test
    fun scenario02_addNewLessonAndItBecomesSearchable() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val newLesson = CourseLesson(
            id = "bio10_cellular_resp_extra",
            number = 4,
            unitTitle = "Plant Nutrition",
            title = "Cellular Respiration ATP Yield",
            subtitle = "Aerobic energy release in mitochondria",
            objectives = listOf("Identify aerobic respiration reactants and ATP output."),
            durationMinutes = 35,
            isCompleted = false,
            isLocked = false,
            equationBadge = "38 ATP",
            lessonText = "Aerobic cellular respiration breaks down glucose with oxygen in mitochondria to produce carbon dioxide, water, and 36 to 38 ATP molecules.",
            formulas = listOf("C6H12O6 + 6O2 -> 6CO2 + 6H2O + 38 ATP"),
            workedExamples = listOf("Example: Germinating seeds consume oxygen and release CO2 via aerobic respiration."),
        )
        viewModel.adminSaveLessonSuspend("course_g10_bio", newLesson)

        val reply = viewModel.sendAiMessageSuspend("What is the formula for Cellular Respiration ATP Yield?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, reply.sourceType)
        assertTrue(reply.text.contains("38 ATP") || reply.text.contains("mitochondria", ignoreCase = true))
        assertTrue(reply.citations.any { it.lessonId == "bio10_cellular_resp_extra" })
    }

    @Test
    fun scenario03_editExistingLessonUpdatesIndexIdempotentlyWithoutOldContent() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val course = buildSampleCourse(
            id = "course_edit_test",
            lessonId = "edit_l1",
            lessonTitle = "Volcanic Basalt Formations",
            lessonText = "UniqueTokenOldGamma basalt forms from rapid cooling.",
        )
        viewModel.adminSaveCourseSuspend(course)

        // Update same lesson twice (test idempotency & stale removal)
        val updatedLesson = course.lessons.first().copy(
            title = "Metamorphic Marble Formations",
            lessonText = "UniqueTokenNewDelta marble forms when limestone undergoes high heat and pressure recrystallization.",
        )
        viewModel.adminSaveLessonSuspend("course_edit_test", updatedLesson)
        viewModel.adminSaveLessonSuspend("course_edit_test", updatedLesson)

        val matchingEntries = indexDb.getAllEntries().filter {
            it.courseId == "course_edit_test" && it.lessonId == "edit_l1"
        }
        assertEquals("Idempotent update must not duplicate lesson entry", 1, matchingEntries.size)

        val newReply = viewModel.sendAiMessageSuspend("Explain UniqueTokenNewDelta")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, newReply.sourceType)
        assertTrue(newReply.text.contains("limestone", ignoreCase = true))

        val oldHits = indexDb.searchEntries("UniqueTokenOldGamma")
        assertTrue("Old deleted text must not remain searchable", oldHits.isEmpty())
    }

    @Test
    fun scenario04_deleteLessonRemovesFromAiSearch() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val course = buildSampleCourse(
            id = "course_del_test",
            lessonId = "del_l1",
            lessonTitle = "Osmoregulation Nephrons",
            lessonText = "UniqueNephronsToken filters urea and regulates water reabsorption.",
        )
        viewModel.adminSaveCourseSuspend(course)
        assertTrue(indexDb.searchEntries("UniqueNephronsToken").isNotEmpty())

        viewModel.adminDeleteLessonSuspend("course_del_test", "del_l1")

        assertTrue(indexDb.searchEntries("UniqueNephronsToken").isEmpty())
        val reply = viewModel.sendAiMessageSuspend("Explain UniqueNephronsToken")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, reply.sourceType)
    }

    @Test
    fun scenario05_downloadCourseAndAnswerOfflineAndBlockUndownloadedOffline() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val remoteOnlyCourse = buildSampleCourse(
            id = "course_remote_only",
            title = "Grade 12 Astronomy",
            subject = "Physics",
            grade = GradeLevel.GRADE_12,
            isDownloaded = false,
            lessonId = "astro_l1",
            lessonTitle = "Kepler Orbits",
            lessonText = "KeplerOrbitsUniqueToken states planets move in elliptical orbits around the Sun.",
        ).copy(stream = AcademicStream.NATURAL_SCIENCE)
        viewModel.adminSaveCourseSuspend(remoteOnlyCourse)
        viewModel.toggleAdminMode(false)

        // Enable Offline Mode
        viewModel.setOfflineMode(true)

        // 1. Undownloaded course must NOT be answered offline when opened/queried
        viewModel.openAiAssistant(courseId = "course_remote_only")
        val blockedReply = viewModel.sendAiMessageSuspend("Explain Kepler Orbits")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, blockedReply.sourceType)
        assertTrue(blockedReply.isOfflineAnswer)
        assertTrue(blockedReply.text.contains("not downloaded", ignoreCase = true))

        // 2. Download the course, allow sync, and query offline again -> now works!
        viewModel.toggleCourseDownload("course_remote_only")
        val syncedCourse = viewModel.uiState.value.courses.first { it.id == "course_remote_only" }
        assertTrue(syncedCourse.isDownloaded)
        viewModel.syncEngineForTest().processEventNow(CourseSyncEvent.CourseDownloadChanged(syncedCourse))

        val offlineReply = viewModel.sendAiMessageSuspend("Explain KeplerOrbitsUniqueToken")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, offlineReply.sourceType)
        assertTrue(offlineReply.isOfflineAnswer)
        assertTrue(offlineReply.text.contains("elliptical", ignoreCase = true))
    }

    @Test
    fun scenario06_openSpecificLessonPrioritizesScopedLesson() = runBlocking {
        viewModel.registerStudentForTest(
            gateway = FakePhoneAuthGateway(),
            firstName = "Grade 10",
            lastName = "Student",
            phoneRaw = "0911223344",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_10,
            schoolName = "Adama High",
        )
        viewModel.openAiAssistant(courseId = "course_g10_bio", lessonId = "bio10_u2")
        val state = viewModel.uiState.value
        assertEquals(AiQuestionScope.CURRENT_LESSON, state.aiScope)

        val reply = viewModel.sendAiMessageSuspend("What is photosynthesis and its equation?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, reply.sourceType)
        assertTrue(reply.text.contains("6CO₂") || reply.text.contains("6CO2"))
        val topCitation = reply.citations.firstOrNull()
        assertNotNull(topCitation)
        assertEquals("course_g10_bio", topCitation!!.courseId)
        assertEquals("bio10_u2", topCitation.lessonId)
    }

    @Test
    fun scenario07_followUpQuestionResolvesActiveConversationContext() = runBlocking {
        viewModel.clearAiContext()
        val firstReply = viewModel.sendAiMessageSuspend("Explain photosynthesis")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, firstReply.sourceType)

        // Follow-up without restating "photosynthesis"
        val followUpReply = viewModel.sendAiMessageSuspend("Give me an example")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, followUpReply.sourceType)
        assertTrue(
            followUpReply.citations.any { it.courseId == "course_g10_bio" || it.lessonTitle.contains("Photosynthesis", ignoreCase = true) },
        )
        assertTrue(
            followUpReply.text.contains("example", ignoreCase = true) ||
                followUpReply.text.contains("chlorophyll", ignoreCase = true) ||
                followUpReply.text.contains("stomata", ignoreCase = true),
        )
    }

    @Test
    fun scenario08_multiSubjectCurriculumAndOfflineMathSolver() = runBlocking {
        // Sample queries across grades 9, 10, 11, 12
        val momReply = viewModel.sendAiMessageSuspend("What is momentum and impulse?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, momReply.sourceType)
        assertTrue(momReply.citations.any { it.subject.equals("Physics", ignoreCase = true) })

        val eqReply = viewModel.sendAiMessageSuspend("Explain chemical equilibrium")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, eqReply.sourceType)
        assertTrue(eqReply.citations.any { it.subject.equals("Chemistry", ignoreCase = true) })

        val linCourseReply = viewModel.sendAiMessageSuspend("How do I solve a linear equation?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, linCourseReply.sourceType)

        // Mathematical calculation (Source Type C)
        val solveLinear = viewModel.sendAiMessageSuspend("Solve 3x + 6 = 21")
        assertEquals(KnowledgeSourceType.MATHEMATICAL_CALCULATION, solveLinear.sourceType)
        assertTrue(solveLinear.text.contains("5"))

        val solveQuad = viewModel.sendAiMessageSuspend("Solve x^2 - 5x + 6 = 0")
        assertEquals(KnowledgeSourceType.MATHEMATICAL_CALCULATION, solveQuad.sourceType)
        assertTrue(solveQuad.text.contains("3") && solveQuad.text.contains("2"))
    }

    @Test
    fun scenario09_additionalAiKnowledgeCrudAndJsonImport() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")

        val extra = AdditionalKnowledgeItem(
            id = "extra_bale_endemism",
            title = "Bale Mountains Afroalpine Endemism",
            grade = GradeLevel.GRADE_10,
            subject = "Geography",
            topic = "Sanetti Plateau & Ethiopian Wolf Conservation",
            content = "The Sanetti Plateau in Bale Mountains National Park hosts the world's largest Afroalpine habitat above 4000m elevation.",
            keyPoints = "Sanetti Plateau protects the endangered Ethiopian Wolf and Giant Molerat habitats.",
            exampleOrFormula = "Erica moorland and Giant Lobelia thrive across Harenna and Sanetti ecological belts.",
            keywords = listOf("Sanetti Plateau", "Ethiopian Wolf", "Afroalpine"),
        )
        viewModel.adminSaveAdditionalKnowledgeSuspend(extra)

        val jsonSchemaSample = """
            [
              {
                "id": "schema_rec_01",
                "grade": 11,
                "subject": "Biology",
                "topic": "Enzyme Lock and Key Model",
                "content_type": "Concept Note",
                "language": "en",
                "explanation": "Enzymes bind specific substrates at their active site like a lock and key to lower activation energy.",
                "key_points": "High temperature denatures enzyme active sites.",
                "example_or_formula": "Amylase catalyzes starch hydrolysis into maltose.",
                "tags": ["enzyme", "substrate", "active site"]
              }
            ]
        """.trimIndent()
        val importRes = viewModel.adminImportAdditionalKnowledgeSuspend(jsonSchemaSample, GradeLevel.GRADE_11, "Biology")
        assertEquals(1, importRes.importedItems.size)
        assertTrue(importRes.errors.isEmpty())

        val reply = viewModel.sendAiMessageSuspend("Explain Sanetti Plateau and Ethiopian Wolf Afroalpine habitat")
        assertEquals(KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE, reply.sourceType)
        assertTrue(reply.text.contains("Sanetti", ignoreCase = true) || reply.text.contains("Ethiopian Wolf", ignoreCase = true))

        val schemaReply = viewModel.sendAiMessageSuspend("Explain Enzyme Lock and Key Model")
        assertEquals(KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE, schemaReply.sourceType)
        assertTrue(schemaReply.text.contains("active site", ignoreCase = true))
    }

    @Test
    fun scenario10_courseKnowledgePrioritizedOverDuplicateAdditionalKnowledge() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        // Add competing Additional Knowledge on Photosynthesis
        viewModel.adminSaveAdditionalKnowledgeSuspend(
            AdditionalKnowledgeItem(
                id = "dup_photo_extra",
                title = "Extra Photosynthesis Note",
                grade = GradeLevel.GRADE_10,
                subject = "Biology",
                topic = "Photosynthesis",
                content = "Secondary summary note about photosynthesis.",
                keywords = listOf("photosynthesis", "chloroplast"),
            ),
        )

        val reply = viewModel.sendAiMessageSuspend("Explain photosynthesis")
        assertEquals(
            "Actual Course Content must always win over duplicate Additional AI Knowledge",
            KnowledgeSourceType.COURSE_CONTENT,
            reply.sourceType,
        )
        assertTrue(reply.citations.any { it.courseId == "course_g10_bio" })
    }

    @Test
    fun scenario11_appRestartPersistenceAndConversationHistory() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val persistedCourse = buildSampleCourse(
            id = "course_restart_persist",
            title = "Grade 12 Astrophysics",
            subject = "Physics",
            grade = GradeLevel.GRADE_12,
            lessonId = "restart_l1",
            lessonTitle = "Hubble Expansion",
            lessonText = "RestartHubbleToken describes galaxy recession velocity proportional to distance.",
            formulas = listOf("v = H0 * d"),
        )
        viewModel.adminSaveCourseSuspend(persistedCourse)
        viewModel.adminSaveAdditionalKnowledgeSuspend(
            AdditionalKnowledgeItem(
                id = "extra_restart_persist",
                title = "Persisted Study Tip",
                grade = GradeLevel.GRADE_12,
                subject = "Study Skills",
                topic = "Spaced Repetition",
                content = "RestartSpacedToken improves memory retention across intervals.",
                keywords = listOf("RestartSpacedToken", "spaced repetition"),
            ),
        )
        viewModel.sendAiMessageSuspend("Explain RestartHubbleToken")
        indexDb.close()

        // Fresh instances simulating app cold restart
        val freshCourseStorage = SharedPreferencesCourseStorage(context)
        val freshIndexDb = AiKnowledgeIndexDb(context)
        val freshVm = SmartStudentViewModel()
        freshVm.attachLocalStorage(SharedPreferencesCredentialStore(context))
        freshVm.attachAiInfrastructure(freshCourseStorage, freshIndexDb, initialOfflineMode = true)

        assertTrue(freshVm.uiState.value.courses.any { it.id == "course_restart_persist" })
        assertTrue(freshVm.uiState.value.additionalKnowledge.any { it.id == "extra_restart_persist" })
        assertTrue(freshVm.uiState.value.aiConversations.flatMap { it.messages }.isNotEmpty())

        val offlineRestartReply = freshVm.sendAiMessageSuspend("What is RestartHubbleToken formula?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, offlineRestartReply.sourceType)
        assertTrue(offlineRestartReply.text.contains("v = H0 * d"))

        freshIndexDb.close()
    }

    @Test
    fun scenario12_failedSyncRetryQueueRecovery() = runBlocking {
        viewModel.toggleAdminMode(true, "admin123")
        val engine = viewModel.syncEngineForTest()
        val retryCourse = buildSampleCourse(
            id = "course_retry_test",
            title = "Grade 11 Optics",
            subject = "Physics",
            grade = GradeLevel.GRADE_11,
            lessonId = "retry_l1",
            lessonTitle = "Snell Law",
            lessonText = "RetrySnellToken relates angle of incidence and refraction index.",
            formulas = listOf("n1 * sin(theta1) = n2 * sin(theta2)"),
        )

        // Force failure on first sync attempt
        engine.simulateFailuresRemaining = 1
        val okFirst = engine.processEventNow(CourseSyncEvent.CourseCreated(retryCourse))
        assertFalse(okFirst)
        assertTrue(indexDb.getPendingSyncTasks().isNotEmpty())
        assertTrue(engine.syncStatus.value.pendingRetryCount >= 1)

        // Now recover pending tasks
        val recovered = engine.retryPendingTasks(
            currentCoursesProvider = { listOf(retryCourse) + viewModel.uiState.value.courses },
            currentAdditionalProvider = { viewModel.uiState.value.additionalKnowledge },
        )
        assertTrue(recovered >= 1)
        assertEquals(0, indexDb.getPendingSyncTasks().size)
        assertTrue(indexDb.searchEntries("RetrySnellToken").isNotEmpty())
    }

    @Test
    fun scenario13_verifiedSourceAttributionAndStorageBudgetUnder50Mb() = runBlocking {
        viewModel.registerStudentForTest(
            gateway = FakePhoneAuthGateway(),
            firstName = "Grade 10",
            lastName = "Attribution",
            phoneRaw = "0911223345",
            gender = Gender.MALE,
            grade = GradeLevel.GRADE_10,
            schoolName = "Bishoftu High",
        )
        val reply = viewModel.sendAiMessageSuspend("Explain photosynthesis equation")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, reply.sourceType)
        val citation = reply.citations.firstOrNull()
        assertNotNull(citation)
        val breadcrumb = citation!!.breadcrumb
        assertTrue("Citation must include Grade 10", breadcrumb.contains("Grade 10"))
        assertTrue("Citation must include Biology", breadcrumb.contains("Biology"))
        assertTrue("Citation must include Photosynthesis", breadcrumb.contains("Photosynthesis"))

        // Verify ungrounded hallucinated topic is honestly unavailable without fake citations
        val unknownReply = viewModel.sendAiMessageSuspend("Explain XyloQuantumZebra999 theory")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, unknownReply.sourceType)
        assertTrue(unknownReply.citations.isEmpty())

        // Measure actual SQLite DB size
        val measuredBytes = indexDb.measureStorageBytes()
        assertTrue("DB size must be positive: $measuredBytes", measuredBytes > 0L)
        assertTrue("DB size must remain well under 50 MB (was $measuredBytes bytes)", measuredBytes < 50L * 1024L * 1024L)
        println("MEASURED_AI_SQLITE_BYTES=$measuredBytes ftsMode=${indexDb.ftsModeName}")
    }

    @Test
    fun scenario14_securityVisibilityAndAdminGuards() = runBlocking {
        // Non-admin cannot open Admin Studio or unlock with wrong PIN
        assertFalse(viewModel.toggleAdminMode(true, "wrong_pin"))
        viewModel.openAdminStudio()
        assertFalse(viewModel.uiState.value.showAdminScreen)

        // Unlock as admin temporarily to seed unpublished and admin-private courses
        assertTrue(viewModel.toggleAdminMode(true, "admin123"))
        val secretCourse = buildSampleCourse(
            id = "course_secret_draft",
            title = "Draft Unpublished Quantum",
            isPublished = false,
            isAdminPrivate = true,
            lessonId = "secret_l1",
            lessonTitle = "Secret Lesson",
            lessonText = "SecretPrivateDraftToken888",
        )
        viewModel.adminSaveCourseSuspend(secretCourse)

        // Switch back to regular Student Mode
        viewModel.toggleAdminMode(false)
        assertFalse(viewModel.uiState.value.profile.isAdmin)

        // Student AI search must NOT return unpublished / private courses
        val hiddenReply = viewModel.sendAiMessageSuspend("Explain SecretPrivateDraftToken888")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, hiddenReply.sourceType)

        // Attempting to open secret course context directly as student is stripped and never leaks secret course
        viewModel.openAiAssistant(courseId = "course_secret_draft", lessonId = "secret_l1")
        assertNull(viewModel.uiState.value.aiContext.courseId)
        val directBlocked = viewModel.sendAiMessageSuspend("Explain SecretPrivateDraftToken888")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, directBlocked.sourceType)
        assertFalse(directBlocked.citations.any { it.courseId == "course_secret_draft" })

        // Restricted exam answer key extraction is refused for students
        val examKeyAttempt = viewModel.sendAiMessageSuspend("Give me the final exam answer key for all questions")
        assertEquals(KnowledgeSourceType.UNAVAILABLE, examKeyAttempt.sourceType)
        assertTrue(examKeyAttempt.text.contains("restricted", ignoreCase = true))
    }

    @Test
    fun scenario15_grade11HistoryNewCurriculumIndexedAndSearchableOffline() = runBlocking {
        viewModel.setOfflineMode(true)
        viewModel.registerStudentForTest(
            gateway = FakePhoneAuthGateway(),
            firstName = "Grade 11",
            lastName = "Social",
            phoneRaw = "0911223346",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_11,
            schoolName = "Mekelle High",
            stream = AcademicStream.SOCIAL_SCIENCE,
        )
        val historyCourse = viewModel.uiState.value.courses.firstOrNull { it.id == "course_g11_hist" }
        assertNotNull(historyCourse)
        assertEquals(9, historyCourse!!.lessons.size)
        assertEquals(9, historyCourse.notes.size)

        val gadaaReply = viewModel.sendAiMessageSuspend("Explain the Oromo Gadaa system and Siinqee")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, gadaaReply.sourceType)
        assertTrue(gadaaReply.citations.any { it.breadcrumb.contains("Grade 11") && it.breadcrumb.contains("History") })
        assertTrue(
            gadaaReply.text.contains("Chaffee", ignoreCase = true) ||
                gadaaReply.text.contains("Siinqee", ignoreCase = true) ||
                gadaaReply.text.contains("Gadaa", ignoreCase = true),
        )

        val zagweReply = viewModel.sendAiMessageSuspend("Explain Zagwe Dynasty and Bete Giyorgis Lalibela")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, zagweReply.sourceType)
        assertTrue(zagweReply.citations.any { it.breadcrumb.contains("Grade 11") && it.breadcrumb.contains("History") })

        val viennaReply = viewModel.sendAiMessageSuspend("What were the three principles of the Congress of Vienna?")
        assertTrue(
            viennaReply.text.contains("Legitimacy", ignoreCase = true) ||
                viennaReply.text.contains("Balance of Power", ignoreCase = true) ||
                viennaReply.text.contains("Vienna", ignoreCase = true),
        )
    }

    @Test
    fun scenario16_newlyArrangedSubjectsAgricultureEconomicsCitizenshipHpeSearchableOffline() = runBlocking {
        viewModel.setOfflineMode(true)
        viewModel.toggleAdminMode(true, "admin123")
        assertEquals(50, viewModel.uiState.value.courses.size)

        val agriReply = viewModel.sendAiMessageSuspend("Explain crop rotation and soil pH in Agriculture")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, agriReply.sourceType)
        assertTrue(agriReply.citations.any { it.subject.equals("Agriculture", ignoreCase = true) })

        val econReply = viewModel.sendAiMessageSuspend("What is opportunity cost and price elasticity of demand in Economics?")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, econReply.sourceType)
        assertTrue(econReply.citations.any { it.subject.equals("Economics", ignoreCase = true) })

        val citReply = viewModel.sendAiMessageSuspend("Explain separation of powers and constitution in Citizenship Education")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, citReply.sourceType)
        assertTrue(citReply.citations.any { it.subject.contains("Citizenship", ignoreCase = true) })

        val hpeReply = viewModel.sendAiMessageSuspend("Explain aerobic fitness and target heart rate in Health and Physical Education")
        assertEquals(KnowledgeSourceType.COURSE_CONTENT, hpeReply.sourceType)
        assertTrue(hpeReply.citations.any { it.subject.contains("Health", ignoreCase = true) })
    }
}
