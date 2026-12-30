package com.example

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RealGeographyDocumentsTest {

    @Test
    fun geographyCoursesUseAllUploadedNotesAndFlashcards() {
        val courses = SeedTestFixtureLoader.fullCourses.associateBy { it.id }

        val g9 = requireNotNull(courses["course_g9_geo"])
        assertEquals(8, g9.lessons.size)
        assertEquals(16, g9.notes.size)
        assertEquals(400, g9.flashcards.size)
        assertTrue(g9.lessons.first().title.contains("Geological History"))
        assertTrue(g9.lessons.last().title.contains("Geographic Inquiry"))
        g9.lessons.forEach { lesson ->
            assertTrue("Lesson text too short for ${lesson.title}", lesson.lessonText.length > 2000)
        }

        val g11 = requireNotNull(courses["course_g11_soc_geo"])
        assertEquals(8, g11.lessons.size)
        assertTrue(g11.notes.any { it.id.startsWith("note_g11_geo_pdf_") })

        val g12 = requireNotNull(courses["course_g12_soc_geo"])
        assertEquals(5, g12.lessons.size)
        assertTrue(g12.notes.any { it.id == "note_g12_geo_workbook_1" })
        assertTrue(g12.notes.any { it.id == "note_g12_geo_600q_guide" })
    }

    @Test
    fun geographyExamsUseDistinctRealUploadedPapers() {
        val exams = SeedTestFixtureLoader.fullExams.associateBy { it.id }

        val m17 = requireNotNull(exams["exam_g12_model_2017_geo"])
        val m18 = requireNotNull(exams["exam_g12_model_geo"])
        assertEquals(100, m17.questions.size)
        assertEquals(100, m18.questions.size)
        assertNotEquals(
            "2017 and 2018 Geography model exams must not be clones",
            m17.questions.first().prompt,
            m18.questions.first().prompt,
        )
        assertTrue(m17.questions.first().prompt.contains("concept of geography", ignoreCase = true))
        assertTrue(m18.questions.first().prompt.contains("Laurasia", ignoreCase = true))
        assertTrue(m18.questions.any { !it.contextPassage.isNullOrBlank() })

        val e10 = requireNotNull(exams["exam_g12_ent_2010_geo"])
        assertEquals(100, e10.questions.size)
        assertTrue(e10.questions.first().prompt.contains("slope angle", ignoreCase = true))
        assertTrue(e10.questions.first().explanation.contains("EUEE 2010"))

        val e16 = requireNotNull(exams["exam_g12_ent_2016_soc_geo"])
        assertEquals(100, e16.questions.size)
        assertTrue(e16.questions.first().prompt.contains("humus content", ignoreCase = true))
        assertTrue(e16.questions.first().explanation.contains("Luvisols"))

        val midFinalIds = listOf(
            "exam_mid_course_g9_geo",
            "exam_final_course_g9_geo",
            "exam_mid_course_g10_geo",
            "exam_final_course_g10_geo",
            "exam_mid_course_g11_soc_geo",
            "exam_final_course_g11_soc_geo",
            "exam_mid_course_g12_soc_geo",
            "exam_final_course_g12_soc_geo",
        )
        val allMidFinalPrompts = mutableSetOf<String>()
        midFinalIds.forEach { id ->
            val exam = requireNotNull(exams[id])
            val expectedCount = if (id == "exam_final_course_g9_geo" || id == "exam_final_course_g10_geo") 80 else 50
            assertEquals(expectedCount, exam.questions.size)
            exam.questions.forEach { q ->
                val norm = q.prompt.replace(Regex("^\\d+\\.\\s*"), "").trim().lowercase()
                assertTrue("Repeated prompt across Geography Mid/Final exams in $id: $norm", allMidFinalPrompts.add(norm))
                assertTrue("Placeholder prompt leaked in $id", !norm.startsWith("define or explain:"))
            }
        }
    }
}
