package com.example.ai

import com.example.model.*
import java.util.concurrent.atomic.AtomicLong
import kotlin.math.abs
import kotlin.math.round

/**
 * Deterministic Offline Reasoning Engine for Basirah AI:
 * - Multi-step Physics, Chemistry, and Applied Math word-problem reasoning
 * - Direct Compare / Contrast synthesis across two curriculum or GK concepts
 * - Direct sentence-level evidence extraction (avoids dumping whole chapters)
 */
object AiReasoningEngine {
    private val seq = AtomicLong(0L)

    data class ComparisonResult(
        val topicA: String,
        val topicB: String,
        val answerMarkdown: String,
        val citations: List<AiCitation>,
    )

    fun trySolveScientificWordProblem(
        rawQuery: String,
        correctedQuery: String,
        relatedCourse: RankedCourseMatch?,
        isOffline: Boolean,
        timestamp: Long,
    ): AiChatMessage? {
        val q = "$rawQuery $correctedQuery".lowercase()

        // Must contain digits to be a quantitative word problem
        if (!q.any { it.isDigit() }) return null

        val answer = solvePercentageWordProblem(q)
            ?: solveForceMassAccel(q)
            ?: solveKineticEnergy(q)
            ?: solvePotentialEnergy(q)
            ?: solveOhmsLaw(q)
            ?: solveWaveSpeed(q)
            ?: solveSpeedDistanceTime(q)
            ?: solveDensity(q)
            ?: return null

        val citations = mutableListOf(
            AiCitation(
                sourceType = KnowledgeSourceType.MATHEMATICAL_CALCULATION,
                detailLabel = "Basirah Scientific Reasoning Engine",
            ),
        )
        relatedCourse?.let { rm ->
            citations.add(
                AiCitation(
                    sourceType = KnowledgeSourceType.COURSE_CONTENT,
                    courseId = rm.course.id,
                    lessonId = rm.lesson?.id,
                    gradeLabel = rm.course.grade.label,
                    subject = rm.course.subject,
                    courseTitle = rm.course.title,
                    chapterTitle = rm.lesson?.unitTitle ?: "Formula Application",
                    lessonTitle = rm.lesson?.title ?: rm.course.title,
                ),
            )
        }

        return AiChatMessage(
            id = "ai_reason_${timestamp}_${seq.incrementAndGet()}",
            role = AiMessageRole.ASSISTANT,
            text = answer,
            timestampMillis = timestamp,
            intent = AiIntent.SOLVE_MATH,
            sourceType = KnowledgeSourceType.MATHEMATICAL_CALCULATION,
            citations = citations,
            confidenceLabel = "Step-by-Step Reasoning",
            continueLearningCourseId = relatedCourse?.course?.id,
            continueLearningLessonId = relatedCourse?.lesson?.id,
            isOfflineAnswer = isOffline,
            activeTopicHint = "Scientific Calculation",
        )
    }

    private fun extractWithUnit(q: String, unitRegex: String): Double? {
        val m = Regex("(-?\\d+(?:\\.\\d+)?)\\s*(?:$unitRegex)\\b", RegexOption.IGNORE_CASE).find(q)
        return m?.groupValues?.getOrNull(1)?.toDoubleOrNull()
    }

    private fun extractNamedValue(q: String, namesRegex: String): Double? {
        val m = Regex("\\b(?:$namesRegex)\\s*(?:is|=|of)\\s*(-?\\d+(?:\\.\\d+)?)", RegexOption.IGNORE_CASE).find(q)
        return m?.groupValues?.getOrNull(1)?.toDoubleOrNull()
    }

    private fun fmt(v: Double): String {
        val r = round(v * 1000.0) / 1000.0
        return if (abs(r - r.toLong()) < 1e-9) r.toLong().toString() else r.toString()
    }

    private fun solvePercentageWordProblem(q: String): String? {
        val pctOfMatch = Regex("(\\d+(?:\\.\\d+)?)\\s*%\\s*of\\s*(\\d+(?:\\.\\d+)?)").find(q)
        if (pctOfMatch != null) {
            val pct = pctOfMatch.groupValues[1].toDoubleOrNull() ?: return null
            val base = pctOfMatch.groupValues[2].toDoubleOrNull() ?: return null
            val ans = (pct / 100.0) * base
            return "**Direct Answer:** **${fmt(ans)}**\n\n" +
                "**Reasoning:**\n" +
                "1. Convert ${fmt(pct)}% to a decimal: `${fmt(pct)} / 100 = ${fmt(pct / 100.0)}`.\n" +
                "2. Multiply by ${fmt(base)}: `${fmt(pct / 100.0)} × ${fmt(base)} = ${fmt(ans)}`."
        }
        val whatPctMatch = Regex("what\\s+percent(?:age)?\\s+of\\s+(\\d+(?:\\.\\d+)?)\\s+is\\s+(\\d+(?:\\.\\d+)?)").find(q)
        if (whatPctMatch != null) {
            val total = whatPctMatch.groupValues[1].toDoubleOrNull()?.takeIf { it != 0.0 } ?: return null
            val part = whatPctMatch.groupValues[2].toDoubleOrNull() ?: return null
            val pct = (part / total) * 100.0
            return "**Direct Answer:** **${fmt(pct)}%**\n\n" +
                "**Reasoning:**\n" +
                "1. Divide part by whole: `${fmt(part)} / ${fmt(total)} = ${fmt(part / total)}`.\n" +
                "2. Multiply by 100%: `${fmt(pct)}%`."
        }
        return null
    }

    private fun solveForceMassAccel(q: String): String? {
        val isNewtonContext = q.contains("force") || q.contains("accelerat") || q.contains("mass") || q.contains("newton")
        if (!isNewtonContext) return null
        val mass = extractWithUnit(q, "kg|kilograms?") ?: extractNamedValue(q, "mass|m")
        val accel = extractWithUnit(q, "m/s\\^?2|m/s2|m s-2") ?: extractNamedValue(q, "acceleration|a")
        val force = extractWithUnit(q, "n|newtons?") ?: extractNamedValue(q, "force|f")

        return when {
            mass != null && accel != null -> {
                val f = mass * accel
                "**Direct Answer:** Force **F = ${fmt(f)} N**\n\n" +
                    "**Reasoning (Newton's Second Law):**\n" +
                    "1. Given: mass `m = ${fmt(mass)} kg`, acceleration `a = ${fmt(accel)} m/s²`.\n" +
                    "2. Apply `F = m × a`.\n" +
                    "3. Compute: `F = ${fmt(mass)} × ${fmt(accel)} = ${fmt(f)} N`."
            }
            force != null && mass != null && mass != 0.0 -> {
                val a = force / mass
                "**Direct Answer:** Acceleration **a = ${fmt(a)} m/s²**\n\n" +
                    "**Reasoning (Newton's Second Law):**\n" +
                    "1. Given: force `F = ${fmt(force)} N`, mass `m = ${fmt(mass)} kg`.\n" +
                    "2. Rearrange `F = m × a` -> `a = F / m`.\n" +
                    "3. Compute: `a = ${fmt(force)} / ${fmt(mass)} = ${fmt(a)} m/s²`."
            }
            force != null && accel != null && accel != 0.0 -> {
                val m = force / accel
                "**Direct Answer:** Mass **m = ${fmt(m)} kg**\n\n" +
                    "**Reasoning (Newton's Second Law):**\n" +
                    "1. Given: force `F = ${fmt(force)} N`, acceleration `a = ${fmt(accel)} m/s²`.\n" +
                    "2. Rearrange `F = m × a` -> `m = F / a`.\n" +
                    "3. Compute: `m = ${fmt(force)} / ${fmt(accel)} = ${fmt(m)} kg`."
            }
            else -> null
        }
    }

    private fun solveKineticEnergy(q: String): String? {
        if (!q.contains("kinetic energy") && !q.contains(" ke ")) return null
        val mass = extractWithUnit(q, "kg|kilograms?") ?: extractNamedValue(q, "mass|m") ?: return null
        val speed = extractWithUnit(q, "m/s") ?: extractNamedValue(q, "speed|velocity|v") ?: return null
        val ke = 0.5 * mass * speed * speed
        return "**Direct Answer:** Kinetic Energy **KE = ${fmt(ke)} J**\n\n" +
            "**Reasoning:**\n" +
            "1. Given: `m = ${fmt(mass)} kg`, `v = ${fmt(speed)} m/s`.\n" +
            "2. Formula: `KE = ½ × m × v²`.\n" +
            "3. Substitute: `KE = 0.5 × ${fmt(mass)} × (${fmt(speed)})² = ${fmt(ke)} J`."
    }

    private fun solvePotentialEnergy(q: String): String? {
        if (!q.contains("potential energy") && !q.contains(" pe ")) return null
        val mass = extractWithUnit(q, "kg|kilograms?") ?: extractNamedValue(q, "mass|m") ?: return null
        val height = extractWithUnit(q, "m|meters?") ?: extractNamedValue(q, "height|h") ?: return null
        val g = if (q.contains("10")) 10.0 else 9.8
        val pe = mass * g * height
        return "**Direct Answer:** Gravitational Potential Energy **PE = ${fmt(pe)} J**\n\n" +
            "**Reasoning:**\n" +
            "1. Given: `m = ${fmt(mass)} kg`, `h = ${fmt(height)} m`, `g = ${fmt(g)} m/s²`.\n" +
            "2. Formula: `PE = m × g × h`.\n" +
            "3. Compute: `PE = ${fmt(mass)} × ${fmt(g)} × ${fmt(height)} = ${fmt(pe)} J`."
    }

    private fun solveOhmsLaw(q: String): String? {
        val isCircuit = q.contains("ohm") || q.contains("voltage") || q.contains("current") || q.contains("resistance")
        if (!isCircuit) return null
        val v = extractWithUnit(q, "v|volts?") ?: extractNamedValue(q, "voltage|v")
        val i = extractWithUnit(q, "a|amps?|amperes?") ?: extractNamedValue(q, "current|i")
        val r = extractWithUnit(q, "ohms?|Ω") ?: extractNamedValue(q, "resistance|r")

        return when {
            i != null && r != null -> {
                val ans = i * r
                "**Direct Answer:** Voltage **V = ${fmt(ans)} V**\n\n" +
                    "**Reasoning (Ohm's Law):**\n" +
                    "1. Given: current `I = ${fmt(i)} A`, resistance `R = ${fmt(r)} Ω`.\n" +
                    "2. Apply `V = I × R = ${fmt(i)} × ${fmt(r)} = ${fmt(ans)} V`."
            }
            v != null && r != null && r != 0.0 -> {
                val ans = v / r
                "**Direct Answer:** Current **I = ${fmt(ans)} A**\n\n" +
                    "**Reasoning (Ohm's Law):**\n" +
                    "1. Given: voltage `V = ${fmt(v)} V`, resistance `R = ${fmt(r)} Ω`.\n" +
                    "2. Rearrange `I = V / R = ${fmt(v)} / ${fmt(r)} = ${fmt(ans)} A`."
            }
            v != null && i != null && i != 0.0 -> {
                val ans = v / i
                "**Direct Answer:** Resistance **R = ${fmt(ans)} Ω**\n\n" +
                    "**Reasoning (Ohm's Law):**\n" +
                    "1. Given: voltage `V = ${fmt(v)} V`, current `I = ${fmt(i)} A`.\n" +
                    "2. Rearrange `R = V / I = ${fmt(v)} / ${fmt(i)} = ${fmt(ans)} Ω`."
            }
            else -> null
        }
    }

    private fun solveWaveSpeed(q: String): String? {
        if (!q.contains("wave") && !q.contains("frequency") && !q.contains("wavelength")) return null
        val f = extractWithUnit(q, "hz|hertz") ?: extractNamedValue(q, "frequency|f")
        val lambda = extractWithUnit(q, "m|meters?") ?: extractNamedValue(q, "wavelength")
        val v = extractWithUnit(q, "m/s") ?: extractNamedValue(q, "speed|velocity|v")
        return when {
            f != null && lambda != null -> {
                val speed = f * lambda
                "**Direct Answer:** Wave speed **v = ${fmt(speed)} m/s**\n\n" +
                    "**Reasoning:** `v = f × λ = ${fmt(f)} Hz × ${fmt(lambda)} m = ${fmt(speed)} m/s`."
            }
            v != null && lambda != null && lambda != 0.0 -> {
                val freq = v / lambda
                "**Direct Answer:** Frequency **f = ${fmt(freq)} Hz**\n\n" +
                    "**Reasoning:** `f = v / λ = ${fmt(v)} / ${fmt(lambda)} = ${fmt(freq)} Hz`."
            }
            v != null && f != null && f != 0.0 -> {
                val wl = v / f
                "**Direct Answer:** Wavelength **λ = ${fmt(wl)} m**\n\n" +
                    "**Reasoning:** `λ = v / f = ${fmt(v)} / ${fmt(f)} = ${fmt(wl)} m`."
            }
            else -> null
        }
    }

    private fun solveSpeedDistanceTime(q: String): String? {
        if (!q.contains("speed") && !q.contains("velocity") && !q.contains("distance") && !q.contains("travel")) return null
        val d = extractWithUnit(q, "km|m|meters?") ?: extractNamedValue(q, "distance|d")
        val t = extractWithUnit(q, "s|sec|seconds?|h|hr|hours?") ?: extractNamedValue(q, "time|t")
        val v = extractWithUnit(q, "m/s|km/h") ?: extractNamedValue(q, "speed|velocity|v")
        return when {
            d != null && t != null && t != 0.0 -> {
                val spd = d / t
                "**Direct Answer:** Average speed = **${fmt(spd)}** (distance unit / time unit)\n\n" +
                    "**Reasoning:** `v = d / t = ${fmt(d)} / ${fmt(t)} = ${fmt(spd)}`."
            }
            v != null && t != null -> {
                val dist = v * t
                "**Direct Answer:** Distance = **${fmt(dist)}**\n\n" +
                    "**Reasoning:** `d = v × t = ${fmt(v)} × ${fmt(t)} = ${fmt(dist)}`."
            }
            else -> null
        }
    }

    private fun solveDensity(q: String): String? {
        if (!q.contains("density")) return null
        val mass = extractWithUnit(q, "g|kg") ?: extractNamedValue(q, "mass|m")
        val vol = extractWithUnit(q, "cm\\^?3|cm3|ml|m\\^?3|l") ?: extractNamedValue(q, "volume|v")
        if (mass != null && vol != null && vol != 0.0) {
            val rho = mass / vol
            return "**Direct Answer:** Density **ρ = ${fmt(rho)}** (mass/volume)\n\n" +
                "**Reasoning:** `ρ = m / V = ${fmt(mass)} / ${fmt(vol)} = ${fmt(rho)}`."
        }
        return null
    }

    /**
     * Synthesizes a direct comparison or contrast between two concepts when the student asks:
     * "compare X and Y", "difference between X and Y", "X vs Y".
     */
    fun tryReasonCompare(
        rawQuery: String,
        courses: List<Course>,
        additionalItems: List<AdditionalKnowledgeItem>,
        studentGrade: GradeLevel?,
        studentStream: AcademicStream?,
        isAdminUser: Boolean,
        isOfflineMode: Boolean,
        indexStore: AiIndexStore,
    ): ComparisonResult? {
        val pair = extractComparisonTerms(rawQuery) ?: return null
        val (termA, termB) = pair

        val summaryA = resolveConceptFact(termA, courses, additionalItems, studentGrade, studentStream, isAdminUser, isOfflineMode, indexStore)
        val summaryB = resolveConceptFact(termB, courses, additionalItems, studentGrade, studentStream, isAdminUser, isOfflineMode, indexStore)
        if (summaryA == null && summaryB == null) return null

        val answer = buildString {
            append("**Direct Comparison: ${summaryA?.label ?: termA} vs ${summaryB?.label ?: termB}**\n\n")
            if (summaryA != null) {
                append("• **${summaryA.label}:** ${summaryA.conciseFact}\n")
            } else {
                append("• **$termA:** Not directly detailed as a standalone record in your current courses.\n")
            }
            if (summaryB != null) {
                append("• **${summaryB.label}:** ${summaryB.conciseFact}\n")
            } else {
                append("• **$termB:** Not directly detailed as a standalone record in your current courses.\n")
            }
            if (summaryA != null && summaryB != null) {
                append("\n**Key Reasoning Takeaway:**\n")
                append("${summaryA.label} focuses on ${summaryA.focusHint}, whereas ${summaryB.label} focuses on ${summaryB.focusHint}.")
            }
        }.trim()

        val citations = listOfNotNull(summaryA?.citation, summaryB?.citation).distinctBy {
            "${it.sourceType}:${it.courseId}:${it.lessonId}:${it.additionalId}"
        }
        return ComparisonResult(
            topicA = summaryA?.label ?: termA,
            topicB = summaryB?.label ?: termB,
            answerMarkdown = answer,
            citations = citations,
        )
    }

    private fun extractComparisonTerms(raw: String): Pair<String, String>? {
        val q = raw.lowercase()
            .replace("?", "")
            .replace(".", "")
            .trim()
        val patterns = listOf(
            Regex("(?:compare|contrast|difference between|differences between|distinguish between)\\s+(.+?)\\s+(?:and|vs|versus|with)\\s+(.+)"),
            Regex("(.+?)\\s+(?:vs\\.?|versus)\\s+(.+)"),
        )
        for (p in patterns) {
            val m = p.find(q) ?: continue
            val a = m.groupValues[1].trim()
            val b = m.groupValues[2].trim()
            if (a.length >= 2 && b.length >= 2) return a to b
        }
        return null
    }

    private data class ResolvedConcept(
        val label: String,
        val conciseFact: String,
        val focusHint: String,
        val citation: AiCitation,
    )

    private fun resolveConceptFact(
        term: String,
        courses: List<Course>,
        additionalItems: List<AdditionalKnowledgeItem>,
        studentGrade: GradeLevel?,
        studentStream: AcademicStream?,
        isAdminUser: Boolean,
        isOfflineMode: Boolean,
        indexStore: AiIndexStore,
    ): ResolvedConcept? {
        val tokens = tokenizeSearchTerms(term)
        val matches = CourseKnowledgeRetriever.rankCourseMatches(
            rawQuery = term,
            correctedQuery = term,
            context = AiLearningContext(),
            scope = AiQuestionScope.AUTO,
            studentGrade = studentGrade,
            detectedGrade = null,
            detectedSubject = null,
            courses = courses,
            isOfflineMode = isOfflineMode,
            isAdminUser = isAdminUser,
            intent = AiIntent.GENERAL_QA,
            indexStore = indexStore,
            studentStream = studentStream,
        )
        val topCourse = matches.firstOrNull()
        val gkMatch = GeneralKnowledgeBase.findBestMatch(term, null)

        val courseScore = topCourse?.score ?: 0.0
        val gkScore = gkMatch?.second ?: 0.0

        if (topCourse != null && courseScore >= 20.0 && courseScore >= gkScore) {
            val l = topCourse.lesson
            val n = topCourse.note
            val fc = topCourse.flashcard
            return when {
                fc != null -> ResolvedConcept(
                    label = fc.front.removeSuffix("?"),
                    conciseFact = fc.back,
                    focusHint = fc.category.lowercase(),
                    citation = AiCitation(
                        sourceType = KnowledgeSourceType.COURSE_CONTENT,
                        courseId = topCourse.course.id,
                        gradeLabel = topCourse.course.grade.label,
                        subject = topCourse.course.subject,
                        courseTitle = topCourse.course.title,
                        chapterTitle = fc.category,
                        lessonTitle = fc.front,
                    ),
                )
                n != null -> ResolvedConcept(
                    label = n.title,
                    conciseFact = extractDirectSentences(tokens, "${n.definition} ${n.explanation}", 2),
                    focusHint = n.chapter.lowercase(),
                    citation = AiCitation(
                        sourceType = KnowledgeSourceType.COURSE_CONTENT,
                        courseId = topCourse.course.id,
                        gradeLabel = topCourse.course.grade.label,
                        subject = topCourse.course.subject,
                        courseTitle = topCourse.course.title,
                        chapterTitle = n.chapter,
                        lessonTitle = n.title,
                    ),
                )
                l != null -> ResolvedConcept(
                    label = l.title,
                    conciseFact = extractDirectSentences(tokens, l.lessonText, 2),
                    focusHint = l.unitTitle.lowercase(),
                    citation = AiCitation(
                        sourceType = KnowledgeSourceType.COURSE_CONTENT,
                        courseId = topCourse.course.id,
                        lessonId = l.id,
                        gradeLabel = topCourse.course.grade.label,
                        subject = topCourse.course.subject,
                        courseTitle = topCourse.course.title,
                        chapterTitle = l.unitTitle,
                        lessonTitle = l.title,
                    ),
                )
                else -> null
            }
        }

        if (gkMatch != null && gkScore >= 20.0) {
            val e = gkMatch.first
            return ResolvedConcept(
                label = e.title,
                conciseFact = extractDirectSentences(tokens, "${e.definition} ${e.explanation}", 2),
                focusHint = e.domain.lowercase(),
                citation = AiCitation(
                    sourceType = KnowledgeSourceType.GENERAL_KNOWLEDGE,
                    additionalId = "gk:${e.id}",
                    gradeLabel = "Basirah Knowledge",
                    subject = e.domain,
                    chapterTitle = e.domain,
                    lessonTitle = e.title,
                ),
            )
        }

        val addMatch = CourseKnowledgeRetriever.rankAdditionalMatches(
            rawQuery = term,
            correctedQuery = term,
            context = AiLearningContext(),
            studentGrade = studentGrade,
            additionalItems = additionalItems,
            isAdminUser = isAdminUser,
            isOfflineMode = isOfflineMode,
            indexStore = indexStore,
            studentStream = studentStream,
        ).firstOrNull()
        if (addMatch != null && addMatch.score >= 20.0) {
            val item = addMatch.item
            return ResolvedConcept(
                label = item.title,
                conciseFact = extractDirectSentences(tokens, item.content, 2),
                focusHint = item.topic.lowercase(),
                citation = AiCitation(
                    sourceType = KnowledgeSourceType.ADDITIONAL_AI_KNOWLEDGE,
                    additionalId = item.id,
                    gradeLabel = item.grade.label,
                    subject = item.subject,
                    chapterTitle = item.topic,
                    lessonTitle = item.title,
                ),
            )
        }

        return null
    }

    /**
     * Picks the exact sentences from a body of text that directly answer [queryTokens],
     * instead of copying the entire lesson/note block verbatim.
     */
    fun extractDirectSentences(
        queryTokens: List<String>,
        fullText: String,
        maxSentences: Int = 3,
    ): String {
        val cleaned = fullText.trim()
        if (cleaned.isBlank()) return ""
        val sentences = cleaned
            .split(Regex("(?<=[.!?])\\s+|\\n+"))
            .map { it.trim() }
            .filter { it.length >= 16 }
        if (sentences.isEmpty()) return cleaned.take(420)
        if (sentences.size <= maxSentences) return sentences.joinToString(" ")

        val usefulTokens = queryTokens.filter { it.length >= 3 }
        if (usefulTokens.isEmpty()) return sentences.take(maxSentences).joinToString(" ")

        val scored = sentences.mapIndexed { idx, sent ->
            val lower = sent.lowercase()
            val hits = usefulTokens.count { tok -> lower.contains(tok) }
            val definitionalBonus = if (
                lower.contains(" is ") || lower.contains(" refers to ") ||
                lower.contains(" means ") || lower.contains(" occurs ") ||
                lower.contains(" because ") || lower.contains(" formula")
            ) 0.5 else 0.0
            Triple(idx, hits.toDouble() + definitionalBonus, sent)
        }

        val topMatches = scored
            .sortedWith(compareByDescending<Triple<Int, Double, String>> { it.second }.thenBy { it.first })
            .take(maxSentences)
            .sortedBy { it.first }
            .map { it.third }

        return topMatches.joinToString(" ")
    }
}
