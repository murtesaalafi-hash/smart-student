package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.OutfitFontFamily
import com.example.model.AcademicStream
import com.example.model.GradeLevel
import com.example.model.SubjectTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private enum class CanonicalCoverSubject {
    ENGLISH,
    MATHEMATICS,
    PHYSICS,
    CHEMISTRY,
    BIOLOGY,
    IT,
    ECONOMICS,
    CITIZENSHIP,
    GEOGRAPHY,
    HISTORY,
    HPE,
    AGRICULTURE,
    AMHARIC,
    SAT,
}

private fun normalizeCoverSubject(subject: String): CanonicalCoverSubject {
    val s = subject.trim().lowercase()
    return when {
        s.contains("amharic") || s.contains("አማርኛ") -> CanonicalCoverSubject.AMHARIC
        s.contains("english") -> CanonicalCoverSubject.ENGLISH
        s.contains("sat") || s.contains("aptitude") -> CanonicalCoverSubject.SAT
        s.contains("math") -> CanonicalCoverSubject.MATHEMATICS
        s.contains("phys") -> CanonicalCoverSubject.PHYSICS
        s.contains("chem") -> CanonicalCoverSubject.CHEMISTRY
        s.contains("bio") -> CanonicalCoverSubject.BIOLOGY
        s.contains("ict") || s.contains("information") || Regex("\\bai\\b").containsMatchIn(s) || s.contains("artificial intelligence") || s.contains("computer") -> CanonicalCoverSubject.IT
        s.contains("econ") -> CanonicalCoverSubject.ECONOMICS
        s.contains("citizen") || s.contains("civic") -> CanonicalCoverSubject.CITIZENSHIP
        s.contains("geo") -> CanonicalCoverSubject.GEOGRAPHY
        s.contains("hist") -> CanonicalCoverSubject.HISTORY
        s.contains("health") || s.contains("physical") || s == "hpe" -> CanonicalCoverSubject.HPE
        s.contains("agri") -> CanonicalCoverSubject.AGRICULTURE
        else -> CanonicalCoverSubject.MATHEMATICS
    }
}

@DrawableRes
fun courseCoverResId(
    grade: GradeLevel,
    stream: AcademicStream?,
    subject: String,
): Int {
    val canonical = normalizeCoverSubject(subject)
    val isSocial = stream == AcademicStream.SOCIAL_SCIENCE
    return when (grade) {
        GradeLevel.GRADE_9 -> when (canonical) {
            CanonicalCoverSubject.AMHARIC -> R.drawable.cover_g9_amharic
            CanonicalCoverSubject.ENGLISH -> R.drawable.cover_g9_english
            CanonicalCoverSubject.MATHEMATICS -> R.drawable.cover_g9_mathematics
            CanonicalCoverSubject.PHYSICS -> R.drawable.cover_g9_physics
            CanonicalCoverSubject.CHEMISTRY -> R.drawable.cover_g9_chemistry
            CanonicalCoverSubject.BIOLOGY -> R.drawable.cover_g9_biology
            CanonicalCoverSubject.IT -> R.drawable.cover_g9_it
            CanonicalCoverSubject.ECONOMICS -> R.drawable.cover_g9_economics
            CanonicalCoverSubject.CITIZENSHIP -> R.drawable.cover_g9_citizenship
            CanonicalCoverSubject.GEOGRAPHY -> R.drawable.cover_g9_geography
            CanonicalCoverSubject.HISTORY -> R.drawable.cover_g9_history
            CanonicalCoverSubject.HPE -> R.drawable.cover_g9_hpe
            CanonicalCoverSubject.AGRICULTURE -> R.drawable.cover_g11_nat_agriculture
            CanonicalCoverSubject.SAT -> R.drawable.cover_g12_nat_mathematics
        }
        GradeLevel.GRADE_10 -> when (canonical) {
            CanonicalCoverSubject.AMHARIC -> R.drawable.cover_g10_amharic
            CanonicalCoverSubject.ENGLISH -> R.drawable.cover_g10_english
            CanonicalCoverSubject.MATHEMATICS -> R.drawable.cover_g10_mathematics
            CanonicalCoverSubject.PHYSICS -> R.drawable.cover_g10_physics
            CanonicalCoverSubject.CHEMISTRY -> R.drawable.cover_g10_chemistry
            CanonicalCoverSubject.BIOLOGY -> R.drawable.cover_g10_biology
            CanonicalCoverSubject.IT -> R.drawable.cover_g10_it
            CanonicalCoverSubject.ECONOMICS -> R.drawable.cover_g10_economics
            CanonicalCoverSubject.CITIZENSHIP -> R.drawable.cover_g10_citizenship
            CanonicalCoverSubject.GEOGRAPHY -> R.drawable.cover_g10_geography
            CanonicalCoverSubject.HISTORY -> R.drawable.cover_g10_history
            CanonicalCoverSubject.HPE -> R.drawable.cover_g10_hpe
            CanonicalCoverSubject.AGRICULTURE -> R.drawable.cover_g11_nat_agriculture
            CanonicalCoverSubject.SAT -> R.drawable.cover_g12_nat_mathematics
        }
        GradeLevel.GRADE_11 -> when (canonical) {
            CanonicalCoverSubject.AMHARIC -> R.drawable.cover_g11_amharic
            CanonicalCoverSubject.ENGLISH -> if (isSocial) R.drawable.cover_g11_soc_english else R.drawable.cover_g11_nat_english
            CanonicalCoverSubject.MATHEMATICS -> if (isSocial) R.drawable.cover_g11_soc_mathematics else R.drawable.cover_g11_nat_mathematics
            CanonicalCoverSubject.PHYSICS -> R.drawable.cover_g11_nat_physics
            CanonicalCoverSubject.CHEMISTRY -> R.drawable.cover_g11_nat_chemistry
            CanonicalCoverSubject.BIOLOGY -> R.drawable.cover_g11_nat_biology
            CanonicalCoverSubject.IT -> if (isSocial) R.drawable.cover_g11_soc_it else R.drawable.cover_g11_nat_it
            CanonicalCoverSubject.ECONOMICS -> R.drawable.cover_g11_soc_economics
            CanonicalCoverSubject.CITIZENSHIP -> R.drawable.cover_g10_citizenship
            CanonicalCoverSubject.GEOGRAPHY -> R.drawable.cover_g11_soc_geography
            CanonicalCoverSubject.HISTORY -> R.drawable.cover_g11_soc_history
            CanonicalCoverSubject.HPE -> R.drawable.cover_g10_hpe
            CanonicalCoverSubject.AGRICULTURE -> R.drawable.cover_g11_nat_agriculture
            CanonicalCoverSubject.SAT -> R.drawable.cover_g12_nat_mathematics
        }
        GradeLevel.GRADE_12 -> when (canonical) {
            CanonicalCoverSubject.AMHARIC -> R.drawable.cover_g12_amharic
            CanonicalCoverSubject.ENGLISH -> if (isSocial) R.drawable.cover_g12_soc_english else R.drawable.cover_g12_nat_english
            CanonicalCoverSubject.MATHEMATICS -> if (isSocial) R.drawable.cover_g12_soc_mathematics else R.drawable.cover_g12_nat_mathematics
            CanonicalCoverSubject.PHYSICS -> R.drawable.cover_g12_nat_physics
            CanonicalCoverSubject.CHEMISTRY -> R.drawable.cover_g12_nat_chemistry
            CanonicalCoverSubject.BIOLOGY -> R.drawable.cover_g12_nat_biology
            CanonicalCoverSubject.IT -> if (isSocial) R.drawable.cover_g12_soc_it else R.drawable.cover_g12_nat_it
            CanonicalCoverSubject.ECONOMICS -> R.drawable.cover_g12_soc_economics
            CanonicalCoverSubject.CITIZENSHIP -> R.drawable.cover_g10_citizenship
            CanonicalCoverSubject.GEOGRAPHY -> R.drawable.cover_g12_soc_geography
            CanonicalCoverSubject.HISTORY -> R.drawable.cover_g12_soc_history
            CanonicalCoverSubject.HPE -> R.drawable.cover_g10_hpe
            CanonicalCoverSubject.AGRICULTURE -> R.drawable.cover_g12_nat_agriculture
            CanonicalCoverSubject.SAT -> R.drawable.cover_g12_nat_mathematics
        }
    }
}

@Composable
fun SeparatedCourseCover(
    grade: GradeLevel,
    stream: AcademicStream?,
    subject: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 6.dp,
    borderColor: Color = Color.White.copy(alpha = 0.85f),
) {
    val shape = RoundedCornerShape(cornerRadius)
    val canonical = normalizeCoverSubject(subject)
    if (canonical == CanonicalCoverSubject.SAT) {
        Box(
            modifier = modifier
                .shadow(1.5.dp, shape)
                .clip(shape)
                .border(1.dp, borderColor, shape),
        ) {
            CourseCardArtwork(
                theme = SubjectTheme.SAT,
                grade = null,
                stream = null,
                subject = null,
                modifier = Modifier.fillMaxSize(),
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = Color(0xFF1E1B4B).copy(alpha = 0.88f),
                ) {
                    Text(
                        text = "SAT",
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        letterSpacing = 1.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    )
                }
            }
        }
        return
    }
    val resId = courseCoverResId(grade = grade, stream = stream, subject = subject)
    Box(
        modifier = modifier
            .shadow(1.5.dp, shape)
            .clip(shape)
            .border(1.dp, borderColor, shape),
    ) {
        Image(
            painter = painterResource(id = resId),
            contentDescription = contentDescription,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

/**
 * Unique National Entrance Exam booklet cover distinct from textbook & course covers.
 * Displays an EUEE crest banner, subject emblem, optional year & booklet/subject badge,
 * without showing any Grade label.
 */
@Composable
fun EntranceExamCoverArtwork(
    subject: String,
    theme: SubjectTheme,
    examYear: Int? = null,
    stream: AcademicStream? = null,
    subjectCode: String? = null,
    bookletCode: String? = null,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 6.dp,
) {
    val shape = RoundedCornerShape(cornerRadius)
    val (topColor, midColor, bottomColor, ribbonColor) = when (theme) {
        SubjectTheme.MATH -> listOf(Color(0xFF0F172A), Color(0xFF1E3A8A), Color(0xFF1D4ED8), Color(0xFFF59E0B))
        SubjectTheme.PHYSICS -> listOf(Color(0xFF0C1A33), Color(0xFF0369A1), Color(0xFF0EA5E9), Color(0xFFFBBF24))
        SubjectTheme.CHEMISTRY -> listOf(Color(0xFF1E1B4B), Color(0xFF4338CA), Color(0xFF6366F1), Color(0xFFF59E0B))
        SubjectTheme.BIOLOGY -> listOf(Color(0xFF052E16), Color(0xFF15803D), Color(0xFF16A34A), Color(0xFFFACC15))
        SubjectTheme.ENGLISH -> listOf(Color(0xFF2E1065), Color(0xFF6D28D9), Color(0xFF8B5CF6), Color(0xFFFDE047))
        SubjectTheme.HISTORY -> listOf(Color(0xFF451A03), Color(0xFF9A3412), Color(0xFFD97706), Color(0xFFFEF08A))
        SubjectTheme.GEOGRAPHY -> listOf(Color(0xFF042F2E), Color(0xFF0F766E), Color(0xFF14B8A6), Color(0xFFFDE047))
        SubjectTheme.ECONOMICS -> listOf(Color(0xFF064E3B), Color(0xFF047857), Color(0xFF10B981), Color(0xFFFBBF24))
        SubjectTheme.CITIZENSHIP -> listOf(Color(0xFF172554), Color(0xFF1E40AF), Color(0xFF0284C7), Color(0xFFFACC15))
        SubjectTheme.SAT -> listOf(Color(0xFF1E1B4B), Color(0xFF312E81), Color(0xFF4F46E5), Color(0xFFFBBF24))
        SubjectTheme.ICT, SubjectTheme.AI_DATA -> listOf(Color(0xFF082F49), Color(0xFF0E7490), Color(0xFF06B6D4), Color(0xFFFDE047))
        SubjectTheme.AGRICULTURE -> listOf(Color(0xFF14532D), Color(0xFF3F6212), Color(0xFF65A30D), Color(0xFFFEF08A))
        SubjectTheme.HPE -> listOf(Color(0xFF4C0519), Color(0xFF9F1239), Color(0xFFE11D48), Color(0xFFFDE047))
    }

    Box(
        modifier = modifier
            .shadow(1.5.dp, shape)
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(topColor, midColor, bottomColor),
                    start = Offset.Zero,
                    end = Offset(220f, 320f),
                ),
            )
            .border(1.dp, ribbonColor.copy(alpha = 0.85f), shape),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Subtle national exam seal rings in background
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = w * 0.56f,
                center = Offset(w * 0.80f, h * 0.24f),
                style = Stroke(width = w * 0.025f),
            )
            drawCircle(
                color = ribbonColor.copy(alpha = 0.14f),
                radius = w * 0.42f,
                center = Offset(w * 0.50f, h * 0.54f),
                style = Stroke(width = w * 0.018f),
            )

            // Crisp diagonal gold seal sash at top-right corner
            val sash = Path().apply {
                moveTo(w * 0.55f, 0f)
                lineTo(w, 0f)
                lineTo(w, h * 0.26f)
                close()
            }
            drawPath(sash, ribbonColor.copy(alpha = 0.25f))

            // Draw scaled subject artwork inside the booklet emblem zone
            when (theme) {
                SubjectTheme.MATH -> drawMathArt(w, h)
                SubjectTheme.PHYSICS -> drawPhysicsFlasksArt(w, h)
                SubjectTheme.CHEMISTRY -> drawChemistryMoleculeArt(w, h)
                SubjectTheme.BIOLOGY -> drawBiologyDnaArt(w, h)
                SubjectTheme.HISTORY -> drawHistoryGlobeStandArt(w, h)
                SubjectTheme.GEOGRAPHY -> drawGeographyEarthArt(w, h)
                SubjectTheme.ENGLISH -> drawEnglishLanguageArt(w, h)
                SubjectTheme.ICT, SubjectTheme.AI_DATA -> drawIctChipArt(w, h)
                SubjectTheme.ECONOMICS -> drawEconomicsChartArt(w, h)
                SubjectTheme.CITIZENSHIP -> drawCitizenshipScalesArt(w, h)
                SubjectTheme.AGRICULTURE -> drawAgricultureSproutArt(w, h)
                SubjectTheme.HPE -> drawHpePulseArt(w, h)
                SubjectTheme.SAT -> drawSatCompassArt(w, h)
            }
        }

        // Top EUEE / Year header band
        Surface(
            shape = RoundedCornerShape(bottomEnd = 6.dp),
            color = ribbonColor,
            modifier = Modifier.align(Alignment.TopStart),
        ) {
            Text(
                text = if (examYear != null) "EE $examYear" else "EUEE",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 9.5.sp,
                color = Color(0xFF0F172A),
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            )
        }

        // Bottom Booklet / Subject Short Stamp (never shows Grade 12)
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = Color(0xFF0F172A).copy(alpha = 0.82f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 4.dp, vertical = 4.dp),
        ) {
            val stampText = buildString {
                append(subject.take(4).uppercase())
                val code = bookletCode ?: subjectCode
                if (!code.isNullOrBlank()) append(" #$code")
                else stream?.let { append(" • ${it.shortLabel.take(3).uppercase()}") }
            }
            Text(
                text = stampText,
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 8.5.sp,
                color = Color.White,
                maxLines = 1,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.5.dp),
            )
        }
    }
}

/**
 * Displays the real separated curriculum textbook cover when grade & subject are provided,
 * falling back to glossy gradient + Canvas artwork if called with theme alone.
 */
@Composable
fun CourseCardArtwork(
    theme: SubjectTheme,
    modifier: Modifier = Modifier,
    grade: GradeLevel? = null,
    stream: AcademicStream? = null,
    subject: String? = null,
) {
    if (grade != null && !subject.isNullOrBlank()) {
        SeparatedCourseCover(
            grade = grade,
            stream = stream,
            subject = subject,
            contentDescription = "${grade.label} $subject cover",
            modifier = modifier,
        )
        return
    }

    val shape = RoundedCornerShape(6.dp)
    val bgColors = when (theme) {
        SubjectTheme.MATH -> listOf(Color(0xFFEAF4FF), Color(0xFFB3DAFF), Color(0xFF7CC0FF))
        SubjectTheme.PHYSICS -> listOf(Color(0xFFDCF2FF), Color(0xFF83CEFF), Color(0xFF2B95F6))
        SubjectTheme.CHEMISTRY -> listOf(Color(0xFFEBF5FF), Color(0xFFC2E2FF), Color(0xFF89C7FF))
        SubjectTheme.BIOLOGY -> listOf(Color(0xFFE6F4FF), Color(0xFFB9E1FF), Color(0xFF77C1FF))
        SubjectTheme.HISTORY -> listOf(Color(0xFFDFEFFC), Color(0xFF94CDFF), Color(0xFF449FF8))
        SubjectTheme.GEOGRAPHY -> listOf(Color(0xFFEBF5FF), Color(0xFFAFDCFF), Color(0xFF6BB9FB))
        SubjectTheme.ENGLISH -> listOf(Color(0xFFEDE9FE), Color(0xFFA78BFA), Color(0xFF6366F1))
        SubjectTheme.ICT, SubjectTheme.AI_DATA -> listOf(Color(0xFF0A2A66), Color(0xFF1246A6), Color(0xFF1D6DF2))
        SubjectTheme.ECONOMICS -> listOf(Color(0xFFDCFCE7), Color(0xFF34D399), Color(0xFF0284C7))
        SubjectTheme.CITIZENSHIP -> listOf(Color(0xFFDBEAFE), Color(0xFF60A5FA), Color(0xFF0D9488))
        SubjectTheme.AGRICULTURE -> listOf(Color(0xFFECFCCB), Color(0xFF84CC16), Color(0xFF15803D))
        SubjectTheme.HPE -> listOf(Color(0xFFFFE4E6), Color(0xFFFB7185), Color(0xFFEA580C))
        SubjectTheme.SAT -> listOf(Color(0xFFE0E7FF), Color(0xFF818CF8), Color(0xFF4338CA))
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = bgColors,
                    start = Offset.Zero,
                    end = Offset(280f, 280f),
                ),
            )
            .border(1.dp, Color.White.copy(alpha = 0.72f), shape),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft luminous top-left aura & floating sparkle dots
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.52f), Color.Transparent),
                    center = Offset(w * 0.25f, h * 0.22f),
                    radius = w * 0.62f,
                ),
                radius = w * 0.62f,
                center = Offset(w * 0.25f, h * 0.22f),
            )
            drawCircle(Color.White.copy(alpha = 0.48f), radius = w * 0.022f, center = Offset(w * 0.16f, h * 0.24f))
            drawCircle(Color.White.copy(alpha = 0.38f), radius = w * 0.016f, center = Offset(w * 0.84f, h * 0.20f))
            drawCircle(Color.White.copy(alpha = 0.34f), radius = w * 0.018f, center = Offset(w * 0.82f, h * 0.78f))

            // Ground shadow oval
            drawOval(
                color = Color.Black.copy(alpha = 0.15f),
                topLeft = Offset(w * 0.20f, h * 0.82f),
                size = Size(w * 0.60f, h * 0.09f),
            )

            when (theme) {
                SubjectTheme.MATH -> drawMathArt(w, h)
                SubjectTheme.PHYSICS -> drawPhysicsFlasksArt(w, h)
                SubjectTheme.CHEMISTRY -> drawChemistryMoleculeArt(w, h)
                SubjectTheme.BIOLOGY -> drawBiologyDnaArt(w, h)
                SubjectTheme.HISTORY -> drawHistoryGlobeStandArt(w, h)
                SubjectTheme.GEOGRAPHY -> drawGeographyEarthArt(w, h)
                SubjectTheme.ENGLISH -> drawEnglishLanguageArt(w, h)
                SubjectTheme.ICT, SubjectTheme.AI_DATA -> drawIctChipArt(w, h)
                SubjectTheme.ECONOMICS -> drawEconomicsChartArt(w, h)
                SubjectTheme.CITIZENSHIP -> drawCitizenshipScalesArt(w, h)
                SubjectTheme.AGRICULTURE -> drawAgricultureSproutArt(w, h)
                SubjectTheme.HPE -> drawHpePulseArt(w, h)
                SubjectTheme.SAT -> drawSatCompassArt(w, h)
            }
        }
    }
}

private fun DrawScope.drawMathArt(w: Float, h: Float) {
    // 3D Cobalt Blue Calculator on lower-left (matching image_9df95d62.png & image_e6149423.png)
    drawRoundRect(
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8)),
            start = Offset(w * 0.14f, h * 0.36f),
            end = Offset(w * 0.58f, h * 0.88f),
        ),
        topLeft = Offset(w * 0.14f, h * 0.38f),
        size = Size(w * 0.44f, h * 0.48f),
        cornerRadius = CornerRadius(w * 0.07f, w * 0.07f),
    )
    drawRoundRect(
        color = Color.White.copy(alpha = 0.45f),
        topLeft = Offset(w * 0.14f, h * 0.38f),
        size = Size(w * 0.44f, h * 0.48f),
        cornerRadius = CornerRadius(w * 0.07f, w * 0.07f),
        style = Stroke(width = w * 0.015f),
    )
    // LCD screen
    drawRoundRect(
        color = Color(0xFFE0F2FE),
        topLeft = Offset(w * 0.19f, h * 0.43f),
        size = Size(w * 0.34f, h * 0.10f),
        cornerRadius = CornerRadius(w * 0.02f, w * 0.02f),
    )
    // 3x3 Keypad grid
    for (r in 0..2) {
        for (c in 0..2) {
            val isEqual = (r == 2 && c == 2)
            drawRoundRect(
                color = if (isEqual) Color(0xFFF59E0B) else Color(0xFF1E3A8A),
                topLeft = Offset(w * (0.20f + c * 0.115f), h * (0.57f + r * 0.09f)),
                size = Size(w * 0.085f, h * 0.065f),
                cornerRadius = CornerRadius(w * 0.018f, w * 0.018f),
            )
        }
    }

    // Floating 3D golden Pi on top-left/center
    val piStroke = Stroke(width = w * 0.044f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    drawLine(Color(0xFFF59E0B), Offset(w * 0.27f, h * 0.19f), Offset(w * 0.45f, h * 0.19f), strokeWidth = w * 0.044f, cap = StrokeCap.Round)
    drawLine(Color(0xFFF59E0B), Offset(w * 0.32f, h * 0.19f), Offset(w * 0.31f, h * 0.32f), strokeWidth = w * 0.044f, cap = StrokeCap.Round)
    drawLine(Color(0xFFFBBF24), Offset(w * 0.40f, h * 0.19f), Offset(w * 0.41f, h * 0.32f), strokeWidth = w * 0.044f, cap = StrokeCap.Round)

    // Floating 3D blue Pi on top-right
    drawLine(Color(0xFF2563EB), Offset(w * 0.55f, h * 0.22f), Offset(w * 0.78f, h * 0.22f), strokeWidth = w * 0.048f, cap = StrokeCap.Round)
    drawLine(Color(0xFF3B82F6), Offset(w * 0.61f, h * 0.22f), Offset(w * 0.60f, h * 0.39f), strokeWidth = w * 0.048f, cap = StrokeCap.Round)
    val rightPi = Path().apply {
        moveTo(w * 0.72f, h * 0.22f)
        quadraticTo(w * 0.72f, h * 0.36f, w * 0.76f, h * 0.39f)
    }
    drawPath(rightPi, Color(0xFF1D4ED8), style = piStroke)

    // Plus sign top-left
    drawLine(Color(0xFF2563EB), Offset(w * 0.16f, h * 0.18f), Offset(w * 0.16f, h * 0.28f), strokeWidth = w * 0.038f, cap = StrokeCap.Round)
    drawLine(Color(0xFF2563EB), Offset(w * 0.11f, h * 0.23f), Offset(w * 0.21f, h * 0.23f), strokeWidth = w * 0.038f, cap = StrokeCap.Round)

    // Division & Minus symbols on right
    drawLine(Color(0xFF1D4ED8), Offset(w * 0.68f, h * 0.56f), Offset(w * 0.84f, h * 0.56f), strokeWidth = w * 0.040f, cap = StrokeCap.Round)
    drawCircle(Color(0xFF3B82F6), radius = w * 0.026f, center = Offset(w * 0.76f, h * 0.49f))
    drawCircle(Color(0xFF3B82F6), radius = w * 0.026f, center = Offset(w * 0.76f, h * 0.63f))
    drawCircle(Color(0xFFF59E0B), radius = w * 0.068f, center = Offset(w * 0.74f, h * 0.77f), style = Stroke(width = w * 0.038f))
}

private fun DrawScope.drawPhysicsFlasksArt(w: Float, h: Float) {
    // Glowing Bohr atom with golden-amber nucleus and 3 orbiting electron rings (matching image_9df95d62.png)
    val cx = w * 0.50f
    val cy = h * 0.50f

    // Soft bright aura
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color.White.copy(alpha = 0.65f), Color.Transparent),
            center = Offset(cx, cy),
            radius = w * 0.42f,
        ),
        radius = w * 0.42f,
        center = Offset(cx, cy),
    )

    // Orbit 1 (horizontal ellipse)
    drawOval(
        brush = Brush.horizontalGradient(listOf(Color(0xFFBAE6FD), Color.White, Color(0xFF93C5FD))),
        topLeft = Offset(w * 0.14f, h * 0.34f),
        size = Size(w * 0.72f, h * 0.32f),
        style = Stroke(width = w * 0.030f),
    )
    // Orbit 2 (diagonal vertical-ish arcs)
    drawArc(
        color = Color.White.copy(alpha = 0.88f),
        startAngle = 0f,
        sweepAngle = 360f,
        useCenter = false,
        topLeft = Offset(w * 0.33f, h * 0.14f),
        size = Size(w * 0.34f, h * 0.72f),
        style = Stroke(width = w * 0.030f),
    )
    // Orbit 3 (crossed diagonal halo)
    drawOval(
        color = Color(0xFFE0F2FE).copy(alpha = 0.82f),
        topLeft = Offset(w * 0.22f, h * 0.22f),
        size = Size(w * 0.56f, h * 0.56f),
        style = Stroke(width = w * 0.024f),
    )

    // Central glowing golden nucleus sphere
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFFFEF08A), Color(0xFFF59E0B), Color(0xFFEA580C)),
            center = Offset(cx - w * 0.03f, cy - w * 0.03f),
            radius = w * 0.16f,
        ),
        radius = w * 0.115f,
        center = Offset(cx, cy),
    )
    // Orbiting electron spheres
    drawCircle(Color(0xFFFBBF24), radius = w * 0.038f, center = Offset(w * 0.29f, h * 0.25f))
    drawCircle(Color(0xFF2563EB), radius = w * 0.042f, center = Offset(w * 0.76f, h * 0.62f))
    drawCircle(Color(0xFF60A5FA), radius = w * 0.034f, center = Offset(w * 0.22f, h * 0.64f))
}

private fun DrawScope.drawChemistryMoleculeArt(w: Float, h: Float) {
    // 1. Left Erlenmeyer Flask with bright turquoise solution
    val flaskBody = Path().apply {
        moveTo(w * 0.30f, h * 0.26f)
        lineTo(w * 0.40f, h * 0.26f)
        lineTo(w * 0.40f, h * 0.43f)
        lineTo(w * 0.54f, h * 0.77f)
        quadraticTo(w * 0.56f, h * 0.83f, w * 0.49f, h * 0.83f)
        lineTo(w * 0.21f, h * 0.83f)
        quadraticTo(w * 0.14f, h * 0.83f, w * 0.16f, h * 0.77f)
        lineTo(w * 0.30f, h * 0.43f)
        close()
    }
    drawPath(flaskBody, Color.White.copy(alpha = 0.52f))
    clipPath(flaskBody) {
        drawRect(
            brush = Brush.verticalGradient(listOf(Color(0xFF2DD4BF), Color(0xFF059669))),
            topLeft = Offset(w * 0.14f, h * 0.60f),
            size = Size(w * 0.44f, h * 0.25f),
        )
        drawOval(Color(0xFF99F6E4).copy(alpha = 0.8f), topLeft = Offset(w * 0.21f, h * 0.58f), size = Size(w * 0.28f, h * 0.04f))
    }
    drawPath(flaskBody, Color.White.copy(alpha = 0.88f), style = Stroke(width = w * 0.016f, join = StrokeJoin.Round))
    drawRoundRect(
        color = Color.White.copy(alpha = 0.92f),
        topLeft = Offset(w * 0.275f, h * 0.235f),
        size = Size(w * 0.15f, h * 0.032f),
        cornerRadius = CornerRadius(w * 0.018f, w * 0.018f),
    )

    // 2. Small Lavender Beaker on bottom-right
    val beaker = Path().apply {
        moveTo(w * 0.61f, h * 0.57f)
        lineTo(w * 0.83f, h * 0.57f)
        lineTo(w * 0.81f, h * 0.81f)
        quadraticTo(w * 0.805f, h * 0.835f, w * 0.77f, h * 0.835f)
        lineTo(w * 0.67f, h * 0.835f)
        quadraticTo(w * 0.635f, h * 0.835f, w * 0.63f, h * 0.81f)
        close()
    }
    drawPath(beaker, Color.White.copy(alpha = 0.48f))
    clipPath(beaker) {
        drawRect(
            brush = Brush.verticalGradient(listOf(Color(0xFFA78BFA), Color(0xFF7C3AED))),
            topLeft = Offset(w * 0.60f, h * 0.66f),
            size = Size(w * 0.26f, h * 0.20f),
        )
    }
    drawPath(beaker, Color.White.copy(alpha = 0.88f), style = Stroke(width = w * 0.015f, join = StrokeJoin.Round))

    // 3. 3D Ball-and-Stick Molecule Cluster floating top-right
    val cMain = Offset(w * 0.67f, h * 0.34f)
    val nTop = Offset(w * 0.78f, h * 0.21f)
    val nLeft = Offset(w * 0.54f, h * 0.31f)
    val nBottom = Offset(w * 0.72f, h * 0.49f)
    val nRight = Offset(w * 0.83f, h * 0.37f)

    val bondColor = Color(0xFFE2E8F0)
    listOf(nTop, nLeft, nBottom, nRight).forEach { target ->
        drawLine(bondColor, cMain, target, strokeWidth = w * 0.028f, cap = StrokeCap.Round)
    }

    fun drawAtomSphere(center: Offset, radius: Float, light: Color, dark: Color) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White, light, dark),
                center = Offset(center.x - radius * 0.32f, center.y - radius * 0.32f),
                radius = radius * 1.45f,
            ),
            radius = radius,
            center = center,
        )
    }
    drawAtomSphere(nTop, w * 0.068f, Color(0xFFFBBF24), Color(0xFFEA580C))
    drawAtomSphere(nLeft, w * 0.062f, Color(0xFFF87171), Color(0xFFDC2626))
    drawAtomSphere(nRight, w * 0.056f, Color(0xFF60A5FA), Color(0xFF2563EB))
    drawAtomSphere(nBottom, w * 0.054f, Color(0xFFF59E0B), Color(0xFFB45309))
    drawAtomSphere(cMain, w * 0.088f, Color(0xFF38BDF8), Color(0xFF1D4ED8))
}

private fun DrawScope.drawBiologyDnaArt(w: Float, h: Float) {
    // 1. Diagonal translucent cobalt DNA Double Helix in background (matching image_9df95d62.png)
    val steps = 26
    val strandA = Path()
    val strandB = Path()
    val rungs = mutableListOf<Pair<Offset, Offset>>()

    for (i in 0..steps) {
        val t = i / steps.toFloat()
        val baseX = w * (0.36f + t * 0.46f)
        val baseY = h * (0.76f - t * 0.60f)
        val phase = t * (2.6f * PI.toFloat())
        val amp = w * 0.115f
        val dx = cos(phase) * amp * 0.75f
        val dy = sin(phase) * amp * 0.55f

        val p1 = Offset(baseX - dx, baseY - dy)
        val p2 = Offset(baseX + dx, baseY + dy)
        if (i == 0) {
            strandA.moveTo(p1.x, p1.y)
            strandB.moveTo(p2.x, p2.y)
        } else {
            strandA.lineTo(p1.x, p1.y)
            strandB.lineTo(p2.x, p2.y)
        }
        if (i in 2 until steps step 3) {
            rungs.add(p1 to p2)
        }
    }

    rungs.forEach { (p1, p2) ->
        drawLine(Color(0xFF93C5FD).copy(alpha = 0.85f), p1, p2, strokeWidth = w * 0.022f, cap = StrokeCap.Round)
    }
    drawPath(strandA, brush = Brush.linearGradient(listOf(Color(0xFF2563EB), Color(0xFF60A5FA))), style = Stroke(width = w * 0.046f, cap = StrokeCap.Round))
    drawPath(strandB, brush = Brush.linearGradient(listOf(Color(0xFF38BDF8), Color.White)), style = Stroke(width = w * 0.044f, cap = StrokeCap.Round))

    // 2. Vibrant lush green leaf in foreground-left
    val leafPath = Path().apply {
        moveTo(w * 0.14f, h * 0.80f)
        cubicTo(w * 0.10f, h * 0.46f, w * 0.34f, h * 0.24f, w * 0.58f, h * 0.28f)
        cubicTo(w * 0.62f, h * 0.56f, w * 0.42f, h * 0.76f, w * 0.14f, h * 0.80f)
        close()
    }
    drawPath(
        leafPath,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFFA3E635), Color(0xFF22C55E), Color(0xFF15803D)),
            start = Offset(w * 0.55f, h * 0.26f),
            end = Offset(w * 0.14f, h * 0.80f),
        ),
    )
    drawLine(Color(0xFFDCFCE7).copy(alpha = 0.85f), Offset(w * 0.16f, h * 0.78f), Offset(w * 0.52f, h * 0.32f), strokeWidth = w * 0.024f, cap = StrokeCap.Round)
}

private fun DrawScope.drawHistoryGlobeStandArt(w: Float, h: Float) {
    val cx = w * 0.50f
    val cy = h * 0.45f
    val r = w * 0.255f

    // Stand Pedestal & Base
    drawLine(Color(0xFF78350F), Offset(cx, cy + r + w * 0.02f), Offset(cx, h * 0.80f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
    drawOval(
        brush = Brush.verticalGradient(listOf(Color(0xFFB45309), Color(0xFF78350F))),
        topLeft = Offset(w * 0.30f, h * 0.77f),
        size = Size(w * 0.40f, h * 0.085f),
    )

    // Meridian C-Ring behind/around globe
    drawArc(
        color = Color(0xFF92400E),
        startAngle = -65f,
        sweepAngle = 215f,
        useCenter = false,
        topLeft = Offset(cx - r * 1.18f, cy - r * 1.18f),
        size = Size(r * 2.36f, r * 2.36f),
        style = Stroke(width = w * 0.032f, cap = StrokeCap.Round),
    )

    // Globe Sphere
    val globePath = Path().apply {
        addOval(androidx.compose.ui.geometry.Rect(cx - r, cy - r, cx + r, cy + r))
    }
    drawPath(
        globePath,
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF60A5FA), Color(0xFF2563EB), Color(0xFF1E40AF)),
            center = Offset(cx - r * 0.35f, cy - r * 0.35f),
            radius = r * 1.9f,
        ),
    )
    clipPath(globePath) {
        val continent1 = Path().apply {
            moveTo(cx - r * 0.55f, cy - r * 0.60f)
            cubicTo(cx - r * 0.10f, cy - r * 0.70f, cx + r * 0.15f, cy - r * 0.25f, cx - r * 0.18f, cy + r * 0.15f)
            cubicTo(cx - r * 0.45f, cy + r * 0.45f, cx - r * 0.75f, cy + r * 0.05f, cx - r * 0.55f, cy - r * 0.60f)
            close()
        }
        val continent2 = Path().apply {
            moveTo(cx + r * 0.15f, cy - r * 0.20f)
            cubicTo(cx + r * 0.75f, cy - r * 0.45f, cx + r * 0.85f, cy + r * 0.35f, cx + r * 0.32f, cy + r * 0.62f)
            cubicTo(cx + r * 0.08f, cy + r * 0.35f, cx + r * 0.02f, cy + r * 0.05f, cx + r * 0.15f, cy - r * 0.20f)
            close()
        }
        val landBrush = Brush.verticalGradient(listOf(Color(0xFF84CC16), Color(0xFF16A34A)))
        drawPath(continent1, landBrush)
        drawPath(continent2, landBrush)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.45f), Color.Transparent),
                center = Offset(cx - r * 0.40f, cy - r * 0.42f),
                radius = r * 0.72f,
            ),
            radius = r * 0.72f,
            center = Offset(cx - r * 0.40f, cy - r * 0.42f),
        )
    }
    drawCircle(Color.White.copy(alpha = 0.55f), radius = r, center = Offset(cx, cy), style = Stroke(width = w * 0.015f))
}

private fun DrawScope.drawGeographyEarthArt(w: Float, h: Float) {
    val cx = w * 0.50f
    val cy = h * 0.48f
    val r = w * 0.32f

    val earthPath = Path().apply {
        addOval(androidx.compose.ui.geometry.Rect(cx - r, cy - r, cx + r, cy + r))
    }
    drawPath(
        earthPath,
        brush = Brush.radialGradient(
            colors = listOf(Color(0xFF7DD3FC), Color(0xFF0284C7), Color(0xFF1D4ED8)),
            center = Offset(cx - r * 0.35f, cy - r * 0.35f),
            radius = r * 1.85f,
        ),
    )
    clipPath(earthPath) {
        val landBrush = Brush.linearGradient(listOf(Color(0xFFA3E635), Color(0xFF16A34A)))
        val africaEurasia = Path().apply {
            moveTo(cx - r * 0.10f, cy - r * 0.72f)
            cubicTo(cx + r * 0.65f, cy - r * 0.75f, cx + r * 0.90f, cy - r * 0.15f, cx + r * 0.45f, cy + r * 0.05f)
            cubicTo(cx + r * 0.38f, cy + r * 0.55f, cx + r * 0.02f, cy + r * 0.78f, cx - r * 0.12f, cy + r * 0.38f)
            cubicTo(cx - r * 0.28f, cy + r * 0.10f, cx - r * 0.30f, cy - r * 0.35f, cx - r * 0.10f, cy - r * 0.72f)
            close()
        }
        val americas = Path().apply {
            moveTo(cx - r * 0.78f, cy - r * 0.52f)
            cubicTo(cx - r * 0.42f, cy - r * 0.58f, cx - r * 0.34f, cy - r * 0.12f, cx - r * 0.46f, cy + r * 0.25f)
            cubicTo(cx - r * 0.52f, cy + r * 0.68f, cx - r * 0.85f, cy + r * 0.30f, cx - r * 0.78f, cy - r * 0.52f)
            close()
        }
        drawPath(africaEurasia, landBrush)
        drawPath(americas, landBrush)

        // Specular glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.52f), Color.Transparent),
                center = Offset(cx - r * 0.38f, cy - r * 0.38f),
                radius = r * 0.85f,
            ),
            radius = r * 0.85f,
            center = Offset(cx - r * 0.38f, cy - r * 0.38f),
        )
    }
    drawCircle(Color.White.copy(alpha = 0.65f), radius = r, center = Offset(cx, cy), style = Stroke(width = w * 0.016f))
}

private fun DrawScope.drawEnglishLanguageArt(w: Float, h: Float) {
    // Overlapping glossy speech bubbles + fountain pen nib accent (no books!)
    val backBubble = Path().apply {
        addRoundRect(
            androidx.compose.ui.geometry.RoundRect(
                left = w * 0.34f,
                top = h * 0.22f,
                right = w * 0.82f,
                bottom = h * 0.56f,
                cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
            ),
        )
    }
    drawPath(backBubble, Color(0xFF4F46E5).copy(alpha = 0.88f))
    drawPath(backBubble, Color.White.copy(alpha = 0.55f), style = Stroke(width = w * 0.015f))

    val frontBubble = Path().apply {
        addRoundRect(
            androidx.compose.ui.geometry.RoundRect(
                left = w * 0.18f,
                top = h * 0.38f,
                right = w * 0.70f,
                bottom = h * 0.74f,
                cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
            ),
        )
    }
    drawPath(
        frontBubble,
        brush = Brush.verticalGradient(listOf(Color.White, Color(0xFFE0E7FF))),
    )
    // Tail triangle
    val tail = Path().apply {
        moveTo(w * 0.28f, h * 0.72f)
        lineTo(w * 0.22f, h * 0.83f)
        lineTo(w * 0.40f, h * 0.72f)
        close()
    }
    drawPath(tail, Color(0xFFE0E7FF))

    // Grammar / text lines inside speech bubble
    drawLine(Color(0xFF6366F1), Offset(w * 0.28f, h * 0.51f), Offset(w * 0.60f, h * 0.51f), strokeWidth = w * 0.034f, cap = StrokeCap.Round)
    drawLine(Color(0xFFA5B4FC), Offset(w * 0.28f, h * 0.61f), Offset(w * 0.50f, h * 0.61f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
    // Quote dots on back bubble
    drawCircle(Color.White.copy(alpha = 0.9f), radius = w * 0.03f, center = Offset(w * 0.56f, h * 0.34f))
    drawCircle(Color.White.copy(alpha = 0.9f), radius = w * 0.03f, center = Offset(w * 0.66f, h * 0.34f))
}

private fun DrawScope.drawIctChipArt(w: Float, h: Float) {
    // Glowing dark-cobalt futuristic processor microchip (matching Continue Learning AI chip card)
    val pinColor = Color(0xFF60A5FA)
    for (i in 0..2) {
        val offset = w * (0.34f + i * 0.16f)
        drawLine(pinColor, Offset(offset, h * 0.14f), Offset(offset, h * 0.28f), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
        drawLine(pinColor, Offset(offset, h * 0.72f), Offset(offset, h * 0.86f), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
        val yOffset = h * (0.34f + i * 0.16f)
        drawLine(pinColor, Offset(w * 0.14f, yOffset), Offset(w * 0.28f, yOffset), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
        drawLine(pinColor, Offset(w * 0.72f, yOffset), Offset(w * 0.86f, yOffset), strokeWidth = w * 0.028f, cap = StrokeCap.Round)
    }

    drawRoundRect(
        brush = Brush.linearGradient(listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8))),
        topLeft = Offset(w * 0.26f, h * 0.26f),
        size = Size(w * 0.48f, h * 0.48f),
        cornerRadius = CornerRadius(w * 0.09f, w * 0.09f),
    )
    drawRoundRect(
        brush = Brush.linearGradient(listOf(Color(0xFF0F172A), Color(0xFF1E3A8A))),
        topLeft = Offset(w * 0.32f, h * 0.32f),
        size = Size(w * 0.36f, h * 0.36f),
        cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
    )
    drawRoundRect(
        color = Color(0xFF7DD3FC),
        topLeft = Offset(w * 0.32f, h * 0.32f),
        size = Size(w * 0.36f, h * 0.36f),
        cornerRadius = CornerRadius(w * 0.06f, w * 0.06f),
        style = Stroke(width = w * 0.018f),
    )
    // Crisp glowing < / > tech glyph
    val s = Stroke(width = w * 0.030f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val leftAngle = Path().apply {
        moveTo(w * 0.45f, h * 0.44f)
        lineTo(w * 0.39f, h * 0.50f)
        lineTo(w * 0.45f, h * 0.56f)
    }
    val rightAngle = Path().apply {
        moveTo(w * 0.55f, h * 0.44f)
        lineTo(w * 0.61f, h * 0.50f)
        lineTo(w * 0.55f, h * 0.56f)
    }
    drawPath(leftAngle, Color(0xFFBAE6FD), style = s)
    drawPath(rightAngle, Color(0xFFBAE6FD), style = s)
}

private fun DrawScope.drawEconomicsChartArt(w: Float, h: Float) {
    // Glossy 3D bar chart + ascending emerald/gold trend arrow
    val bars = listOf(
        Triple(w * 0.21f, h * 0.58f, h * 0.22f),
        Triple(w * 0.41f, h * 0.46f, h * 0.34f),
        Triple(w * 0.61f, h * 0.33f, h * 0.47f),
    )
    bars.forEachIndexed { idx, (x, y, bh) ->
        val colors = when (idx) {
            0 -> listOf(Color.White, Color(0xFFBAE6FD))
            1 -> listOf(Color(0xFF6EE7B7), Color(0xFF10B981))
            else -> listOf(Color(0xFFFDE047), Color(0xFFF59E0B))
        }
        drawRoundRect(
            brush = Brush.verticalGradient(colors),
            topLeft = Offset(x, y),
            size = Size(w * 0.14f, bh),
            cornerRadius = CornerRadius(w * 0.035f, w * 0.035f),
        )
    }
    val trend = Path().apply {
        moveTo(w * 0.22f, h * 0.46f)
        lineTo(w * 0.46f, h * 0.34f)
        lineTo(w * 0.74f, h * 0.20f)
    }
    drawPath(trend, Color.White, style = Stroke(width = w * 0.038f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawCircle(Color.White, radius = w * 0.042f, center = Offset(w * 0.74f, h * 0.20f))
}

private fun DrawScope.drawCitizenshipScalesArt(w: Float, h: Float) {
    // Golden balanced scales of justice
    val gold = Color(0xFFFDE047)
    val goldDark = Color(0xFFD97706)
    drawLine(Color.White, Offset(w * 0.50f, h * 0.24f), Offset(w * 0.50f, h * 0.78f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
    drawRoundRect(Color.White, topLeft = Offset(w * 0.32f, h * 0.76f), size = Size(w * 0.36f, h * 0.06f), cornerRadius = CornerRadius(w * 0.03f, w * 0.03f))
    drawLine(gold, Offset(w * 0.24f, h * 0.34f), Offset(w * 0.76f, h * 0.34f), strokeWidth = w * 0.036f, cap = StrokeCap.Round)

    // Left pan & strings
    drawLine(Color.White.copy(alpha = 0.85f), Offset(w * 0.26f, h * 0.35f), Offset(w * 0.19f, h * 0.55f), strokeWidth = w * 0.018f)
    drawLine(Color.White.copy(alpha = 0.85f), Offset(w * 0.26f, h * 0.35f), Offset(w * 0.33f, h * 0.55f), strokeWidth = w * 0.018f)
    drawArc(brush = Brush.verticalGradient(listOf(gold, goldDark)), startAngle = 0f, sweepAngle = 180f, useCenter = true, topLeft = Offset(w * 0.17f, h * 0.49f), size = Size(w * 0.18f, h * 0.13f))

    // Right pan & strings
    drawLine(Color.White.copy(alpha = 0.85f), Offset(w * 0.74f, h * 0.35f), Offset(w * 0.67f, h * 0.55f), strokeWidth = w * 0.018f)
    drawLine(Color.White.copy(alpha = 0.85f), Offset(w * 0.74f, h * 0.35f), Offset(w * 0.81f, h * 0.55f), strokeWidth = w * 0.018f)
    drawArc(brush = Brush.verticalGradient(listOf(gold, goldDark)), startAngle = 0f, sweepAngle = 180f, useCenter = true, topLeft = Offset(w * 0.65f, h * 0.49f), size = Size(w * 0.18f, h * 0.13f))
}

private fun DrawScope.drawAgricultureSproutArt(w: Float, h: Float) {
    // Warm sunlit disc
    drawCircle(
        brush = Brush.radialGradient(listOf(Color(0xFFFEF08A), Color(0xFFF59E0B))),
        radius = w * 0.11f,
        center = Offset(w * 0.74f, h * 0.26f),
    )
    // Soil mound
    drawArc(
        brush = Brush.verticalGradient(listOf(Color(0xFF78350F), Color(0xFF451A03))),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(w * 0.22f, h * 0.68f),
        size = Size(w * 0.56f, h * 0.26f),
    )
    // Stem
    drawLine(Color(0xFFDCFCE7), Offset(w * 0.50f, h * 0.72f), Offset(w * 0.50f, h * 0.36f), strokeWidth = w * 0.042f, cap = StrokeCap.Round)
    // Leaves
    val leftLeaf = Path().apply {
        moveTo(w * 0.50f, h * 0.52f)
        cubicTo(w * 0.22f, h * 0.50f, w * 0.20f, h * 0.30f, w * 0.48f, h * 0.38f)
        close()
    }
    val rightLeaf = Path().apply {
        moveTo(w * 0.50f, h * 0.46f)
        cubicTo(w * 0.78f, h * 0.44f, w * 0.80f, h * 0.24f, w * 0.52f, h * 0.32f)
        close()
    }
    drawPath(leftLeaf, Brush.linearGradient(listOf(Color(0xFFBEF264), Color(0xFF22C55E))))
    drawPath(rightLeaf, Brush.linearGradient(listOf(Color.White, Color(0xFF4ADE80))))
}

private fun DrawScope.drawHpePulseArt(w: Float, h: Float) {
    val heart = Path().apply {
        moveTo(w * 0.50f, h * 0.78f)
        cubicTo(w * 0.16f, h * 0.56f, w * 0.14f, h * 0.26f, w * 0.36f, h * 0.25f)
        cubicTo(w * 0.45f, h * 0.25f, w * 0.50f, h * 0.33f, w * 0.50f, h * 0.36f)
        cubicTo(w * 0.50f, h * 0.33f, w * 0.55f, h * 0.25f, w * 0.64f, h * 0.25f)
        cubicTo(w * 0.86f, h * 0.26f, w * 0.84f, h * 0.56f, w * 0.50f, h * 0.78f)
        close()
    }
    drawPath(
        heart,
        brush = Brush.verticalGradient(listOf(Color.White, Color(0xFFFFE4E6))),
    )
    val pulse = Path().apply {
        moveTo(w * 0.25f, h * 0.50f)
        lineTo(w * 0.39f, h * 0.50f)
        lineTo(w * 0.45f, h * 0.38f)
        lineTo(w * 0.53f, h * 0.62f)
        lineTo(w * 0.60f, h * 0.46f)
        lineTo(w * 0.75f, h * 0.50f)
    }
    drawPath(pulse, Color(0xFFE11D48), style = Stroke(width = w * 0.036f, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

private fun DrawScope.drawSatCompassArt(w: Float, h: Float) {
    val cx = w * 0.50f
    val cy = h * 0.49f
    drawCircle(Color.White.copy(alpha = 0.30f), radius = w * 0.30f, center = Offset(cx, cy))
    drawCircle(Color.White.copy(alpha = 0.88f), radius = w * 0.28f, center = Offset(cx, cy), style = Stroke(width = w * 0.028f))
    drawCircle(Color(0xFFFDE047), radius = w * 0.16f, center = Offset(cx, cy), style = Stroke(width = w * 0.024f))
    // 4-point logic star / compass needle
    val star = Path().apply {
        moveTo(cx, cy - w * 0.24f)
        lineTo(cx + w * 0.07f, cy - w * 0.07f)
        lineTo(cx + w * 0.24f, cy)
        lineTo(cx + w * 0.07f, cy + w * 0.07f)
        lineTo(cx, cy + w * 0.24f)
        lineTo(cx - w * 0.07f, cy + w * 0.07f)
        lineTo(cx - w * 0.24f, cy)
        lineTo(cx - w * 0.07f, cy - w * 0.07f)
        close()
    }
    drawPath(star, brush = Brush.linearGradient(listOf(Color.White, Color(0xFFFDE047))))
}
