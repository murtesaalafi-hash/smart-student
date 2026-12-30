package com.example

import com.example.model.ExamMode
import com.example.model.ExamType
import com.example.model.GradeLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class Grade9And10MathExamsTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private fun normalizePrompt(prompt: String): String =
        prompt.trim()
            .replace(Regex("^\\d+\\.\\s*"), "")
            .replace(Regex("\\s+"), " ")
            .lowercase()

    @Test
    fun grade9And10MathMidAndFinalExamsHave50UniqueVerifiedQuestionsEach() {
        val exams = SeedTestFixtureLoader.fullExams
        val expectedSpecs = listOf(
            Triple("exam_g9_mid_s1_math", GradeLevel.GRADE_9, ExamType.MID) to "course_g9_math",
            Triple("exam_final_g9_math", GradeLevel.GRADE_9, ExamType.FINAL) to "course_g9_math",
            Triple("exam_mid_g10_math", GradeLevel.GRADE_10, ExamType.MID) to "course_g10_math",
            Triple("exam_final_g10_math", GradeLevel.GRADE_10, ExamType.FINAL) to "course_g10_math",
        )

        val seenIds = HashSet<String>()
        val seenPrompts = HashSet<String>()

        expectedSpecs.forEach { (spec, expectedCourseId) ->
            val (examId, expectedGrade, expectedType) = spec
            val exam = exams.firstOrNull { it.id == examId }
            assertNotNull("Missing exam $examId", exam)
            exam!!
            assertEquals(expectedGrade, exam.grade)
            assertEquals(expectedType, exam.examType)
            assertEquals(expectedCourseId, exam.courseId)
            assertTrue("Expected HSBSS label for $examId", exam.setLabel?.contains("HSBSS 2016 E.C.") == true)
            assertEquals("Expected 50 questions for $examId", 50, exam.questions.size)

            exam.questions.forEach { q ->
                assertTrue("Duplicate question id ${q.id}", seenIds.add(q.id))
                assertTrue("Blank prompt in ${q.id}", q.prompt.isNotBlank())
                assertEquals("Expected 4 options in ${q.id}", 4, q.options.size)
                assertTrue("Blank option in ${q.id}", q.options.all { it.isNotBlank() })
                assertTrue("Invalid answer index in ${q.id}", q.correctOptionIndex in 0 until 4)
                assertTrue("Blank explanation in ${q.id}", q.explanation.isNotBlank())
                val norm = normalizePrompt(q.prompt)
                assertTrue("Duplicate prompt across G9/G10 math bank: $norm", seenPrompts.add(norm))
            }
        }

        assertEquals(200, seenIds.size)
        assertEquals(200, seenPrompts.size)
    }

    @Test
    fun practiceModeIsPreservedAcrossAuthRedirectAndGradeIsolationHeldInStartExam() {
        val vm = SeedTestFixtureLoader.createSeededViewModel()
        vm.toggleAdminMode(true, "admin123")
        vm.adminSaveAppControlSettings(vm.uiState.value.appControls.copy(paymentsEnabled = false))
        vm.toggleAdminMode(false)

        // Guest selects Practice Mode on Grade 9 Math Midterm
        vm.openExamSelection("exam_g9_mid_s1_math", ExamMode.PRACTICE)
        assertTrue(vm.uiState.value.showAuthScreen)
        assertNull(vm.uiState.value.activeExamSession)

        // Complete Grade 9 student sign-in; pending Target should launch in PRACTICE mode
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_9, phoneRaw = "0911223344")
        val session = vm.uiState.value.activeExamSession
        assertNotNull("Expected pending exam session to launch after auth", session)
        assertEquals("exam_g9_mid_s1_math", session!!.exam.id)
        assertEquals(ExamMode.PRACTICE, session.examMode)

        // Grade 9 student cannot bypass directly into Grade 10 exam via startExam
        vm.startExam("exam_mid_g10_math", ExamMode.TIMED)
        assertEquals("exam_g9_mid_s1_math", vm.uiState.value.activeExamSession!!.exam.id)
    }

    @Test
    fun appLifecyclePauseResumeAndNetworkSyncPreservesExamProgress() {
        val vm = SeedTestFixtureLoader.createSeededViewModel()
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_9, phoneRaw = "0911556677", approvedPaymentForTest = true)
        vm.startExam("exam_g9_mid_s1_math", ExamMode.TIMED)

        val initialSession = vm.uiState.value.activeExamSession!!
        val firstQ = initialSession.exam.questions.first()
        vm.selectAnswerOption(firstQ.id, 1)

        // App moves to background: countdown pauses without losing answers or session
        vm.onAppBackgrounded()
        val pausedSeconds = vm.uiState.value.activeExamSession!!.remainingSeconds
        assertEquals(1, vm.uiState.value.activeExamSession!!.selectedAnswers[firstQ.id])

        // App resumes offline then reconnects online
        vm.onAppForegrounded(isOffline = true)
        assertTrue(vm.uiState.value.isOfflineMode)
        assertEquals(pausedSeconds, vm.uiState.value.activeExamSession!!.remainingSeconds)
        assertEquals(1, vm.uiState.value.activeExamSession!!.selectedAnswers[firstQ.id])

        vm.onAppForegrounded(isOffline = false)
        assertEquals(false, vm.uiState.value.isOfflineMode)
    }
}
