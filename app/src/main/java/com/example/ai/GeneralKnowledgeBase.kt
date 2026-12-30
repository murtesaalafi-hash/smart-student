package com.example.ai

data class GeneralKnowledgeEntry(
    val id: String,
    val domain: String,
    val title: String,
    val aliases: List<String>,
    val definition: String,
    val explanation: String,
    val examples: List<String>,
    val relationships: String,
    val keyFacts: List<String>,
    val quickCheckQuestion: String,
)

/**
 * Built-in Offline General Knowledge Database covering 16 core domains:
 * Science, Mathematics, Physics, Chemistry, Biology, Computer Science,
 * Technology, Artificial Intelligence, History, Geography, Economics,
 * Environmental Science, Communication, General Education, Everyday Life, and Language.
 */
object GeneralKnowledgeBase {

    @Volatile
    var entries: List<GeneralKnowledgeEntry> = emptyList()
        private set

    fun replaceEntries(newEntries: List<GeneralKnowledgeEntry>) {
        entries = newEntries
    }

    fun findBestMatch(query: String, detectedSubject: String? = null): Pair<GeneralKnowledgeEntry, Double>? {
        var best: GeneralKnowledgeEntry? = null
        var bestScore = 0.0
        for (entry in entries) {
            val fullText = "${entry.domain} ${entry.definition} ${entry.explanation} ${entry.examples.joinToString(" ")} ${entry.keyFacts.joinToString(" ")}"
            var score = SemanticMatcher.similarity(query, entry.title, fullText, entry.aliases)
            if (detectedSubject != null && entry.domain.equals(detectedSubject, ignoreCase = true)) {
                score += 10.0
            }
            if (score > bestScore) {
                bestScore = score
                best = entry
            }
        }
        return if (best != null && bestScore >= 24.0) best to bestScore else null
    }
}
