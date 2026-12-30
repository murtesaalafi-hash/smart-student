package com.example

import com.example.data.HardLessonQuizGenerator
import com.example.model.AcademicStream
import com.example.model.Course
import com.example.model.CourseLesson
import com.example.model.GradeLevel
import com.example.model.LessonExercise
import com.example.model.SubjectTheme
import com.example.ui.components.RichStudyBlock
import com.example.ui.components.groupRichStudyBlocks
import com.example.ui.components.parseRichStudyBlocks
import com.example.ui.components.stripMarkdownSigns
import com.example.ui.theme.BrandSmartPalette
import com.example.ui.theme.DarkSmartPalette
import com.example.ui.theme.LightSmartPalette
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class RichStudyContentTest {

    @Test
    fun stripMarkdownSigns_removesHeadingBoldUnderlineAndBackticks_preservesMath() {
        val raw = """
            ### Mathematics Student Textbook – Grade 9
            #### Learning Objectives
            • **Set**: A well-defined collection with `A ∪ B` and `x > 0`.
            • Condition: `Tf > Ti` and `a * b` stay intact.
            #### Core Overview
            Some __bold__ and *italic* text with `n(A ∪ B) = n(A) + n(B) - n(A ∩ B)`.
            ---
            - Dash bullet item
        """.trimIndent()

        val cleaned = stripMarkdownSigns(raw)
        assertFalse("Should not contain ###: $cleaned", cleaned.contains("###"))
        assertFalse("Should not contain ####: $cleaned", cleaned.contains("####"))
        assertFalse("Should not contain **: $cleaned", cleaned.contains("**"))
        assertFalse("Should not contain __: $cleaned", cleaned.contains("__"))
        assertFalse("Should not contain backticks: $cleaned", cleaned.contains("`"))
        assertFalse("Should not contain ---: $cleaned", cleaned.contains("---"))
        assertTrue("Should preserve union symbol", cleaned.contains("A ∪ B"))
        assertTrue("Should preserve math inequality x > 0", cleaned.contains("x > 0"))
        assertTrue("Should preserve math inequality Tf > Ti", cleaned.contains("Tf > Ti"))
        assertTrue("Should preserve multiplication a * b", cleaned.contains("a * b"))
        assertTrue("Should normalize dash bullet to •", cleaned.contains("• Dash bullet item"))
    }

    @Test
    fun parseAndGroupRichStudyBlocks_createsDistinctContainersForMainPointsActivitiesExercisesAndMore() {
        val sample = """
            Unit 1 — Further on Sets
            Set operations, Venn diagrams, cardinality, and De Morgan's laws
            ### Mathematics Student Textbook – Grade 9
            #### Learning Objectives
            • Represent sets using Venn diagrams.
            #### Main Points
            • Sets classify well-defined collections.
            #### Key Concepts & Definitions
            • **Set**: A well-defined collection.
            Activity 1.1: Venn Diagram Exploration
            • Draw two overlapping circles and shade the union.
            Exercise 1.2: Practice Problems
            1. Find A ∪ B for A = {1,2}, B = {2,3}.
            #### Worked Examples
            1. Compute n(A ∪ B) given n(A)=5, n(B)=4, n(A ∩ B)=2.
            #### Exam Tips
            [EXAM ALERT] Watch out for double counting!
        """.trimIndent()

        val blocks = parseRichStudyBlocks(sample, LightSmartPalette)
        val groups = groupRichStudyBlocks(blocks, LightSmartPalette)
        assertTrue("Expected distinct section containers", groups.size >= 7)

        val badgeLabels = groups.mapNotNull { g -> g.heading?.let { g.accent.badgeLabel } }.toSet()
        assertTrue("Expected TEXTBOOK container: $badgeLabels", "TEXTBOOK" in badgeLabels)
        assertTrue("Expected OBJECTIVES container: $badgeLabels", "OBJECTIVES" in badgeLabels)
        assertTrue("Expected MAIN POINTS container: $badgeLabels", "MAIN POINTS" in badgeLabels)
        assertTrue("Expected KEY CONCEPTS container: $badgeLabels", "KEY CONCEPTS" in badgeLabels)
        assertTrue("Expected ACTIVITY container: $badgeLabels", "ACTIVITY" in badgeLabels)
        assertTrue("Expected EXERCISE container: $badgeLabels", "EXERCISE" in badgeLabels)
        assertTrue("Expected EXAMPLE container: $badgeLabels", "EXAMPLE" in badgeLabels)

        val distinctBorders = groups.map { it.accent.borderColor }.toSet()
        assertTrue("Containers should have distinct colored borders, got ${distinctBorders.size}", distinctBorders.size >= 5)

        val darkBlocks = parseRichStudyBlocks(sample, DarkSmartPalette)
        val brandBlocks = parseRichStudyBlocks(sample, BrandSmartPalette)
        assertEquals(blocks.size, darkBlocks.size)
        assertEquals(blocks.size, brandBlocks.size)
    }

    @Test
    fun hardLessonQuizGenerator_alwaysBuildsExactly40UniqueCleanQuizzes() {
        val sampleLesson = CourseLesson(
            id = "g9_math_u1",
            number = 1,
            unitTitle = "Unit 1",
            title = "Further on Sets",
            subtitle = "Set operations and Venn diagrams",
            objectives = listOf(
                "Represent sets using roster, set-builder, and Venn diagram methods.",
                "Apply union, intersection, difference, complement, and symmetric difference.",
                "Solve survey word problems using inclusion-exclusion cardinality formulas.",
            ),
            durationMinutes = 45,
            isCompleted = false,
            isLocked = false,
            equationBadge = "A ∪ B",
            lessonText = """
                #### Key Concepts & Definitions
                • **Set**: A well-defined collection of distinct objects called elements.
                • **Subset**: Every element of set A also belongs to set B.
                • **Universal Set**: The overarching set containing all elements under consideration.
                • **Empty Set**: The unique set containing no elements and having cardinality zero.
                • **Union**: The set containing all elements in A, in B, or in both sets.
                • **Intersection**: The set containing only elements common to both A and B.
                • **Complement**: All elements in the universal set that are not inside A.
            """.trimIndent(),
            formulas = listOf("n(A ∪ B) = n(A) + n(B) - n(A ∩ B)", "(A ∪ B)' = A' ∩ B'"),
            exercises = listOf(
                LessonExercise(
                    id = "orig_1",
                    question = "### If `A = {1,2}` and `B = {2,3}`, what is **A ∩ B**?",
                    options = listOf("{1}", "{2}", "{3}", "{1,2,3}"),
                    correctOptionIndex = 1,
                    answerExplanation = "Only **2** belongs to both sets.",
                ),
            ),
        )
        val sampleCourse = Course(
            id = "course_g9_math",
            title = "Grade 9 Mathematics",
            subject = "Mathematics",
            levelBadge = "Core",
            grade = GradeLevel.GRADE_9,
            description = "Ethiopian New Curriculum Grade 9 Mathematics",
            instructor = "SmartStudent",
            durationText = "40h",
            totalLessonsLabel = "9 Units",
            rating = 4.9,
            progressPercent = 0,
            isEnrolled = true,
            isFavorite = false,
            isDownloaded = true,
            theme = SubjectTheme.MATH,
            overviewSummary = "Complete Grade 9 Mathematics curriculum.",
            lessons = listOf(sampleLesson),
            notes = emptyList(),
            flashcards = emptyList(),
            videos = emptyList(),
            stream = AcademicStream.NATURAL_SCIENCE,
        )

        val quizzes = HardLessonQuizGenerator.build40HardQuizzes(sampleCourse, sampleLesson, emptyList())
        assertEquals("Every lesson must have exactly 40 hard quizzes", 40, quizzes.size)

        val uniquePrompts = quizzes.map { it.question.lowercase() }.toSet()
        assertEquals("All 40 questions must be unique", 40, uniquePrompts.size)

        quizzes.forEach { ex ->
            assertTrue("Each quiz must have 4 options: ${ex.question}", ex.options.size >= 4)
            assertTrue("Correct index out of range", ex.correctOptionIndex in ex.options.indices)
            assertFalse("No raw ### allowed: ${ex.question}", ex.question.contains("###"))
            assertFalse("No raw ** allowed: ${ex.question}", ex.question.contains("**"))
            assertFalse("No raw backtick allowed: ${ex.question}", ex.question.contains("`"))
            assertTrue("Explanation must be non-empty", ex.answerExplanation.isNotBlank())
        }
    }

    @Test
    fun allCourseAndTextbookAssets_stripCleanlyWithZeroRawMarkdownSigns() {
        val assetsRoot = listOf(
            File("src/main/assets/seed_data"),
            File("app/src/main/assets/seed_data"),
        ).firstOrNull { it.isDirectory }
            ?: error("Could not locate seed_data assets folder")

        val sampleFiles = listOf("course_chunks", "textbook_chunks").flatMap { dirName ->
            val dir = File(assetsRoot, dirName)
            assertTrue("$dirName should exist", dir.isDirectory)
            dir.listFiles { f -> f.extension == "json" }?.toList().orEmpty()
        }
        assertTrue("Expected all course & textbook chunk files", sampleFiles.size >= 90)

        val violations = mutableListOf<String>()
        for (file in sampleFiles) {
            val raw = file.readText()
            val mdPattern = Regex("""###\s+|####\s+|\*\*[^*\n"]{1,60}\*\*|`[^`\n"]{1,60}`""")
            for (match in mdPattern.findAll(raw)) {
                val stripped = stripMarkdownSigns(match.value.replace("\\n", "\n"))
                if (stripped.contains("###") || stripped.contains("####") ||
                    stripped.contains("**") || stripped.contains("`")
                ) {
                    violations.add("${file.name}: ${match.value.take(60)} -> ${stripped.take(60)}")
                    if (violations.size >= 5) break
                }
            }
            if (violations.size >= 5) break
        }
        assertTrue("Found unstripped markdown signs: $violations", violations.isEmpty())
    }
}
