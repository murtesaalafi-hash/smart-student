package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SmartStudentPalette

private val LeadingHeadingHashesRegex = Regex("""^\s*#{1,6}\s*""")
private val TrailingHeadingHashesRegex = Regex("""\s+#{1,6}\s*$""")
private val BoldDoubleAsteriskRegex = Regex("""\*\*(.+?)\*\*""")
private val BoldDoubleUnderscoreRegex = Regex("""__(.+?)__""")
private val InlineBacktickRegex = Regex("""`([^`]+)`""")
private val ItalicSingleAsteriskRegex = Regex("""(?<![*\w])\*([^*\s][^*]*?)\*(?![*\w])""")
private val HorizontalRuleRegex = Regex("""^\s*([-*_])\1{2,}\s*$""")
private val NumberedItemRegex = Regex("""^(\d{1,3})[.)]\s+(.+)$""")
private val BulletItemRegex = Regex("""^(?:•|▪|◦|‣|[-*])\s+(.+)$""")
private val BlockquotePrefixRegex = Regex("""^>\s+(?=[A-Za-z"'\[*•(])""")
private val StandaloneStarDoubleRegex = Regex("""\*\*+""")
private val MultiSpaceRegex = Regex("""[ \t]{2,}""")
private val InlineTokenRegex = Regex(
    """\*\*(.+?)\*\*|__(.+?)__|`([^`]+)`|(?<![*\w])\*([^*\s][^*]*?)\*(?![*\w])"""
)
private val StandaloneSectionLabelRegex = Regex(
    """^(?:activity|exercise|review\s+(?:questions?|checkpoint|exercises?)|practice\s+(?:questions?|problems?|exercises?)|self[- ]check|main\s+points?|key\s+points?|key\s+takeaways?|key\s+concepts?|key\s+terms?|learning\s+objectives?|objectives?|core\s+overview|overview|summary|unit\s+summary|procedure|steps?|worked\s+example|example|solution|proof|note|important|exam\s+tip|study\s+tip|group\s+work|try\s+this|lab\s+activity|investigation|experiment|challenge)(?:\s+\d+(?:\.\d+)*)?(?:\s*[:—–-].*)?$""",
    RegexOption.IGNORE_CASE,
)

/**
 * Semantic color style for titles, subtitles, section containers, callouts, and bullets across all 5 themes.
 */
@Immutable
data class StudyAccentStyle(
    val titleColor: Color,
    val barColor: Color,
    val containerColor: Color,
    val borderColor: Color,
    val icon: ImageVector,
    val badgeLabel: String = "SECTION",
)

/**
 * Returns vibrant, high-contrast colors tuned for light and dark themes so every
 * section (main points, activities, exercises, examples, formulas, objectives, notes, summary)
 * has its own unmistakable container, border, icon badge, and typography color.
 */
fun studyAccentForHeading(heading: String, isMajor: Boolean, palette: SmartStudentPalette): StudyAccentStyle {
    val lower = heading.lowercase()
    val dark = palette.isDark

    return when {
        isMajor && (lower.contains("textbook") || lower.contains("student book") || lower.contains("curriculum") || lower.contains("grade ")) ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF93C5FD) else Color(0xFF1E3A8A),
                barColor = if (dark) Color(0xFF60A5FA) else Color(0xFF2563EB),
                containerColor = if (dark) Color(0xFF172554).copy(alpha = 0.72f) else Color(0xFFEFF6FF),
                borderColor = if (dark) Color(0xFF3B82F6).copy(alpha = 0.62f) else Color(0xFF93C5FD),
                icon = Icons.Rounded.AutoStories,
                badgeLabel = "TEXTBOOK",
            )

        isMajor ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF6EE7B7) else Color(0xFF065F46),
                barColor = if (dark) Color(0xFF34D399) else Color(0xFF059669),
                containerColor = if (dark) Color(0xFF064E3B).copy(alpha = 0.65f) else Color(0xFFECFDF5),
                borderColor = if (dark) Color(0xFF10B981).copy(alpha = 0.60f) else Color(0xFF6EE7B7),
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                badgeLabel = "UNIT GUIDE",
            )

        lower.contains("exercise") || lower.contains("review") || lower.contains("practice") || lower.contains("self-check") || lower.contains("self check") || lower.contains("question") || lower.contains("checkpoint") || lower.contains("quiz") || lower.contains("challenge") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFFFDBA74) else Color(0xFFC2410C),
                barColor = if (dark) Color(0xFFFB923C) else Color(0xFFEA580C),
                containerColor = if (dark) Color(0xFF431407).copy(alpha = 0.68f) else Color(0xFFFFF7ED),
                borderColor = if (dark) Color(0xFFFB923C).copy(alpha = 0.60f) else Color(0xFFFDBA74),
                icon = Icons.Rounded.EditNote,
                badgeLabel = "EXERCISE",
            )

        lower.contains("activity") || lower.contains("group work") || lower.contains("try this") || lower.contains("lab") || lower.contains("experiment") || lower.contains("investigation") || lower.contains("project") || lower.contains("task") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF5EEAD4) else Color(0xFF0F766E),
                barColor = if (dark) Color(0xFF2DD4BF) else Color(0xFF0D9488),
                containerColor = if (dark) Color(0xFF042F2E).copy(alpha = 0.72f) else Color(0xFFF0FDFA),
                borderColor = if (dark) Color(0xFF2DD4BF).copy(alpha = 0.58f) else Color(0xFF5EEAD4),
                icon = Icons.Rounded.Science,
                badgeLabel = "ACTIVITY",
            )

        lower.contains("objective") || lower.contains("goal") || lower.contains("outcome") || lower.contains("target") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFFFCD34D) else Color(0xFFB45309),
                barColor = if (dark) Color(0xFFFBBF24) else Color(0xFFD97706),
                containerColor = if (dark) Color(0xFF451A03).copy(alpha = 0.66f) else Color(0xFFFFFBEB),
                borderColor = if (dark) Color(0xFFF59E0B).copy(alpha = 0.60f) else Color(0xFFFCD34D),
                icon = Icons.Rounded.TrackChanges,
                badgeLabel = "OBJECTIVES",
            )

        lower.contains("summary") || lower.contains("takeaway") || lower.contains("conclusion") || lower.contains("recap") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF86EFAC) else Color(0xFF15803D),
                barColor = if (dark) Color(0xFF4ADE80) else Color(0xFF16A34A),
                containerColor = if (dark) Color(0xFF052E16).copy(alpha = 0.70f) else Color(0xFFF0FDF4),
                borderColor = if (dark) Color(0xFF4ADE80).copy(alpha = 0.55f) else Color(0xFF86EFAC),
                icon = Icons.Rounded.TaskAlt,
                badgeLabel = "SUMMARY",
            )

        lower.contains("main point") || lower.contains("key point") || lower.contains("overview") || lower.contains("introduction") || lower.contains("background") || lower.contains("foundation") || lower.contains("highlight") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF6EE7B7) else Color(0xFF047857),
                barColor = if (dark) Color(0xFF34D399) else Color(0xFF10B981),
                containerColor = if (dark) Color(0xFF022C22).copy(alpha = 0.74f) else Color(0xFFECFDF5),
                borderColor = if (dark) Color(0xFF34D399).copy(alpha = 0.58f) else Color(0xFF6EE7B7),
                icon = Icons.Rounded.Lightbulb,
                badgeLabel = "MAIN POINTS",
            )

        lower.contains("formula") || lower.contains("equation") || lower.contains("rule") || lower.contains("theorem") || lower.contains("identity") || lower.contains("property") || lower.contains("properties") || lower.contains("notation") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF7DD3FC) else Color(0xFF0369A1),
                barColor = if (dark) Color(0xFF38BDF8) else Color(0xFF0284C7),
                containerColor = if (dark) Color(0xFF082F49).copy(alpha = 0.74f) else Color(0xFFF0F9FF),
                borderColor = if (dark) Color(0xFF38BDF8).copy(alpha = 0.58f) else Color(0xFF7DD3FC),
                icon = Icons.Rounded.Functions,
                badgeLabel = "FORMULAS",
            )

        lower.contains("concept") || lower.contains("definition") || lower.contains("term") || lower.contains("vocab") || lower.contains("key ") || lower.contains("law") || lower.contains("principle") || lower.contains("classification") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFFA5B4FC) else Color(0xFF4338CA),
                barColor = if (dark) Color(0xFF818CF8) else Color(0xFF4F46E5),
                containerColor = if (dark) Color(0xFF1E1B4B).copy(alpha = 0.74f) else Color(0xFFEEF2FF),
                borderColor = if (dark) Color(0xFF818CF8).copy(alpha = 0.58f) else Color(0xFFA5B4FC),
                icon = Icons.Rounded.Bookmark,
                badgeLabel = "KEY CONCEPTS",
            )

        lower.contains("example") || lower.contains("worked") || lower.contains("problem") || lower.contains("solution") || lower.contains("proof") || lower.contains("application") || lower.contains("case study") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFFC4B5FD) else Color(0xFF6D28D9),
                barColor = if (dark) Color(0xFFA78BFA) else Color(0xFF7C3AED),
                containerColor = if (dark) Color(0xFF2E1065).copy(alpha = 0.68f) else Color(0xFFF5F3FF),
                borderColor = if (dark) Color(0xFFA78BFA).copy(alpha = 0.58f) else Color(0xFFC4B5FD),
                icon = Icons.Rounded.Calculate,
                badgeLabel = "EXAMPLE",
            )

        lower.contains("procedure") || lower.contains("step") || lower.contains("method") || lower.contains("stage") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF67E8F9) else Color(0xFF0E7490),
                barColor = if (dark) Color(0xFF22D3EE) else Color(0xFF0891B2),
                containerColor = if (dark) Color(0xFF083344).copy(alpha = 0.72f) else Color(0xFFECFEFF),
                borderColor = if (dark) Color(0xFF22D3EE).copy(alpha = 0.55f) else Color(0xFF67E8F9),
                icon = Icons.Rounded.FormatListNumbered,
                badgeLabel = "PROCEDURE",
            )

        lower.contains("tip") || lower.contains("exam") || lower.contains("pitfall") || lower.contains("mistake") || lower.contains("warning") || lower.contains("alert") || lower.contains("important") || lower.contains("remember") || lower.contains("caution") || lower.contains("note") ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFFFDA4AF) else Color(0xFFBE123C),
                barColor = if (dark) Color(0xFFFB7185) else Color(0xFFE11D48),
                containerColor = if (dark) Color(0xFF4C0519).copy(alpha = 0.68f) else Color(0xFFFFF1F2),
                borderColor = if (dark) Color(0xFFFB7185).copy(alpha = 0.58f) else Color(0xFFFDA4AF),
                icon = Icons.Rounded.TipsAndUpdates,
                badgeLabel = "NOTE & TIP",
            )

        else ->
            StudyAccentStyle(
                titleColor = if (dark) Color(0xFF93C5FD) else Color(0xFF1D4ED8),
                barColor = if (dark) Color(0xFF60A5FA) else Color(0xFF2563EB),
                containerColor = if (dark) Color(0xFF0F172A).copy(alpha = 0.85f) else Color(0xFFF8FAFF),
                borderColor = if (dark) Color(0xFF60A5FA).copy(alpha = 0.48f) else Color(0xFFBFDBFE),
                icon = Icons.Rounded.AutoAwesome,
                badgeLabel = "KEY SECTION",
            )
    }
}

fun defaultStudyUnitTitleColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF93C5FD) else Color(0xFF1E3A8A)

fun defaultStudySubtitleColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF5EEAD4) else Color(0xFF0F766E)

fun studyFormulaInkColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF7DD3FC) else Color(0xFF0369A1)

fun studyFormulaBgColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF082F49).copy(alpha = 0.85f) else Color(0xFFE0F2FE)

fun studyFormulaBorderColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF38BDF8).copy(alpha = 0.50f) else Color(0xFF7DD3FC)

fun studyExampleAccentColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFFC4B5FD) else Color(0xFF6D28D9)

fun studyExampleContainerColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF2E1065).copy(alpha = 0.55f) else Color(0xFFF5F3FF)

fun studyExampleBorderColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFFA78BFA).copy(alpha = 0.45f) else Color(0xFFDDD6FE)

fun studyActivityAccentColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFF5EEAD4) else Color(0xFF0F766E)

fun studyExerciseAccentColor(palette: SmartStudentPalette): Color =
    if (palette.isDark) Color(0xFFFDBA74) else Color(0xFFC2410C)

fun studySubLessonAccent(index: Int, palette: SmartStudentPalette): StudyAccentStyle {
    val dark = palette.isDark
    return when (index % 5) {
        0 -> StudyAccentStyle(
            titleColor = if (dark) Color(0xFF93C5FD) else Color(0xFF1D4ED8),
            barColor = if (dark) Color(0xFF60A5FA) else Color(0xFF2563EB),
            containerColor = if (dark) Color(0xFF172554).copy(alpha = 0.65f) else Color(0xFFEFF6FF),
            borderColor = if (dark) Color(0xFF3B82F6).copy(alpha = 0.50f) else Color(0xFF93C5FD),
            icon = Icons.Rounded.AutoStories,
            badgeLabel = "SECTION",
        )
        1 -> StudyAccentStyle(
            titleColor = if (dark) Color(0xFF6EE7B7) else Color(0xFF047857),
            barColor = if (dark) Color(0xFF34D399) else Color(0xFF059669),
            containerColor = if (dark) Color(0xFF064E3B).copy(alpha = 0.60f) else Color(0xFFECFDF5),
            borderColor = if (dark) Color(0xFF34D399).copy(alpha = 0.48f) else Color(0xFF6EE7B7),
            icon = Icons.Rounded.Lightbulb,
            badgeLabel = "MAIN POINTS",
        )
        2 -> StudyAccentStyle(
            titleColor = if (dark) Color(0xFFC4B5FD) else Color(0xFF6D28D9),
            barColor = if (dark) Color(0xFFA78BFA) else Color(0xFF7C3AED),
            containerColor = if (dark) Color(0xFF2E1065).copy(alpha = 0.60f) else Color(0xFFF5F3FF),
            borderColor = if (dark) Color(0xFFA78BFA).copy(alpha = 0.48f) else Color(0xFFC4B5FD),
            icon = Icons.Rounded.Bookmark,
            badgeLabel = "CONCEPTS",
        )
        3 -> StudyAccentStyle(
            titleColor = if (dark) Color(0xFFFCD34D) else Color(0xFFB45309),
            barColor = if (dark) Color(0xFFFBBF24) else Color(0xFFD97706),
            containerColor = if (dark) Color(0xFF451A03).copy(alpha = 0.58f) else Color(0xFFFFFBEB),
            borderColor = if (dark) Color(0xFFF59E0B).copy(alpha = 0.48f) else Color(0xFFFCD34D),
            icon = Icons.Rounded.AutoAwesome,
            badgeLabel = "HIGHLIGHTS",
        )
        else -> StudyAccentStyle(
            titleColor = if (dark) Color(0xFF5EEAD4) else Color(0xFF0F766E),
            barColor = if (dark) Color(0xFF2DD4BF) else Color(0xFF0D9488),
            containerColor = if (dark) Color(0xFF042F2E).copy(alpha = 0.60f) else Color(0xFFF0FDFA),
            borderColor = if (dark) Color(0xFF2DD4BF).copy(alpha = 0.48f) else Color(0xFF5EEAD4),
            icon = Icons.Rounded.TipsAndUpdates,
            badgeLabel = "INSIGHTS",
        )
    }
}

/**
 * Removes raw Markdown signs (`#`–`######`, `**`, `__`, backticks, horizontal rules,
 * inline emphasis asterisks) while preserving math expressions such as `x > 0`, `a * b`,
 * Unicode symbols (`∪`, `∩`, `⊆`, `∅`), and non-Latin scripts.
 */
fun stripMarkdownSigns(raw: String): String {
    if (raw.isEmpty()) return raw
    return raw
        .replace("\r\n", "\n")
        .lineSequence()
        .map { line ->
            val trimmed = line.trim()
            when {
                HorizontalRuleRegex.matches(trimmed) -> ""
                else -> {
                    var cleaned = trimmed
                        .replace(LeadingHeadingHashesRegex, "")
                        .replace(TrailingHeadingHashesRegex, "")
                        .replace(BlockquotePrefixRegex, "")
                    cleaned = cleaned
                        .replace(BoldDoubleAsteriskRegex, "$1")
                        .replace(BoldDoubleUnderscoreRegex, "$1")
                        .replace(InlineBacktickRegex, "$1")
                        .replace(ItalicSingleAsteriskRegex, "$1")
                        .replace(StandaloneStarDoubleRegex, "")
                        .replace("`", "")
                        .replace(Regex("""^(?:[*]|[-])\s+"""), "• ")
                        .replace(MultiSpaceRegex, " ")
                        .trim()
                    cleaned
                }
            }
        }
        .joinToString("\n")
        .replace(Regex("""\n{3,}"""), "\n\n")
        .trim()
}

/**
 * Builds a rich AnnotatedString with colorful bold terms, tinted monospace formula/code spans,
 * and italicized emphasis while ensuring zero stray Markdown symbols appear on screen.
 */
fun buildStyledStudyAnnotatedString(
    raw: String,
    palette: SmartStudentPalette,
    boldColor: Color = if (palette.isDark) Color(0xFF93C5FD) else Color(0xFF1E3A8A),
    bodyColor: Color = palette.textPrimary,
    formulaColor: Color = studyFormulaInkColor(palette),
    formulaBg: Color = studyFormulaBgColor(palette),
    autoBoldLeadColon: Boolean = false,
): AnnotatedString {
    val cleanedInput = raw
        .replace(LeadingHeadingHashesRegex, "")
        .replace(TrailingHeadingHashesRegex, "")
        .replace(BlockquotePrefixRegex, "")
        .trim()

    val hasInlineBold = cleanedInput.contains("**") || cleanedInput.contains("__")

    return buildAnnotatedString {
        val colonIdx = if (autoBoldLeadColon && !hasInlineBold) cleanedInput.indexOf(':') else -1
        val contentToParse = if (colonIdx in 2..48) {
            val lead = cleanedInput.substring(0, colonIdx + 1)
                .replace("`", "")
                .replace(StandaloneStarDoubleRegex, "")
            withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = boldColor)) {
                append(lead)
            }
            cleanedInput.substring(colonIdx + 1)
        } else {
            cleanedInput
        }

        var cursor = 0
        for (match in InlineTokenRegex.findAll(contentToParse)) {
            if (match.range.first > cursor) {
                val plain = contentToParse.substring(cursor, match.range.first)
                    .replace(StandaloneStarDoubleRegex, "")
                    .replace("`", "")
                withStyle(SpanStyle(color = bodyColor)) {
                    append(plain)
                }
            }
            val boldAsterisk = match.groups[1]?.value
            val boldUnderscore = match.groups[2]?.value
            val codeSpan = match.groups[3]?.value
            val italicSpan = match.groups[4]?.value

            when {
                boldAsterisk != null -> {
                    val inner = boldAsterisk.replace("`", "").replace(StandaloneStarDoubleRegex, "")
                    withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = boldColor)) {
                        append(inner)
                    }
                }
                boldUnderscore != null -> {
                    val inner = boldUnderscore.replace("`", "").replace(StandaloneStarDoubleRegex, "")
                    withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = boldColor)) {
                        append(inner)
                    }
                }
                codeSpan != null -> {
                    val inner = codeSpan.replace(StandaloneStarDoubleRegex, "")
                    withStyle(
                        SpanStyle(
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.SemiBold,
                            color = formulaColor,
                            background = formulaBg,
                        ),
                    ) {
                        append(" $inner ")
                    }
                }
                italicSpan != null -> {
                    val inner = italicSpan.replace("`", "")
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic, color = bodyColor)) {
                        append(inner)
                    }
                }
            }
            cursor = match.range.last + 1
        }
        if (cursor < contentToParse.length) {
            val tail = contentToParse.substring(cursor)
                .replace(StandaloneStarDoubleRegex, "")
                .replace("`", "")
            withStyle(SpanStyle(color = bodyColor)) {
                append(tail)
            }
        }
    }
}

sealed class RichStudyBlock {
    data class DisplayUnitTitle(val text: String) : RichStudyBlock()
    data class DisplayUnitSubtitle(val text: String) : RichStudyBlock()
    data class MajorHeading(val text: String, val accent: StudyAccentStyle) : RichStudyBlock()
    data class SubHeading(val text: String, val accent: StudyAccentStyle) : RichStudyBlock()
    data class BulletItem(val text: String, val accent: StudyAccentStyle) : RichStudyBlock()
    data class NumberedItem(val number: String, val text: String, val accent: StudyAccentStyle) : RichStudyBlock()
    data class Callout(
        val tag: String,
        val body: String,
        val accent: StudyAccentStyle,
    ) : RichStudyBlock()
    data object Divider : RichStudyBlock()
    data class Paragraph(val text: String, val accent: StudyAccentStyle) : RichStudyBlock()
}

/**
 * Represents a grouped section (heading + all its bullets/items/paragraphs) rendered inside
 * its own distinct rounded container with a colored border, soft tinted surface, and icon badge.
 */
data class StudySectionGroup(
    val heading: String?,
    val isMajor: Boolean,
    val accent: StudyAccentStyle,
    val bodyBlocks: List<RichStudyBlock>,
)

private fun isUnitDisplayLine(line: String): Boolean {
    val clean = stripMarkdownSigns(line)
    return (clean.startsWith("Unit ", ignoreCase = true) || clean.startsWith("Chapter ", ignoreCase = true)) &&
        clean.length <= 92 &&
        (clean.contains("—") || clean.contains("–") || clean.contains(":"))
}

fun parseRichStudyBlocks(rawText: String, palette: SmartStudentPalette): List<RichStudyBlock> {
    if (rawText.isBlank()) return emptyList()
    val rawLines = rawText.replace("\r\n", "\n").lines()
    val blocks = ArrayList<RichStudyBlock>(rawLines.size)
    var activeAccent = studyAccentForHeading("overview", isMajor = false, palette = palette)
    var expectSubtitleAfterDisplay = false
    var firstNonEmptySeen = false

    for (rawLine in rawLines) {
        val trimmed = rawLine.trim()
        if (trimmed.isEmpty()) {
            expectSubtitleAfterDisplay = false
            continue
        }

        if (HorizontalRuleRegex.matches(trimmed)) {
            blocks.add(RichStudyBlock.Divider)
            expectSubtitleAfterDisplay = false
            continue
        }

        if (trimmed.startsWith("### ") || trimmed.startsWith("## ") || trimmed.startsWith("# ") ||
            trimmed == "###" || trimmed == "##" || trimmed == "#"
        ) {
            val headingText = stripMarkdownSigns(trimmed)
            if (headingText.isNotBlank()) {
                val accent = studyAccentForHeading(headingText, isMajor = true, palette = palette)
                activeAccent = accent
                blocks.add(RichStudyBlock.MajorHeading(headingText, accent))
                firstNonEmptySeen = true
                expectSubtitleAfterDisplay = false
            }
            continue
        }

        if (trimmed.startsWith("####")) {
            val headingText = stripMarkdownSigns(trimmed)
            if (headingText.isNotBlank()) {
                val accent = studyAccentForHeading(headingText, isMajor = false, palette = palette)
                activeAccent = accent
                blocks.add(RichStudyBlock.SubHeading(headingText, accent))
                firstNonEmptySeen = true
                expectSubtitleAfterDisplay = false
            }
            continue
        }

        when {
            trimmed.startsWith("[EXAM ALERT]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = StudyAccentStyle(
                    titleColor = if (palette.isDark) Color(0xFFFCD34D) else Color(0xFFB45309),
                    barColor = GoldAccent,
                    containerColor = palette.goldContainer.copy(alpha = 0.85f),
                    borderColor = GoldAccent.copy(alpha = 0.65f),
                    icon = Icons.Rounded.WarningAmber,
                    badgeLabel = "EXAM ALERT",
                )
                blocks.add(RichStudyBlock.Callout("EXAM ALERT", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[FORMULA]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("formula", isMajor = false, palette = palette)
                blocks.add(RichStudyBlock.Callout("FORMULA", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[COMPARISON]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("key concept", isMajor = false, palette = palette).copy(
                    icon = Icons.AutoMirrored.Rounded.CompareArrows,
                    badgeLabel = "COMPARISON",
                )
                blocks.add(RichStudyBlock.Callout("COMPARISON", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[EXAMPLE]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("example", isMajor = false, palette = palette)
                blocks.add(RichStudyBlock.Callout("EXAMPLE", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[ACTIVITY]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("activity", isMajor = false, palette = palette)
                blocks.add(RichStudyBlock.Callout("ACTIVITY", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[EXERCISE]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("exercise", isMajor = false, palette = palette)
                blocks.add(RichStudyBlock.Callout("EXERCISE", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
            trimmed.startsWith("[TIP]", ignoreCase = true) -> {
                val body = trimmed.substringAfter(']').trim()
                val accent = studyAccentForHeading("tip", isMajor = false, palette = palette)
                blocks.add(RichStudyBlock.Callout("STUDY TIP", body, accent))
                expectSubtitleAfterDisplay = false
                continue
            }
        }

        if (!firstNonEmptySeen && isUnitDisplayLine(trimmed)) {
            val clean = stripMarkdownSigns(trimmed)
            blocks.add(RichStudyBlock.DisplayUnitTitle(clean))
            firstNonEmptySeen = true
            expectSubtitleAfterDisplay = true
            continue
        }

        val bulletMatch = BulletItemRegex.matchEntire(trimmed)
        if (bulletMatch != null) {
            val body = bulletMatch.groupValues[1].trim()
            blocks.add(RichStudyBlock.BulletItem(body, activeAccent))
            firstNonEmptySeen = true
            expectSubtitleAfterDisplay = false
            continue
        }

        val numberedMatch = NumberedItemRegex.matchEntire(trimmed)
        if (numberedMatch != null) {
            val num = numberedMatch.groupValues[1]
            val body = numberedMatch.groupValues[2].trim()
            blocks.add(RichStudyBlock.NumberedItem(num, body, activeAccent))
            firstNonEmptySeen = true
            expectSubtitleAfterDisplay = false
            continue
        }

        val unquoted = trimmed.replace(BlockquotePrefixRegex, "")

        if (expectSubtitleAfterDisplay && unquoted.length <= 120 && !unquoted.endsWith(".")) {
            blocks.add(RichStudyBlock.DisplayUnitSubtitle(stripMarkdownSigns(unquoted)))
            expectSubtitleAfterDisplay = false
            continue
        }

        val cleanPreview = stripMarkdownSigns(unquoted)
        // Promote short standalone section headers (including "Activity 1.2:", "Exercise 2:", "Main Points:", "Review Questions")
        if (cleanPreview.length in 3..68 &&
            !cleanPreview.contains(". ") &&
            (cleanPreview.endsWith(":") || StandaloneSectionLabelRegex.matches(cleanPreview))
        ) {
            val headingLabel = cleanPreview.removeSuffix(":").trim()
            val accent = studyAccentForHeading(headingLabel, isMajor = false, palette = palette)
            activeAccent = accent
            blocks.add(RichStudyBlock.SubHeading(headingLabel, accent))
            firstNonEmptySeen = true
            expectSubtitleAfterDisplay = false
            continue
        }

        // Also promote "Activity 1.2: <inline description>" / "Note: <inline>" into its own heading + paragraph container
        val colonIdx = cleanPreview.indexOf(':')
        if (colonIdx in 3..34 && StandaloneSectionLabelRegex.matches(cleanPreview.substring(0, colonIdx).trim())) {
            val headingLabel = cleanPreview.substring(0, colonIdx).trim()
            val restBody = unquoted.substringAfter(':', "").trim()
            val accent = studyAccentForHeading(headingLabel, isMajor = false, palette = palette)
            activeAccent = accent
            blocks.add(RichStudyBlock.SubHeading(headingLabel, accent))
            if (restBody.isNotBlank()) {
                blocks.add(RichStudyBlock.Paragraph(restBody, accent))
            }
            firstNonEmptySeen = true
            expectSubtitleAfterDisplay = false
            continue
        }

        blocks.add(RichStudyBlock.Paragraph(unquoted, activeAccent))
        firstNonEmptySeen = true
        expectSubtitleAfterDisplay = false
    }

    return blocks
}

/**
 * Groups flat blocks into distinct section containers so every Main Points, Objectives,
 * Concepts, Activities, Exercises, Examples, Formulas, Notes, and Summary block renders
 * inside its own dedicated bordered card with a matching accent header.
 */
fun groupRichStudyBlocks(blocks: List<RichStudyBlock>, palette: SmartStudentPalette): List<StudySectionGroup> {
    if (blocks.isEmpty()) return emptyList()
    val groups = ArrayList<StudySectionGroup>()
    var currentHeading: String? = null
    var currentIsMajor = false
    var currentAccent = studyAccentForHeading("overview", isMajor = false, palette = palette)
    var currentBody = ArrayList<RichStudyBlock>()

    fun flush() {
        if (currentHeading != null || currentBody.isNotEmpty()) {
            groups.add(
                StudySectionGroup(
                    heading = currentHeading,
                    isMajor = currentIsMajor,
                    accent = currentAccent,
                    bodyBlocks = currentBody.toList(),
                ),
            )
            currentHeading = null
            currentIsMajor = false
            currentBody = ArrayList()
        }
    }

    for (block in blocks) {
        when (block) {
            is RichStudyBlock.DisplayUnitTitle,
            is RichStudyBlock.DisplayUnitSubtitle,
            -> {
                if (currentHeading != null) flush()
                if (currentHeading == null && currentBody.isEmpty()) {
                    currentAccent = studyAccentForHeading("textbook", isMajor = true, palette = palette)
                }
                currentBody.add(block)
            }
            is RichStudyBlock.MajorHeading -> {
                flush()
                currentHeading = block.text
                currentIsMajor = true
                currentAccent = block.accent
            }
            is RichStudyBlock.SubHeading -> {
                flush()
                currentHeading = block.text
                currentIsMajor = false
                currentAccent = block.accent
            }
            is RichStudyBlock.Callout -> {
                flush()
                groups.add(
                    StudySectionGroup(
                        heading = null,
                        isMajor = false,
                        accent = block.accent,
                        bodyBlocks = listOf(block),
                    ),
                )
            }
            RichStudyBlock.Divider -> {
                flush()
            }
            else -> {
                currentBody.add(block)
            }
        }
    }
    flush()
    return groups
}

/**
 * Renders a complete course lesson, sub-lesson, worked example, or textbook chapter
 * where EVERY function (Main Points, Objectives, Key Concepts, Activities, Exercises,
 * Formulas, Examples, Notes, Summary) lives inside its own distinct bordered container.
 */
@Composable
fun RichStudyContentColumn(
    rawText: String,
    palette: SmartStudentPalette,
    modifier: Modifier = Modifier,
    fontSizeSp: Float = 16.5f,
    skipLeadingUnitTitle: Boolean = false,
) {
    val groups = remember(rawText, palette.isDark, palette.accentPrimary, skipLeadingUnitTitle) {
        val parsed = parseRichStudyBlocks(rawText, palette)
        val filtered = if (skipLeadingUnitTitle && parsed.firstOrNull() is RichStudyBlock.DisplayUnitTitle) {
            parsed.drop(1)
        } else {
            parsed
        }
        groupRichStudyBlocks(filtered, palette)
    }
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        groups.forEach { group ->
            RichStudySectionCard(group = group, palette = palette, fontSizeSp = fontSizeSp)
        }
    }
}

/**
 * Renders a single distinct section container with a colored border, soft tinted surface,
 * glowing left accent bar, icon header badge, and styled inner items.
 */
@Composable
fun RichStudySectionCard(
    group: StudySectionGroup,
    palette: SmartStudentPalette,
    fontSizeSp: Float = 16.5f,
) {
    // Standalone callouts already render as complete bordered cards
    if (group.heading == null && group.bodyBlocks.size == 1 && group.bodyBlocks.first() is RichStudyBlock.Callout) {
        RichStudyBlockView(block = group.bodyBlocks.first(), palette = palette, fontSizeSp = fontSizeSp)
        return
    }

    // Headerless opening intro block (e.g., Unit Title + Subtitle)
    if (group.heading == null) {
        val accent = group.accent
        val isDisplayOnly = group.bodyBlocks.all {
            it is RichStudyBlock.DisplayUnitTitle || it is RichStudyBlock.DisplayUnitSubtitle
        }
        if (isDisplayOnly) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp, vertical = 2.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                group.bodyBlocks.forEach { block ->
                    RichStudyBlockView(block = block, palette = palette, fontSizeSp = fontSizeSp)
                }
            }
        } else {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (palette.isDark) accent.containerColor.copy(alpha = 0.55f) else accent.containerColor.copy(alpha = 0.65f),
                border = BorderStroke(1.5.dp, accent.borderColor.copy(alpha = 0.72f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    group.bodyBlocks.forEach { block ->
                        RichStudyBlockView(block = block, palette = palette, fontSizeSp = fontSizeSp)
                    }
                }
            }
        }
        return
    }

    // Dedicated, unmistakably styled container for every section heading & its items!
    val accent = group.accent
    val cardBg = if (palette.isDark) accent.containerColor.copy(alpha = 0.58f) else accent.containerColor
    val borderStrokeWidth = if (group.isMajor) 2.dp else 1.5.dp
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = cardBg,
        border = BorderStroke(borderStrokeWidth, accent.borderColor),
        shadowElevation = if (palette.isDark) 0.dp else 1.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
        ) {
            Box(
                modifier = Modifier
                    .width(5.dp)
                    .fillMaxHeight()
                    .background(
                        Brush.verticalGradient(
                            listOf(accent.barColor, accent.titleColor),
                        ),
                    ),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp, vertical = 13.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(if (group.isMajor) 34.dp else 30.dp)
                            .clip(RoundedCornerShape(9.dp))
                            .background(accent.barColor.copy(alpha = if (palette.isDark) 0.28f else 0.14f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = accent.icon,
                            contentDescription = null,
                            tint = accent.titleColor,
                            modifier = Modifier.size(if (group.isMajor) 20.dp else 17.dp),
                        )
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = accent.barColor.copy(alpha = if (palette.isDark) 0.24f else 0.12f),
                        ) {
                            Text(
                                text = accent.badgeLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.7.sp,
                                ),
                                color = accent.titleColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            )
                        }
                        Text(
                            text = group.heading,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = (if (group.isMajor) fontSizeSp + 1.5f else fontSizeSp + 0.2f).sp,
                                fontWeight = FontWeight.ExtraBold,
                                lineHeight = (if (group.isMajor) fontSizeSp + 7.5f else fontSizeSp + 6f).sp,
                            ),
                            color = accent.titleColor,
                        )
                    }
                }
                if (group.bodyBlocks.isNotEmpty()) {
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = accent.borderColor.copy(alpha = 0.55f),
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        group.bodyBlocks.forEach { block ->
                            RichStudyBlockView(
                                block = block,
                                palette = palette,
                                fontSizeSp = fontSizeSp,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RichStudyBlockView(
    block: RichStudyBlock,
    palette: SmartStudentPalette,
    fontSizeSp: Float = 16.5f,
) {
    when (block) {
        is RichStudyBlock.DisplayUnitTitle -> {
            val titleColor = defaultStudyUnitTitleColor(palette)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = block.text,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontSize = (fontSizeSp + 3.5f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = (fontSizeSp + 9.5f).sp,
                    ),
                    color = titleColor,
                )
                Box(
                    modifier = Modifier
                        .width(58.dp)
                        .height(3.5.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    titleColor,
                                    defaultStudySubtitleColor(palette),
                                ),
                            ),
                        ),
                )
            }
        }

        is RichStudyBlock.DisplayUnitSubtitle -> {
            Text(
                text = block.text,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = (fontSizeSp - 0.5f).sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = (fontSizeSp + 6f).sp,
                ),
                color = defaultStudySubtitleColor(palette),
                modifier = Modifier.padding(bottom = 2.dp),
            )
        }

        is RichStudyBlock.MajorHeading -> {
            val accent = block.accent
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = accent.containerColor,
                border = BorderStroke(1.5.dp, accent.borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 2.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = accent.icon,
                        contentDescription = null,
                        tint = accent.titleColor,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = block.text,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = (fontSizeSp + 1.5f).sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = (fontSizeSp + 7.5f).sp,
                        ),
                        color = accent.titleColor,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        is RichStudyBlock.SubHeading -> {
            val accent = block.accent
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp, bottom = 1.dp),
            ) {
                Icon(
                    imageVector = accent.icon,
                    contentDescription = null,
                    tint = accent.titleColor,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = block.text,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = (fontSizeSp + 0.5f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = (fontSizeSp + 6f).sp,
                    ),
                    color = accent.titleColor,
                )
            }
        }

        is RichStudyBlock.BulletItem -> {
            val accent = block.accent
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 2.dp, top = 1.dp, bottom = 1.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier = Modifier
                        .padding(top = (fontSizeSp * 0.54f).dp)
                        .size(7.5.dp)
                        .clip(CircleShape)
                        .background(accent.barColor),
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = buildStyledStudyAnnotatedString(
                        raw = block.text,
                        palette = palette,
                        boldColor = accent.titleColor,
                        bodyColor = palette.textPrimary,
                        autoBoldLeadColon = true,
                    ),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = fontSizeSp.sp,
                        lineHeight = (fontSizeSp + 9f).sp,
                    ),
                    modifier = Modifier.weight(1f),
                )
            }
        }

        is RichStudyBlock.NumberedItem -> {
            val accent = block.accent
            Surface(
                shape = RoundedCornerShape(9.dp),
                color = if (palette.isDark) Color(0xFF0F172A).copy(alpha = 0.55f) else Color.White.copy(alpha = 0.72f),
                border = BorderStroke(1.dp, accent.borderColor.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = accent.barColor.copy(alpha = if (palette.isDark) 0.28f else 0.16f),
                        border = BorderStroke(1.dp, accent.borderColor),
                        modifier = Modifier.padding(top = 1.dp),
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = block.number,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 12.5.sp,
                                ),
                                color = accent.titleColor,
                            )
                        }
                    }
                    Text(
                        text = buildStyledStudyAnnotatedString(
                            raw = block.text,
                            palette = palette,
                            boldColor = accent.titleColor,
                            bodyColor = palette.textPrimary,
                            autoBoldLeadColon = true,
                        ),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = fontSizeSp.sp,
                            lineHeight = (fontSizeSp + 8.5f).sp,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        is RichStudyBlock.Callout -> {
            val accent = block.accent
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = accent.containerColor,
                border = BorderStroke(1.5.dp, accent.borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                ) {
                    Box(
                        modifier = Modifier
                            .width(5.dp)
                            .fillMaxHeight()
                            .background(accent.barColor),
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 13.dp, vertical = 11.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = accent.icon,
                                contentDescription = null,
                                tint = accent.titleColor,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = block.tag,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.6.sp,
                                ),
                                color = accent.titleColor,
                            )
                        }
                        Text(
                            text = buildStyledStudyAnnotatedString(
                                raw = block.body,
                                palette = palette,
                                boldColor = accent.titleColor,
                                bodyColor = palette.textPrimary,
                            ),
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (fontSizeSp - 0.5f).sp,
                                lineHeight = (fontSizeSp + 8f).sp,
                                fontWeight = FontWeight.Medium,
                            ),
                        )
                    }
                }
            }
        }

        RichStudyBlock.Divider -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .height(1.5.dp)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color.Transparent,
                                palette.softBorder,
                                Color.Transparent,
                            ),
                        ),
                    ),
            )
        }

        is RichStudyBlock.Paragraph -> {
            Text(
                text = buildStyledStudyAnnotatedString(
                    raw = block.text,
                    palette = palette,
                    boldColor = block.accent.titleColor,
                    bodyColor = palette.textPrimary,
                ),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = fontSizeSp.sp,
                    lineHeight = (fontSizeSp + 9.5f).sp,
                ),
            )
        }
    }
}

/**
 * Extracts a clean, sign-free unit display title if present at the top of a textbook unit
 * or course lesson body, so hero headers can display it beautifully without duplicating signs.
 */
fun extractCleanUnitDisplayTitle(rawText: String, fallback: String): String {
    val firstNonEmpty = rawText.lineSequence()
        .map { it.trim() }
        .firstOrNull { it.isNotEmpty() }
        ?: return stripMarkdownSigns(fallback)
    val clean = stripMarkdownSigns(firstNonEmpty)
    return if (isUnitDisplayLine(clean) || firstNonEmpty.startsWith("#")) {
        clean.ifBlank { stripMarkdownSigns(fallback) }
    } else {
        stripMarkdownSigns(fallback)
    }
}

/**
 * Splits long study text into balanced reading cards while never leaving a Markdown
 * heading orphaned by itself at the bottom of a card.
 */
fun splitRichStudyParagraphs(text: String, maxChunkChars: Int = 1400): List<String> {
    if (text.isBlank()) return emptyList()
    val rawBlocks = text.replace("\r\n", "\n")
        .split(Regex("""\n\s*\n"""))
        .map { it.trim() }
        .filter { it.isNotEmpty() }
    if (rawBlocks.isEmpty()) return emptyList()

    val out = ArrayList<String>(rawBlocks.size)
    val buffer = StringBuilder()

    fun flush() {
        if (buffer.isNotEmpty()) {
            out.add(buffer.toString().trim())
            buffer.setLength(0)
        }
    }

    var idx = 0
    while (idx < rawBlocks.size) {
        val block = rawBlocks[idx]
        val isSoloHeading = block.lines().size == 1 && block.trimStart().startsWith("#")
        val combinedBlock = if (isSoloHeading && idx + 1 < rawBlocks.size) {
            val next = rawBlocks[idx + 1]
            idx += 1
            "$block\n$next"
        } else {
            block
        }

        if (combinedBlock.length <= maxChunkChars) {
            if (buffer.length + combinedBlock.length + 2 <= maxChunkChars) {
                if (buffer.isNotEmpty()) buffer.append("\n\n")
                buffer.append(combinedBlock)
            } else {
                flush()
                buffer.append(combinedBlock)
            }
        } else {
            flush()
            var start = 0
            while (start < combinedBlock.length) {
                var end = (start + maxChunkChars).coerceAtMost(combinedBlock.length)
                if (end < combinedBlock.length) {
                    val nl = combinedBlock.lastIndexOf('\n', end)
                    val sp = combinedBlock.lastIndexOf(' ', end)
                    end = when {
                        nl > start + 260 -> nl
                        sp > start + 260 -> sp
                        else -> end
                    }
                }
                val slice = combinedBlock.substring(start, end).trim()
                if (slice.isNotEmpty()) out.add(slice)
                start = end
            }
        }
        idx += 1
    }
    flush()
    return out
}
