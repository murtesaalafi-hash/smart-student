package com.example.data

import com.example.model.ExamQuestion

fun createGeographyEntranceExamForYear(year: Int): List<ExamQuestion> {
    val allTagged =
        createHistoricalGeographyPoolPart1() +
            createHistoricalGeographyPoolPart2() +
            createHistoricalGeographyPoolPart3()
    val anchored = allTagged
        .filter { it.sourceYear == year }
        .map { it.question }
    val pool = allTagged.map { it.question }
    return selectHistoricalExamQuestions(
        anchored = anchored,
        pool = pool,
        year = year,
        idPrefix = "ent_${year}_geo",
        targetCount = 100,
    )
}
