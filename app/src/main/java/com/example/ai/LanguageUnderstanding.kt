package com.example.ai

import com.example.model.AiIntent
import com.example.model.GradeLevel
import kotlin.math.abs
import kotlin.math.min

enum class ResponseDepth {
    SHORT,
    MEDIUM,
    DETAILED,
}

enum class PracticeQuestionType {
    MIXED,
    MULTIPLE_CHOICE,
    TRUE_FALSE,
    SHORT_ANSWER,
    FLASHCARDS,
}

enum class ConversationSubIntent {
    NONE,
    GREETING_HELLO,
    GREETING_MORNING,
    GREETING_AFTERNOON,
    GREETING_EVENING,
    GREETING_HOW_ARE_YOU,
    GREETING_NICE_TO_MEET,
    PERSONAL_NAME,
    PERSONAL_WHO_ARE_YOU,
    PERSONAL_WHERE_FROM,
    PERSONAL_CREATOR,
    PERSONAL_WHAT_CAN_YOU_DO,
    PERSONAL_ARE_YOU_AI,
    PERSONAL_CAN_WE_TALK,
    SOCIAL_THANKS,
    SOCIAL_WELCOME,
    SOCIAL_SORRY,
    SOCIAL_NO_PROBLEM,
    SOCIAL_EXCUSE_ME,
    SOCIAL_CONGRATS,
    SOCIAL_GOOD_LUCK,
    SOCIAL_PRAISE,
    EMOTION_HAPPY,
    EMOTION_SAD,
    EMOTION_CONFUSED,
    EMOTION_TIRED,
    EMOTION_BORED,
    EMOTION_EXAM_WORRY,
    EMOTION_DONT_UNDERSTAND,
    EMOTION_MOTIVATED,
    EVERYDAY_TIME,
    EVERYDAY_DATE,
    EVERYDAY_WHAT_HAPPENING,
    EVERYDAY_INTERESTING_FACT,
    EVERYDAY_CAN_YOU_HELP,
    EVERYDAY_JOKE,
    EVERYDAY_ADVICE,
    FAREWELL,
}

data class LanguageAnalysis(
    val rawText: String,
    val normalizedText: String,
    val correctedText: String,
    val tokens: List<String>,
    val contentTokens: List<String>,
    val intent: AiIntent,
    val conversationSubIntent: ConversationSubIntent,
    val depth: ResponseDepth,
    val practiceType: PracticeQuestionType,
    val detectedGrade: GradeLevel?,
    val detectedSubject: String?,
    val isFollowUp: Boolean,
    val isPureConversational: Boolean,
    val looksLikeMath: Boolean,
)

/**
 * English Language Understanding Engine:
 * - Normalizes contractions, informal phrasing, and common SMS abbreviations.
 * - Performs guarded Damerau-Levenshtein spelling correction on lowercase natural words.
 * - Extracts student grade/subject entities and desired explanation depth.
 * - Classifies conversational, follow-up, mathematical, English-coaching, and academic intents.
 */
object LanguageUnderstanding {

    private val informalReplacements: List<Pair<Regex, String>> = listOf(
        Regex("\\bwhat'?s\\b") to "what is",
        Regex("\\bwho'?s\\b") to "who is",
        Regex("\\bwhere'?s\\b") to "where is",
        Regex("\\bhow'?s\\b") to "how is",
        Regex("\\bit'?s\\b") to "it is",
        Regex("\\bthat'?s\\b") to "that is",
        Regex("\\bi'?m\\b") to "i am",
        Regex("\\byou'?re\\b") to "you are",
        Regex("\\bwe'?re\\b") to "we are",
        Regex("\\bthey'?re\\b") to "they are",
        Regex("\\bdon'?t\\b") to "do not",
        Regex("\\bdoesn'?t\\b") to "does not",
        Regex("\\bdidn'?t\\b") to "did not",
        Regex("\\bcan'?t\\b") to "cannot",
        Regex("\\bwon'?t\\b") to "will not",
        Regex("\\bisn'?t\\b") to "is not",
        Regex("\\baren'?t\\b") to "are not",
        Regex("\\br\\s+u\\b") to "are you",
        Regex("\\bhru\\b") to "how are you",
        Regex("\\bwyd\\b") to "what are you doing",
        Regex("\\bwhats\\s+up\\b|\\bwhat\\s+is\\s+up\\b|\\bsup\\b") to "how is your day",
        Regex("\\bu\\b") to "you",
        Regex("\\bur\\b") to "your",
        Regex("\\br\\b") to "are",
        Regex("\\bwanna\\b") to "want to",
        Regex("\\bgonna\\b") to "going to",
        Regex("\\bgotta\\b") to "have to",
        Regex("\\bidk\\b") to "i do not know",
        Regex("\\bthx\\b|\\bthanx\\b|\\bty\\b|\\btq\\b") to "thank you",
        Regex("\\bpls\\b|\\bplz\\b") to "please",
        Regex("\\bsry\\b") to "sorry",
        Regex("\\bnp\\b") to "no problem",
        Regex("\\bgd\\s+mrng\\b|\\bgm\\b") to "good morning",
        Regex("\\bga\\b") to "good afternoon",
        Regex("\\bge\\b") to "good evening",
        Regex("\\bgn\\b") to "good night",
        Regex("\\bcya\\b|\\bbai\\b|\\bbyee+\\b") to "goodbye",
        Regex("\\bwat\\b|\\bwht\\b") to "what",
        Regex("\\bhw\\b") to "how",
        Regex("\\bbtw\\b") to "by the way",
        Regex("\\bbcoz\\b|\\bcuz\\b") to "because",
        Regex("\\bdef\\b") to "define",
        Regex("\\bexpln\\b|\\bxplain\\b") to "explain",
        Regex("\\bques\\b|\\bqn\\b") to "question",
        Regex("\\bvocabs?\\b") to "vocabulary",
        Regex("\\bgrammer\\b") to "grammar",
        Regex("\\bphtosynthesis\\b|\\bphotosinthesis\\b|\\bphotosyntesis\\b") to "photosynthesis",
        Regex("\\bartifical\\b") to "artificial",
        Regex("\\binteligence\\b|\\bintelligance\\b") to "intelligence",
        Regex("\\bnewton'?s\\b|\\bnewtons\\b") to "newton",
        Regex("\\bmomentum\\b") to "momentum",
        Regex("\\bhelo+\\b|\\bhii+\\b") to "hello",
    )

    private val coreVocabulary: Set<String> = setOf(
        "hello", "morning", "afternoon", "evening", "goodbye", "thanks", "thank", "welcome",
        "sorry", "please", "excuse", "congratulations", "luck", "happy", "sad", "confused",
        "tired", "bored", "worried", "understand", "motivated", "interesting", "advice", "joke",
        "basirah", "name", "created", "creator", "explain", "example", "examples", "another",
        "again", "simply", "simple", "detail", "detailed", "short", "briefly", "summarize",
        "summary", "notes", "formula", "formulas", "equation", "equations", "practice",
        "question", "questions", "multiple", "choice", "true", "false", "flashcard", "flashcards",
        "study", "today", "plan", "schedule", "exam", "exams", "revision", "prepare",
        "mathematics", "math", "algebra", "geometry", "trigonometry", "calculus", "quadratic",
        "linear", "matrix", "matrices", "vector", "vectors", "probability", "statistics",
        "physics", "newton", "inertia", "force", "motion", "velocity", "acceleration", "momentum",
        "impulse", "energy", "kinetic", "potential", "work", "power", "gravity", "thermodynamics",
        "electricity", "magnetism", "circuit", "optics", "wave", "waves", "quantum", "relativity",
        "chemistry", "atom", "atomic", "molecule", "bonding", "periodic", "reaction", "equilibrium",
        "acid", "acids", "base", "bases", "stoichiometry", "mole", "oxidation", "organic",
        "biology", "photosynthesis", "respiration", "chlorophyll", "chloroplast", "cellular", "cell",
        "mitosis", "meiosis", "genetics", "enzyme", "enzymes", "ecology", "evolution", "homeostasis",
        "computer", "science", "programming", "algorithm", "algorithms", "database", "network",
        "networking", "software", "hardware", "internet", "technology", "artificial", "intelligence",
        "machine", "learning", "neural", "history", "ethiopia", "ethiopian", "aksum", "zagwe",
        "gadaa", "vienna", "renaissance", "industrial", "revolution", "geography", "climate",
        "tectonic", "tectonics", "rift", "valley", "continent", "population", "hydrology",
        "economics", "demand", "supply", "inflation", "elasticity", "opportunity", "cost", "market",
        "environment", "environmental", "greenhouse", "biodiversity", "ecosystem", "conservation",
        "agriculture", "soil", "irrigation", "citizenship", "constitution", "democracy", "rights",
        "english", "grammar", "vocabulary", "synonym", "synonyms", "antonym", "antonyms",
        "idiom", "idioms", "sentence", "tense", "tenses", "noun", "verb", "adjective", "adverb",
        "pronoun", "preposition", "passive", "active", "essay", "writing", "reading",
        "comprehension", "communication", "punctuation", "nutrition", "health", "fitness",
        "first", "aid", "finance", "budget", "memory", "spaced", "repetition", "pomodoro",
    )

    private val subjectKeywords: List<Pair<String, String>> = listOf(
        "mathematics" to "Mathematics",
        "maths" to "Mathematics",
        "math" to "Mathematics",
        "algebra" to "Mathematics",
        "geometry" to "Mathematics",
        "calculus" to "Mathematics",
        "trigonometry" to "Mathematics",
        "physics" to "Physics",
        "chemistry" to "Chemistry",
        "biology" to "Biology",
        "english" to "English",
        "grammar" to "English",
        "vocabulary" to "English",
        "history" to "History",
        "geography" to "Geography",
        "economics" to "Economics",
        "agriculture" to "Agriculture",
        "citizenship" to "Citizenship Education",
        "civics" to "Citizenship Education",
        "information technology" to "Information Technology",
        "ict" to "Information Technology",
        "computer science" to "Computer Science",
        "artificial intelligence" to "Artificial Intelligence",
        "health" to "Health and Physical Education",
    )

    fun analyze(
        rawInput: String,
        extraVocabulary: Set<String> = emptySet(),
    ): LanguageAnalysis {
        val trimmed = rawInput.trim()
        val normalized = normalizeInformalEnglish(trimmed)
        val corrected = correctSpelling(trimmed, normalized, extraVocabulary)
        val tokens = corrected.split(Regex("\\s+")).filter { it.isNotBlank() }
        val contentTokens = tokenizeSearchTerms(corrected)

        val depth = detectDepth(corrected)
        val practiceType = detectPracticeType(corrected)
        val grade = detectGrade(corrected)
        val subject = detectSubject(corrected)
        val looksLikeMath = isMathLikeQuery(trimmed, normalized)
        val convSub = if (!looksLikeMath) classifyConversation(corrected, rawInput) else ConversationSubIntent.NONE
        val isFollowUp = detectFollowUp(corrected, contentTokens)
        val intent = classifyIntent(corrected, convSub, looksLikeMath, isFollowUp, practiceType)

        val isPureConv = convSub != ConversationSubIntent.NONE &&
            !looksLikeMath &&
            subject == null &&
            intent in setOf(
                AiIntent.GREETING,
                AiIntent.PERSONAL_IDENTITY,
                AiIntent.SOCIAL_COURTESY,
                AiIntent.EMOTIONAL_SUPPORT,
                AiIntent.EVERYDAY_CHAT,
                AiIntent.FAREWELL,
            )

        return LanguageAnalysis(
            rawText = trimmed,
            normalizedText = normalized,
            correctedText = corrected,
            tokens = tokens,
            contentTokens = contentTokens,
            intent = intent,
            conversationSubIntent = convSub,
            depth = depth,
            practiceType = practiceType,
            detectedGrade = grade,
            detectedSubject = subject,
            isFollowUp = isFollowUp,
            isPureConversational = isPureConv,
            looksLikeMath = looksLikeMath,
        )
    }

    fun normalizeInformalEnglish(raw: String): String {
        var s = raw.lowercase()
            .replace("’", "'")
            .replace("‘", "'")
            .replace("“", "\"")
            .replace("”", "\"")
            .trim()
        for ((pattern, replacement) in informalReplacements) {
            s = s.replace(pattern, replacement)
        }
        return s.replace(Regex("\\s+"), " ").trim()
    }

    private fun correctSpelling(
        rawOriginal: String,
        normalized: String,
        extraVocabulary: Set<String>,
    ): String {
        // Preserve exact tokens that contain digits or intentional CamelCase identifiers (e.g. XyloQuantumZebra999)
        val rawTokens = rawOriginal.split(Regex("\\s+")).filter { it.isNotBlank() }.toSet()
        val hasSpecialToken = rawTokens.any { tok ->
            tok.any { it.isDigit() } ||
                tok.count { it.isUpperCase() } >= 2
        }
        if (hasSpecialToken) return normalized

        val vocab = if (extraVocabulary.isEmpty()) coreVocabulary else coreVocabulary + extraVocabulary
        val words = normalized.split(" ")
        return words.joinToString(" ") { rawWord ->
            val word = rawWord.trimEnd('?', '!', '.', ',', ';', ':')
            val punct = rawWord.substring(word.length)
            if (word.length < 4 || word in vocab || !word.all { it.isLetter() }) {
                rawWord
            } else {
                val best = findClosestWord(word, vocab)
                if (best != null) best + punct else rawWord
            }
        }
    }

    private fun findClosestWord(word: String, vocab: Set<String>): String? {
        val maxDist = if (word.length <= 5) 1 else 2
        var bestWord: String? = null
        var bestDist = maxDist + 1
        for (candidate in vocab) {
            if (candidate[0] != word[0]) continue
            if (abs(candidate.length - word.length) > maxDist) continue
            val d = damerauLevenshtein(word, candidate)
            if (d in 1..maxDist && d < bestDist) {
                bestDist = d
                bestWord = candidate
                if (d == 1) break
            }
        }
        return bestWord
    }

    private fun damerauLevenshtein(a: String, b: String): Int {
        val m = a.length
        val n = b.length
        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in 0..m) dp[i][0] = i
        for (j in 0..n) dp[0][j] = j
        for (i in 1..m) {
            for (j in 1..n) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                var value = min(min(dp[i - 1][j] + 1, dp[i][j - 1] + 1), dp[i - 1][j - 1] + cost)
                if (i > 1 && j > 1 && a[i - 1] == b[j - 2] && a[i - 2] == b[j - 1]) {
                    value = min(value, dp[i - 2][j - 2] + cost)
                }
                dp[i][j] = value
            }
        }
        return dp[m][n]
    }

    private fun detectDepth(text: String): ResponseDepth {
        val q = text.lowercase()
        return when {
            Regex("\\b(brief|briefly|short|shortly|quick|concise|tldr|one sentence)\\b").containsMatchIn(q) -> ResponseDepth.SHORT
            Regex("\\b(detail|detailed|in depth|deeply|more|thorough|everything|elaborate|again|expand|complete)\\b").containsMatchIn(q) -> ResponseDepth.DETAILED
            else -> ResponseDepth.MEDIUM
        }
    }

    private fun detectPracticeType(text: String): PracticeQuestionType {
        val q = text.lowercase()
        return when {
            q.contains("flashcard") || q.contains("flash card") -> PracticeQuestionType.FLASHCARDS
            q.contains("true or false") || q.contains("true/false") -> PracticeQuestionType.TRUE_FALSE
            q.contains("short answer") || q.contains("short-answer") -> PracticeQuestionType.SHORT_ANSWER
            q.contains("multiple choice") || q.contains("mcq") -> PracticeQuestionType.MULTIPLE_CHOICE
            else -> PracticeQuestionType.MIXED
        }
    }

    private fun detectGrade(text: String): GradeLevel? {
        val match = Regex("\\b(?:grade|gr|g)\\s*(9|10|11|12)\\b").find(text.lowercase()) ?: return null
        return when (match.groupValues[1].toIntOrNull()) {
            9 -> GradeLevel.GRADE_9
            10 -> GradeLevel.GRADE_10
            11 -> GradeLevel.GRADE_11
            12 -> GradeLevel.GRADE_12
            else -> null
        }
    }

    private fun detectSubject(text: String): String? {
        val q = text.lowercase()
        for ((kw, subject) in subjectKeywords) {
            if (Regex("\\b${Regex.escape(kw)}\\b").containsMatchIn(q)) {
                return subject
            }
        }
        return null
    }

    private fun isMathLikeQuery(raw: String, normalized: String): Boolean {
        val check = normalized.replace("×", "*").replace("÷", "/")
        if (!check.any { it.isDigit() }) return false
        if (Regex("\\bgrade\\s*(9|10|11|12)\\b").containsMatchIn(check) && !check.contains("=")) return false
        return check.contains("=") ||
            Regex("\\d+\\s*%\\s*of\\s*\\d+").containsMatchIn(check) ||
            Regex("\\d+\\s*(?:[+\\-*/^×÷]|times|plus|minus|divided by|multiplied by)\\s*\\d+").containsMatchIn(check) ||
            Regex("\\b(?:sqrt|sin|cos|tan|log|ln|abs|square root of)\\s*\\(?\\s*\\d+").containsMatchIn(check) ||
            raw.contains("×") || raw.contains("÷") || raw.contains("√")
    }

    private fun detectFollowUp(corrected: String, contentTokens: List<String>): Boolean {
        val q = corrected.lowercase().replace(Regex("[^a-z0-9 ]"), " ").replace(Regex("\\s+"), " ").trim()
        val exactOrPhrasalFollowUps = listOf(
            "explain it", "explain more", "explain it more", "explain again", "explain it again",
            "tell me more", "go deeper", "elaborate", "more details",
            "give me an example", "another example", "give an example", "show example", "for example",
            "what is the formula", "the formula", "formula for it", "formula for that",
            "summarize it", "summarize this", "summarize that", "summary of it",
            "give me practice", "practice questions", "quiz me", "test me",
            "explain simply", "simplify it", "make it simpler", "in simple words",
            "make notes", "study notes for it", "study notes for this",
            "make flashcards", "flashcards for it", "why is that", "how does it work",
            "i do not understand", "dont understand", "confused about that",
            "what about that", "what does it mean", "true or false",
        )
        if (exactOrPhrasalFollowUps.any { q.contains(it) }) return true
        val hasPronounRef = Regex("\\b(it|this|that|they|them)\\b").containsMatchIn(q)
        return hasPronounRef && contentTokens.size <= 1 && q.length <= 42
    }

    private fun classifyConversation(corrected: String, raw: String): ConversationSubIntent {
        val q = corrected.lowercase().replace(Regex("[^a-z0-9' ]"), " ").replace(Regex("\\s+"), " ").trim()
        val words = q.split(" ").filter { it.isNotBlank() }

        // Do not capture as conversational if query clearly targets academic topics like "explain photosynthesis"
        val academicSignal = Regex("\\b(photosynthesis|newton|momentum|equilibrium|quadratic|linear|chemistry|physics|biology|mathematics|math|history|geography|economics|agriculture|citizenship|grammar|vocabulary|synonym|antonym|idiom|artificial intelligence|machine learning|computer|cell|enzyme|dna|evolution|gravity|electricity|climate|tectonic|inflation|gdp|solve|calculate)\\b").containsMatchIn(q)

        // Farewell
        if (Regex("\\b(goodbye|bye|see you|see ya|take care|good night|talk to you later|catch you later|have a nice day)\\b").containsMatchIn(q) && words.size <= 8) {
            return ConversationSubIntent.FAREWELL
        }

        // Social courtesy
        if (Regex("\\b(thank you|thanks|appreciate it|grateful)\\b").containsMatchIn(q) && words.size <= 8) {
            return ConversationSubIntent.SOCIAL_THANKS
        }
        if (Regex("^you are welcome$|^youre welcome$").containsMatchIn(q)) {
            return ConversationSubIntent.SOCIAL_WELCOME
        }
        if (Regex("\\b(sorry|my bad|apologize|forgive me)\\b").containsMatchIn(q) && words.size <= 7) {
            return ConversationSubIntent.SOCIAL_SORRY
        }
        if (Regex("^no problem$|^no worries$|^all good$").containsMatchIn(q)) {
            return ConversationSubIntent.SOCIAL_NO_PROBLEM
        }
        if (Regex("^excuse me$|^pardon me$").containsMatchIn(q)) {
            return ConversationSubIntent.SOCIAL_EXCUSE_ME
        }
        if (Regex("\\b(congratulations|congrats|well done|nice work|great job|good job|awesome|amazing|you rock)\\b").containsMatchIn(q) && words.size <= 7) {
            return if (q.contains("congrat")) ConversationSubIntent.SOCIAL_CONGRATS else ConversationSubIntent.SOCIAL_PRAISE
        }
        if (Regex("\\b(good luck|wish me luck)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.SOCIAL_GOOD_LUCK
        }

        // Greetings
        if (Regex("^good morning(\\s+basirah)?$").containsMatchIn(q)) return ConversationSubIntent.GREETING_MORNING
        if (Regex("^good afternoon(\\s+basirah)?$").containsMatchIn(q)) return ConversationSubIntent.GREETING_AFTERNOON
        if (Regex("^good evening(\\s+basirah)?$").containsMatchIn(q)) return ConversationSubIntent.GREETING_EVENING
        if (Regex("\\b(how are you|how are you doing|how is your day|how do you do|how are things|what are you doing|what are you up to)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.GREETING_HOW_ARE_YOU
        }
        if (Regex("\\b(nice to meet you|pleased to meet you|glad to meet you)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.GREETING_NICE_TO_MEET
        }
        if (Regex("^(hello|hi|hey|greetings|salam|selam|yo|hola)(\\s+basirah|\\s+there|\\s+ai|\\s+friend)?$").containsMatchIn(q)) {
            return ConversationSubIntent.GREETING_HELLO
        }

        // Personal identity
        if (Regex("\\b(what is your name|who gave you your name|tell me your name|your name)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.PERSONAL_NAME
        }
        if (Regex("\\b(who are you|tell me about yourself|introduce yourself|what are you)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.PERSONAL_WHO_ARE_YOU
        }
        if (Regex("\\b(where are you from|where do you live)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.PERSONAL_WHERE_FROM
        }
        if (Regex("\\b(who created you|who made you|who built you|who developed you)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.PERSONAL_CREATOR
        }
        if (Regex("\\b(what can you do|what do you do|your capabilities|your features|how can you help)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.PERSONAL_WHAT_CAN_YOU_DO
        }
        if (Regex("\\b(are you an ai|are you human|are you a robot|are you real)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.PERSONAL_ARE_YOU_AI
        }
        if (Regex("\\b(can we talk|let us talk|want to chat|can we chat|talk with me)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.PERSONAL_CAN_WE_TALK
        }

        // Emotional conversations
        if (Regex("\\b(i do not understand|i don't understand|not clear|hard to understand|lost me)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.EMOTION_DONT_UNDERSTAND
        }
        if (Regex("\\b(worried|anxious|scared|nervous|stressed|afraid)\\b").containsMatchIn(q) && q.contains("exam")) {
            return ConversationSubIntent.EMOTION_EXAM_WORRY
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?(happy|excited|glad|great|wonderful|proud)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EMOTION_HAPPY
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?(sad|down|upset|depressed|unhappy|lonely)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EMOTION_SAD
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?(confused|stuck|lost|overwhelmed)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.EMOTION_CONFUSED
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?(tired|exhausted|sleepy|drained)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EMOTION_TIRED
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?bored\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EMOTION_BORED
        }
        if (Regex("\\b(i am|i feel|feeling)\\s+(so\\s+|very\\s+|a bit\\s+)?(motivated|inspired|ready to study|focused)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EMOTION_MOTIVATED
        }

        // Everyday conversations
        if (Regex("\\b(what time is it|current time|tell me the time)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_TIME
        }
        if (Regex("\\b(what is today|what date is it|todays date|today date|what day is it)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_DATE
        }
        if (Regex("\\b(what is happening|what is going on|anything new)\\b").containsMatchIn(q) && !academicSignal) {
            return ConversationSubIntent.EVERYDAY_WHAT_HAPPENING
        }
        if (Regex("\\b(something interesting|interesting fact|fun fact|did you know|tell me a fact|amaze me|surprise me)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_INTERESTING_FACT
        }
        if (Regex("\\b(tell me a joke|make me laugh|funny joke|say something funny)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_JOKE
        }
        if (Regex("\\b(give me advice|any advice|study tip|study tips|motivate me|encourage me)\\b").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_ADVICE
        }
        if (Regex("^(can you help me|help me|can you explain something|explain something|please help)$").containsMatchIn(q)) {
            return ConversationSubIntent.EVERYDAY_CAN_YOU_HELP
        }

        // Very short greeting words with punctuation like "Hi!" or "Hello Basirah!"
        if (words.size <= 3 && words.any { it in setOf("hello", "hi", "hey", "selam", "salam") } && !academicSignal) {
            return ConversationSubIntent.GREETING_HELLO
        }
        if (raw.trim().equals("please", ignoreCase = true) || raw.trim().equals("ok", ignoreCase = true) || raw.trim().equals("okay", ignoreCase = true)) {
            return ConversationSubIntent.SOCIAL_NO_PROBLEM
        }

        return ConversationSubIntent.NONE
    }

    private fun classifyIntent(
        corrected: String,
        convSub: ConversationSubIntent,
        looksLikeMath: Boolean,
        isFollowUp: Boolean,
        practiceType: PracticeQuestionType,
    ): AiIntent {
        val q = corrected.lowercase()

        if (looksLikeMath) {
            return if (q.contains("check") && q.contains("answer")) AiIntent.CHECK_ANSWER else AiIntent.SOLVE_MATH
        }

        if (Regex("\\b(what should i study|study today|study plan|study schedule|revision plan|make a plan|create a study plan)\\b").containsMatchIn(q)) {
            return AiIntent.STUDY_PLAN
        }

        if (convSub != ConversationSubIntent.NONE) {
            return when (convSub) {
                ConversationSubIntent.GREETING_HELLO,
                ConversationSubIntent.GREETING_MORNING,
                ConversationSubIntent.GREETING_AFTERNOON,
                ConversationSubIntent.GREETING_EVENING,
                ConversationSubIntent.GREETING_HOW_ARE_YOU,
                ConversationSubIntent.GREETING_NICE_TO_MEET -> AiIntent.GREETING

                ConversationSubIntent.PERSONAL_NAME,
                ConversationSubIntent.PERSONAL_WHO_ARE_YOU,
                ConversationSubIntent.PERSONAL_WHERE_FROM,
                ConversationSubIntent.PERSONAL_CREATOR,
                ConversationSubIntent.PERSONAL_WHAT_CAN_YOU_DO,
                ConversationSubIntent.PERSONAL_ARE_YOU_AI,
                ConversationSubIntent.PERSONAL_CAN_WE_TALK -> AiIntent.PERSONAL_IDENTITY

                ConversationSubIntent.SOCIAL_THANKS,
                ConversationSubIntent.SOCIAL_WELCOME,
                ConversationSubIntent.SOCIAL_SORRY,
                ConversationSubIntent.SOCIAL_NO_PROBLEM,
                ConversationSubIntent.SOCIAL_EXCUSE_ME,
                ConversationSubIntent.SOCIAL_CONGRATS,
                ConversationSubIntent.SOCIAL_GOOD_LUCK,
                ConversationSubIntent.SOCIAL_PRAISE -> AiIntent.SOCIAL_COURTESY

                ConversationSubIntent.EMOTION_HAPPY,
                ConversationSubIntent.EMOTION_SAD,
                ConversationSubIntent.EMOTION_CONFUSED,
                ConversationSubIntent.EMOTION_TIRED,
                ConversationSubIntent.EMOTION_BORED,
                ConversationSubIntent.EMOTION_EXAM_WORRY,
                ConversationSubIntent.EMOTION_DONT_UNDERSTAND,
                ConversationSubIntent.EMOTION_MOTIVATED -> AiIntent.EMOTIONAL_SUPPORT

                ConversationSubIntent.EVERYDAY_TIME,
                ConversationSubIntent.EVERYDAY_DATE,
                ConversationSubIntent.EVERYDAY_WHAT_HAPPENING,
                ConversationSubIntent.EVERYDAY_INTERESTING_FACT,
                ConversationSubIntent.EVERYDAY_CAN_YOU_HELP,
                ConversationSubIntent.EVERYDAY_JOKE,
                ConversationSubIntent.EVERYDAY_ADVICE -> AiIntent.EVERYDAY_CHAT

                ConversationSubIntent.FAREWELL -> AiIntent.FAREWELL
                ConversationSubIntent.NONE -> AiIntent.GENERAL_QA
            }
        }

        if (practiceType == PracticeQuestionType.FLASHCARDS || q.contains("flashcard")) {
            return AiIntent.FLASHCARD_REQUEST
        }
        if (q.contains("formula") || q.contains("equation")) return AiIntent.FIND_FORMULA
        if (q.contains("summary") || q.contains("summarize") || q.contains("overview")) return AiIntent.SUMMARIZE_CHAPTER
        if (Regex("\\b(note|notes|key points|takeaways)\\b").containsMatchIn(q)) return AiIntent.GENERATE_NOTES
        if (Regex("\\b(practice|quiz|exercise|exercises|test me|sample question|true or false|mcq)\\b").containsMatchIn(q)) {
            return AiIntent.GENERATE_PRACTICE
        }
        if (q.contains("check") && (q.contains("answer") || q.contains("incorrect") || q.contains("wrong"))) {
            return AiIntent.CHECK_ANSWER
        }
        if (Regex("\\b(exam|exams|examination|prepare|revision|entrance)\\b").containsMatchIn(q)) return AiIntent.EXAM_PREP

        if (Regex("\\b(grammar|vocabulary|synonym|synonyms|antonym|antonyms|idiom|idioms|phrase|phrases|tense|tenses|sentence|punctuation|passive voice|reported speech|conditional|essay|reading comprehension|spelling|noun|verb|adjective|adverb|preposition|pronoun)\\b").containsMatchIn(q)) {
            return AiIntent.ENGLISH_COACH
        }

        if (isFollowUp) return AiIntent.FOLLOW_UP_CLARIFY
        if (q.startsWith("define") || q.startsWith("what is ") || q.startsWith("what are ") || q.contains("meaning of")) {
            return AiIntent.DEFINE_CONCEPT
        }
        if (q.contains("explain") || q.contains("example") || q.contains("how does") || q.contains("how do") || q.contains("why")) {
            return AiIntent.EXPLAIN_TOPIC
        }
        return AiIntent.GENERAL_QA
    }
}

/**
 * Semantic similarity engine combining token overlap and character 3-gram similarity.
 */
object SemanticMatcher {

    fun similarity(query: String, documentTitle: String, documentText: String, aliases: List<String> = emptyList()): Double {
        val queryTokens = tokenizeSearchTerms(query)
        if (queryTokens.isEmpty()) return 0.0

        val titleLower = documentTitle.lowercase()
        val aliasLowers = aliases.map { it.lowercase() }
        val docLower = "$titleLower ${aliasLowers.joinToString(" ")} ${documentText.lowercase()}"

        var score = 0.0
        val qClean = query.lowercase().replace(Regex("[^a-z0-9 ]"), " ").replace(Regex("\\s+"), " ").trim()

        if (aliasLowers.any { it == qClean } || titleLower == qClean) {
            score += 80.0
        } else if (titleLower.isNotBlank() && qClean.contains(titleLower)) {
            score += 48.0
        } else if (aliasLowers.any { it.length >= 4 && qClean.contains(it) }) {
            score += 42.0
        }

        var titleHits = 0
        var bodyHits = 0
        val docTokenSet = docLower.split(Regex("[^a-z0-9]+")).filter { it.length >= 2 }.toSet()

        for (tok in queryTokens) {
            val exactInTitle = titleLower.contains(tok) || aliasLowers.any { it.contains(tok) }
            val exactInDoc = tok in docTokenSet || docLower.contains(tok)
            if (exactInTitle) {
                score += 24.0
                titleHits++
            }
            if (exactInDoc) {
                score += 8.0
                bodyHits++
            } else {
                // Stem / prefix match (e.g., "educate" vs "education", "economies" vs "economic")
                if (tok.length >= 5) {
                    val prefix = tok.take(tok.length - 2)
                    if (docTokenSet.any { it.startsWith(prefix) }) {
                        score += 5.0
                        bodyHits++
                    }
                }
            }
        }

        val coverage = bodyHits.toDouble() / queryTokens.size.toDouble()
        if (titleHits > 0 || bodyHits >= 2 || (queryTokens.size == 1 && titleHits == 1)) {
            score += coverage * 26.0
            score += trigramOverlap(qClean, titleLower) * 18.0
        } else {
            // Single weak body hit without title/alias support is heavily discounted to avoid false positives
            score *= 0.35
        }
        return score
    }

    private fun trigramOverlap(a: String, b: String): Double {
        if (a.length < 3 || b.length < 3) return 0.0
        val ga = trigrams(a)
        val gb = trigrams(b)
        if (ga.isEmpty() || gb.isEmpty()) return 0.0
        val inter = ga.count { it in gb }
        return inter.toDouble() / min(ga.size, gb.size).toDouble()
    }

    private fun trigrams(s: String): Set<String> {
        val clean = s.replace(" ", "_")
        if (clean.length < 3) return emptySet()
        val set = hashSetOf<String>()
        for (i in 0..(clean.length - 3)) {
            set.add(clean.substring(i, i + 3))
        }
        return set
    }
}
