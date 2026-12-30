package com.example

import com.example.data.CurriculumMapper
import com.example.model.ENTRANCE_EXAM_YEARS
import com.example.model.ExamType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EntranceExamCoverageTest {

    private fun normalizePrompt(prompt: String): String =
        prompt.trim()
            .replace(Regex("^\\d+\\.\\s*"), "")
            .replace(Regex("\\s+"), " ")
            .lowercase()

    @Test
    fun allYears1995To2017AndModelExamsMeetSubjectTargets() {
        val exams = SeedTestFixtureLoader.fullExams

        val entranceTargets = mapOf(
            "Physics" to 60,
            "Biology" to 100,
            "History" to 100,
            "Geography" to 100,
            "SAT" to 60,
            "Mathematics" to 65,
        )

        (1995..2017).forEach { year ->
            entranceTargets.forEach { (subject, targetCount) ->
                val matches = exams.filter {
                    it.examType == ExamType.ENTRANCE &&
                        it.examYear == year &&
                        it.subject.equals(subject, ignoreCase = true)
                }
                assertTrue(
                    "Missing entrance exam for $year $subject",
                    matches.isNotEmpty(),
                )
                matches.forEach { exam ->
                    assertEquals(
                        "Question count mismatch for ${exam.id} ($year $subject ${exam.stream})",
                        targetCount,
                        exam.questions.size,
                    )
                }
            }
        }

        (2014..2017).forEach { year ->
            val chemMatches = exams.filter {
                it.examType == ExamType.ENTRANCE && it.examYear == year && it.subject.equals("Chemistry", ignoreCase = true)
            }
            assertTrue("Missing $year Chemistry", chemMatches.isNotEmpty())
            chemMatches.forEach { assertEquals("Chem count for ${it.id}", 85, it.questions.size) }

            val engMatches = exams.filter {
                it.examType == ExamType.ENTRANCE && it.examYear == year && it.subject.equals("English", ignoreCase = true)
            }
            assertTrue("Missing $year English", engMatches.isNotEmpty())
            engMatches.forEach { assertEquals("Eng count for ${it.id}", 120, it.questions.size) }
        }

        val modelTargets2017 = mapOf(
            "Physics" to 60,
            "Biology" to 100,
            "Chemistry" to 85,
            "History" to 100,
            "Geography" to 100,
            "SAT" to 60,
            "Mathematics" to 65,
            "English" to 120,
        )
        val modelTargets2018 = mapOf(
            "Physics" to 60,
            "Biology" to 100,
            "Chemistry" to 80,
            "History" to 100,
            "Geography" to 100,
            "SAT" to 62,
            "Mathematics" to 60,
            "English" to 100,
            "Economics" to 100,
        )
        listOf(2017 to modelTargets2017, 2018 to modelTargets2018).forEach { (year, targets) ->
            targets.forEach { (subject, targetCount) ->
                val models = exams.filter {
                    it.examType == ExamType.MODEL &&
                        it.examYear == year &&
                        it.subject.equals(subject, ignoreCase = true)
                }
                assertTrue("Missing $year MODEL exam for $subject", models.isNotEmpty())
                models.forEach { exam ->
                    assertEquals("MODEL count mismatch for ${exam.id}", targetCount, exam.questions.size)
                }
            }
        }
    }

    @Test
    fun allEntranceAndModelQuestionsAreValidAndNonDuplicate() {
        val allExams = SeedTestFixtureLoader.fullExams
        val exams = allExams
            .filter { it.examType == ExamType.ENTRANCE || it.examType == ExamType.MODEL }

        val examIds = exams.map { it.id }
        assertEquals("Duplicate ExamItem IDs found", examIds.size, examIds.distinct().size)

        val issues = mutableListOf<String>()
        exams.forEach { exam ->
            val questionIds = HashSet<String>()
            val prompts = HashSet<String>()
            exam.questions.forEach { q ->
                if (q.prompt.isBlank()) issues += "Empty prompt in ${exam.id} / ${q.id}"
                if (q.prompt.contains("EUEE History)")) issues += "Synthetic placeholder in ${exam.id} / ${q.id}"
                if (q.options.size < 2) issues += "Too few options in ${exam.id} / ${q.id}"
                if (q.correctOptionIndex !in q.options.indices) issues += "Invalid index in ${exam.id} / ${q.id}"
                if (!questionIds.add(q.id)) issues += "Duplicate id ${q.id} in ${exam.id}"
                val norm = normalizePrompt(q.prompt) + " || " + q.options.joinToString("|") { it.trim().lowercase() }
                if (!prompts.add(norm)) issues += "Duplicate question in ${exam.id} (${q.id}): ${q.prompt.take(70)}"
            }
        }
        assertTrue("Found ${issues.size} validation issues:\n${issues.take(25).joinToString("\n")}", issues.isEmpty())

        // Verify Firestore chunk round-trip loses zero questions or characters
        allExams.take(20).forEach { exam ->
            val chunks = CurriculumMapper.examToQuestionChunks(exam)
            val meta = CurriculumMapper.examToMetadataMap(exam, chunks.size)
            val reassembled = CurriculumMapper.assembleExam(meta, chunks)
            assertEquals(exam.questions.size, reassembled.questions.size)
            assertEquals(exam.questions.map { it.prompt }, reassembled.questions.map { it.prompt })
        }
    }
}
