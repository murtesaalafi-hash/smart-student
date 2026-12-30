package com.example.data

import com.example.model.ExamQuestion

fun createPhysicsEntranceExamForYear(year: Int): List<ExamQuestion> {
    val allTagged =
        createHistoricalPhysicsPoolPart1() +
            createHistoricalPhysicsPoolPart2()
    val anchored = allTagged
        .filter { it.sourceYear == year }
        .map { it.question }
    val pool = allTagged.map { it.question }
    return selectHistoricalExamQuestions(
        anchored = anchored,
        pool = pool,
        year = year,
        idPrefix = "ent_${year}_phys",
        targetCount = 60,
    )
}
