package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BuildConfig
import com.example.R
import com.example.model.AppThemeMode
import com.example.ui.components.PrimaryGreenButton
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SmartBlueCurvedHeader
import com.example.ui.theme.*
import com.example.util.ContactLinks

private data class SupportFaqItem(
    val question: String,
    val answer: String,
)

private val SMART_STUDENT_FAQS = listOf(
    SupportFaqItem(
        question = "How do I unlock Basic Mode (300 Birr)?",
        answer = "Open your Profile or tap any locked Unit/Exam, choose Basic Package (300 Birr), pay via eBirr, Telebirr, or Bank Transfer, and upload your screenshot receipt. Admin approves verified payments quickly.",
    ),
    SupportFaqItem(
        question = "Can I unlock Basic Mode without paying?",
        answer = "Yes! Share your unique Referral Code from Profile. When 25 students register with your code, get approved, and pay, Basic Mode unlocks automatically for your account.",
    ),
    SupportFaqItem(
        question = "What can Free registered students access?",
        answer = "Free accounts can study Unit 1 of every course and textbook in their registered grade, take 8 instant quiz questions per unit, and try 10 preview questions from each 2013 E.C. national exam.",
    ),
    SupportFaqItem(
        question = "How does the Referral / Commission code work?",
        answer = "Every student gets a unique code made of 3 letters from their name + 3 random digits. When friends enter it optionally during registration and pay, the admin sees your name and tracks your commission automatically.",
    ),
    SupportFaqItem(
        question = "Where do I get exam updates and study announcements?",
        answer = "Join our official Telegram channel (@Smart_Student_channel) for Ethiopian national exam schedules, study guides, app updates, and direct support tips.",
    ),
)

@Composable
fun HelpSupportScreen(
    onBack: () -> Unit,
    referralEnabled: Boolean = true,
    paymentEnabled: Boolean = true,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    val deepGreen = PrimaryGreen
    var expandedFaqIndex by remember { mutableIntStateOf(0) }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("help_support_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Help & Support",
                subtitle = "Reach ${ContactLinks.DEVELOPER_NAME} anytime",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "help_support_back_button",
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Hero Support Banner
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.28f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        primaryBlue.copy(alpha = 0.12f),
                                        deepGreen.copy(alpha = 0.08f),
                                    ),
                                ),
                            )
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = primaryBlue,
                            modifier = Modifier.size(54.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.SupportAgent,
                                    contentDescription = "Support team",
                                    tint = PureWhite,
                                    modifier = Modifier.size(28.dp),
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "We're here to help you succeed",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = "Contact ${ContactLinks.DEVELOPER_NAME} directly by email, phone call, or Telegram for fast payment approval and study support.",
                                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                                color = palette.textSecondary,
                            )
                        }
                    }
                }

                InfoSectionHeader(title = "Direct Contact Channels", accent = primaryBlue)

                ContactActionCard(
                    icon = Icons.Rounded.Email,
                    iconBg = primaryBlue,
                    title = "Email Support",
                    subtitle = ContactLinks.SUPPORT_EMAIL,
                    badge = "Email",
                    testTag = "support_email_button",
                    onClick = { ContactLinks.openEmail(context) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Call,
                    iconBg = deepGreen,
                    title = "Call Support (Primary)",
                    subtitle = ContactLinks.PHONE_PRIMARY,
                    badge = "Call",
                    testTag = "support_phone_primary_button",
                    onClick = { ContactLinks.dialPhone(context, ContactLinks.PHONE_PRIMARY) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.PhoneInTalk,
                    iconBg = deepGreen,
                    title = "Call Support (Secondary)",
                    subtitle = ContactLinks.PHONE_SECONDARY,
                    badge = "Call",
                    testTag = "support_phone_secondary_button",
                    onClick = { ContactLinks.dialPhone(context, ContactLinks.PHONE_SECONDARY) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Send,
                    iconBg = Color(0xFF0088CC),
                    title = "Telegram Direct Support",
                    subtitle = ContactLinks.TELEGRAM_SUPPORT_HANDLE,
                    badge = "Chat",
                    testTag = "support_telegram_direct_button",
                    onClick = { ContactLinks.openTelegramSupport(context) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Campaign,
                    iconBg = Color(0xFF0284C7),
                    title = "Official Telegram Channel",
                    subtitle = ContactLinks.TELEGRAM_CHANNEL_URL,
                    badge = "Join",
                    testTag = "support_telegram_channel_button",
                    onClick = { ContactLinks.openTelegramChannel(context) },
                )

                InfoSectionHeader(title = "Frequently Asked Questions", accent = deepGreen)

                val visibleFaqs = remember(referralEnabled, paymentEnabled) {
                    SMART_STUDENT_FAQS.filter { faq ->
                        val isReferralFaq = faq.question.contains("Referral", ignoreCase = true) ||
                            faq.question.contains("without paying", ignoreCase = true)
                        val isPaymentFaq = faq.question.contains("Basic Mode", ignoreCase = true) ||
                            faq.question.contains("Free registered", ignoreCase = true)
                        (referralEnabled || !isReferralFaq) && (paymentEnabled || !isPaymentFaq)
                    }
                }
                visibleFaqs.forEachIndexed { index, faq ->
                    val expanded = expandedFaqIndex == index
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(
                            if (expanded) 1.8.dp else 1.2.dp,
                            if (expanded) primaryBlue else palette.softBorder,
                        ),
                        onClick = { expandedFaqIndex = if (expanded) -1 else index },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = faq.question,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                    modifier = Modifier.weight(1f),
                                )
                                Icon(
                                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (expanded) "Collapse" else "Expand",
                                    tint = primaryBlue,
                                )
                            }
                            AnimatedVisibility(visible = expanded) {
                                Text(
                                    text = faq.answer,
                                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                                    color = palette.textSecondary,
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))

                PrimaryGreenButton(
                    text = "Contact Support via Email",
                    leadingIcon = Icons.Rounded.Email,
                    showTrailingArrow = false,
                    onClick = { ContactLinks.openEmail(context) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 54.dp,
                    testTag = "support_contact_primary_button",
                )

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun AboutSmartStudentScreen(
    onBack: () -> Unit,
    referralEnabled: Boolean = true,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    val deepGreen = PrimaryGreen

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("about_smart_student_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "About Smart Student",
                subtitle = "Version ${BuildConfig.VERSION_NAME} • By ${ContactLinks.DEVELOPER_NAME}",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "about_back_button",
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Brand Identity Card with exact app logo
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_launcher_emblem),
                            contentDescription = "Smart Student logo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(92.dp)
                                .clip(RoundedCornerShape(22.dp)),
                        )
                        Text(
                            text = "Smart Student",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = palette.textPrimary,
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = primaryBlue.copy(alpha = 0.12f),
                        ) {
                            Text(
                                text = "Version ${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = primaryBlue,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
                            )
                        }
                        Text(
                            text = "A complete Ethiopian Grades 9–12 New Curriculum learning companion built to help students master textbooks, instant quizzes, flashcards, notes, and national entrance exams faster and smarter.",
                            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 21.sp),
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                InfoSectionHeader(title = "Key Features", accent = primaryBlue)

                val features = buildList {
                    add(Triple(Icons.Rounded.MenuBook, "Complete Grades 9–12 Textbooks", "Structured units with highlights, worked examples, activities & zero clutter."))
                    add(Triple(Icons.Rounded.Quiz, "40 Hard Instant Quizzes / Unit", "Tap any choice for instant right/wrong feedback with clear explanations."))
                    add(Triple(Icons.Rounded.AssignmentTurnedIn, "National, Model, Mid & Final Exams", "Timed & practice modes covering 1995–2018 E.C. Entrance Exams."))
                    add(Triple(Icons.Rounded.Translate, "4 Languages & 5 Themes", "English, Afaan Oromoo, Amharic & Arabic with Light, Dark, Green, Red & Brand."))
                    if (referralEnabled) {
                        add(Triple(Icons.Rounded.CardGiftcard, "Referral & Commission System", "Share your unique 3-letter + 3-digit code and unlock Basic Mode after 25 paid invites."))
                    }
                }
                features.forEach { (icon, title, desc) ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(1.2.dp, palette.softBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = primaryBlue.copy(alpha = 0.12f),
                                modifier = Modifier.size(44.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(icon, contentDescription = null, tint = primaryBlue, modifier = Modifier.size(22.dp))
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                            }
                        }
                    }
                }

                InfoSectionHeader(title = "Developer Information", accent = deepGreen)

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, deepGreen.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = deepGreen.copy(alpha = 0.14f),
                                modifier = Modifier.size(42.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.Code, contentDescription = null, tint = deepGreen)
                                }
                            }
                            Column {
                                Text(
                                    text = ContactLinks.DEVELOPER_NAME,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "Educational Software & Mobile Innovation • Ethiopia",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = deepGreen,
                                )
                            }
                        }
                    }
                }

                ContactActionCard(
                    icon = Icons.Rounded.Email,
                    iconBg = primaryBlue,
                    title = "Developer Email",
                    subtitle = ContactLinks.SUPPORT_EMAIL,
                    badge = "Email",
                    onClick = { ContactLinks.openEmail(context) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Call,
                    iconBg = deepGreen,
                    title = "Phone Call",
                    subtitle = "${ContactLinks.PHONE_PRIMARY} / ${ContactLinks.PHONE_SECONDARY}",
                    badge = "Call",
                    onClick = { ContactLinks.dialPhone(context, ContactLinks.PHONE_PRIMARY) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Send,
                    iconBg = Color(0xFF0088CC),
                    title = "Telegram",
                    subtitle = ContactLinks.TELEGRAM_SUPPORT_HANDLE,
                    badge = "Open",
                    onClick = { ContactLinks.openTelegramSupport(context) },
                )

                ContactActionCard(
                    icon = Icons.Rounded.Campaign,
                    iconBg = Color(0xFF0284C7),
                    title = "Official Telegram Channel",
                    subtitle = ContactLinks.TELEGRAM_CHANNEL_URL,
                    badge = "Join",
                    onClick = { ContactLinks.openTelegramChannel(context) },
                )

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun PrivacySecurityScreen(
    onBack: () -> Unit,
    isSignedIn: Boolean = false,
    isDeletingAccount: Boolean = false,
    accountDeleteError: String? = null,
    onClearDeleteError: () -> Unit = {},
    onDeleteAccount: () -> Unit = {},
    onOpenTerms: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val policySections = remember {
        listOf(
            Triple(
                Icons.Rounded.Info,
                "1. Introduction",
                "DARBI TECH operates the SMART STUDENT mobile app (com.smartstudent.app). This policy explains how we collect, use, store, and protect information. Some study content can be browsed without an account, while quizzes, exams, synced progress, and payment verification require signing in.",
            ),
            Triple(
                Icons.Rounded.Person,
                "2. Information We Collect",
                "• Account Profile: First and last name, required phone number (E.164 format), optional email address, grade (9–12), academic stream, gender, and optional school name. If email is omitted, an internal synthetic identifier (<digits>@phone.smartstudent.app) is used solely for Firebase Auth.\n• Authentication: Passwords and reset codes are hashed server-side using salted scrypt in blocked server-only collections, or managed by Firebase Authentication. Passwords are never stored in plain text or kept in local storage.\n• Learning Data: Completed lessons, notes, bookmarks, flashcards, video keys, enrolled/favorite courses, study streak, study planner tasks, language, and theme mode.\n• Exam & Quiz Results: Summary scores, counts, duration, and pass/fail status synced to your account. Question-by-question reviews are not uploaded to Firestore.\n• Payments & Referrals (optional): Payment method (eBirr, Telebirr, Bank Transfer), bank details if provided, amount, transaction reference, optional receipt image via the zero-permission Android Photo Picker, subscription status, and referral codes/records.",
            ),
            Triple(
                Icons.Rounded.Tune,
                "3. How We Use Information",
                "We use collected data only to create and manage accounts, authenticate users, enforce grade/stream/subscription access, save progress and summary exam results, verify manual payment and referral requests, deliver notifications, and respond to support requests. We never use your information for advertising.",
            ),
            Triple(
                Icons.Rounded.Lock,
                "4. Data Storage & Security",
                "Backend: Google Firebase (Google LLC) — Firebase Authentication, Cloud Firestore, and Cloud Functions (us-central1).\n• Encryption in transit: All backend traffic uses HTTPS/TLS.\n• Access controls: Default-deny Firestore Security Rules restrict private records to the authenticated owner and authorized admins, while blocking client access to auth secret collections.\n• Device storage: Cached content, preferences, and session profile metadata (no passwords) use Android private app storage (Context.MODE_PRIVATE) and are excluded from Auto Backup.\n• Permissions: Only INTERNET and ACCESS_NETWORK_STATE are declared, with zero-permission Photo Picker for receipt uploads.",
            ),
            Triple(
                Icons.Rounded.Share,
                "5. Data Sharing",
                "We do not sell your personal information. Data is processed only by Google LLC (Firebase) as our backend provider, by authorized Smart Student administrators for payment/referral review and support, or when required by law/security. External links you tap (Email, Phone, Telegram, YouTube) follow those services' own privacy policies.",
            ),
            Triple(
                Icons.Rounded.VerifiedUser,
                "6. Advertising & Third-Party SDKs",
                "SMART STUDENT displays no advertisements and includes no third-party advertising SDKs, Firebase Analytics, or Crashlytics SDKs. Only Firebase Authentication, Cloud Firestore, and Cloud Functions libraries are bundled.",
            ),
            Triple(
                Icons.Rounded.Schedule,
                "7. Data Retention",
                "Account data, progress, and exam summaries are kept while your account is active. When deleted, personal data is removed from active systems, except limited records (such as payment transaction records or security logs) if required by law or dispute resolution.",
            ),
            Triple(
                Icons.Rounded.DeleteForever,
                "8. Account & Data Deletion",
                "In-app path: Profile → Privacy & Security → Delete Account.\nEmail request: Send an email to ${ContactLinks.SUPPORT_EMAIL} with subject \"Account Deletion Request\" and include your registered phone number and name so we can verify ownership and delete your account.",
            ),
            Triple(
                Icons.Rounded.School,
                "9. Children's Privacy & Updates",
                "SMART STUDENT is designed for Grade 9–12 high school students. We do not knowingly collect children's information in violation of applicable laws or Google Play Families requirements. Parents or guardians may contact ${ContactLinks.SUPPORT_EMAIL} to review or delete data. Policy updates appear here with a revised effective date.",
            ),
            Triple(
                Icons.Rounded.Email,
                "10. Contact Us",
                "Developer: DARBI TECH\nApp: SMART STUDENT (v${BuildConfig.VERSION_NAME})\nEmail: ${ContactLinks.SUPPORT_EMAIL}\nTelegram: ${ContactLinks.TELEGRAM_SUPPORT_URL}",
            ),
        )
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { if (!isDeletingAccount) showDeleteConfirm = false },
            containerColor = palette.card,
            shape = RoundedCornerShape(14.dp),
            icon = {
                Icon(
                    imageVector = Icons.Rounded.DeleteForever,
                    contentDescription = "Delete Account",
                    tint = CoralRed,
                )
            },
            title = {
                Text(
                    text = "Delete Account Permanently?",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = palette.textPrimary,
                )
            },
            text = {
                Text(
                    text = "This permanently deletes your SMART STUDENT account, profile details, synced learning progress, exam summary results, and notifications from Firebase and this device. This action cannot be undone.",
                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 19.sp),
                    color = palette.textSecondary,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteConfirm = false
                        onDeleteAccount()
                    },
                    enabled = !isDeletingAccount,
                    colors = ButtonDefaults.buttonColors(containerColor = CoralRed, contentColor = PureWhite),
                    modifier = Modifier.testTag("confirm_delete_account_button"),
                ) {
                    Text("Delete Permanently", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteConfirm = false },
                    enabled = !isDeletingAccount,
                ) {
                    Text("Cancel", color = palette.textSecondary)
                }
            },
        )
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("privacy_security_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Privacy Policy & Security",
                subtitle = "DARBI TECH • SMART STUDENT",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "privacy_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = primaryBlue.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "SMART STUDENT – Privacy Policy",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = primaryBlue,
                        )
                        Text(
                            text = "Effective Date: December 29, 2026 • Package: com.smartstudent.app",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary,
                        )
                    }
                }

                policySections.forEach { (icon, title, body) ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.softBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = primaryBlue.copy(alpha = 0.12f),
                                modifier = Modifier.size(40.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(icon, contentDescription = null, tint = primaryBlue, modifier = Modifier.size(20.dp))
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = title,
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
                }

                if (accountDeleteError != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = CoralRed.copy(alpha = 0.10f),
                        border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = CoralRed, modifier = Modifier.size(20.dp))
                            Text(
                                text = accountDeleteError,
                                style = MaterialTheme.typography.bodySmall,
                                color = CoralRed,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(onClick = onClearDeleteError) {
                                Icon(Icons.Rounded.Close, contentDescription = "Dismiss error", tint = CoralRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }

                if (isSignedIn) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CoralRed.copy(alpha = 0.06f),
                        border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                text = "Delete Your Account",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = CoralRed,
                            )
                            Text(
                                text = "Permanently remove your SMART STUDENT profile, synced progress, exam summaries, and authentication account.",
                                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                                color = palette.textSecondary,
                            )
                            OutlinedButton(
                                onClick = {
                                    onClearDeleteError()
                                    showDeleteConfirm = true
                                },
                                enabled = !isDeletingAccount,
                                border = BorderStroke(1.dp, CoralRed),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = CoralRed),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("privacy_delete_account_button"),
                            ) {
                                if (isDeletingAccount) {
                                    CircularProgressIndicator(
                                        color = CoralRed,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text("Deleting Account…", fontWeight = FontWeight.Bold)
                                } else {
                                    Icon(Icons.Rounded.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Delete Account", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, palette.softBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "Legal & Web Resources",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = palette.textPrimary,
                        )
                        OutlinedButton(
                            onClick = {
                                ContactLinks.openWebUrl(context, ContactLinks.PRIVACY_POLICY_URL) {
                                    android.widget.Toast.makeText(
                                        context,
                                        "Online policy URL not configured yet — showing built-in policy.",
                                        android.widget.Toast.LENGTH_SHORT,
                                    ).show()
                                }
                            },
                            border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("privacy_open_web_policy_button"),
                        ) {
                            Icon(Icons.Rounded.Policy, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("View Online Privacy Policy", fontWeight = FontWeight.SemiBold)
                        }
                        OutlinedButton(
                            onClick = {
                                ContactLinks.openWebUrl(context, ContactLinks.TERMS_URL, onFallback = onOpenTerms)
                            },
                            border = BorderStroke(1.dp, palette.softBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("privacy_open_terms_button"),
                        ) {
                            Icon(Icons.Rounded.Gavel, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Terms & Conditions", fontWeight = FontWeight.SemiBold)
                        }
                        OutlinedButton(
                            onClick = {
                                ContactLinks.openWebUrl(context, ContactLinks.DELETE_ACCOUNT_URL) {
                                    android.widget.Toast.makeText(
                                        context,
                                        if (isSignedIn) {
                                            "Use the Delete Account button above to remove your account."
                                        } else {
                                            "Sign in above or email ${ContactLinks.SUPPORT_EMAIL} to request deletion."
                                        },
                                        android.widget.Toast.LENGTH_SHORT,
                                    ).show()
                                }
                            },
                            border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.45f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = CoralRed),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("privacy_open_delete_web_button"),
                        ) {
                            Icon(Icons.Rounded.OpenInBrowser, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Account Deletion Web Page", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Spacer(Modifier.height(4.dp))
                PrimaryGreenButton(
                    text = "Questions? Email ${ContactLinks.SUPPORT_EMAIL}",
                    leadingIcon = Icons.Rounded.Email,
                    showTrailingArrow = false,
                    onClick = { ContactLinks.openEmail(context, subject = "Smart Student Privacy Inquiry") },
                    modifier = Modifier.fillMaxWidth(),
                    height = 52.dp,
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
internal fun InfoSectionHeader(title: String, accent: Color) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 4.dp, height = 18.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(accent),
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
            color = palette.textPrimary,
        )
    }
}

@Composable
internal fun ContactActionCard(
    icon: ImageVector,
    iconBg: Color,
    title: String,
    subtitle: String,
    badge: String,
    testTag: String? = null,
    onClick: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = palette.card,
        border = BorderStroke(1.3.dp, palette.softBorder),
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 66.dp)
            .let { if (testTag != null) it.testTag(testTag) else it },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = iconBg,
                modifier = Modifier.size(44.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = PureWhite, modifier = Modifier.size(22.dp))
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = iconBg.copy(alpha = 0.14f),
            ) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = iconBg,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
            }
        }
    }
}
