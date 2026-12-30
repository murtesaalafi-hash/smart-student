package com.example.ai

import com.example.model.Course

data class BasirahStorageMetrics(
    val sqliteDatabaseBytes: Long,
    val packagedKnowledgeBytes: Long,
    val totalOfflineBytes: Long,
    val generalKnowledgeTopicsCount: Int,
    val englishModulesCount: Int,
    val indexedCourseCount: Int,
    val indexedLessonCount: Int,
    val ftsMode: String,
)

/**
 * Offline repository coordinating local SQLite FTS storage, dynamic course vocabulary extraction,
 * and Basirah's compact embedded English & General Knowledge databases.
 */
object OfflineAIRepository {

    @Volatile
    private var cachedCourseVocab: Set<String> = emptySet()

    @Volatile
    private var cachedVocabCourseCount: Int = -1

    @Volatile
    private var cachedVocabGkCount: Int = -1

    @Volatile
    private var cachedVocabEngCount: Int = -1

    fun getCourseVocabulary(courses: List<Course>): Set<String> {
        val gkList = GeneralKnowledgeBase.entries
        val engList = EnglishKnowledgeBase.englishLessons
        if (courses.size == cachedVocabCourseCount &&
            gkList.size == cachedVocabGkCount &&
            engList.size == cachedVocabEngCount &&
            cachedCourseVocab.isNotEmpty()
        ) {
            return cachedCourseVocab
        }
        val words = hashSetOf<String>()
        for (course in courses) {
            extractLettersInto(course.subject, words)
            extractLettersInto(course.title, words)
            for (lesson in course.lessons) {
                extractLettersInto(lesson.title, words)
                extractLettersInto(lesson.unitTitle, words)
            }
            for (note in course.notes) {
                extractLettersInto(note.title, words)
            }
        }
        for (entry in gkList) {
            extractLettersInto(entry.title, words)
            entry.aliases.forEach { extractLettersInto(it, words) }
        }
        for (eng in engList) {
            extractLettersInto(eng.title, words)
            eng.aliases.forEach { extractLettersInto(it, words) }
        }
        cachedCourseVocab = words
        cachedVocabCourseCount = courses.size
        cachedVocabGkCount = gkList.size
        cachedVocabEngCount = engList.size
        return words
    }

    private fun extractLettersInto(text: String, dest: MutableSet<String>) {
        text.lowercase()
            .split(Regex("[^a-z]+"))
            .forEach { tok ->
                if (tok.length >= 4) dest.add(tok)
            }
    }

    fun measureGeneralKnowledgeBytes(): Long {
        val gkBytes = GeneralKnowledgeBase.entries.sumOf { e ->
            (e.domain.length + e.title.length + e.definition.length + e.explanation.length +
                e.relationships.length + e.quickCheckQuestion.length +
                e.aliases.sumOf { it.length } + e.examples.sumOf { it.length } + e.keyFacts.sumOf { it.length }) * 2L
        }
        val engBytes = EnglishKnowledgeBase.englishLessons.sumOf { l ->
            (l.category.length + l.title.length + l.explanation.length + l.quickTip.length +
                l.aliases.sumOf { it.length } + l.rules.sumOf { it.length } + l.examples.sumOf { it.length }) * 2L
        }
        return gkBytes + engBytes
    }

    fun measureStorageMetrics(indexStore: AiIndexStore): BasirahStorageMetrics {
        val syncStatus = indexStore.getSyncStatus()
        val sqliteBytes = indexStore.measureStorageBytes()
        val knowledgeBytes = measureGeneralKnowledgeBytes()
        return BasirahStorageMetrics(
            sqliteDatabaseBytes = sqliteBytes,
            packagedKnowledgeBytes = knowledgeBytes,
            totalOfflineBytes = sqliteBytes + knowledgeBytes,
            generalKnowledgeTopicsCount = GeneralKnowledgeBase.entries.size,
            englishModulesCount = EnglishKnowledgeBase.englishLessons.size,
            indexedCourseCount = syncStatus.indexedCourseCount,
            indexedLessonCount = syncStatus.indexedLessonCount,
            ftsMode = syncStatus.ftsMode,
        )
    }
}
