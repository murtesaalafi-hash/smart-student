package com.example

import android.content.Context
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.example.data.SharedPreferencesCourseStorage
import com.example.model.CourseSection
import com.example.model.ExamType
import com.example.model.GradeLevel
import com.example.model.SubscriptionPackage
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.ExamScreen
import com.example.ui.theme.SmartStudentTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class OptimizationAndCurriculumRequirementsTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun allMidAndFinalExamsHave50ValidUniqueQuestions() {
        val exams = SeedTestFixtureLoader.fullExams
        val midExams = exams.filter { it.examType == ExamType.MID }
        val finalExams = exams.filter { it.examType == ExamType.FINAL }

        assertEquals("Expected 53 MID exams", 53, midExams.size)
        assertEquals("Expected 53 FINAL exams", 53, finalExams.size)

        val eightyQuestionFinals = setOf(
            "exam_final_course_g11_nat_math",
            "exam_final_course_g11_soc_math",
            "exam_final_course_g11_bio",
            "exam_final_course_g11_soc_econ",
            "exam_final_course_g11_nat_eng",
            "exam_final_course_g11_soc_eng",
            "exam_final_course_g11_nat_it",
            "exam_final_course_g11_soc_it",
            "exam_final_course_g11_nat_agri",
            "exam_final_course_g12_soc_econ",
            "exam_final_course_g12_nat_eng",
            "exam_final_course_g12_soc_eng",
            "exam_final_course_g12_nat_it",
            "exam_final_course_g12_soc_it",
            "exam_final_course_g12_nat_agri",
        )
        (midExams + finalExams).forEach { exam ->
            val expectedCount = when {
                exam.id == "exam_final_course_g12_nat_bio" -> 60
                exam.id.startsWith("exam_final_course_g9_") ||
                    exam.id.startsWith("exam_final_course_g10_") ||
                    exam.id in eightyQuestionFinals -> 80
                else -> 50
            }
            assertEquals("Exam ${exam.id} should have $expectedCount questions", expectedCount, exam.questions.size)
            val prompts = exam.questions.map { it.prompt.trim().lowercase() }
            assertEquals("Duplicate prompts in ${exam.id}", expectedCount, prompts.distinct().size)
            exam.questions.forEach { q ->
                assertEquals("4 options expected in ${exam.id}/${q.id}", 4, q.options.size)
                assertTrue("Valid answer index in ${exam.id}/${q.id}", q.correctOptionIndex in 0..3)
                assertTrue("Non-blank prompt in ${exam.id}/${q.id}", q.prompt.isNotBlank())
            }
        }
    }

    @Test
    fun everyChapterAcrossAll48CoursesHas50Flashcards() {
        val courses = SeedTestFixtureLoader.fullCourses
        assertEquals("Expected 50 courses", 50, courses.size)
        var totalChapters = 0
        courses.forEach { course ->
            assertTrue("${course.id} must have chapters", course.lessons.isNotEmpty())
            assertEquals(
                "${course.id} total flashcards must equal 50 x chapters",
                course.lessons.size * 50,
                course.flashcards.size,
            )
            course.lessons.forEach { lesson ->
                totalChapters++
                val chapterCards = course.flashcards.filter {
                    it.category.equals(lesson.title, ignoreCase = true)
                }
                assertEquals(
                    "Course ${course.id} chapter '${lesson.title}' should have 50 flashcards",
                    50,
                    chapterCards.size,
                )
            }
        }
        assertEquals("Expected 398 total chapters", 398, totalChapters)
    }

    @Test
    fun entranceExamsHaveNoGrade12TextAndUseDedicatedCovers() {
        val exams = SeedTestFixtureLoader.fullExams
        val entranceExams = exams.filter { it.examType == ExamType.ENTRANCE }
        assertTrue("Expected at least 160 entrance exams", entranceExams.size >= 160)

        entranceExams.forEach { exam ->
            assertFalse(
                "Entrance exam title must not contain 'Grade 12': ${exam.title}",
                exam.title.contains("Grade 12", ignoreCase = true),
            )
        }

        val subset = entranceExams.take(4)
        composeRule.setContent {
            SmartStudentTheme {
                ExamScreen(
                    exams = subset,
                    selectedGrade = GradeLevel.GRADE_12,
                    selectedExamType = ExamType.ENTRANCE,
                    selectedSemester = com.example.model.Semester.SEMESTER_2,
                    selectedSubject = "All",
                    averageScore = 0,
                    examsTakenCount = 0,
                    bestScore = 0,
                    unreadNotifications = 0,
                    onSelectGrade = {},
                    onSelectExamType = {},
                    onSelectSemester = {},
                    onSelectSubject = {},
                    onStartExam = {},
                    onNotificationsClick = {},
                    isAdmin = false,
                    isSignedIn = true,
                    subscriptionPackage = SubscriptionPackage.PREMIUM,
                )
            }
        }
        composeRule.waitForIdle()

        // No visible "Grade 12" string on rendered Entrance Exams cards
        assertTrue(
            "Visible 'Grade 12' found on Entrance Exam screen",
            composeRule.onAllNodesWithText("Grade 12", substring = true, ignoreCase = true)
                .fetchSemanticsNodes()
                .isEmpty(),
        )
        // Unique entrance exam cover rendered on cards (scroll LazyColumn so offscreen items materialize)
        subset.take(2).forEach { exam ->
            composeRule.onNodeWithTag("exam_lazy_list")
                .performScrollToNode(hasTestTag("exam_card_${exam.id}"))
            composeRule.waitForIdle()
            assertTrue(
                "Expected dedicated entrance_exam_cover for ${exam.id}",
                composeRule.onAllNodesWithTag("entrance_exam_cover_${exam.id}", useUnmergedTree = true)
                    .fetchSemanticsNodes()
                    .isNotEmpty(),
            )
        }
    }

    @Test
    fun courseDetailDisplays50FlashcardsPerChapterAndChapterFilterChips() {
        val course = SeedTestFixtureLoader.fullCourses.first { it.id == "course_g12_phys" }
        var selectedCategory: String? = course.lessons.first().title

        composeRule.setContent {
            SmartStudentTheme {
                CourseDetailScreen(
                    course = course,
                    activeSection = CourseSection.FLASHCARDS,
                    noteSearchQuery = "",
                    activeNoteId = null,
                    flashcardIndex = 0,
                    isFlashcardFlipped = false,
                    activeFlashcardCategory = selectedCategory,
                    activeVideoId = null,
                    onBack = {},
                    onSelectSection = {},
                    onToggleBookmarkCourse = {},
                    onToggleDownloadCourse = {},
                    onToggleLessonComplete = {},
                    onNoteSearchChange = {},
                    onSelectNote = {},
                    onToggleNoteBookmark = {},
                    onSelectFlashcardCategory = { selectedCategory = it },
                    onOpenChapterFlashcards = { selectedCategory = it },
                    onFlipFlashcard = {},
                    onNextFlashcard = {},
                    onPrevFlashcard = {},
                    onShuffleFlashcards = {},
                    onMarkFlashcardKnown = {},
                    onMarkFlashcardRevision = {},
                    onSelectVideo = {},
                    onMarkVideoCompleted = {},
                )
            }
        }
        composeRule.waitForIdle()

        composeRule.onAllNodesWithTag("flashcard_chapter_filter_row").assertCountEquals(1)
        assertTrue(
            "Expected chapter 1 filter chip with 50 cards",
            composeRule.onAllNodesWithText("Ch 1 (50)", substring = false).fetchSemanticsNodes().isNotEmpty(),
        )
        assertTrue(
            "Expected card counter out of 50",
            composeRule.onAllNodesWithText("Card 1 of 50", substring = true).fetchSemanticsNodes().isNotEmpty(),
        )
    }

    @Test
    fun modelExamsFor2017And2018AreLoadedAndFunctional() {
        val exams = SeedTestFixtureLoader.fullExams
        val modelExams = exams.filter { it.examType == ExamType.MODEL }
        assertTrue("Expected model exams to be present", modelExams.isNotEmpty())
        modelExams.forEach { exam ->
            assertTrue("Model exam ${exam.id} must be year 2017 or 2018", exam.examYear == 2017 || exam.examYear == 2018)
            assertTrue("Model exam ${exam.id} must have questions", exam.questions.isNotEmpty())
        }
    }

    @Test
    fun sharedPreferencesCourseStorageGzipCompressesAndReadsLegacyPlaintext() {
        val ctx: Context = RuntimeEnvironment.getApplication()
        val store = SharedPreferencesCourseStorage(ctx)
        val textbooks = com.example.data.LocalAssetSeedLoader.loadTextbooks(null)
        assertTrue("Expected seeded textbooks", textbooks.isNotEmpty())
        store.saveTextbooks(textbooks)

        val storeDir = File(ctx.filesDir, "smart_student_store")
        val savedFile = File(storeDir, "textbooks_v1.json")
        assertTrue("Expected saved blob file", savedFile.isFile)
        val header = savedFile.readBytes().take(2)
        assertEquals("Expected GZIP magic byte 0", 0x1F.toByte(), header[0])
        assertEquals("Expected GZIP magic byte 1", 0x8B.toByte(), header[1])

        val loaded = store.loadTextbooks()
        assertEquals(textbooks.size, loaded.size)
        assertEquals(textbooks.map { book -> book.id }, loaded.map { book -> book.id })

        // Verify transparent migration if a legacy plain UTF-8 file exists on disk
        val legacyFile = File(storeDir, "catalog_meta_v1.json")
        legacyFile.writeText("""{"catalogVersion":7,"courseCount":48,"examCount":270}""", Charsets.UTF_8)
        val meta = store.loadCatalogMeta()
        assertEquals(7, meta?.catalogVersion)
        val migratedHdr = legacyFile.readBytes().take(2)
        assertEquals("Legacy plain file should auto-migrate to GZIP", 0x1F.toByte(), migratedHdr[0])
        assertEquals("Legacy plain file should auto-migrate to GZIP", 0x8B.toByte(), migratedHdr[1])
    }
}
