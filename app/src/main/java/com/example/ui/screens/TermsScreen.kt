package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppThemeMode
import com.example.ui.components.PrimaryGreenButton
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SmartBlueCurvedHeader
import com.example.ui.theme.LocalSmartPalette
import com.example.ui.theme.RoyalBlue
import com.example.util.ContactLinks

@Composable
fun TermsAndConditionsScreen(
    onBack: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary

    val sections = remember {
        listOf(
            "1. Acceptance of Terms" to
                "By downloading, creating an account in, or using SMART STUDENT (com.smartstudent.app), operated by DARBI TECH (Basirah Infinity), you agree to these Terms & Conditions and our Privacy Policy.",
            "2. Educational Purpose" to
                "SMART STUDENT provides Ethiopian Grade 9–12 study materials, textbooks, short notes, flashcards, practice quizzes, and entrance exam simulations for personal educational use only. Official exam schedules and certification remain the responsibility of relevant education authorities.",
            "3. Accounts & Security" to
                "You are responsible for providing accurate registration details and keeping your login credentials confidential. Do not share, sell, or misuse accounts. Some study materials are accessible without signing in, while quizzes, exams, synced progress, and paid plans require an account.",
            "4. Subscriptions & Manual Payments" to
                "When paid plans are enabled, access depends on manual verification of submitted payment details and optional receipt uploads. Attempting to submit falsified payment references may result in account suspension. When payments are disabled by the administrator, available courses are accessible under active free rules.",
            "5. Acceptable Use" to
                "You may not attempt to reverse engineer, disrupt, scrape, or gain unauthorized access to SMART STUDENT servers, Cloud Functions, Firestore data, or other students' accounts.",
            "6. Account Deletion & Changes" to
                "You may permanently delete your account at any time from Profile → Privacy & Security → Delete Account, or by emailing ${ContactLinks.SUPPORT_EMAIL}. We may update these terms as the application evolves.",
        )
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("terms_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Terms & Conditions",
                subtitle = "Usage terms for Smart Student",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "terms_back_button",
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.25f)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(primaryBlue.copy(alpha = 0.12f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Gavel,
                                contentDescription = "Terms and Conditions",
                                tint = primaryBlue,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "SMART STUDENT – Terms",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = "Developer: DARBI TECH • Basirah Infinity",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                            )
                        }
                    }
                }

                sections.forEach { (heading, body) ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.softBorder),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                                color = palette.textSecondary,
                            )
                        }
                    }
                }

                OutlinedButton(
                    onClick = onOpenPrivacyPolicy,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("terms_open_privacy_button"),
                ) {
                    Icon(Icons.Rounded.Security, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("View Privacy Policy", fontWeight = FontWeight.SemiBold)
                }

                if (ContactLinks.isWebsiteConfigured()) {
                    OutlinedButton(
                        onClick = { ContactLinks.openUrl(context, ContactLinks.TERMS_URL) },
                        border = BorderStroke(1.dp, palette.softBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("terms_open_web_button"),
                    ) {
                        Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Open Online Terms Page", fontWeight = FontWeight.SemiBold)
                    }
                }

                PrimaryGreenButton(
                    text = "Questions? Email ${ContactLinks.SUPPORT_EMAIL}",
                    leadingIcon = Icons.Rounded.Email,
                    showTrailingArrow = false,
                    onClick = { ContactLinks.openEmail(context, subject = "Smart Student Terms Inquiry") },
                    modifier = Modifier.fillMaxWidth(),
                    height = 52.dp,
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
