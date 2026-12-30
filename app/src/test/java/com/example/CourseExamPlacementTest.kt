package com.example

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.model.CourseSection
import com.example.model.ExamMode
import com.example.model.ExamType
import com.example.model.GradeLevel
import com.example.model.SubscriptionPackage
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.ExamScreen
import com.example.ui.theme.SmartStudentTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CourseExamPlacementTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun examPageHidesMidAndFinalExamsAndCourseTab() {
        val vm = SeedTestFixtureLoader.createSeededViewModel()
        val state = vm.uiState.value

        composeRule.setContent {
            SmartStudentTheme {
                ExamScreen(
                    exams = state.exams,
                    selectedGrade = GradeLevel.GRADE_12,
                    selectedExamType = state.selectedExamType,
                    selectedSemester = state.selectedSemester,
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

        assertTrue(composeRule.onAllNodesWithTag("exam_section_tab_entrance").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_section_tab_model").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_section_tab_course").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_category_mid").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_category_final").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_category_entrance").fetchSemanticsNodes().isNotEmpty())
        composeRule.onNodeWithTag("exam_section_tab_model").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("exam_category_mid").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_category_final").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_category_model").fetchSemanticsNodes().isNotEmpty())
    }

    @Test
    fun coursePageDisplaysMidAndFinalExamsUnderCourse() {
        val courses = SeedTestFixtureLoader.fullCourses
        val exams = SeedTestFixtureLoader.fullExams
        val g9MathCourse = courses.first { it.id == "course_g9_math" }
        val g9MathExams = exams.filter {
            (it.examType == ExamType.MID || it.examType == ExamType.FINAL) && it.courseId == g9MathCourse.id
        }
        assertEquals(4, g9MathExams.size)

        composeRule.setContent {
            SmartStudentTheme {
                CourseDetailScreen(
                    course = g9MathCourse,
                    activeSection = CourseSection.EXAMS,
                    noteSearchQuery = "",
                    activeNoteId = null,
                    flashcardIndex = 0,
                    isFlashcardFlipped = false,
                    activeVideoId = null,
                    onBack = {},
                    onSelectSection = {},
                    onToggleBookmarkCourse = {},
                    onToggleDownloadCourse = {},
                    onToggleLessonComplete = {},
                    onNoteSearchChange = {},
                    onSelectNote = {},
                    onToggleNoteBookmark = {},
                    onFlipFlashcard = {},
                    onNextFlashcard = {},
                    onPrevFlashcard = {},
                    onShuffleFlashcards = {},
                    onMarkFlashcardKnown = {},
                    onMarkFlashcardRevision = {},
                    onSelectVideo = {},
                    onMarkVideoCompleted = {},
                    courseExams = g9MathExams,
                    onStartCourseExam = { _: String, _: ExamMode -> },
                )
            }
        }
        composeRule.waitForIdle()

        g9MathExams.forEach { exam ->
            assertTrue(
                "Expected course exam card for ${exam.id} on CourseDetailScreen",
                composeRule.onAllNodesWithTag("course_exam_card_${exam.id}").fetchSemanticsNodes().isNotEmpty(),
            )
        }
    }
}
