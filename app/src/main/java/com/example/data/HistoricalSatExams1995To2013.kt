package com.example.data

import com.example.model.ExamQuestion

fun createSatEntranceExamForYear(year: Int): List<ExamQuestion> {
    val allTagged = createHistoricalSatPoolPart1() + createHistoricalSatPoolPart2()
    val verbalAll = allTagged.filter { !it.isQuantitative }
    val quantAll = allTagged.filter { it.isQuantitative }

    val verbalSelected = selectHistoricalExamQuestions(
        anchored = verbalAll.filter { it.sourceYear == year }.map { it.question },
        pool = verbalAll.map { it.question },
        year = year,
        idPrefix = "ent_${year}_sat_v",
        targetCount = 35,
    )
    val quantSelected = selectHistoricalExamQuestions(
        anchored = quantAll.filter { it.sourceYear == year }.map { it.question },
        pool = quantAll.map { it.question },
        year = year,
        idPrefix = "ent_${year}_sat_q",
        targetCount = 25,
    )

    return (verbalSelected + quantSelected).mapIndexed { idx, q ->
        val number = idx + 1
        val cleanPrompt = q.prompt.trim().replace(Regex("^\\d+\\.\\s*"), "")
        q.copy(
            id = "ent_${year}_sat_q$number",
            prompt = "$number. $cleanPrompt",
        )
    }
}
