package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*

@Composable
fun WelcomeScreen(
    selectedLanguage: AppLanguage,
    hasConfirmedLanguage: Boolean = true,
    isDarkMode: Boolean,
    themeMode: AppThemeMode = if (isDarkMode) AppThemeMode.DARK else AppThemeMode.LIGHT,
    onSelectLanguage: (AppLanguage) -> Unit,
    onConfirmLanguage: () -> Unit = {},
    onReopenLanguagePicker: () -> Unit = {},
    onToggleDarkMode: (Boolean) -> Unit,
    onCycleThemeMode: () -> Unit = { onToggleDarkMode(!isDarkMode) },
    onOpenRegister: () -> Unit,
    onOpenLogin: () -> Unit,
    onSkip: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (isClassicLight) {
                    Brush.verticalGradient(listOf(PureWhite, Color(0xFFF3F8FF), PureWhite))
                } else {
                    Brush.verticalGradient(listOf(palette.canvas, palette.card, palette.canvas))
                },
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        SkyHighlight.copy(alpha = if (palette.isDark) 0.12f else 0.18f),
                        Color.Transparent,
                    ),
                    center = Offset(w * 0.50f, h * 0.56f),
                    radius = w * 0.62f,
                ),
                radius = w * 0.62f,
                center = Offset(w * 0.50f, h * 0.56f),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            // Top Utility Row: Explore App action (Theme & Language reside strictly in Settings)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isClassicLight) GlassMint else palette.glassMint,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.65f)),
                    onClick = onSkip,
                    modifier = Modifier
                        .heightIn(min = 44.dp)
                        .testTag("welcome_skip_button"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "Explore App",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = primaryBlue,
                        )
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = null,
                            tint = primaryBlue,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Top Brand Lockup & Headline Copy
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SmartStudentBrandEmblem(size = 44.dp)
                    Text(
                        text = "Smart\nStudent",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontSize = 22.sp,
                            lineHeight = 23.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Your Smart\nLearning Partner",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontSize = 31.sp,
                        lineHeight = 37.sp,
                        fontWeight = FontWeight.ExtraBold,
                    ),
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center,
                )

                Text(
                    text = "Access high school courses,\npractice exams and more.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = 15.5.sp,
                        lineHeight = 22.sp,
                    ),
                    color = palette.textSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp),
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Exact Smart Student Icon & Logo
            Image(
                painter = painterResource(id = R.drawable.img_launcher_emblem),
                contentDescription = "Smart Student logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(252.dp),
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Action Buttons (Enlarged Square Style)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(bottom = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                PrimaryGreenButton(
                    text = strings.getStarted,
                    showTrailingArrow = true,
                    onClick = onOpenRegister,
                    height = 58.dp,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "welcome_get_started_button",
                )

                SecondaryGreenButton(
                    text = strings.loginAction,
                    onClick = onOpenLogin,
                    height = 56.dp,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "welcome_login_button",
                )

                Text(
                    text = "Continue as Guest",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = palette.textSecondary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onSkip)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }
        }
    }
}
