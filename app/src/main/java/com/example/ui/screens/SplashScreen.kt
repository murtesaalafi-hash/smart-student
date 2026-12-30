package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AppThemeMode
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SmartStudentBrandEmblem
import com.example.ui.theme.*

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val bgTop = if (isClassicLight) PureWhite else palette.canvas
    val bgBottom = if (isClassicLight) Color(0xFFF3F8FF) else palette.card

    val logoAlpha = 1f
    val heroScale = 1f

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(bgTop, bgBottom)))
            .testTag("splash_screen"),
    ) {
        // Flowing sky-blue & gold wave ribbons matching reference Panel 1
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val upperRibbon = Path().apply {
                moveTo(0f, h * 0.34f)
                cubicTo(w * 0.28f, h * 0.28f, w * 0.65f, h * 0.44f, w, h * 0.32f)
                lineTo(w, h * 0.62f)
                cubicTo(w * 0.62f, h * 0.72f, w * 0.25f, h * 0.54f, 0f, h * 0.65f)
                close()
            }
            drawPath(
                path = upperRibbon,
                brush = Brush.linearGradient(
                    colors = listOf(
                        primaryBlue.copy(alpha = 0.08f),
                        SkyHighlight.copy(alpha = 0.14f),
                        primaryBlue.copy(alpha = 0.06f),
                    ),
                    start = Offset(0f, h * 0.3f),
                    end = Offset(w, h * 0.68f),
                ),
            )

            val blueSwoosh = Path().apply {
                moveTo(0f, h * 0.78f)
                cubicTo(w * 0.35f, h * 0.70f, w * 0.70f, h * 0.85f, w, h * 0.68f)
                lineTo(w, h * 0.84f)
                cubicTo(w * 0.66f, h * 0.94f, w * 0.28f, h * 0.82f, 0f, h * 0.89f)
                close()
            }
            drawPath(
                path = blueSwoosh,
                brush = Brush.horizontalGradient(
                    listOf(
                        primaryBlue.copy(alpha = 0.14f),
                        SkyHighlight.copy(alpha = 0.22f),
                    ),
                ),
            )

            val goldAccentRibbon = Path().apply {
                moveTo(0f, h * 0.83f)
                cubicTo(w * 0.32f, h * 0.76f, w * 0.68f, h * 0.88f, w, h * 0.72f)
            }
            drawPath(
                path = goldAccentRibbon,
                color = GoldAccent.copy(alpha = 0.75f),
                style = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = ScreenBorderMargin, vertical = 28.dp)
                .alpha(logoAlpha),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Brand Lockup & Tagline
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SmartStudentBrandEmblem(size = 56.dp)
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = primaryBlue, fontWeight = FontWeight.ExtraBold)) {
                                append("Smart\n")
                            }
                            withStyle(SpanStyle(color = palette.textPrimary, fontWeight = FontWeight.ExtraBold)) {
                                append("Student")
                            }
                        },
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 27.sp,
                            lineHeight = 28.sp,
                        ),
                    )
                }

                Text(
                    text = "Study Smart,\nAchieve More",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 17.sp,
                        lineHeight = 23.sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = palette.textSecondary,
                    textAlign = TextAlign.Center,
                )
            }

            // Exact Smart Student Icon & Logo Showcase
            Image(
                painter = painterResource(id = R.drawable.img_launcher_emblem),
                contentDescription = "Smart Student logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .scale(heroScale)
                    .size(272.dp),
            )
        }
    }
}
