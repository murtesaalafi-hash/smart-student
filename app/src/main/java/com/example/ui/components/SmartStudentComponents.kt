package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.outlined.FactCheck
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AcademicStream
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import com.example.model.GradeLevel
import com.example.model.MainTab
import com.example.model.SubjectTheme
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

val PageBorderMargin: Dp = 0.dp
val ScreenBorderMargin: Dp = 16.dp

val EmeraldBorderBrush: Brush
    @Composable
    get() {
        val palette = LocalSmartPalette.current
        return remember(palette) {
            when {
                palette.themeMode == AppThemeMode.DARK -> Brush.linearGradient(
                    colors = listOf(
                        palette.accentPrimary.copy(alpha = 0.80f),
                        palette.softBorder,
                        palette.accentBright.copy(alpha = 0.65f),
                    ),
                )
                palette.themeMode == AppThemeMode.LIGHT -> Brush.linearGradient(
                    colors = listOf(
                        palette.accentPrimary.copy(alpha = 0.55f),
                        Color(0xFFD0E1FA),
                    ),
                )
                else -> Brush.linearGradient(
                    colors = listOf(
                        PureWhite.copy(alpha = 0.85f),
                        palette.accentPrimary.copy(alpha = 0.55f),
                        palette.accentDeep.copy(alpha = 0.45f),
                    ),
                )
            }
        }
    }

@Composable
fun rememberWaterGlassFillBrush(baseColor: Color): Brush {
    val palette = LocalSmartPalette.current
    return remember(baseColor, palette) {
        Brush.linearGradient(
            colors = if (palette.isDark) {
                listOf(baseColor, baseColor)
            } else {
                listOf(
                    PureWhite.copy(alpha = 0.85f),
                    baseColor.copy(alpha = baseColor.alpha.coerceIn(0.68f, 0.82f)),
                    palette.glassMint.copy(alpha = 0.62f),
                )
            },
        )
    }
}

@Composable
fun ThemeModeCyclePill(
    themeMode: AppThemeMode,
    onCycleMode: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val modeLabel = when (themeMode) {
        AppThemeMode.LIGHT -> strings.lightModeLabel
        AppThemeMode.DARK -> strings.darkModeLabel
        AppThemeMode.GREEN -> strings.greenModeLabel
        AppThemeMode.RED -> strings.redModeLabel
        AppThemeMode.BRAND -> strings.brandModeLabel
    }
    val modeIcon = when (themeMode) {
        AppThemeMode.LIGHT -> Icons.Rounded.LightMode
        AppThemeMode.DARK -> Icons.Rounded.DarkMode
        AppThemeMode.GREEN -> Icons.Rounded.Eco
        AppThemeMode.RED -> Icons.Rounded.Palette
        AppThemeMode.BRAND -> Icons.Rounded.WorkspacePremium
    }
    val swatchColor = when (themeMode) {
        AppThemeMode.LIGHT -> RoyalBlue
        AppThemeMode.DARK -> DarkNightCanvas
        AppThemeMode.GREEN -> GreenVibrantPrimary
        AppThemeMode.RED -> RubyPrimary
        AppThemeMode.BRAND -> BrandEmeraldPrimary
    }
    Surface(
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(SmartChipCorner),
        color = palette.glassMint,
        border = BorderStroke(SmartBorderWidth, palette.accentPrimary),
        shadowElevation = 1.dp,
        onClick = onCycleMode,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (compact) 12.dp else 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(swatchColor)
                    .border(1.dp, palette.textPrimary.copy(alpha = 0.45f), RoundedCornerShape(4.dp)),
            )
            Spacer(Modifier.width(7.dp))
            Icon(
                imageVector = modeIcon,
                contentDescription = modeLabel,
                tint = palette.emeraldText,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (compact) themeMode.name.lowercase().replaceFirstChar { it.uppercase() } else modeLabel,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = palette.textPrimary,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun SmartLanguageQuickButton(
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onGreenHeader: Boolean = false,
) {
    val palette = LocalSmartPalette.current
    val shortCode = when (language) {
        AppLanguage.ENGLISH -> "EN"
        AppLanguage.AFAAN_OROMOO -> "OM"
        AppLanguage.AMHARIC -> "አማ"
        AppLanguage.ARABIC -> "عر"
    }
    val shape = RoundedCornerShape(SmartButtonCorner)
    val bgColor = if (onGreenHeader) PureWhite.copy(alpha = 0.20f) else palette.card
    val borderColor = if (onGreenHeader) PureWhite.copy(alpha = 0.90f) else palette.softBorder
    val fgColor = if (onGreenHeader) PureWhite else palette.textPrimary

    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag("header_language_button"),
        shape = shape,
        color = bgColor,
        border = BorderStroke(SmartBorderWidth, borderColor),
        shadowElevation = if (onGreenHeader) 0.dp else 1.dp,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            LanguageFlagBadge(language = language, width = 24.dp, height = 17.dp)
            Text(
                text = shortCode,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.5.sp,
                ),
                color = fgColor,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun SmartStudentWaveBackground(
    modifier: Modifier = Modifier,
    applyStatusBarPadding: Boolean = true,
    content: @Composable BoxScope.() -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT

    if (isClassicLight) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFF3F8FF), Color(0xFFF9FBFF), SoftCanvas),
                    ),
                ),
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val wave1 = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(w, 0f)
                    lineTo(w, h * 0.25f)
                    cubicTo(w * 0.72f, h * 0.29f, w * 0.34f, h * 0.14f, 0f, h * 0.20f)
                    close()
                }
                drawPath(
                    path = wave1,
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFEFF6FF), Color(0xFFDBEAFE).copy(alpha = 0.72f)),
                        start = Offset(0f, 0f),
                        end = Offset(w, h * 0.25f),
                    ),
                )
                val wave2 = Path().apply {
                    moveTo(w * 0.28f, 0f)
                    lineTo(w, 0f)
                    lineTo(w, h * 0.21f)
                    cubicTo(w * 0.78f, h * 0.24f, w * 0.50f, h * 0.11f, w * 0.28f, 0f)
                    close()
                }
                drawPath(
                    path = wave2,
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFBFDBFE).copy(alpha = 0.55f), Color.Transparent),
                        center = Offset(w * 0.85f, h * 0.08f),
                        radius = w * 0.75f,
                    ),
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (applyStatusBarPadding) Modifier.statusBarsPadding() else Modifier)
                    .navigationBarsPadding(),
                content = content,
            )
        }
    } else if (palette.themeMode == AppThemeMode.DARK) {
        // Normal Dark Mode: clean opaque deep slate canvas without water-glass image
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DarkNightCanvas, Color(0xFF0E1729), Color(0xFF131F36)),
                    ),
                ),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (applyStatusBarPadding) Modifier.statusBarsPadding() else Modifier)
                    .navigationBarsPadding(),
                content = content,
            )
        }
    } else {
        val veilBrush = remember(palette) {
            when (palette.themeMode) {
                AppThemeMode.GREEN -> Brush.verticalGradient(
                    colors = listOf(
                        Color(0x30D8FCEC),
                        Color(0x18B6F4D6),
                        Color(0x36CCF9E4),
                    ),
                )
                AppThemeMode.RED -> Brush.verticalGradient(
                    colors = listOf(
                        Color(0x36FFF1F3),
                        Color(0x1EFFE2E7),
                        Color(0x38FFE8EC),
                    ),
                )
                AppThemeMode.BRAND -> Brush.verticalGradient(
                    colors = listOf(
                        Color(0x38E6F2EC),
                        Color(0x20D6E7DE),
                        Color(0x26FFF8D6),
                    ),
                )
                else -> Brush.verticalGradient(
                    colors = listOf(SoftCanvas, SoftCanvas),
                )
            }
        }
        val causticSheenBrush = remember(palette) {
            Brush.linearGradient(
                colors = listOf(
                    PureWhite.copy(alpha = 0.16f),
                    Color.Transparent,
                    palette.accentBright.copy(alpha = 0.09f),
                ),
            )
        }

        Box(
            modifier = modifier
                .fillMaxSize()
                .background(palette.canvas),
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            palette.accentBright.copy(alpha = 0.24f),
                            palette.accentPrimary.copy(alpha = 0.14f),
                            Color.Transparent,
                        ),
                        center = Offset(size.width * 0.22f, size.height * 0.18f),
                        radius = size.maxDimension * 0.72f,
                    )
                )
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            palette.accentPrimary.copy(alpha = 0.16f),
                            Color.Transparent,
                        ),
                        center = Offset(size.width * 0.85f, size.height * 0.82f),
                        radius = size.maxDimension * 0.65f,
                    )
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(veilBrush),
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(causticSheenBrush),
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (applyStatusBarPadding) Modifier.statusBarsPadding() else Modifier)
                    .navigationBarsPadding(),
                content = content,
            )
        }
    }
}

@Composable
fun LanguageFlagBadge(
    language: AppLanguage,
    modifier: Modifier = Modifier,
    width: Dp = 54.dp,
    height: Dp = 38.dp,
) {
    val palette = LocalSmartPalette.current
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, palette.softBorder, RoundedCornerShape(4.dp)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            when (language) {
                AppLanguage.AFAAN_OROMOO -> {
                    drawRect(color = Color(0xFF111827), topLeft = Offset.Zero, size = Size(w, h / 3f))
                    drawRect(color = Color(0xFFDC2626), topLeft = Offset(0f, h / 3f), size = Size(w, h / 3f))
                    drawRect(color = Color(0xFFFFFFFF), topLeft = Offset(0f, 2f * h / 3f), size = Size(w, h / 3f))
                    val c = Offset(w * 0.5f, h * 0.5f)
                    drawCircle(color = EmeraldGreen, radius = h * 0.25f, center = c)
                    drawCircle(color = Color(0xFF22C55E), radius = h * 0.14f, center = Offset(c.x, c.y - h * 0.04f))
                    drawLine(
                        color = PureWhite,
                        start = Offset(c.x, c.y - h * 0.06f),
                        end = Offset(c.x, c.y + h * 0.15f),
                        strokeWidth = 2.6f,
                        cap = StrokeCap.Round,
                    )
                }

                AppLanguage.AMHARIC -> {
                    drawRect(color = Color(0xFF078930), topLeft = Offset.Zero, size = Size(w, h / 3f))
                    drawRect(color = Color(0xFFFCDD09), topLeft = Offset(0f, h / 3f), size = Size(w, h / 3f))
                    drawRect(color = Color(0xFFDA121A), topLeft = Offset(0f, 2f * h / 3f), size = Size(w, h / 3f))
                    val c = Offset(w * 0.5f, h * 0.5f)
                    val r = h * 0.23f
                    drawCircle(color = Color(0xFF0F47AF), radius = r, center = c)
                    for (i in 0 until 5) {
                        val a1 = Math.toRadians((-90 + i * 72).toDouble())
                        val a2 = Math.toRadians((-90 + ((i + 2) % 5) * 72).toDouble())
                        drawLine(
                            color = Color(0xFFFCDD09),
                            start = Offset(c.x + (r * 0.72f * cos(a1)).toFloat(), c.y + (r * 0.72f * sin(a1)).toFloat()),
                            end = Offset(c.x + (r * 0.72f * cos(a2)).toFloat(), c.y + (r * 0.72f * sin(a2)).toFloat()),
                            strokeWidth = 1.8f,
                        )
                    }
                }

                AppLanguage.ENGLISH -> {
                    drawRect(color = Color(0xFF012169), topLeft = Offset.Zero, size = size)
                    drawLine(color = PureWhite, start = Offset.Zero, end = Offset(w, h), strokeWidth = h * 0.22f)
                    drawLine(color = PureWhite, start = Offset(w, 0f), end = Offset(0f, h), strokeWidth = h * 0.22f)
                    drawLine(color = Color(0xFFC8102E), start = Offset.Zero, end = Offset(w, h), strokeWidth = h * 0.10f)
                    drawLine(color = Color(0xFFC8102E), start = Offset(w, 0f), end = Offset(0f, h), strokeWidth = h * 0.10f)
                    drawRect(color = PureWhite, topLeft = Offset(w * 0.39f, 0f), size = Size(w * 0.22f, h))
                    drawRect(color = PureWhite, topLeft = Offset(0f, h * 0.35f), size = Size(w, h * 0.30f))
                    drawRect(color = Color(0xFFC8102E), topLeft = Offset(w * 0.43f, 0f), size = Size(w * 0.14f, h))
                    drawRect(color = Color(0xFFC8102E), topLeft = Offset(0f, h * 0.41f), size = Size(w, h * 0.18f))
                }

                AppLanguage.ARABIC -> {
                    drawRect(color = Color(0xFF006C35), topLeft = Offset.Zero, size = size)
                    val cx = w * 0.45f
                    val cy = h * 0.46f
                    drawCircle(color = PureWhite, radius = h * 0.22f, center = Offset(cx, cy))
                    drawCircle(color = Color(0xFF006C35), radius = h * 0.18f, center = Offset(cx + h * 0.08f, cy - h * 0.03f))
                    drawCircle(color = PureWhite, radius = h * 0.06f, center = Offset(w * 0.62f, cy - h * 0.04f))
                    drawLine(
                        color = PureWhite,
                        start = Offset(w * 0.25f, h * 0.77f),
                        end = Offset(w * 0.75f, h * 0.77f),
                        strokeWidth = 2.6f,
                        cap = StrokeCap.Round,
                    )
                }
            }
        }
    }
}

@Composable
fun SmartStudentBrandEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
) {
    Image(
        painter = painterResource(id = R.drawable.img_launcher_emblem),
        contentDescription = "Smart Student logo",
        contentScale = ContentScale.Fit,
        modifier = modifier.size(size),
    )
}

/**
 * Resolution-independent 3D graduation cap atop orange/blue stacked books + pencil cup for Home Hero.
 */
@Composable
fun HeroGraduationBooksArtwork(
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Soft luminous radial glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(PureWhite.copy(alpha = 0.36f), Color.Transparent),
                center = Offset(w * 0.48f, h * 0.46f),
                radius = w * 0.52f,
            ),
            radius = w * 0.52f,
            center = Offset(w * 0.48f, h * 0.46f),
        )

        // Pencils inside white mug on bottom-right
        drawLine(
            color = Color(0xFF2563EB),
            start = Offset(w * 0.76f, h * 0.66f),
            end = Offset(w * 0.71f, h * 0.43f),
            strokeWidth = w * 0.045f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFFF97316),
            start = Offset(w * 0.84f, h * 0.66f),
            end = Offset(w * 0.90f, h * 0.44f),
            strokeWidth = w * 0.045f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFF60A5FA),
            start = Offset(w * 0.80f, h * 0.66f),
            end = Offset(w * 0.80f, h * 0.41f),
            strokeWidth = w * 0.045f,
            cap = StrokeCap.Round,
        )

        // Bottom stack book (royal blue)
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFF1D4ED8), Color(0xFF3B82F6))),
            topLeft = Offset(w * 0.04f, h * 0.72f),
            size = Size(w * 0.66f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawRoundRect(
            color = Color(0xFFF1F5F9),
            topLeft = Offset(w * 0.11f, h * 0.755f),
            size = Size(w * 0.54f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )

        // Middle stack book (warm vibrant orange with bookmark ribbon)
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFF97316), Color(0xFFFB923C))),
            topLeft = Offset(w * 0.07f, h * 0.56f),
            size = Size(w * 0.64f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawRoundRect(
            color = Color(0xFFFFFBEB),
            topLeft = Offset(w * 0.13f, h * 0.595f),
            size = Size(w * 0.52f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )
        // Orange/Gold bookmark ribbon hanging down
        val ribbon = Path().apply {
            moveTo(w * 0.36f, h * 0.66f)
            lineTo(w * 0.43f, h * 0.66f)
            lineTo(w * 0.43f, h * 0.84f)
            lineTo(w * 0.395f, h * 0.79f)
            lineTo(w * 0.36f, h * 0.84f)
            close()
        }
        drawPath(ribbon, Color(0xFFFBBF24))

        // Top stack book (sky cobalt)
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFF60A5FA), Color(0xFF2563EB))),
            topLeft = Offset(w * 0.05f, h * 0.40f),
            size = Size(w * 0.66f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawRoundRect(
            color = PureWhite,
            topLeft = Offset(w * 0.11f, h * 0.435f),
            size = Size(w * 0.54f, h * 0.085f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )

        // White ceramic pencil mug on bottom-right
        drawArc(
            color = Color(0xFFE2E8F0),
            startAngle = -90f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.86f, h * 0.68f),
            size = Size(w * 0.10f, h * 0.16f),
            style = Stroke(width = w * 0.03f, cap = StrokeCap.Round),
        )
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(PureWhite, Color(0xFFDCE7F7))),
            topLeft = Offset(w * 0.67f, h * 0.62f),
            size = Size(w * 0.24f, h * 0.27f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )

        // Graduation cap floating on top
        val capCrown = Path().apply {
            moveTo(w * 0.21f, h * 0.25f)
            lineTo(w * 0.59f, h * 0.25f)
            lineTo(w * 0.56f, h * 0.39f)
            quadraticTo(w * 0.40f, h * 0.45f, w * 0.24f, h * 0.39f)
            close()
        }
        drawPath(capCrown, color = Color(0xFF1E40AF))

        val board = Path().apply {
            moveTo(w * 0.40f, h * 0.05f)
            lineTo(w * 0.78f, h * 0.21f)
            lineTo(w * 0.40f, h * 0.35f)
            lineTo(w * 0.02f, h * 0.21f)
            close()
        }
        drawPath(
            board,
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8)),
                start = Offset(w * 0.04f, h * 0.12f),
                end = Offset(w * 0.76f, h * 0.28f),
            ),
        )
        drawPath(board, PureWhite.copy(alpha = 0.55f), style = Stroke(width = 1.6f))
        // Gold tassel
        drawLine(
            color = Color(0xFFFBBF24),
            start = Offset(w * 0.40f, h * 0.21f),
            end = Offset(w * 0.66f, h * 0.25f),
            strokeWidth = 2.5f,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = Color(0xFFF59E0B),
            start = Offset(w * 0.66f, h * 0.25f),
            end = Offset(w * 0.67f, h * 0.52f),
            strokeWidth = 3f,
            cap = StrokeCap.Round,
        )
        drawCircle(color = Color(0xFFFBBF24), radius = w * 0.042f, center = Offset(w * 0.67f, h * 0.54f))
    }
}

/**
 * 3D graduation cap on stacked blue books + tied diploma scroll for Courses Header.
 */
@Composable
fun CoursesHeroCapScrollArtwork(
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Bottom blue book
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFF1D4ED8), Color(0xFF3B82F6))),
            topLeft = Offset(w * 0.10f, h * 0.65f),
            size = Size(w * 0.68f, h * 0.18f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawRoundRect(
            color = Color(0xFFF1F5F9),
            topLeft = Offset(w * 0.16f, h * 0.69f),
            size = Size(w * 0.56f, h * 0.10f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )

        // Upper blue book
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFF60A5FA), Color(0xFF2563EB))),
            topLeft = Offset(w * 0.14f, h * 0.47f),
            size = Size(w * 0.68f, h * 0.18f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        )
        drawRoundRect(
            color = PureWhite,
            topLeft = Offset(w * 0.20f, h * 0.51f),
            size = Size(w * 0.56f, h * 0.10f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )

        // Graduation cap
        val crown = Path().apply {
            moveTo(w * 0.29f, h * 0.29f)
            lineTo(w * 0.67f, h * 0.29f)
            lineTo(w * 0.64f, h * 0.45f)
            quadraticTo(w * 0.48f, h * 0.51f, w * 0.32f, h * 0.45f)
            close()
        }
        drawPath(crown, Color(0xFF1E40AF))
        val capBoard = Path().apply {
            moveTo(w * 0.48f, h * 0.06f)
            lineTo(w * 0.87f, h * 0.23f)
            lineTo(w * 0.48f, h * 0.38f)
            lineTo(w * 0.09f, h * 0.23f)
            close()
        }
        drawPath(
            capBoard,
            brush = Brush.linearGradient(listOf(Color(0xFF60A5FA), Color(0xFF1D4ED8))),
        )
        drawPath(capBoard, PureWhite.copy(alpha = 0.6f), style = Stroke(width = 1.5f))
        // Tassel
        drawLine(Color(0xFFFBBF24), Offset(w * 0.48f, h * 0.22f), Offset(w * 0.74f, h * 0.27f), strokeWidth = 2.4f)
        drawLine(Color(0xFFF59E0B), Offset(w * 0.74f, h * 0.27f), Offset(w * 0.75f, h * 0.52f), strokeWidth = 2.8f)

        // Tied white diploma scroll in front bottom-right
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(PureWhite, Color(0xFFDBEAFE))),
            topLeft = Offset(w * 0.36f, h * 0.75f),
            size = Size(w * 0.54f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.08f, w * 0.08f),
        )
        drawRoundRect(
            color = Color(0xFF93C5FD),
            topLeft = Offset(w * 0.36f, h * 0.75f),
            size = Size(w * 0.54f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.08f, w * 0.08f),
            style = Stroke(width = 1.4f),
        )
        drawRoundRect(
            color = Color(0xFFF59E0B),
            topLeft = Offset(w * 0.60f, h * 0.735f),
            size = Size(w * 0.07f, h * 0.19f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )
    }
}

enum class QuickAccessArtType {
    COURSES,
    EXAM,
    AI_ASSISTANT,
    RESULTS,
}

/**
 * Glossy 3D icons for the 2x2 Quick Access cards on the Home Screen.
 */
@Composable
fun QuickAccess3DArtwork(
    type: QuickAccessArtType,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFDBEAFE).copy(alpha = 0.75f), Color.Transparent),
                center = Offset(w * 0.5f, h * 0.55f),
                radius = w * 0.48f,
            ),
            radius = w * 0.48f,
            center = Offset(w * 0.5f, h * 0.55f),
        )

        when (type) {
            QuickAccessArtType.COURSES -> {
                // Tilted glossy 3D royal blue book
                val cover = Path().apply {
                    moveTo(w * 0.20f, h * 0.32f)
                    lineTo(w * 0.66f, h * 0.14f)
                    lineTo(w * 0.84f, h * 0.62f)
                    lineTo(w * 0.38f, h * 0.82f)
                    close()
                }
                drawPath(
                    cover,
                    brush = Brush.linearGradient(listOf(Color(0xFF60A5FA), Color(0xFF0B63F6), Color(0xFF1D4ED8))),
                )
                val pages = Path().apply {
                    moveTo(w * 0.18f, h * 0.34f)
                    lineTo(w * 0.38f, h * 0.82f)
                    lineTo(w * 0.30f, h * 0.86f)
                    lineTo(w * 0.12f, h * 0.40f)
                    close()
                }
                drawPath(pages, PureWhite)
                drawLine(PureWhite.copy(alpha = 0.65f), Offset(w * 0.28f, h * 0.38f), Offset(w * 0.58f, h * 0.26f), strokeWidth = 2f, cap = StrokeCap.Round)
            }
            QuickAccessArtType.EXAM -> {
                // 3D clipboard with blue clip & checkmarks
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(PureWhite, Color(0xFFE0ECFF))),
                    topLeft = Offset(w * 0.20f, h * 0.18f),
                    size = Size(w * 0.60f, h * 0.72f),
                    cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
                )
                drawRoundRect(
                    color = Color(0xFF3B82F6),
                    topLeft = Offset(w * 0.20f, h * 0.18f),
                    size = Size(w * 0.60f, h * 0.72f),
                    cornerRadius = CornerRadius(w * 0.10f, w * 0.10f),
                    style = Stroke(width = w * 0.045f),
                )
                drawRoundRect(
                    color = Color(0xFF0B63F6),
                    topLeft = Offset(w * 0.34f, h * 0.10f),
                    size = Size(w * 0.32f, h * 0.13f),
                    cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
                )
                for (row in 0..2) {
                    val y = h * (0.37f + row * 0.17f)
                    drawCircle(Color(0xFF0B63F6), radius = w * 0.045f, center = Offset(w * 0.34f, y))
                    drawLine(Color(0xFF60A5FA), Offset(w * 0.44f, y), Offset(w * 0.68f, y), strokeWidth = w * 0.045f, cap = StrokeCap.Round)
                }
            }
            QuickAccessArtType.AI_ASSISTANT -> {
                // Glossy 3D AI robot head
                drawLine(Color(0xFF38BDF8), Offset(w * 0.5f, h * 0.24f), Offset(w * 0.5f, h * 0.10f), strokeWidth = w * 0.055f, cap = StrokeCap.Round)
                drawCircle(Color(0xFF0EA5E9), radius = w * 0.06f, center = Offset(w * 0.5f, h * 0.09f))
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(PureWhite, Color(0xFFBFDBFE))),
                    topLeft = Offset(w * 0.16f, h * 0.24f),
                    size = Size(w * 0.68f, h * 0.56f),
                    cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                )
                drawRoundRect(
                    color = Color(0xFF0B63F6),
                    topLeft = Offset(w * 0.16f, h * 0.24f),
                    size = Size(w * 0.68f, h * 0.56f),
                    cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                    style = Stroke(width = w * 0.03f),
                )
                drawRoundRect(
                    color = Color(0xFF0F172A),
                    topLeft = Offset(w * 0.25f, h * 0.35f),
                    size = Size(w * 0.50f, h * 0.32f),
                    cornerRadius = CornerRadius(w * 0.12f, w * 0.12f),
                )
                drawCircle(Color(0xFF38BDF8), radius = w * 0.065f, center = Offset(w * 0.40f, h * 0.51f))
                drawCircle(Color(0xFF38BDF8), radius = w * 0.065f, center = Offset(w * 0.60f, h * 0.51f))
            }
            QuickAccessArtType.RESULTS -> {
                // Ascending 3D glossy blue bar chart with arrow
                val barData = listOf(
                    Triple(w * 0.16f, h * 0.56f, h * 0.28f),
                    Triple(w * 0.41f, h * 0.42f, h * 0.42f),
                    Triple(w * 0.66f, h * 0.28f, h * 0.56f),
                )
                barData.forEach { (bx, by, bh) ->
                    drawRoundRect(
                        brush = Brush.verticalGradient(listOf(Color(0xFF60A5FA), Color(0xFF0B63F6))),
                        topLeft = Offset(bx, by),
                        size = Size(w * 0.18f, bh),
                        cornerRadius = CornerRadius(w * 0.04f, w * 0.04f),
                    )
                }
                val arrow = Path().apply {
                    moveTo(w * 0.16f, h * 0.46f)
                    lineTo(w * 0.44f, h * 0.28f)
                    lineTo(w * 0.74f, h * 0.14f)
                }
                drawPath(arrow, Color(0xFF0B63F6), style = Stroke(width = w * 0.055f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                drawCircle(Color(0xFF38BDF8), radius = w * 0.055f, center = Offset(w * 0.74f, h * 0.14f))
            }
        }
    }
}

/**
 * Royal Blue illustrated coordinate-grid + sine wave + glowing calculator banner for Course Detail & Video Header.
 */
@Composable
fun CourseBannerMathArtwork(
    theme: SubjectTheme = SubjectTheme.MATH,
    modifier: Modifier = Modifier,
) {
    val (bgStart, bgEnd) = when (theme) {
        SubjectTheme.PHYSICS -> Color(0xFF0EA5E9) to Color(0xFF0369A1)
        SubjectTheme.CHEMISTRY -> Color(0xFF2563EB) to Color(0xFF4F46E5)
        SubjectTheme.BIOLOGY -> Color(0xFF059669) to Color(0xFF047857)
        else -> CobaltHeroStart to CobaltDeep
    }

    Box(
        modifier = modifier
            .background(Brush.linearGradient(colors = listOf(bgStart, bgEnd))),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Subtle blueprint grid
            val gridColor = PureWhite.copy(alpha = 0.14f)
            for (i in 1..8) {
                val x = w * i / 9f
                drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 1f)
            }
            for (j in 1..4) {
                val y = h * j / 5f
                drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1f)
            }

            // Coordinate axes on left 60%
            val ox = w * 0.28f
            val oy = h * 0.56f
            drawLine(PureWhite.copy(alpha = 0.60f), Offset(w * 0.06f, oy), Offset(w * 0.56f, oy), strokeWidth = 2f, cap = StrokeCap.Round)
            drawLine(PureWhite.copy(alpha = 0.60f), Offset(ox, h * 0.14f), Offset(ox, h * 0.88f), strokeWidth = 2f, cap = StrokeCap.Round)

            // Smooth white/cyan sine wave curve
            val wave = Path()
            val pts = 42
            for (i in 0..pts) {
                val t = i / pts.toFloat()
                val px = w * (0.06f + t * 0.48f)
                val py = oy - sin(t * 2.5f * PI.toFloat()) * (h * 0.25f)
                if (i == 0) wave.moveTo(px, py) else wave.lineTo(px, py)
            }
            drawPath(
                path = wave,
                brush = Brush.horizontalGradient(listOf(Color(0xFFBAE6FD), PureWhite, Color(0xFF93C5FD))),
                style = Stroke(width = 4.2f, cap = StrokeCap.Round),
            )

            // Stylized tilted calculator on the right side (matching Panel 7 & Panel 8)
            val calcX = w * 0.62f
            val calcY = h * 0.16f
            val calcW = w * 0.29f
            val calcH = h * 0.72f
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFF1E293B), Color(0xFF0F172A))),
                topLeft = Offset(calcX, calcY),
                size = Size(calcW, calcH),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
            )
            drawRoundRect(
                color = PureWhite.copy(alpha = 0.25f),
                topLeft = Offset(calcX, calcY),
                size = Size(calcW, calcH),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
                style = Stroke(width = 1.5f),
            )
            // Screen inside calculator
            drawRoundRect(
                color = Color(0xFFE0F2FE),
                topLeft = Offset(calcX + calcW * 0.11f, calcY + calcH * 0.10f),
                size = Size(calcW * 0.78f, calcH * 0.22f),
                cornerRadius = CornerRadius(w * 0.015f, w * 0.015f),
            )
            // Keypad grid
            val cols = 4
            val rows = 3
            val btnStartX = calcX + calcW * 0.12f
            val btnStartY = calcY + calcH * 0.40f
            val btnGapX = calcW * 0.20f
            val btnGapY = calcH * 0.16f
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val isAccentKey = (r == rows - 1 && c == cols - 1) || (r == 0 && c == cols - 1)
                    drawRoundRect(
                        color = if (isAccentKey) RoyalBlue else Color(0xFF334155),
                        topLeft = Offset(btnStartX + c * btnGapX, btnStartY + r * btnGapY),
                        size = Size(calcW * 0.15f, calcH * 0.11f),
                        cornerRadius = CornerRadius(4f, 4f),
                    )
                }
            }
        }
    }
}

/**
 * Gold Trophy Cup flanked by dual-tone laurels and festive confetti dots (matching Panels 9 & 11).
 */
@Composable
fun ExamTrophyLaurelHero(
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w * 0.50f

        // Soft glowing radial backdrop
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFEF3C7).copy(alpha = 0.85f), Color.Transparent),
                center = Offset(cx, h * 0.45f),
                radius = w * 0.46f,
            ),
            radius = w * 0.46f,
            center = Offset(cx, h * 0.45f),
        )

        // Festive confetti dots & sparks
        val sparks = listOf(
            Triple(w * 0.16f, h * 0.22f, Color(0xFF60A5FA)),
            Triple(w * 0.84f, h * 0.20f, Color(0xFFF59E0B)),
            Triple(w * 0.20f, h * 0.40f, Color(0xFFFBBF24)),
            Triple(w * 0.80f, h * 0.42f, Color(0xFF3B82F6)),
            Triple(w * 0.28f, h * 0.14f, Color(0xFF93C5FD)),
            Triple(w * 0.72f, h * 0.15f, Color(0xFFFDE047)),
        )
        sparks.forEach { (sx, sy, color) ->
            drawCircle(color = color, radius = w * 0.024f, center = Offset(sx, sy))
        }

        // Laurel wreath left & right arcs
        val wreathStroke = Stroke(width = w * 0.045f, cap = StrokeCap.Round)
        drawArc(
            brush = Brush.verticalGradient(listOf(Color(0xFFF59E0B), Color(0xFF3B82F6))),
            startAngle = 115f,
            sweepAngle = 135f,
            useCenter = false,
            topLeft = Offset(w * 0.14f, h * 0.18f),
            size = Size(w * 0.72f, h * 0.68f),
            style = wreathStroke,
        )
        drawArc(
            brush = Brush.verticalGradient(listOf(Color(0xFFF59E0B), Color(0xFF3B82F6))),
            startAngle = -70f,
            sweepAngle = 135f,
            useCenter = false,
            topLeft = Offset(w * 0.14f, h * 0.18f),
            size = Size(w * 0.72f, h * 0.68f),
            style = wreathStroke,
        )

        // Left & Right Trophy Handles
        drawArc(
            color = Color(0xFFF59E0B),
            startAngle = 90f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.25f, h * 0.25f),
            size = Size(w * 0.14f, h * 0.22f),
            style = Stroke(width = w * 0.036f, cap = StrokeCap.Round),
        )
        drawArc(
            color = Color(0xFFD97706),
            startAngle = -90f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.61f, h * 0.25f),
            size = Size(w * 0.14f, h * 0.22f),
            style = Stroke(width = w * 0.036f, cap = StrokeCap.Round),
        )

        // Trophy Cup Body
        val cup = Path().apply {
            moveTo(w * 0.34f, h * 0.19f)
            lineTo(w * 0.66f, h * 0.19f)
            cubicTo(w * 0.66f, h * 0.50f, w * 0.58f, h * 0.60f, w * 0.50f, h * 0.60f)
            cubicTo(w * 0.42f, h * 0.60f, w * 0.34f, h * 0.50f, w * 0.34f, h * 0.19f)
            close()
        }
        drawPath(
            cup,
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFFDE047), Color(0xFFF59E0B), Color(0xFFD97706)),
                start = Offset(w * 0.35f, h * 0.19f),
                end = Offset(w * 0.65f, h * 0.60f),
            ),
        )
        // Specular stripe on cup
        drawLine(
            color = PureWhite.copy(alpha = 0.55f),
            start = Offset(w * 0.40f, h * 0.24f),
            end = Offset(w * 0.42f, h * 0.48f),
            strokeWidth = w * 0.028f,
            cap = StrokeCap.Round,
        )

        // Trophy Stem & Pedestal Base
        drawRoundRect(
            color = Color(0xFFD97706),
            topLeft = Offset(cx - w * 0.045f, h * 0.58f),
            size = Size(w * 0.09f, h * 0.15f),
            cornerRadius = CornerRadius(4f, 4f),
        )
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFFBBF24), Color(0xFFB45309))),
            topLeft = Offset(w * 0.34f, h * 0.72f),
            size = Size(w * 0.32f, h * 0.09f),
            cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
        )
        drawRoundRect(
            color = Color(0xFF92400E),
            topLeft = Offset(w * 0.30f, h * 0.80f),
            size = Size(w * 0.40f, h * 0.06f),
            cornerRadius = CornerRadius(w * 0.02f, w * 0.02f),
        )
    }
}

/**
 * Circular soft sky-blue badge with Royal Cobalt Blue rounded robot avatar (matching Panels 5 & 13).
 */
@Composable
fun AiRobotAvatarBadge(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val badgeBg = if (isClassicLight) GlassMint else palette.glassMint
    val botBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = badgeBg,
        border = BorderStroke(1.dp, palette.softBorder),
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(size * 0.18f)) {
            val w = this.size.width
            val h = this.size.height

            // Antenna
            drawLine(
                color = botBlue,
                start = Offset(w * 0.5f, h * 0.24f),
                end = Offset(w * 0.5f, h * 0.08f),
                strokeWidth = w * 0.10f,
                cap = StrokeCap.Round,
            )
            drawCircle(
                color = Color(0xFF38BDF8),
                radius = w * 0.10f,
                center = Offset(w * 0.5f, h * 0.08f),
            )
            // Rounded Head
            drawRoundRect(
                color = botBlue,
                topLeft = Offset(w * 0.10f, h * 0.24f),
                size = Size(w * 0.80f, h * 0.64f),
                cornerRadius = CornerRadius(w * 0.24f, w * 0.24f),
            )
            // Dark visor face
            drawRoundRect(
                color = Color(0xFF0F172A),
                topLeft = Offset(w * 0.20f, h * 0.36f),
                size = Size(w * 0.60f, h * 0.36f),
                cornerRadius = CornerRadius(w * 0.14f, w * 0.14f),
            )
            // Glowing cyan eyes
            drawCircle(color = Color(0xFF38BDF8), radius = w * 0.075f, center = Offset(w * 0.37f, h * 0.53f))
            drawCircle(color = Color(0xFF38BDF8), radius = w * 0.075f, center = Offset(w * 0.63f, h * 0.53f))
        }
    }
}

@Composable
fun GreenIconBox(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    isFilled: Boolean = false,
    iconTint: Color? = null,
) {
    val palette = LocalSmartPalette.current
    val resolvedTint = iconTint ?: when {
        isFilled -> PureWhite
        palette.isDark -> palette.accentHighlight
        else -> palette.accentPrimary
    }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "icon_btn_scale",
    )
    val btnShape = remember { RoundedCornerShape(SmartButtonCorner) }
    val borderColor = if (isFilled) {
        PureWhite.copy(alpha = 0.85f)
    } else {
        palette.accentPrimary
    }
    Box(
        modifier = modifier
            .scale(scale)
            .size(size)
            .clip(btnShape)
            .background(
                if (isFilled) {
                    Brush.linearGradient(listOf(palette.accentBright, palette.accentDeep))
                } else {
                    Brush.linearGradient(listOf(palette.card, palette.glassMint))
                },
            )
            .border(
                width = SmartBorderWidth,
                color = borderColor,
                shape = btnShape,
            )
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = palette.accentPrimary),
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = resolvedTint,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
fun SmartBlueCurvedHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    backTestTag: String? = null,
    centerTitle: Boolean = false,
    trailingContent: @Composable RowScope.() -> Unit = {},
) {
    val palette = LocalSmartPalette.current
    val headerBrush = when {
        palette.isDark -> Brush.horizontalGradient(listOf(Color(0xFF0A4D2A), Color(0xFF0D6337), Color(0xFF107A45)))
        palette.themeMode == AppThemeMode.BRAND -> Brush.horizontalGradient(listOf(BrandForestDark, BrandForestDeep, BrandEmeraldPrimary))
        else -> Brush.horizontalGradient(listOf(GreenForestDeep, EmeraldGreen, GreenVibrantPrimary))
    }
    val bottomBorder = if (palette.themeMode == AppThemeMode.BRAND) BrandGoldBright.copy(alpha = 0.90f) else PureWhite.copy(alpha = 0.28f)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(headerBrush)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) {
                Surface(
                    shape = RoundedCornerShape(SmartButtonCorner),
                    color = PureWhite.copy(alpha = 0.20f),
                    border = BorderStroke(SmartBorderWidth, PureWhite.copy(alpha = 0.88f)),
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .then(if (backTestTag != null) Modifier.testTag(backTestTag) else Modifier),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronLeft,
                            contentDescription = "Back",
                            tint = PureWhite,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
            } else {
                Spacer(modifier = Modifier.width(6.dp))
                SmartStudentBrandEmblem(size = 36.dp)
                Spacer(modifier = Modifier.width(10.dp))
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = if (centerTitle) Alignment.CenterHorizontally else Alignment.Start,
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = PureWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = PureWhite.copy(alpha = 0.92f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                content = trailingContent,
            )
            Spacer(modifier = Modifier.width(4.dp))
        }
        HorizontalDivider(
            thickness = SmartBorderWidthBold,
            color = if (palette.themeMode == AppThemeMode.BRAND) BrandGoldBright.copy(alpha = 0.90f) else PureWhite.copy(alpha = 0.85f),
        )
    }
}

@Composable
fun HeaderCircleActionButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badgeCount: Int = 0,
    onGreenHeader: Boolean = false,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val btnShape = RoundedCornerShape(SmartButtonCorner)
    val btnBg = if (onGreenHeader) PureWhite.copy(alpha = 0.20f) else if (isClassicLight) PureWhite else palette.glassMint
    val btnBorder = if (onGreenHeader) PureWhite.copy(alpha = 0.90f) else palette.accentPrimary
    val iconTint = if (onGreenHeader) PureWhite else palette.textPrimary

    Box(modifier = modifier) {
        Surface(
            modifier = Modifier.size(48.dp),
            shape = btnShape,
            color = btnBg,
            border = BorderStroke(SmartBorderWidth, btnBorder),
            onClick = onClick,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
        if (badgeCount > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 3.dp, end = 3.dp)
                    .size(16.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (onGreenHeader) CoralRed else palette.accentPrimary),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = badgeCount.toString(),
                    color = PureWhite,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Composable
fun SmartStudentHeader(
    unreadCount: Int,
    onNotificationsClick: () -> Unit,
    onSettingsClick: (() -> Unit)? = null,
    onProfileClick: (() -> Unit)? = null,
    selectedLanguage: AppLanguage = AppLanguage.ENGLISH,
    onLanguageClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val headerBrush = when {
        palette.isDark -> Brush.horizontalGradient(listOf(Color(0xFF0A4D2A), Color(0xFF0D6337), Color(0xFF107A45)))
        palette.themeMode == AppThemeMode.BRAND -> Brush.horizontalGradient(listOf(BrandForestDark, BrandForestDeep, BrandEmeraldPrimary))
        else -> Brush.horizontalGradient(listOf(GreenForestDeep, EmeraldGreen, GreenVibrantPrimary))
    }
    val bottomBorder = if (palette.themeMode == AppThemeMode.BRAND) BrandGoldBright.copy(alpha = 0.95f) else PureWhite.copy(alpha = 0.85f)
    val actionBorder = PureWhite.copy(alpha = 0.90f)
    val actionShape = RoundedCornerShape(SmartButtonCorner)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(headerBrush)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = ScreenBorderMargin, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SmartStudentBrandEmblem(size = 46.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                if (palette.themeMode == AppThemeMode.BRAND) {
                    Text(
                        text = androidx.compose.ui.text.buildAnnotatedString {
                            append("Smart\n")
                            addStyle(
                                androidx.compose.ui.text.SpanStyle(color = PureWhite, fontWeight = FontWeight.ExtraBold),
                                start = 0,
                                end = 5,
                            )
                            append("Student")
                            addStyle(
                                androidx.compose.ui.text.SpanStyle(color = BrandGoldBright, fontWeight = FontWeight.ExtraBold),
                                start = 6,
                                end = 13,
                            )
                        },
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 17.sp,
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                } else {
                    Text(
                        text = "Smart\nStudent",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 17.sp,
                        ),
                        color = PureWhite,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            if (onLanguageClick != null) {
                SmartLanguageQuickButton(
                    language = selectedLanguage,
                    onClick = onLanguageClick,
                    onGreenHeader = true,
                )
                Spacer(modifier = Modifier.width(8.dp))
            }

            // Square notification button with bold badge on header
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(actionShape)
                    .background(PureWhite.copy(alpha = 0.20f))
                    .border(SmartBorderWidth, actionBorder, actionShape)
                    .clickable(onClick = onNotificationsClick)
                    .testTag("header_notifications_button"),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = strings.notificationsTitle,
                    tint = PureWhite,
                    modifier = Modifier.size(23.dp),
                )
                if (unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 4.dp, end = 4.dp)
                            .size(18.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(CoralRed)
                            .border(1.dp, PureWhite, RoundedCornerShape(6.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (unreadCount > 9) "9+" else unreadCount.toString(),
                            color = PureWhite,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.ExtraBold,
                            lineHeight = 10.sp,
                        )
                    }
                }
            }

            if (onSettingsClick != null) {
                Spacer(modifier = Modifier.width(8.dp))
                HeaderCircleActionButton(
                    icon = Icons.Outlined.Settings,
                    contentDescription = strings.appSettings,
                    onClick = onSettingsClick,
                    onGreenHeader = true,
                    modifier = Modifier.testTag("header_settings_button"),
                )
            }

            if (onProfileClick != null) {
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = actionShape,
                    color = PureWhite.copy(alpha = 0.22f),
                    border = BorderStroke(SmartBorderWidth, actionBorder),
                    onClick = onProfileClick,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("header_profile_button"),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_student_avatar),
                        contentDescription = strings.navProfile,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(actionShape),
                    )
                }
            }
        }
        HorizontalDivider(thickness = SmartBorderWidthBold, color = bottomBorder)
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = SmartCardCorner,
    containerColor: Color = LocalSmartPalette.current.glassWhite,
    borderColor: Color? = null,
    borderWidth: Dp = SmartBorderWidthBold,
    elevation: Dp = 4.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val isNormalDark = palette.themeMode == AppThemeMode.DARK
    val resolvedRadius = cornerRadius.coerceAtLeast(10.dp)
    val shape = remember(resolvedRadius) { RoundedCornerShape(resolvedRadius) }
    val resolvedBorder = borderColor ?: when {
        isNormalDark -> palette.softBorder
        isClassicLight -> palette.softBorder
        else -> palette.softBorder
    }
    val borderStroke = remember(resolvedBorder, borderWidth) { BorderStroke(borderWidth, resolvedBorder) }
    val cardFill = if (isClassicLight && (containerColor == palette.glassWhite || containerColor == GlassWhite)) {
        PureWhite
    } else {
        containerColor
    }
    val sheenBrush = if (isClassicLight || isNormalDark) {
        remember(cardFill) { Brush.verticalGradient(listOf(cardFill, cardFill)) }
    } else {
        rememberWaterGlassFillBrush(containerColor)
    }
    val baseModifier = modifier.shadow(
        elevation = elevation.coerceAtMost(2.dp),
        shape = shape,
        ambientColor = Color.Black.copy(alpha = 0.06f),
        spotColor = Color.Black.copy(alpha = 0.08f),
    )

    if (onClick != null) {
        Surface(
            modifier = baseModifier,
            shape = shape,
            color = Color.Transparent,
            border = borderStroke,
            onClick = onClick,
        ) {
            Column(
                modifier = Modifier.background(sheenBrush),
                content = content,
            )
        }
    } else {
        Surface(
            modifier = baseModifier,
            shape = shape,
            color = Color.Transparent,
            border = borderStroke,
        ) {
            Column(
                modifier = Modifier.background(sheenBrush),
                content = content,
            )
        }
    }
}

@Composable
fun ComponentSectionBox(
    modifier: Modifier = Modifier,
    containerColor: Color = LocalSmartPalette.current.glassWhite,
    borderColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenBorderMargin),
        cornerRadius = SmartCardCorner,
        containerColor = containerColor,
        borderColor = borderColor,
        borderWidth = SmartBorderWidthBold,
        elevation = 1.5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}

@Composable
fun PrimaryGreenButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    showTrailingArrow: Boolean = true,
    height: Dp = 56.dp,
    enabled: Boolean = true,
    testTag: String? = null,
) {
    val palette = LocalSmartPalette.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.97f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "primary_btn_scale",
    )
    val baseModifier = if (testTag != null) modifier.testTag(testTag) else modifier
    val shape = remember { RoundedCornerShape(SmartButtonCorner) }
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryColors = if (isClassicLight) {
        listOf(CobaltHeroStart, RoyalBlue, CobaltDeep)
    } else {
        listOf(palette.accentBright, palette.accentPrimary, palette.accentDeep)
    }
    val borderColor = if (enabled) {
        palette.textPrimary.copy(alpha = if (palette.isDark) 0.90f else 0.95f)
    } else {
        palette.neutralBorder
    }

    Box(
        modifier = baseModifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = if (enabled) 2.dp else 0.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.10f),
            )
            .heightIn(min = height.coerceAtLeast(50.dp))
            .clip(shape)
            .background(
                if (enabled) {
                    Brush.horizontalGradient(colors = primaryColors)
                } else {
                    Brush.horizontalGradient(
                        colors = listOf(palette.mintSurface, palette.lockedBg),
                    )
                },
            )
            .border(SmartBorderWidthBold, borderColor, shape)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = PureWhite),
                onClick = onClick,
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = if (enabled) PureWhite else palette.textSecondary,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                ),
                color = if (enabled) PureWhite else palette.textSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (showTrailingArrow) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = if (enabled) PureWhite else palette.textSecondary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
fun SmartPillCtaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    height: Dp = 42.dp,
    horizontalPadding: Dp = 16.dp,
    fontSize: androidx.compose.ui.unit.TextUnit = 12.5.sp,
    testTag: String? = null,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val gradientColors = if (isClassicLight) {
        listOf(CobaltHeroStart, RoyalBlue, CobaltDeep)
    } else {
        listOf(palette.accentBright, palette.accentPrimary, palette.accentDeep)
    }
    val shape = RoundedCornerShape(SmartChipCorner)
    val baseModifier = if (testTag != null) modifier.testTag(testTag) else modifier

    Box(
        modifier = baseModifier
            .shadow(
                elevation = 1.5.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.07f),
                spotColor = Color.Black.copy(alpha = 0.09f),
            )
            .heightIn(min = height.coerceAtLeast(48.dp))
            .clip(shape)
            .background(Brush.horizontalGradient(gradientColors))
            .border(SmartBorderWidth, palette.textPrimary.copy(alpha = if (palette.isDark) 0.85f else 0.90f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = horizontalPadding, vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(15.dp),
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = fontSize,
                    fontWeight = FontWeight.Bold,
                ),
                color = PureWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun SecondaryGreenButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    height: Dp = 54.dp,
    enabled: Boolean = true,
    testTag: String? = null,
) {
    val palette = LocalSmartPalette.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.97f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "secondary_btn_scale",
    )
    val baseModifier = if (testTag != null) modifier.testTag(testTag) else modifier
    val shape = remember { RoundedCornerShape(SmartButtonCorner) }
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val fgColor = when {
        !enabled -> palette.textMuted
        isClassicLight -> CobaltDeep
        else -> palette.emeraldText
    }

    Box(
        modifier = baseModifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = if (enabled) 1.dp else 0.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.06f),
                spotColor = Color.Black.copy(alpha = 0.08f),
            )
            .heightIn(min = height.coerceAtLeast(48.dp))
            .clip(shape)
            .background(
                when {
                    !enabled -> palette.lockedBg
                    isClassicLight -> PureWhite
                    else -> palette.card
                },
            )
            .border(
                width = SmartBorderWidthBold,
                color = if (enabled) palette.accentPrimary else palette.neutralBorder,
                shape = shape,
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = palette.accentPrimary),
                onClick = onClick,
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = fgColor,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = fgColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun SectionTitleRow(
    title: String,
    icon: ImageVector,
    iconTint: Color? = null,
    actionText: String? = "See All",
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val resolvedTint = iconTint ?: palette.accentPrimary
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(SmartChipCorner))
                .background(palette.glassMint)
                .border(SmartBorderWidth, palette.accentPrimary, RoundedCornerShape(SmartChipCorner)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = resolvedTint,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.5.sp, fontWeight = FontWeight.ExtraBold),
            color = palette.textPrimary,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        if (actionText != null && onActionClick != null) {
            Surface(
                modifier = Modifier.heightIn(min = 48.dp),
                shape = RoundedCornerShape(SmartChipCorner),
                color = palette.glassMint,
                border = BorderStroke(SmartBorderWidth, palette.accentPrimary),
                onClick = onActionClick,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = actionText,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = palette.accentPrimary,
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = actionText,
                        tint = palette.accentPrimary,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun CircularProgressRing(
    percent: Int,
    size: Dp = 76.dp,
    strokeWidth: Dp = 8.dp,
    modifier: Modifier = Modifier,
    useEmeraldCyanGradient: Boolean = false,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val animatedProgress by animateFloatAsState(
        targetValue = (percent.coerceIn(0, 100)) / 100f,
        animationSpec = tween(durationMillis = 600),
        label = "progress_ring",
    )
    val sweepColors = if (useEmeraldCyanGradient) {
        listOf(Color(0xFF10B981), Color(0xFF22C55E), Color(0xFF06B6D4), Color(0xFF10B981))
    } else {
        listOf(SuccessGreen, palette.accentBright, palette.accentPrimary, SuccessGreen)
    }
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            drawArc(
                color = if (isClassicLight) Color(0xFFE5EFFA) else palette.glassMint,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke,
            )
            drawArc(
                brush = Brush.sweepGradient(colors = sweepColors),
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress,
                useCenter = false,
                style = stroke,
            )
        }
        Text(
            text = "${percent.coerceIn(0, 100)}%",
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = OutfitFontFamily,
                fontSize = if (size >= 80.dp) 21.sp else 15.sp,
                fontWeight = FontWeight.ExtraBold,
            ),
            color = palette.textPrimary,
        )
    }
}

@Composable
fun SubjectThumbnail(
    theme: SubjectTheme,
    modifier: Modifier = Modifier,
    badgeText: String? = null,
    badgeColor: Color = RoyalBlue,
    streamLabel: String? = null,
    coverTag: String? = null,
    orderBadge: String? = null,
    grade: GradeLevel? = null,
    stream: AcademicStream? = null,
    subject: String? = null,
) {
    val hasOverlayBadge = badgeText != null || !streamLabel.isNullOrBlank() || !orderBadge.isNullOrBlank() || !coverTag.isNullOrBlank()

    val palette = LocalSmartPalette.current
    val thumbShape = RoundedCornerShape(SmartChipCorner)
    Box(
        modifier = modifier
            .clip(thumbShape)
            .border(SmartBorderWidth, palette.softBorder, thumbShape),
    ) {
        CourseCardArtwork(
            theme = theme,
            grade = grade,
            stream = stream,
            subject = subject,
            modifier = Modifier.fillMaxSize(),
        )

        if (hasOverlayBadge) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.12f),
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.30f),
                            ),
                        ),
                    ),
            )
        }

        if (badgeText != null) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(6.dp),
                shape = RoundedCornerShape(4.dp),
                color = badgeColor.copy(alpha = 0.92f),
            ) {
                Text(
                    text = badgeText,
                    color = PureWhite,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    maxLines = 1,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                )
            }
        }

        val topRightLabel = listOfNotNull(
            orderBadge?.takeIf { it.isNotBlank() },
            streamLabel?.takeIf { it.isNotBlank() },
        ).joinToString(" ")
        if (topRightLabel.isNotBlank()) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp),
                shape = RoundedCornerShape(4.dp),
                color = Color(0xCC0F172A),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.28f)),
            ) {
                Text(
                    text = topRightLabel,
                    color = PureWhite,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    maxLines = 1,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                )
            }
        }

        if (!coverTag.isNullOrBlank()) {
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(6.dp),
                shape = RoundedCornerShape(4.dp),
                color = Color(0xBF0B1F3A),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.24f)),
            ) {
                Text(
                    text = coverTag,
                    color = PureWhite,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                )
            }
        }
    }
}

@Composable
fun SmartStudentBottomBar(
    activeTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val primaryNavTabs = remember {
        listOf(MainTab.HOME, MainTab.COURSES, MainTab.EXAM, MainTab.PROFILE)
    }

    val barBrush = if (palette.isDark) {
        Brush.horizontalGradient(listOf(Color(0xFF0A4D2A), Color(0xFF0D6337), Color(0xFF107A45)))
    } else {
        Brush.horizontalGradient(listOf(GreenForestDeep, EmeraldGreen, GreenVibrantPrimary))
    }
    val topBorderColor = PureWhite.copy(alpha = 0.90f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(barBrush)
            .navigationBarsPadding(),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(thickness = SmartBorderWidthBold, color = topBorderColor)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                primaryNavTabs.forEach { tab ->
                    val selected = tab == activeTab
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) PureWhite else PureWhite.copy(alpha = 0.85f),
                        animationSpec = tween(durationMillis = 140),
                        label = "nav_color",
                    )
                    val icon = when (tab) {
                        MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
                        MainTab.COURSES -> if (selected) Icons.AutoMirrored.Rounded.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
                        MainTab.EXAM -> if (selected) Icons.AutoMirrored.Rounded.FactCheck else Icons.AutoMirrored.Outlined.FactCheck
                        MainTab.PROFILE -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
                        else -> Icons.Outlined.Home
                    }
                    val label = when (tab) {
                        MainTab.HOME -> strings.navHome
                        MainTab.COURSES -> strings.navCourses
                        MainTab.EXAM -> strings.navExam
                        MainTab.PROFILE -> strings.navProfile
                        else -> tab.label
                    }
                    val itemShape = RoundedCornerShape(SmartButtonCorner)
                    val activeBg = if (selected) PureWhite.copy(alpha = 0.28f) else PureWhite.copy(alpha = 0.08f)
                    val activeBorder = if (selected) PureWhite else PureWhite.copy(alpha = 0.35f)

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .clip(itemShape)
                            .background(activeBg)
                            .border(if (selected) SmartBorderWidthBold else 1.dp, activeBorder, itemShape)
                            .clickable { onSelectTab(tab) }
                            .minimumInteractiveComponentSize()
                            .testTag("bottom_nav_${tab.name.lowercase()}"),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = label,
                                tint = contentColor,
                                modifier = Modifier.size(23.dp),
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.5.sp,
                                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                ),
                                color = contentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SmartNavigationRail(
    activeTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val primaryNavTabs = remember {
        listOf(MainTab.HOME, MainTab.COURSES, MainTab.EXAM, MainTab.PROFILE)
    }
    val railBrush = if (palette.isDark) {
        Brush.verticalGradient(listOf(Color(0xFF0A4D2A), Color(0xFF0D6337), Color(0xFF107A45)))
    } else {
        Brush.verticalGradient(listOf(GreenForestDeep, EmeraldGreen, GreenVibrantPrimary))
    }

    Row(modifier = modifier.fillMaxHeight()) {
        Column(
            modifier = Modifier
                .width(92.dp)
                .fillMaxHeight()
                .background(railBrush)
                .padding(horizontal = 8.dp, vertical = 14.dp)
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            primaryNavTabs.forEach { tab ->
                val selected = tab == activeTab
                val icon = when (tab) {
                    MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
                    MainTab.COURSES -> if (selected) Icons.AutoMirrored.Rounded.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
                    MainTab.EXAM -> if (selected) Icons.AutoMirrored.Rounded.FactCheck else Icons.AutoMirrored.Outlined.FactCheck
                    MainTab.PROFILE -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
                    else -> Icons.Outlined.Home
                }
                val label = when (tab) {
                    MainTab.HOME -> strings.navHome
                    MainTab.COURSES -> strings.navCourses
                    MainTab.EXAM -> strings.navExam
                    MainTab.PROFILE -> strings.navProfile
                    else -> tab.label
                }
                val shape = RoundedCornerShape(SmartButtonCorner)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 60.dp)
                        .clip(shape)
                        .background(if (selected) PureWhite.copy(alpha = 0.28f) else PureWhite.copy(alpha = 0.08f))
                        .border(if (selected) SmartBorderWidthBold else 1.dp, if (selected) PureWhite else PureWhite.copy(alpha = 0.35f), shape)
                        .clickable { onSelectTab(tab) }
                        .minimumInteractiveComponentSize()
                        .testTag("rail_nav_${tab.name.lowercase()}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = PureWhite,
                            modifier = Modifier.size(24.dp),
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                            ),
                            color = PureWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
        VerticalDivider(thickness = SmartBorderWidthBold, color = PureWhite.copy(alpha = 0.85f))
    }
}
