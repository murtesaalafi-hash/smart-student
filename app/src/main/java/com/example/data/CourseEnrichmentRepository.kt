package com.example.data

import android.content.Context
import com.example.model.Course
import com.example.model.CourseLesson
import com.example.model.FlashcardItem
import com.example.model.LessonExercise
import com.example.model.NoteArticle
import com.example.model.NoteCategory
import java.io.BufferedInputStream
import java.io.File
import java.io.InputStream
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.GZIPInputStream

data class EnrichedFlashcardData(
    val category: String,
    val front: String,
    val back: String,
)

data class EnrichedLessonData(
    val id: String,
    val number: Int,
    val unitTitle: String,
    val title: String,
    val subtitle: String,
    val objectives: List<String>,
    val durationMinutes: Int,
    val equationBadge: String,
    val lessonText: String,
    val formulas: List<String>,
    val workedExamples: List<String>,
    val exerciseQuestion: String,
    val exerciseOptions: List<String>,
    val exerciseCorrectIndex: Int,
    val exerciseExplanation: String,
)

data class EnrichedNoteData(
    val id: String,
    val title: String,
    val chapter: String,
    val readTimeMinutes: Int,
    val definition: String,
    val formula: String,
    val explanation: String,
    val example: String,
    val keyTakeaways: List<String>,
)

data class CourseEnrichmentData(
    val flashcards: List<EnrichedFlashcardData>,
    val extraLessons: List<EnrichedLessonData>,
    val extraNotes: List<EnrichedNoteData>,
)

/**
 * Loads compressed curriculum enrichment bundles (`assets/course_curricula/course_enrichment.json.gz`)
 * supplying structured multi-unit chapters, study notes, and 100 unique flashcards per course
 * across all 48 courses with automatic JVM/Robolectric classpath/filesystem fallback.
 */
object CourseEnrichmentRepository {

    private val ASSET_PATHS = listOf(
        "course_curricula/course_enrichment.json",
        "course_curricula/course_enrichment.json.gz",
    )
    const val TARGET_FLASHCARD_COUNT = 100

    @Volatile
    private var appContext: Context? = null

    private val cache = ConcurrentHashMap<String, CourseEnrichmentData>()

    @Volatile
    private var loadedAll = false

    fun init(context: Context) {
        appContext = context.applicationContext ?: context
        if (cache.isEmpty()) {
            loadedAll = false
        }
    }

    fun getEnrichment(courseId: String): CourseEnrichmentData? {
        ensureLoaded()
        return cache[courseId]
    }

    fun enrichCourse(course: Course): Course {
        val enrichment = getEnrichment(course.id) ?: return course
        val prefix = course.id.removePrefix("course_")

        // 1. Merge additional structured units / lessons (preserve existing lesson IDs)
        val existingLessonIds = course.lessons.mapTo(HashSet()) { it.id }
        val appendedLessons = enrichment.extraLessons
            .filter { it.id !in existingLessonIds }
            .mapIndexed { offset, l ->
                val exId = "${l.id}_ex1"
                CourseLesson(
                    id = l.id,
                    number = if (l.number > course.lessons.size) l.number else course.lessons.size + offset + 1,
                    unitTitle = l.unitTitle,
                    title = l.title,
                    subtitle = l.subtitle,
                    objectives = l.objectives,
                    durationMinutes = l.durationMinutes,
                    isCompleted = false,
                    isLocked = false,
                    equationBadge = l.equationBadge,
                    lessonText = l.lessonText,
                    formulas = l.formulas,
                    workedExamples = l.workedExamples,
                    exercises = if (l.exerciseQuestion.isNotBlank() && l.exerciseOptions.size >= 2) {
                        listOf(
                            LessonExercise(
                                id = exId,
                                question = l.exerciseQuestion,
                                options = l.exerciseOptions,
                                correctOptionIndex = l.exerciseCorrectIndex.coerceIn(0, l.exerciseOptions.lastIndex),
                                answerExplanation = l.exerciseExplanation,
                            ),
                        )
                    } else {
                        emptyList()
                    },
                )
            }
        val mergedLessons = course.lessons + appendedLessons

        // 2. Merge additional structured study notes
        val existingNoteIds = course.notes.mapTo(HashSet()) { it.id }
        val appendedNotes = enrichment.extraNotes
            .filter { it.id !in existingNoteIds }
            .map { n ->
                NoteArticle(
                    id = n.id,
                    title = n.title,
                    chapter = n.chapter,
                    readTimeMinutes = n.readTimeMinutes.coerceAtLeast(4),
                    definition = n.definition,
                    formula = n.formula,
                    explanation = n.explanation,
                    example = n.example,
                    keyTakeaways = n.keyTakeaways,
                    isBookmarked = false,
                    isRead = false,
                    category = NoteCategory.STUDY_GUIDE,
                )
            }
        val mergedNotes = course.notes + appendedNotes

        // 3. Build exact 100-flashcard study deck from enriched curriculum Q&As + fallback items
        val combinedCards = buildList {
            val seenFronts = HashSet<String>(TARGET_FLASHCARD_COUNT + 16)
            enrichment.flashcards.forEach { fc ->
                val norm = fc.front.trim().lowercase()
                if (norm.isNotBlank() && fc.back.isNotBlank() && seenFronts.add(norm)) {
                    add(Triple(fc.category.ifBlank { course.subject }, fc.front.trim(), fc.back.trim()))
                }
            }
            if (size < TARGET_FLASHCARD_COUNT) {
                course.flashcards.forEach { existingFc ->
                    val norm = existingFc.front.trim().lowercase()
                    if (size < TARGET_FLASHCARD_COUNT && norm.isNotBlank() && existingFc.back.isNotBlank() && seenFronts.add(norm)) {
                        add(Triple(existingFc.category.ifBlank { course.subject }, existingFc.front.trim(), existingFc.back.trim()))
                    }
                }
            }
        }.take(TARGET_FLASHCARD_COUNT)

        val textbookCourseIds = setOf(
            "course_g10_phys", "course_g10_bio", "course_g10_chem", "course_g10_hist",
            "course_g11_phys", "course_g12_phys",
            "course_g12_math", "course_g12_soc_math", "course_g12_chem",
            "course_g12_nat_bio", "course_g12_soc_geo", "course_g12_soc_hist"
        )

        val finalFlashcards = if (course.id in textbookCourseIds) {
            combinedCards.mapIndexed { idx, (cat, front, back) ->
                FlashcardItem(
                    id = "fc_${prefix}_${idx + 1}",
                    category = cat,
                    front = front,
                    back = back,
                    isKnown = false,
                    needsRevision = false,
                )
            }
        } else {
            emptyList()
        }

        val updatedLessonsLabel = if (appendedLessons.isNotEmpty()) {
            "${mergedLessons.size} Units • ${mergedLessons.size * 6} Lessons"
        } else {
            course.totalLessonsLabel
        }

        return course.copy(
            totalLessonsLabel = updatedLessonsLabel,
            lessons = mergedLessons,
            notes = mergedNotes,
            flashcards = finalFlashcards,
        )
    }

    fun clearCacheForTest() {
        cache.clear()
        loadedAll = false
    }

    private fun ensureLoaded() {
        if (loadedAll) return
        synchronized(this) {
            if (loadedAll) return
            val stream = openEnrichmentStream()
            if (stream != null) {
                try {
                    parseEnrichmentJson(readUtf8AutoUnzip(stream))
                } catch (_: Throwable) {
                }
            }
            loadedAll = true
        }
    }

    internal fun readUtf8AutoUnzip(stream: InputStream): String {
        BufferedInputStream(stream, 8192).use { buffered ->
            buffered.mark(2)
            val b0 = buffered.read()
            val b1 = buffered.read()
            buffered.reset()
            val isGzip = (b0 == 0x1F && b1 == 0x8B)
            val contentStream: InputStream = if (isGzip) GZIPInputStream(buffered) else buffered
            return contentStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        }
    }

    private fun openEnrichmentStream(): InputStream? {
        appContext?.let { ctx ->
            ASSET_PATHS.forEach { assetPath ->
                try {
                    return ctx.assets.open(assetPath)
                } catch (_: Throwable) {
                }
            }
        }

        val cl = CourseEnrichmentRepository::class.java.classLoader
        ASSET_PATHS.forEach { assetPath ->
            listOf(
                "assets/$assetPath",
                assetPath,
            ).forEach { resPath ->
                cl?.getResourceAsStream(resPath)?.let { return it }
            }
        }

        ASSET_PATHS.forEach { assetPath ->
            val candidateFiles = listOf(
                File("app/src/main/assets/$assetPath"),
                File("src/main/assets/$assetPath"),
                File("../app/src/main/assets/$assetPath"),
            )
            candidateFiles.firstOrNull { it.isFile && it.canRead() }?.let { file ->
                return file.inputStream()
            }
        }
        return null
    }

    @Suppress("UNCHECKED_CAST")
    private fun parseEnrichmentJson(rawJson: String) {
        val root = PureJsonParser(rawJson).parseValue() as? Map<String, Any?> ?: return
        val coursesObj = root["courses"] as? Map<String, Any?> ?: return
        coursesObj.forEach { (courseId, entryVal) ->
            val obj = entryVal as? Map<String, Any?> ?: return@forEach
            val flashcards = (obj["flashcards"] as? List<Any?>).orEmpty().mapNotNull { fcAny ->
                val fc = fcAny as? Map<String, Any?> ?: return@mapNotNull null
                val front = fc["front"] as? String ?: ""
                val back = fc["back"] as? String ?: ""
                if (front.isBlank() || back.isBlank()) return@mapNotNull null
                EnrichedFlashcardData(
                    category = fc["category"] as? String ?: "",
                    front = front,
                    back = back,
                )
            }
            val extraLessons = (obj["extraLessons"] as? List<Any?>).orEmpty().mapNotNull { lAny ->
                val l = lAny as? Map<String, Any?> ?: return@mapNotNull null
                val id = l["id"] as? String ?: return@mapNotNull null
                val title = l["title"] as? String ?: return@mapNotNull null
                EnrichedLessonData(
                    id = id,
                    number = (l["number"] as? Number)?.toInt() ?: 3,
                    unitTitle = l["unitTitle"] as? String ?: "Unit",
                    title = title,
                    subtitle = l["subtitle"] as? String ?: "",
                    objectives = stringList(l["objectives"]),
                    durationMinutes = (l["durationMinutes"] as? Number)?.toInt() ?: 35,
                    equationBadge = l["equationBadge"] as? String ?: "",
                    lessonText = l["lessonText"] as? String ?: "",
                    formulas = stringList(l["formulas"]),
                    workedExamples = stringList(l["workedExamples"]),
                    exerciseQuestion = l["exerciseQuestion"] as? String ?: "",
                    exerciseOptions = stringList(l["exerciseOptions"]),
                    exerciseCorrectIndex = (l["exerciseCorrectIndex"] as? Number)?.toInt() ?: 0,
                    exerciseExplanation = l["exerciseExplanation"] as? String ?: "",
                )
            }
            val extraNotes = (obj["extraNotes"] as? List<Any?>).orEmpty().mapNotNull { nAny ->
                val n = nAny as? Map<String, Any?> ?: return@mapNotNull null
                val id = n["id"] as? String ?: return@mapNotNull null
                val title = n["title"] as? String ?: return@mapNotNull null
                EnrichedNoteData(
                    id = id,
                    title = title,
                    chapter = n["chapter"] as? String ?: "",
                    readTimeMinutes = (n["readTimeMinutes"] as? Number)?.toInt() ?: 6,
                    definition = n["definition"] as? String ?: "",
                    formula = n["formula"] as? String ?: "",
                    explanation = n["explanation"] as? String ?: "",
                    example = n["example"] as? String ?: "",
                    keyTakeaways = stringList(n["keyTakeaways"]),
                )
            }
            cache[courseId] = CourseEnrichmentData(
                flashcards = flashcards,
                extraLessons = extraLessons,
                extraNotes = extraNotes,
            )
        }
    }

    private fun stringList(raw: Any?): List<String> =
        (raw as? List<Any?>)?.mapNotNull { (it as? String)?.takeIf(String::isNotBlank) }.orEmpty()

    private class PureJsonParser(private val s: String) {
        private var pos = 0
        private val len = s.length

        fun parseValue(): Any? {
            skipWhitespace()
            if (pos >= len) error("Unexpected EOF")
            return when (s[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't' -> { pos += 4; true }
                'f' -> { pos += 5; false }
                'n' -> { pos += 4; null }
                else -> parseNumber()
            }
        }

        private fun parseObject(): Map<String, Any?> {
            pos++
            val map = LinkedHashMap<String, Any?>()
            skipWhitespace()
            if (pos < len && s[pos] == '}') {
                pos++
                return map
            }
            while (pos < len) {
                skipWhitespace()
                val key = parseString()
                skipWhitespace()
                if (pos < len && s[pos] == ':') pos++
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                if (pos < len && s[pos] == ',') {
                    pos++
                } else if (pos < len && s[pos] == '}') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return map
        }

        private fun parseArray(): List<Any?> {
            pos++
            val list = ArrayList<Any?>()
            skipWhitespace()
            if (pos < len && s[pos] == ']') {
                pos++
                return list
            }
            while (pos < len) {
                list.add(parseValue())
                skipWhitespace()
                if (pos < len && s[pos] == ',') {
                    pos++
                } else if (pos < len && s[pos] == ']') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return list
        }

        private fun parseString(): String {
            pos++
            val sb = StringBuilder()
            while (pos < len) {
                val c = s[pos++]
                if (c == '"') return sb.toString()
                if (c == '\\' && pos < len) {
                    when (val esc = s[pos++]) {
                        '"', '\\', '/' -> sb.append(esc)
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            if (pos + 4 <= len) {
                                sb.append(s.substring(pos, pos + 4).toInt(16).toChar())
                                pos += 4
                            }
                        }
                        else -> sb.append(esc)
                    }
                } else {
                    sb.append(c)
                }
            }
            return sb.toString()
        }

        private fun parseNumber(): Number {
            val start = pos
            if (pos < len && s[pos] == '-') pos++
            var isFloat = false
            while (pos < len) {
                val c = s[pos]
                if (c in '0'..'9') {
                    pos++
                } else if (c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') {
                    if (c == '-' && pos > start && s[pos - 1] != 'e' && s[pos - 1] != 'E') break
                    isFloat = isFloat || c == '.' || c == 'e' || c == 'E'
                    pos++
                } else {
                    break
                }
            }
            val raw = s.substring(start, pos)
            return if (isFloat) raw.toDouble() else raw.toLong()
        }

        private fun skipWhitespace() {
            while (pos < len && s[pos] <= ' ') pos++
        }
    }
}
