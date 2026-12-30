package com.example

import com.example.data.CurriculumMapper
import com.example.data.TextbookBookRepository
import com.example.model.AcademicStream
import com.example.model.GradeLevel
import com.example.model.isAccessibleTo
import com.example.ui.components.courseCoverResId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class TextbookDerivedCoursesTest {

    @Test
    fun `no heavy pdf or hardcoded curriculum asset bundles remain in app bundle`() {
        val candidateDirs = listOf(
            File("src/main/assets/textbooks"),
            File("app/src/main/assets/textbooks"),
            File("src/main/assets/course_books"),
            File("app/src/main/assets/course_books"),
            File("src/main/assets/course_curricula"),
            File("app/src/main/assets/course_curricula"),
        )
        candidateDirs.forEach { dir ->
            val files = dir.listFiles()?.toList().orEmpty()
            assertFalse(
                "Expected hardcoded asset directory to be removed, found: $files",
                dir.exists() && files.isNotEmpty(),
            )
        }
    }

    @Test
    fun `all eleven textbook books load verbatim into TextbookBookRepository from Firestore seed`() {
        TextbookBookRepository.clearCacheForTest()
        SeedTestFixtureLoader.seedKnowledgeBases()
        val expectedSlugs = listOf(
            "biology_g10" to 6,
            "biology_g12" to 5,
            "chemistry_g10" to 6,
            "chemistry_g11" to 6,
            "chemistry_g12" to 6,
            "geography_g10" to 8,
            "geography_g11" to 8,
            "geography_g12" to 5,
            "history_g10" to 9,
            "history_g11" to 9,
            "history_g12" to 9,
            "mathematics_g12" to 9,
            "physics_g10" to 6,
            "physics_g11" to 7,
            "physics_g12" to 8,
        )
        expectedSlugs.forEach { (slug, expectedUnits) ->
            val book = TextbookBookRepository.getBook(slug)
            assertNotNull("Failed to load textbook bundle $slug", book)
            assertEquals("Unexpected unit count in bundle $slug", expectedUnits, book!!.units.size)
            assertTrue("Expected positive totalWords in $slug", book.totalWords > 10_000)
            val summedWords = book.units.sumOf { it.wordCount }
            assertEquals("Word count mismatch in $slug", book.totalWords, summedWords)
            book.units.forEach { unit ->
                assertTrue("Blank fullText in $slug unit ${unit.unitNumber}", unit.fullText.length > 500)
            }
        }
    }

    @Test
    fun `all eight textbook-derived courses contain complete curriculum units notes flashcards and exercises`() {
        val courses = SeedTestFixtureLoader.fullCourses
        assertEquals(50, courses.size)

        val expectedUnitCounts = mapOf(
            "course_g10_bio" to 6,
            "course_g10_chem" to 6,
            "course_g10_geo" to 8,
            "course_g10_hist" to 9,
            "course_g10_phys" to 6,
            "course_g11_nat_chem" to 6,
            "course_g11_soc_geo" to 8,
            "course_g11_hist" to 9,
            "course_g11_phys" to 7,
            "course_g12_phys" to 8,
            "course_g12_chem" to 6,
            "course_g12_nat_bio" to 5,
            "course_g12_math" to 9,
            "course_g12_soc_math" to 9,
            "course_g12_soc_geo" to 5,
            "course_g12_soc_hist" to 9,
        )

        expectedUnitCounts.forEach { (courseId, expectedUnits) ->
            val course = courses.firstOrNull { it.id == courseId }
            assertNotNull("Missing course $courseId", course)
            assertEquals("Unexpected unit count for $courseId", expectedUnits, course!!.lessons.size)
            assertTrue("Missing notes in $courseId", course.notes.isNotEmpty())
            assertTrue("Missing flashcards in $courseId", course.flashcards.isNotEmpty())
            assertTrue("Missing videos in $courseId", course.videos.isNotEmpty())
            course.lessons.forEach { lesson ->
                assertTrue("Blank lesson text in $courseId/${lesson.id}", lesson.lessonText.length >= 40)
                assertTrue("Missing exercises in $courseId/${lesson.id}", lesson.exercises.isNotEmpty())
                lesson.exercises.forEach { ex ->
                    assertTrue(
                        "Invalid option index in $courseId/${lesson.id}/${ex.id}",
                        ex.options.size >= 2 && ex.correctOptionIndex in ex.options.indices,
                    )
                }
            }
        }

        val g11Phys = courses.first { it.id == "course_g11_phys" }
        assertTrue(g11Phys.lessons.any { it.id == "g11ph_l1" && it.title.contains("Momentum", ignoreCase = true) })

        val g12Phys = courses.first { it.id == "course_g12_phys" }
        assertTrue(g12Phys.lessons.any { it.id == "ph_l1" })
        assertTrue(g12Phys.lessons.any { it.id == "ph_l2" })

        val g12Chem = courses.first { it.id == "course_g12_chem" }
        assertTrue(g12Chem.lessons.any { it.id == "ch_l1" })
        assertTrue(g12Chem.lessons.any { it.id == "ch_l2" })

        val g12Math = courses.first { it.id == "course_g12_math" }
        assertTrue(listOf("m_l1", "m_l2", "m_l3", "m_l4").all { id -> g12Math.lessons.any { it.id == id } })
    }

    @Test
    fun `grade and stream isolation still blocks cross-grade and cross-stream courses`() {
        val courses = SeedTestFixtureLoader.fullCourses
        val g12NaturalIds = courses.filter { it.isAccessibleTo(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, false) }.map { it.id }.toSet()
        val g12SocialIds = courses.filter { it.isAccessibleTo(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, false) }.map { it.id }.toSet()

        assertTrue("course_g12_phys" in g12NaturalIds)
        assertTrue("course_g12_chem" in g12NaturalIds)
        assertTrue("course_g12_nat_bio" in g12NaturalIds)
        assertTrue("course_g12_math" in g12NaturalIds)
        assertTrue("course_g12_soc_hist" !in g12NaturalIds)
        assertTrue("course_g10_phys" !in g12NaturalIds)

        assertTrue("course_g12_soc_math" in g12SocialIds)
        assertTrue("course_g12_soc_geo" in g12SocialIds)
        assertTrue("course_g12_soc_hist" in g12SocialIds)
        assertTrue("course_g12_chem" !in g12SocialIds)
        assertTrue("course_g11_phys" !in g12SocialIds)
    }

    @Test
    fun `course chunk split and reassembly preserves all lessons notes flashcards and text losslessly`() {
        val target = SeedTestFixtureLoader.fullCourses.first { it.id == "course_g12_phys" }
        val chunks = CurriculumMapper.courseToContentChunks(target)
        val meta = CurriculumMapper.courseToMetadataMap(target, chunks.size)
        val reassembled = CurriculumMapper.assembleCourse(meta, chunks)

        assertEquals(target.lessons.size, reassembled.lessons.size)
        assertEquals(target.notes.size, reassembled.notes.size)
        assertEquals(target.flashcards.size, reassembled.flashcards.size)
        assertEquals(target.lessons.map { it.lessonText }, reassembled.lessons.map { it.lessonText })
        assertEquals(target.notes.map { it.explanation }, reassembled.notes.map { it.explanation })
    }

    @Test
    fun `five core textbook courses include sub-lessons extra exercises new curriculum notes and cover art for all 48 courses`() {
        val courses = SeedTestFixtureLoader.fullCourses
        assertEquals(50, courses.size)

        courses.forEach { course ->
            val coverId = courseCoverResId(
                grade = course.grade,
                stream = course.stream,
                subject = course.subject,
            )
            assertTrue("Expected custom cover drawable for ${course.id}", coverId != 0)
        }

        // Verify distinct Grade 11 & Grade 12 cover mappings across both streams and Amharic
        assertEquals(R.drawable.cover_g11_nat_agriculture, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Agriculture"))
        assertEquals(R.drawable.cover_g11_amharic, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.GENERAL, "Amharic"))
        assertEquals(R.drawable.cover_g11_nat_biology, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Biology"))
        assertEquals(R.drawable.cover_g11_nat_chemistry, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Chemistry"))
        assertEquals(R.drawable.cover_g11_soc_economics, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "Economics"))
        assertEquals(R.drawable.cover_g11_nat_english, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "English"))
        assertEquals(R.drawable.cover_g11_soc_english, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "English"))
        assertEquals(R.drawable.cover_g11_soc_geography, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "Geography"))
        assertEquals(R.drawable.cover_g11_soc_history, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "History"))
        assertEquals(R.drawable.cover_g11_nat_it, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Information Technology"))
        assertEquals(R.drawable.cover_g11_soc_it, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "Information Technology"))
        assertEquals(R.drawable.cover_g11_nat_mathematics, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Mathematics"))
        assertEquals(R.drawable.cover_g11_soc_mathematics, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.SOCIAL_SCIENCE, "Mathematics"))
        assertEquals(R.drawable.cover_g11_nat_physics, courseCoverResId(GradeLevel.GRADE_11, AcademicStream.NATURAL_SCIENCE, "Physics"))

        assertEquals(R.drawable.cover_g12_nat_agriculture, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Agriculture"))
        assertEquals(R.drawable.cover_g12_amharic, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.GENERAL, "Amharic"))
        assertEquals(R.drawable.cover_g12_nat_biology, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Biology"))
        assertEquals(R.drawable.cover_g12_nat_chemistry, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Chemistry"))
        assertEquals(R.drawable.cover_g12_soc_economics, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "Economics"))
        assertEquals(R.drawable.cover_g12_nat_english, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "English"))
        assertEquals(R.drawable.cover_g12_soc_english, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "English"))
        assertEquals(R.drawable.cover_g12_soc_geography, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "Geography"))
        assertEquals(R.drawable.cover_g12_soc_history, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "History"))
        assertEquals(R.drawable.cover_g12_nat_it, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Information Technology"))
        assertEquals(R.drawable.cover_g12_soc_it, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "Information Technology"))
        assertEquals(R.drawable.cover_g12_nat_mathematics, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Mathematics"))
        assertEquals(R.drawable.cover_g12_soc_mathematics, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.SOCIAL_SCIENCE, "Mathematics"))
        assertEquals(R.drawable.cover_g12_nat_physics, courseCoverResId(GradeLevel.GRADE_12, AcademicStream.NATURAL_SCIENCE, "Physics"))

        val drawableDir = listOf(File("src/main/res/drawable"), File("app/src/main/res/drawable")).first { it.isDirectory }
        val coverFiles = drawableDir.listFiles { _, name -> name.startsWith("cover_") && name.endsWith(".webp") }?.toList().orEmpty()
        assertTrue("Expected cover_*.webp drawables", coverFiles.size >= 52)
        coverFiles.forEach { file ->
            val header = file.inputStream().use { stream ->
                val buf = ByteArray(12)
                val read = stream.read(buf)
                if (read == 12) String(buf, 0, 4) + ":" + String(buf, 8, 4) else ""
            }
            assertEquals("Invalid WEBP header in ${file.name}", "RIFF:WEBP", header)
        }

        val textbookMasterCourseIds = listOf(
            "course_g10_phys",
            "course_g11_nat_chem",
            "course_g11_soc_geo",
            "course_g11_hist",
            "course_g11_phys",
            "course_g12_phys",
            "course_g12_chem",
            "course_g12_soc_hist",
        )
        textbookMasterCourseIds.forEach { cid ->
            val course = courses.first { it.id == cid }
            course.lessons.forEach { lesson ->
                assertEquals(
                    "Expected 3 sub-lessons on $cid/${lesson.id}",
                    3,
                    lesson.subLessons.size,
                )
                assertTrue(
                    "Expected >= 3 exercises on $cid/${lesson.id}",
                    lesson.exercises.size >= 3,
                )
            }
        }

        val g12Phys = courses.first { it.id == "course_g12_phys" }
        val newCurriculumNoteIds = listOf(
            "note_g12ph_unit1_disciplines",
            "note_g12ph_unit2_motion",
            "note_g12ph_unit3_fluids",
            "note_g12ph_unit4_em",
            "note_g12ph_unit5_electronics",
        )
        newCurriculumNoteIds.forEach { nid ->
            val note = g12Phys.notes.firstOrNull { it.id == nid }
            assertNotNull("Missing G12 New Curriculum note $nid", note)
            assertTrue("Expected full detail in $nid", note!!.explanation.length > 1500)
        }
    }
}
