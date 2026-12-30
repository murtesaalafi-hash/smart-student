package com.example.data

import com.example.model.ExamQuestion

internal fun normalizeExamPromptKey(prompt: String): String =
    prompt.trim()
        .replace(Regex("^\\d+\\.\\s*"), "")
        .replace(Regex("\\s+"), " ")
        .lowercase()

internal fun selectHistoricalExamQuestions(
    anchored: List<ExamQuestion>,
    pool: List<ExamQuestion>,
    year: Int,
    idPrefix: String,
    targetCount: Int,
): List<ExamQuestion> {
    val chosen = ArrayList<ExamQuestion>(targetCount)
    val seenPrompts = HashSet<String>(targetCount * 2)

    fun tryAdd(q: ExamQuestion) {
        if (chosen.size >= targetCount) return
        val key = normalizeExamPromptKey(q.prompt)
        if (key.isNotBlank() && seenPrompts.add(key)) {
            val number = chosen.size + 1
            val cleanPrompt = q.prompt.trim().replace(Regex("^\\d+\\.\\s*"), "")
            chosen += q.copy(
                id = "${idPrefix}_q$number",
                prompt = "$number. $cleanPrompt",
            )
        }
    }

    anchored.forEach(::tryAdd)
    if (pool.isNotEmpty() && chosen.size < targetCount) {
        val offset = ((year - 1995).coerceAtLeast(0) * 11) % pool.size
        for (i in pool.indices) {
            if (chosen.size >= targetCount) break
            tryAdd(pool[(offset + i) % pool.size])
        }
    }
    return chosen
}
