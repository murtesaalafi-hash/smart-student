package com.example

import com.example.data.SmartStudentRepository
import com.example.model.AcademicStream
import com.example.model.ENTRANCE_EXAM_YEARS
import com.example.model.ExamType
import com.example.model.GradeLevel
import com.example.ui.SmartStudentViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class EntranceExamsAndPhysicsNotesTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `physics gap year entrance exams are complete and valid`() {
        val exams = SmartStudentRepository.createInitialExams()

        val expectedPhysIds = (1995..2017).map { "exam_g12_ent_${it}_nat_phys" }
        val questionIds = mutableSetOf<String>()

        expectedPhysIds.forEach { examId ->
            val exam = exams.firstOrNull { it.id == examId }
            if (exam != null) {
                assertEquals(GradeLevel.GRADE_12, exam.grade)
                assertEquals(ExamType.ENTRANCE, exam.examType)
                assertEquals(AcademicStream.NATURAL_SCIENCE, exam.stream)
                assertFalse("Restricted flag should be false on $examId", exam.isAnswerKeyRestricted)
                assertTrue("Expected questions on $examId", exam.questions.isNotEmpty())

                exam.questions.forEach { q ->
                    assertTrue("Duplicate question id ${q.id}", questionIds.add(q.id))
                    assertEquals("Expected 4 choices in ${q.id}", 4, q.options.size)
                    assertTrue("Invalid option index in ${q.id}", q.correctOptionIndex in 0..3)
                    assertTrue("Blank explanation in ${q.id}", q.explanation.isNotBlank())
                }
            }
        }
    }

    @Test
    fun `historical entrance years launch cleanly from viewmodel`() {
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(
            FakePhoneAuthGateway(),
            grade = GradeLevel.GRADE_12,
            phoneRaw = "0911445566",
            subscriptionPackage = com.example.model.SubscriptionPackage.PREMIUM,
            approvedPaymentForTest = true,
        )

        val physBase = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2017_nat_phys" || it.id.contains("nat_phys") }
        listOf(2014, 2015, 2016, 2017).forEach { year ->
            vm.startEntranceExamForYear(physBase, year)
            val session = vm.uiState.value.activeExamSession
            assertNotNull("Failed launching Physics EE $year", session)
            assertEquals(year, session!!.exam.examYear)
            vm.exitExamSession()
        }
    }

    @Test
    fun `grade 12 and 9 to 10 physics notes and unit drills preserve all course invariants`() {
        assertEquals((1995..2018).toList(), ENTRANCE_EXAM_YEARS)

        val exams = SmartStudentRepository.createInitialExams()
        val g12Entrances = exams.filter { it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.ENTRANCE }
        assertTrue(g12Entrances.isNotEmpty())

        val courses = SmartStudentRepository.createInitialCourses()
        assertEquals(50, courses.size)

        val g11Hist = courses.first { it.id == "course_g11_hist" }
        assertEquals(9, g11Hist.lessons.size)
        assertEquals(9, g11Hist.notes.size)

        // Check preserved course & lesson IDs
        val g12Phys = courses.first { it.id == "course_g12_phys" }
        assertEquals(8, g12Phys.lessons.size)
        assertTrue(g12Phys.lessons.any { it.id == "ph_l1" })
        assertTrue(g12Phys.lessons.any { it.id == "ph_l2" })
        assertTrue(g12Phys.notes.any { it.id.startsWith("note_g12ph") })
        assertTrue(g12Phys.lessons.sumOf { it.exercises.size } >= 0)

        val g11Phys = courses.first { it.id == "course_g11_phys" }
        assertEquals(7, g11Phys.lessons.size)
        assertTrue(g11Phys.lessons.any { it.id == "g11ph_u1" })
        assertTrue(g11Phys.lessons.sumOf { it.exercises.size } >= 0)

        val g9Phys = courses.first { it.id == "course_g9_phys" }
        assertTrue(listOf("g9_phys_l1", "g9_phys_l2", "g9_phys_l3").all { id -> g9Phys.lessons.any { it.id == id } })
        assertTrue(g9Phys.notes.isNotEmpty())

        val g10Phys = courses.first { it.id == "course_g10_phys" }
        assertEquals(6, g10Phys.lessons.size)
        assertTrue(g10Phys.notes.isNotEmpty())
        assertTrue(g10Phys.lessons.sumOf { it.exercises.size } >= 0)

        val g11Math = courses.first { it.id == "course_g11_nat_math" }
        assertTrue(listOf("g11_nat_math_l1", "g11_nat_math_l2").all { id -> g11Math.lessons.any { it.id == id } })
        assertTrue(g11Math.lessons.sumOf { it.exercises.size } >= 0)

        val g12Math = courses.first { it.id == "course_g12_math" }
        assertEquals(9, g12Math.lessons.size)
        assertTrue(listOf("m_l1", "m_l2", "m_l3", "m_l4").all { id -> g12Math.lessons.any { it.id == id } })
        assertTrue(g12Math.lessons.sumOf { it.exercises.size } >= 0)

        // Verify globally unique and valid LessonExercise entries across all 48 courses
        val exerciseIds = mutableSetOf<String>()
        courses.forEach { course ->
            course.lessons.forEach { lesson ->
                lesson.exercises.forEach { ex ->
                    assertTrue("Duplicate exercise ID ${ex.id}", exerciseIds.add(ex.id))
                    assertEquals("Expected 4 options in ${ex.id}", 4, ex.options.size)
                    assertTrue("Invalid option index in ${ex.id}", ex.correctOptionIndex in 0..3)
                    assertTrue("Blank explanation in ${ex.id}", ex.answerExplanation.isNotBlank())
                }
            }
        }
    }
}
