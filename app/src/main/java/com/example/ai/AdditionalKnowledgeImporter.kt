package com.example.ai

import com.example.model.AdditionalKnowledgeItem
import com.example.model.GradeLevel
import org.json.JSONArray
import org.json.JSONObject

data class KnowledgeImportResult(
    val importedItems: List<AdditionalKnowledgeItem>,
    val errors: List<String>,
)

/**
 * Validates and imports Admin Additional AI Knowledge from:
 * 1) JSON array matching knowledge_record.schema.json or admin DTO
 * 2) Single JSON object
 * 3) JSONL (newline-delimited JSON objects)
 * 4) Structured plain-text documents
 */
object AdditionalKnowledgeImporter {

    fun parseAndValidate(
        rawText: String,
        defaultGrade: GradeLevel = GradeLevel.GRADE_12,
        defaultSubject: String = "General",
    ): KnowledgeImportResult {
        val trimmed = rawText.trim()
        if (trimmed.isBlank()) {
            return KnowledgeImportResult(emptyList(), listOf("Import content is empty."))
        }

        val items = mutableListOf<AdditionalKnowledgeItem>()
        val errors = mutableListOf<String>()

        when {
            trimmed.startsWith("[") -> {
                try {
                    val arr = JSONArray(trimmed)
                    for (i in 0 until arr.length()) {
                        val obj = arr.optJSONObject(i)
                        if (obj == null) {
                            errors.add("Item #${i + 1} is not a valid JSON object.")
                        } else {
                            parseJsonObject(obj, i + 1, defaultGrade, defaultSubject, items, errors)
                        }
                    }
                } catch (e: Exception) {
                    errors.add("Invalid JSON array syntax: ${e.message}")
                }
            }
            trimmed.startsWith("{") -> {
                // Check single JSON object vs JSONL lines
                val singleParsed = runCatching { JSONObject(trimmed) }.getOrNull()
                if (singleParsed != null) {
                    parseJsonObject(singleParsed, 1, defaultGrade, defaultSubject, items, errors)
                } else {
                    val lines = trimmed.lines().map { it.trim() }.filter { it.isNotBlank() }
                    lines.forEachIndexed { idx, line ->
                        try {
                            val obj = JSONObject(line)
                            parseJsonObject(obj, idx + 1, defaultGrade, defaultSubject, items, errors)
                        } catch (e: Exception) {
                            errors.add("Line ${idx + 1}: invalid JSONL record (${e.message}).")
                        }
                    }
                }
            }
            else -> {
                parseStructuredPlainText(trimmed, defaultGrade, defaultSubject, items, errors)
            }
        }

        return KnowledgeImportResult(items, errors)
    }

    private fun parseJsonObject(
        obj: JSONObject,
        index: Int,
        defaultGrade: GradeLevel,
        defaultSubject: String,
        outItems: MutableList<AdditionalKnowledgeItem>,
        errors: MutableList<String>,
    ) {
        val id = obj.optString("id").ifBlank { "ak_${System.currentTimeMillis()}_$index" }
        val gradeInt = obj.optInt("grade", -1)
        val grade = when {
            gradeInt in 9..12 -> GradeLevel.fromNumber(gradeInt)
            obj.has("grade") && obj.opt("grade") is String -> {
                val gStr = obj.optString("grade")
                val digits = gStr.filter { it.isDigit() }.toIntOrNull()
                if (digits != null && digits in 9..12) GradeLevel.fromNumber(digits) else {
                    errors.add("Record #$index ($id): grade must be 9, 10, 11, or 12.")
                    return
                }
            }
            else -> defaultGrade
        }

        val subject = obj.optString("subject").ifBlank { defaultSubject }.trim()
        val topic = obj.optString("topic").ifBlank { obj.optString("title") }.trim()
        val title = obj.optString("title").ifBlank { topic }.trim()
        val content = obj.optString("explanation").ifBlank { obj.optString("content") }.trim()

        if (title.isBlank() || content.isBlank()) {
            errors.add("Record #$index ($id): missing required 'topic'/'title' or 'explanation'/'content'.")
            return
        }

        val keyPoints = obj.optString("key_points").ifBlank { obj.optString("keyPoints") }.trim()
        val formulaOrExample = obj.optString("example_or_formula")
            .ifBlank { obj.optString("exampleOrFormula") }
            .trim()

        val kwArray = obj.optJSONArray("tags") ?: obj.optJSONArray("keywords")
        val keywords = buildList {
            if (kwArray != null) {
                for (i in 0 until kwArray.length()) {
                    val tag = kwArray.optString(i).trim()
                    if (tag.isNotBlank()) add(tag)
                }
            } else {
                obj.optString("keywords").split(",").map { it.trim() }.filter { it.isNotBlank() }.forEach(::add)
            }
        }

        val sourceType = obj.optString("content_type")
            .ifBlank { obj.optString("sourceTypeLabel") }
            .ifBlank { "Additional Reference" }
        val lang = obj.optString("language").ifBlank { "en" }
        val now = System.currentTimeMillis()

        outItems.add(
            AdditionalKnowledgeItem(
                id = id,
                title = title,
                grade = grade,
                subject = subject,
                topic = topic,
                content = content,
                keyPoints = keyPoints,
                exampleOrFormula = formulaOrExample,
                keywords = keywords,
                sourceTypeLabel = sourceType,
                languageCode = lang,
                createdAtMillis = now,
                updatedAtMillis = now,
            ),
        )
    }

    private fun parseStructuredPlainText(
        raw: String,
        defaultGrade: GradeLevel,
        defaultSubject: String,
        outItems: MutableList<AdditionalKnowledgeItem>,
        errors: MutableList<String>,
    ) {
        val sections = raw.split(Regex("(?m)^---+$")).map { it.trim() }.filter { it.isNotBlank() }
        if (sections.isEmpty()) {
            errors.add("No readable text sections found.")
            return
        }

        val now = System.currentTimeMillis()
        sections.forEachIndexed { idx, block ->
            var title = ""
            var topic = ""
            var subject = defaultSubject
            var grade = defaultGrade
            var formula = ""
            val keywords = mutableListOf<String>()
            val bodyLines = mutableListOf<String>()

            block.lines().forEach { line ->
                val trimmed = line.trim()
                when {
                    trimmed.startsWith("Title:", ignoreCase = true) -> {
                        title = trimmed.substringAfter(":").trim()
                    }
                    trimmed.startsWith("Topic:", ignoreCase = true) -> {
                        topic = trimmed.substringAfter(":").trim()
                    }
                    trimmed.startsWith("Subject:", ignoreCase = true) -> {
                        subject = trimmed.substringAfter(":").trim().ifBlank { defaultSubject }
                    }
                    trimmed.startsWith("Grade:", ignoreCase = true) -> {
                        val digits = trimmed.substringAfter(":").filter { it.isDigit() }.toIntOrNull()
                        if (digits != null && digits in 9..12) grade = GradeLevel.fromNumber(digits)
                    }
                    trimmed.startsWith("Formula:", ignoreCase = true) -> {
                        formula = trimmed.substringAfter(":").trim()
                    }
                    trimmed.startsWith("Keywords:", ignoreCase = true) -> {
                        trimmed.substringAfter(":").split(",").map { it.trim() }.filter { it.isNotBlank() }.forEach(keywords::add)
                    }
                    trimmed.startsWith("Content:", ignoreCase = true) -> {
                        val inline = trimmed.substringAfter(":").trim()
                        if (inline.isNotBlank()) bodyLines.add(inline)
                    }
                    trimmed.isNotBlank() -> bodyLines.add(trimmed)
                }
            }

            val finalContent = bodyLines.joinToString("\n").trim()
            val finalTitle = title.ifBlank { topic }.ifBlank { finalContent.lineSequence().firstOrNull()?.take(48) ?: "" }
            val finalTopic = topic.ifBlank { finalTitle }

            if (finalTitle.isBlank() || finalContent.isBlank()) {
                errors.add("Text block #${idx + 1} needs content to import.")
            } else {
                outItems.add(
                    AdditionalKnowledgeItem(
                        id = "ak_txt_${now}_$idx",
                        title = finalTitle,
                        grade = grade,
                        subject = subject,
                        topic = finalTopic,
                        content = finalContent,
                        exampleOrFormula = formula,
                        keywords = keywords,
                        sourceTypeLabel = "Text Document",
                        createdAtMillis = now,
                        updatedAtMillis = now,
                    ),
                )
            }
        }
    }
}
