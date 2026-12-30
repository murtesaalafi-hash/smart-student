package com.example.data

import com.example.model.ExamQuestion

fun createMathEntranceExamForYear(year: Int): List<ExamQuestion> {
    val allTagged =
        createHistoricalMathPoolPart1() +
            createHistoricalMathPoolPart2() +
            createHistoricalMathPoolPart3()
    val anchored = allTagged
        .filter { it.sourceYear == year }
        .map { it.question }
    val pool = allTagged.map { it.question }
    return selectHistoricalExamQuestions(
        anchored = anchored,
        pool = pool,
        year = year,
        idPrefix = "ent_${year}_math",
        targetCount = 65,
    )
}
