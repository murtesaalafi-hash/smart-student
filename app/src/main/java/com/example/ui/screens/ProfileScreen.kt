package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.localization.localizedLanguageNativeName
import com.example.ui.theme.*

@Composable
fun ProfileScreen(
    profile: StudentProfile,
    overallScore: Int,
    learningProgressPercent: Int,
    achievements: List<AchievementBadge>,
    unreadNotifications: Int,
    isDarkMode: Boolean,
    themeMode: AppThemeMode = if (isDarkMode) AppThemeMode.DARK else AppThemeMode.LIGHT,
    selectedLanguage: AppLanguage,
    onToggleDarkMode: (Boolean) -> Unit,
    onCycleThemeMode: () -> Unit = { onToggleDarkMode(!isDarkMode) },
    onSelectThemeMode: (AppThemeMode) -> Unit = { onToggleDarkMode(it.isDark) },
    onSelectLanguage: (AppLanguage) -> Unit,
    onEditProfile: () -> Unit,
    onViewProgressDetails: () -> Unit,
    onOpenMenu: (String) -> Unit,
    onOpenAchievements: () -> Unit,
    onLogout: () -> Unit,
    onNotificationsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onToggleAdminMode: (Boolean, String) -> Boolean = { _, _ -> false },
    onOpenAdminStudio: () -> Unit = {},
    examsTakenCount: Int = 0,
    onBack: () -> Unit = {},
    onOpenResultsSection: (ResultsSection) -> Unit = { onViewProgressDetails() },
    isSignedIn: Boolean = false,
    effectivePaymentStatus: PaymentStatus = profile.paymentStatus,
    paymentEnabled: Boolean = false,
    onOpenSignIn: () -> Unit = {},
    onOpenPaymentGate: () -> Unit = {},
    onUpgradeToPremium: () -> Unit = onOpenPaymentGate,
    coursesCount: Int = profile.enrolledCoursesCount,
    completedCoursesCount: Int = 0,
    completedLessonsCount: Int = 0,
    examsPassedCount: Int = examsTakenCount,
    totalExamsCount: Int = examsTakenCount.coerceAtLeast(1),
    studyTimeLabel: String = "0h 0m",
    showHeader: Boolean = false,
    referralSettings: com.example.data.ReferralSettings = com.example.data.ReferralSettings(),
    referralRecords: List<com.example.data.ReferralRecord> = emptyList(),
    onRegenerateReferralCode: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val ext = LocalExtendedStrings.current
    val lang = LocalAppLanguage.current
    val isClassicLight = !palette.isDark && palette.themeMode == AppThemeMode.LIGHT
    val primaryBlue = if (isClassicLight) RoyalBlue else palette.accentPrimary
    val cardBg = if (isClassicLight) PureWhite else palette.card
    val cardBorder = palette.softBorder

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = if (showHeader) 0.dp else 14.dp, bottom = if (showHeader) 112.dp else 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        if (showHeader) {
            item(key = "profile_header", contentType = "header") {
                SmartStudentHeader(
                    unreadCount = unreadNotifications,
                    onNotificationsClick = onNotificationsClick,
                    onSettingsClick = onSettingsClick,
                    onProfileClick = null,
                )
            }
        }

        // 2. Hero "My Profile" + Overlapping Circular Avatar & White Curved Info Card
        item(key = "profile_hero_card", contentType = "hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
            ) {
                // Title & subtitle aligned top-left above card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 122.dp, top = 2.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = ext.myProfileTitle,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 27.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = (-0.4).sp,
                        ),
                        color = palette.textPrimary,
                        maxLines = 1,
                    )
                    Text(
                        text = ext.myProfileSubtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 13.5.sp,
                            lineHeight = 18.5.sp,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = palette.textSecondary,
                    )
                }

                // Bold-bordered White Info Card tucked beneath the avatar overlap
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 74.dp)
                        .shadow(
                            elevation = 1.5.dp,
                            shape = RoundedCornerShape(SmartCardCorner),
                            ambientColor = Color.Black.copy(alpha = 0.08f),
                        ),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = profile.name,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = palette.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(end = 104.dp),
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.glassMint,
                                border = BorderStroke(1.dp, primaryBlue.copy(alpha = 0.40f)),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.School,
                                        contentDescription = null,
                                        tint = primaryBlue,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = localizedGradeLabel(profile.grade, lang),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                        ),
                                        color = primaryBlue,
                                    )
                                }
                            }

                            if (!isSignedIn || profile.isAdmin || (paymentEnabled && effectivePaymentStatus != PaymentStatus.APPROVED)) {
                                val badgeLabel = when {
                                    profile.isAdmin -> ext.adminBadgeLabel
                                    !isSignedIn -> ext.signInBadgeLabel
                                    else -> effectivePaymentStatus.label
                                }
                                val badgeColor = if (paymentEnabled && effectivePaymentStatus != PaymentStatus.APPROVED && !profile.isAdmin) {
                                    GoldAccent
                                } else {
                                    primaryBlue
                                }
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = badgeColor,
                                    onClick = {
                                        if (!isSignedIn) onOpenSignIn()
                                        else if (paymentEnabled && effectivePaymentStatus != PaymentStatus.APPROVED && !profile.isAdmin) {
                                            onOpenPaymentGate()
                                        }
                                    },
                                ) {
                                    Text(
                                        text = badgeLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    )
                                }
                            }
                        }

                        if (isSignedIn && !profile.isAdmin && paymentEnabled) {
                            val resolvedProfile = profile.copy(paymentStatus = effectivePaymentStatus)
                            val hasPaidOrEarnedBasic = com.example.data.AccessPolicy.hasPaidOrEarnedBasicAccess(resolvedProfile)
                            val isFreeTier = !hasPaidOrEarnedBasic
                            val isPaidBasic = hasPaidOrEarnedBasic && resolvedProfile.subscriptionPackage == SubscriptionPackage.BASIC
                            val bannerTint = when {
                                isFreeTier -> CoralRed
                                isPaidBasic -> GoldAccent
                                else -> PrimaryGreen
                            }
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = bannerTint.copy(alpha = 0.14f),
                                border = BorderStroke(1.2.dp, bannerTint.copy(alpha = 0.65f)),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Row(
                                        modifier = Modifier.weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Icon(
                                            imageVector = if (isFreeTier) Icons.Rounded.Lock else Icons.Rounded.WorkspacePremium,
                                            contentDescription = "Subscription plan",
                                            tint = bannerTint,
                                            modifier = Modifier.size(16.dp),
                                        )
                                        val planLabel = when {
                                            isFreeTier ->
                                                "Free Account (Not Paid) • Basic Locked"
                                            resolvedProfile.basicUnlockedByReferrals && resolvedProfile.paymentStatus != PaymentStatus.APPROVED && referralSettings.isCurrentlyActive() ->
                                                "Basic Mode Unlocked (25 Invites!)"
                                            resolvedProfile.basicUnlockedByReferrals && resolvedProfile.paymentStatus != PaymentStatus.APPROVED ->
                                                "Basic Mode Unlocked"
                                            else ->
                                                "${resolvedProfile.subscriptionPackage.label} Plan (${resolvedProfile.subscriptionPackage.priceBirr} Birr)"
                                        }
                                        Text(
                                            text = planLabel,
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                    }
                                    if (isFreeTier) {
                                        Surface(
                                            shape = RoundedCornerShape(5.dp),
                                            color = primaryBlue,
                                            onClick = onOpenPaymentGate,
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("profile_pay_basic_button"),
                                        ) {
                                            Text(
                                                text = "Pay 300 Br",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = PureWhite,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            )
                                        }
                                    } else if (isPaidBasic) {
                                        Surface(
                                            shape = RoundedCornerShape(5.dp),
                                            color = GoldAccent,
                                            onClick = onUpgradeToPremium,
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("profile_upgrade_premium_button"),
                                        ) {
                                            Text(
                                                text = "Upgrade 500 Br",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = PureWhite,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = if (profile.email.isNotBlank()) Icons.Rounded.Email else Icons.Rounded.Apartment,
                                contentDescription = null,
                                tint = palette.textPrimary.copy(alpha = 0.80f),
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = profile.email.ifBlank { profile.schoolName },
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Medium,
                                ),
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Phone,
                                contentDescription = null,
                                tint = palette.textPrimary.copy(alpha = 0.80f),
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = profile.phoneNumber.ifBlank { "Guest Preview • Tap Sign In" },
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Medium,
                                ),
                                color = palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                // Framed Square 3D Student Avatar overlapping top-right of the info card
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 6.dp, end = 6.dp)
                        .size(112.dp),
                ) {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .shadow(
                                elevation = 1.5.dp,
                                shape = RoundedCornerShape(8.dp),
                                ambientColor = Color.Black.copy(alpha = 0.08f),
                            ),
                        shape = RoundedCornerShape(8.dp),
                        color = palette.glassMint,
                        border = BorderStroke(SmartBorderWidthBold, cardBorder),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_student_avatar),
                            contentDescription = "Student profile picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(6.dp)),
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(36.dp)
                            .shadow(1.5.dp, RoundedCornerShape(6.dp), ambientColor = Color.Black.copy(alpha = 0.08f))
                            .testTag("profile_edit_avatar_button"),
                        shape = RoundedCornerShape(6.dp),
                        color = cardBg,
                        border = BorderStroke(SmartBorderWidth, cardBorder),
                        onClick = onEditProfile,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Edit profile",
                                tint = primaryBlue,
                                modifier = Modifier.size(17.dp),
                            )
                        }
                    }
                }
            }
        }

        // 3. 4-Column Square Stats Bar Card (Courses | Lessons | Exams | Avg Score)
        item(key = "profile_stats_bar", contentType = "stats") {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin)
                    .shadow(2.dp, RoundedCornerShape(6.dp), ambientColor = primaryBlue.copy(alpha = 0.08f)),
                shape = RoundedCornerShape(6.dp),
                color = cardBg,
                border = BorderStroke(SmartBorderWidth, cardBorder),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp, horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ProfileStatCell(
                        icon = Icons.Rounded.MenuBook,
                        iconTint = primaryBlue,
                        value = coursesCount.toString(),
                        label = strings.navCourses,
                        modifier = Modifier.weight(1f),
                    )
                    VerticalDivider(modifier = Modifier.height(44.dp), color = cardBorder)
                    ProfileStatCell(
                        icon = Icons.Rounded.CheckCircle,
                        iconTint = primaryBlue,
                        value = completedLessonsCount.toString(),
                        label = "Lessons",
                        modifier = Modifier.weight(1f),
                    )
                    VerticalDivider(modifier = Modifier.height(44.dp), color = cardBorder)
                    ProfileStatCell(
                        icon = Icons.Rounded.EmojiEvents,
                        iconTint = primaryBlue,
                        value = examsTakenCount.toString(),
                        label = "Exams",
                        modifier = Modifier.weight(1f),
                    )
                    VerticalDivider(modifier = Modifier.height(44.dp), color = cardBorder)
                    ProfileStatCell(
                        icon = Icons.Rounded.Star,
                        iconTint = GoldAccent,
                        value = "${overallScore}%",
                        label = "Avg Score",
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // 4. "My Progress" Section Header + Circular Ring & Metrics Card
        item(key = "profile_progress_section", contentType = "progress") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BarChart,
                        contentDescription = null,
                        tint = primaryBlue,
                        modifier = Modifier.size(21.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "My Progress",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 17.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onViewProgressDetails)
                            .padding(horizontal = 6.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = ext.seeDetailsLabel,
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            color = primaryBlue,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = ext.seeDetailsLabel,
                            tint = primaryBlue,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            1.5.dp,
                            RoundedCornerShape(SmartCardCorner),
                            ambientColor = Color.Black.copy(alpha = 0.08f),
                        ),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                    onClick = onViewProgressDetails,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            CircularProgressRing(
                                percent = learningProgressPercent,
                                size = 84.dp,
                                strokeWidth = 9.dp,
                                useEmeraldCyanGradient = true,
                            )
                            Text(
                                text = strings.overallProgress.replace("\n", " "),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                ),
                                color = palette.textPrimary,
                            )
                        }

                        VerticalDivider(
                            modifier = Modifier
                                .height(82.dp)
                                .padding(horizontal = 16.dp),
                            thickness = 2.dp,
                            color = cardBorder,
                        )

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            ProfileProgressMetricRow(
                                label = ext.coursesCompletedLabel,
                                value = "$completedCoursesCount / ${coursesCount.coerceAtLeast(1)}",
                                accentBlue = primaryBlue,
                            )
                            ProfileProgressMetricRow(
                                label = ext.examsPassedLabel,
                                value = "$examsPassedCount / ${totalExamsCount.coerceAtLeast(1)}",
                                accentBlue = primaryBlue,
                            )
                            ProfileProgressMetricRow(
                                label = strings.studyTime,
                                value = studyTimeLabel,
                                accentBlue = primaryBlue,
                                trailingIcon = Icons.Rounded.Schedule,
                            )
                        }
                    }
                }
            }
        }

        // Referral & Commission Code Generator Hub (Visible only when referral system is enabled by admin)
        if (isSignedIn && referralSettings.isCurrentlyActive()) {
            item(key = "profile_referral_hub", contentType = "referral") {
                ReferralHubCard(
                    profile = profile,
                    referralSettings = referralSettings,
                    referralRecords = referralRecords,
                    onRegenerateCode = onRegenerateReferralCode,
                    modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                )
            }
        }

        // Direct 1-Tap Boxed Language Switcher (English • Afaan Oromoo • አማርኛ • العربية)
        item(key = "profile_language_box", contentType = "language") {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin)
                    .testTag("profile_language_card"),
                cornerRadius = SmartCardCorner,
                containerColor = cardBg,
                borderColor = cardBorder,
                borderWidth = SmartBorderWidthBold,
                elevation = 1.5.dp,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(SmartChipCorner))
                                .background(palette.glassMint)
                                .border(SmartBorderWidth, cardBorder, RoundedCornerShape(SmartChipCorner)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = ext.switchLanguageTitle,
                                tint = primaryBlue,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ext.switchLanguageTitle,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = ext.tapToSwitchLanguage,
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf(AppLanguage.ENGLISH, AppLanguage.AFAAN_OROMOO).forEach { langOption ->
                            val isSelected = selectedLanguage == langOption
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 50.dp)
                                    .testTag("profile_lang_${langOption.code}"),
                                shape = RoundedCornerShape(SmartButtonCorner),
                                color = if (isSelected) primaryBlue else palette.glassMint,
                                border = BorderStroke(
                                    width = SmartBorderWidthBold,
                                    color = if (isSelected) palette.textPrimary else cardBorder,
                                ),
                                onClick = { onSelectLanguage(langOption) },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    LanguageFlagBadge(language = langOption, width = 26.dp, height = 18.dp)
                                    Text(
                                        text = langOption.nativeName,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.5.sp,
                                        ),
                                        color = if (isSelected) PureWhite else palette.textPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        listOf(AppLanguage.AMHARIC, AppLanguage.ARABIC).forEach { langOption ->
                            val isSelected = selectedLanguage == langOption
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 50.dp)
                                    .testTag("profile_lang_${langOption.code}"),
                                shape = RoundedCornerShape(SmartButtonCorner),
                                color = if (isSelected) primaryBlue else palette.glassMint,
                                border = BorderStroke(
                                    width = SmartBorderWidthBold,
                                    color = if (isSelected) palette.textPrimary else cardBorder,
                                ),
                                onClick = { onSelectLanguage(langOption) },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    LanguageFlagBadge(language = langOption, width = 26.dp, height = 18.dp)
                                    Text(
                                        text = langOption.nativeName,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.5.sp,
                                        ),
                                        color = if (isSelected) PureWhite else palette.textPrimary,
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

        // 5. Individual Bold-Bordered Menu Cards
        item(key = "profile_menu_cards", contentType = "menu") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ProfileMenuActionCard(
                    title = strings.studyPlannerTab,
                    subtitle = ext.planScheduleSub,
                    icon = Icons.Rounded.CalendarMonth,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    onClick = { onOpenResultsSection(ResultsSection.STUDY_PLANNER) },
                )
                ProfileMenuActionCard(
                    title = strings.notificationsTitle,
                    subtitle = if (unreadNotifications > 0) {
                        "$unreadNotifications ${ext.unreadNotificationsWord}"
                    } else {
                        ext.manageNotificationsSub
                    },
                    icon = Icons.Rounded.Notifications,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    onClick = onNotificationsClick,
                )
                ProfileMenuActionCard(
                    title = ext.accountSettingsTitle,
                    subtitle = ext.updateStudentDetailsSub,
                    icon = Icons.Rounded.ManageAccounts,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    onClick = onEditProfile,
                )
                ProfileMenuActionCard(
                    title = strings.appSettings,
                    subtitle = ext.themeLangAlertsSub,
                    icon = Icons.Rounded.Settings,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_app_settings_button"),
                    onClick = onSettingsClick,
                )
                ProfileMenuActionCard(
                    title = "Privacy & Security",
                    subtitle = "Account protection & permissions",
                    icon = Icons.Rounded.Security,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_privacy_security_button"),
                    onClick = { onOpenMenu("Privacy & Security") },
                )
                ProfileMenuActionCard(
                    title = "Privacy Policy",
                    subtitle = "How Smart Student handles your data",
                    icon = Icons.Rounded.Policy,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_privacy_policy_button"),
                    onClick = { onOpenMenu("Privacy Policy") },
                )
                ProfileMenuActionCard(
                    title = "Terms & Conditions",
                    subtitle = "Usage rules & service terms",
                    icon = Icons.Rounded.Gavel,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_terms_button"),
                    onClick = { onOpenMenu("Terms & Conditions") },
                )
                ProfileMenuActionCard(
                    title = "Account Deletion",
                    subtitle = "Remove your account & synced data",
                    icon = Icons.Rounded.DeleteForever,
                    accentBlue = CoralRed,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_account_deletion_button"),
                    onClick = { onOpenMenu("Account Deletion") },
                )
                ProfileMenuActionCard(
                    title = strings.helpSupport,
                    subtitle = ext.helpContactSub,
                    icon = Icons.Rounded.HeadsetMic,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_help_support_button"),
                    onClick = { onOpenMenu("Help & Support") },
                )
                ProfileMenuActionCard(
                    title = strings.aboutApp,
                    subtitle = ext.appInfoVersionSub,
                    icon = Icons.Rounded.Info,
                    accentBlue = primaryBlue,
                    cardBg = cardBg,
                    cardBorder = cardBorder,
                    modifier = Modifier.testTag("profile_about_app_button"),
                    onClick = { onOpenMenu("About Smart Student") },
                )
            }
        }

        // 6. Full-Width Bold-Bordered Logout / Sign In Card
        item(key = "profile_logout_row", contentType = "logout") {
            val actionTint = if (isSignedIn) CoralRed else primaryBlue
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = ScreenBorderMargin)
                    .shadow(
                        1.5.dp,
                        RoundedCornerShape(SmartCardCorner),
                        ambientColor = Color.Black.copy(alpha = 0.08f),
                    )
                    .heightIn(min = 58.dp)
                    .testTag(if (isSignedIn) "profile_logout_button" else "profile_signin_button"),
                shape = RoundedCornerShape(SmartCardCorner),
                color = cardBg,
                border = BorderStroke(SmartBorderWidthBold, if (isSignedIn) CoralRed else cardBorder),
                onClick = if (isSignedIn) onLogout else onOpenSignIn,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = if (isSignedIn) Icons.AutoMirrored.Rounded.Logout else Icons.Rounded.Phone,
                        contentDescription = null,
                        tint = actionTint,
                        modifier = Modifier.size(22.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (isSignedIn) strings.logOut else ext.signInRegisterLabel,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = actionTint,
                    )
                }
            }
        }

        if (profile.isAdmin) {
            item(key = "profile_admin_card", contentType = "admin") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin)
                        .shadow(
                            1.5.dp,
                            RoundedCornerShape(SmartCardCorner),
                            ambientColor = Color.Black.copy(alpha = 0.08f),
                        ),
                    shape = RoundedCornerShape(SmartCardCorner),
                    color = cardBg,
                    border = BorderStroke(SmartBorderWidthBold, cardBorder),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        SectionTitleRow(
                            title = "Admin Course & Content Studio",
                            icon = Icons.Rounded.AdminPanelSettings,
                            actionText = "Admin Active",
                        )
                        Text(
                            text = "Manage courses, notes, flashcards, videos, quizzes, exams, textbooks, and AI knowledge.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                        )
                        PrimaryGreenButton(
                            text = "Open Admin Studio",
                            leadingIcon = Icons.Rounded.Tune,
                            onClick = onOpenAdminStudio,
                            modifier = Modifier.fillMaxWidth(),
                            height = 54.dp,
                            testTag = "profile_open_admin_studio_button",
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileStatCell(
    icon: ImageVector,
    iconTint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Icon(icon, null, tint = iconTint, modifier = Modifier.size(22.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontFamily = OutfitFontFamily,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
            ),
            color = palette.textPrimary,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
            ),
            color = palette.textSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun ProfileProgressMetricRow(
    label: String,
    value: String,
    accentBlue: Color,
    trailingIcon: ImageVector? = null,
) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = accentBlue,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Medium,
            ),
            color = palette.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(6.dp))
        if (trailingIcon != null) {
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                tint = palette.textSecondary,
                modifier = Modifier.size(14.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
        }
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(
                fontFamily = OutfitFontFamily,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
            ),
            color = palette.textPrimary,
            maxLines = 1,
        )
    }
}

@Composable
private fun ProfileMenuActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentBlue: Color,
    cardBg: Color,
    cardBorder: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                1.5.dp,
                RoundedCornerShape(SmartCardCorner),
                ambientColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = RoundedCornerShape(SmartCardCorner),
        color = cardBg,
        border = BorderStroke(SmartBorderWidthBold, cardBorder),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(SmartButtonCorner))
                    .background(palette.glassMint)
                    .border(SmartBorderWidth, cardBorder, RoundedCornerShape(SmartButtonCorner)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentBlue,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = palette.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Normal,
                    ),
                    color = palette.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = title,
                tint = accentBlue,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

@Composable
private fun AchievementBadgeTile(
    badge: AchievementBadge,
    onClick: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val badgeColor = Color(badge.tierColorHex)
    Column(
        modifier = Modifier
            .width(76.dp)
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            shape = RoundedCornerShape(SmartButtonCorner),
            color = if (badge.isUnlocked) badgeColor.copy(alpha = 0.16f) else palette.lockedBg,
            border = BorderStroke(SmartBorderWidthBold, if (badge.isUnlocked) badgeColor else palette.neutralBorder),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (badge.isUnlocked) Icons.Rounded.WorkspacePremium else Icons.Rounded.Lock,
                    contentDescription = badge.title,
                    tint = if (badge.isUnlocked) badgeColor else palette.textMuted,
                    modifier = Modifier.size(28.dp),
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = badge.title,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.5.sp),
            color = if (badge.isUnlocked) palette.textPrimary else palette.textSecondary,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
