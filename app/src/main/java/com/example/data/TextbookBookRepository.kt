package com.example.data

import com.example.model.NoteArticle
import com.example.model.NoteCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class TextbookUnitData(
    val unitNumber: Int,
    val pageStart: Int,
    val pageEnd: Int,
    val wordCount: Int,
    val fullText: String,
    val keyPoints: List<String>,
    val formulas: List<String>,
)

data class TextbookBookData(
    val slug: String,
    val title: String,
    val subject: String,
    val grade: String,
    val totalPages: Int,
    val totalWords: Int,
    val units: List<TextbookUnitData>,
)

/**
 * In-memory reactive store for Firestore-synced and locally-cached verbatim textbook books.
 */
object TextbookBookRepository {

    private val _booksFlow = MutableStateFlow<Map<String, TextbookBookData>>(emptyMap())
    val booksFlow: StateFlow<Map<String, TextbookBookData>> = _booksFlow.asStateFlow()

    fun setBooks(books: Collection<TextbookBookData>) {
        if (books.isEmpty()) return
        val next = _booksFlow.value.toMutableMap()
        books.forEach { book ->
            if (book.slug.isNotBlank()) {
                next[book.slug] = book.copy(units = book.units.sortedBy { it.unitNumber })
            }
        }
        _booksFlow.value = next
    }

    fun upsertBook(book: TextbookBookData) {
        if (book.slug.isBlank()) return
        val next = _booksFlow.value.toMutableMap()
        next[book.slug] = book.copy(units = book.units.sortedBy { it.unitNumber })
        _booksFlow.value = next
    }

    fun getAllBooks(): List<TextbookBookData> = _booksFlow.value.values.toList()

    fun getBook(slug: String): TextbookBookData? = _booksFlow.value[slug]

    fun getUnit(slug: String, unitNumber: Int): TextbookUnitData? =
        getBook(slug)?.units?.firstOrNull { it.unitNumber == unitNumber }

    fun unitFullText(slug: String, unitNumber: Int, fallback: String): String {
        return getUnit(slug, unitNumber)?.fullText?.takeIf { it.isNotBlank() } ?: fallback
    }

    fun unitFormulas(slug: String, unitNumber: Int, fallback: List<String> = emptyList()): List<String> {
        val unit = getUnit(slug, unitNumber)
        return if (unit != null && unit.formulas.isNotEmpty()) unit.formulas else fallback
    }

    fun buildVerbatimUnitNotes(
        slug: String,
        coursePrefix: String,
        chapterLabelPrefix: String,
        unitTitles: List<String>,
    ): List<NoteArticle> {
        val book = getBook(slug) ?: return emptyList()
        val cleanPrefix = chapterLabelPrefix
            .replace(Regex("(?i)\\btextbook\\b"), "")
            .replace(Regex("\\s+"), " ")
            .trim()
        return book.units.map { unit ->
            val unitTitle = unitTitles.getOrNull(unit.unitNumber - 1) ?: "Unit ${unit.unitNumber}"
            val leadSnippet = unit.keyPoints.firstOrNull()
                ?: unit.fullText.lineSequence().firstOrNull { line ->
                    val trimmed = line.trim()
                    trimmed.length > 35 && !trimmed.startsWith("###")
                }?.trim()
                ?: "$cleanPrefix • Unit ${unit.unitNumber}"
            val readMins = (unit.wordCount / 220).coerceAtLeast(4)
            val bodyText = if (unit.fullText.trimStart().startsWith("###")) {
                unit.fullText.trim()
            } else {
                "### Unit ${unit.unitNumber}: $unitTitle\n\n${unit.fullText.trim()}"
            }
            NoteArticle(
                id = "note_${coursePrefix}_book_u${unit.unitNumber}",
                title = "Unit ${unit.unitNumber}: $unitTitle",
                chapter = "$cleanPrefix • Unit ${unit.unitNumber} Study Guide",
                readTimeMinutes = readMins,
                definition = leadSnippet,
                formula = unit.formulas.take(3).joinToString(" | "),
                explanation = bodyText,
                example = unit.keyPoints.getOrNull(1) ?: "",
                keyTakeaways = unit.keyPoints.take(6),
                isBookmarked = false,
                isRead = false,
                category = NoteCategory.STUDY_GUIDE,
            )
        }
    }

    fun clearCacheForTest() {
        _booksFlow.value = emptyMap()
    }
}
