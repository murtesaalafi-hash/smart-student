package com.example.data

import com.example.model.ExamQuestion

fun createBiologyEntranceExamForYear(year: Int): List<ExamQuestion> {
    val allTagged =
        createHistoricalBiologyPoolPart1() +
            createHistoricalBiologyPoolPart2() +
            createHistoricalBiologyPoolPart3()
    val anchored = allTagged
        .filter { it.sourceYear == year }
        .map { it.question }
    val pool = allTagged.map { it.question }
    return selectHistoricalExamQuestions(
        anchored = anchored,
        pool = pool,
        year = year,
        idPrefix = "ent_${year}_bio",
        targetCount = 100,
    )
}
