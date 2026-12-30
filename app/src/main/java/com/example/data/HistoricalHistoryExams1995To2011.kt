package com.example.data

import com.example.model.ExamQuestion

fun createHistoryExamForYear(year: Int): List<ExamQuestion> {
    val allTagged =
        createHistoricalHistoryPoolPart1() +
            createHistoricalHistoryPoolPart2() +
            createHistoricalHistoryPoolPart3()
    val anchored = allTagged
        .filter { it.sourceYear == year }
        .map { it.question }
    val pool = allTagged.map { it.question }
    return selectHistoricalExamQuestions(
        anchored = anchored,
        pool = pool,
        year = year,
        idPrefix = "hist_$year",
        targetCount = 100,
    )
}
