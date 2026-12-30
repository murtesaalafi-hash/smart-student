package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*
import com.example.ui.components.LanguageFlagBadge
import com.example.ui.components.PrimaryGreenButton
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SecondaryGreenButton
import com.example.ui.components.SmartBlueCurvedHeader
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.localization.localizedLanguageNativeName
import com.example.ui.theme.*

@Composable
fun NotificationsScreen(
    notifications: List<NotificationItem>,
    onMarkAllRead: () -> Unit,
    onMarkRead: (String) -> Unit,
    onClearRead: () -> Unit,
    onClearAll: () -> Unit,
    onBack: () -> Unit,
    referralEnabled: Boolean = true,
    paymentEnabled: Boolean = true,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    var showUnreadOnly by remember { mutableStateOf(false) }
    var confirmClearAll by remember { mutableStateOf(false) }
    val unreadCount = remember(notifications) { notifications.count { it.isUnread } }
    val displayed = remember(notifications, showUnreadOnly) {
        if (showUnreadOnly) notifications.filter { it.isUnread } else notifications
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("notifications_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = strings.notificationsTitle,
                subtitle = if (unreadCount > 0) "$unreadCount unread alert${if (unreadCount == 1) "" else "s"}" else "All caught up",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "notifications_back_button",
            ) {
                if (unreadCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PureWhite.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.45f)),
                        onClick = onMarkAllRead,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("notifications_mark_all_read_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(Icons.Rounded.DoneAll, "Mark all read", tint = PureWhite, modifier = Modifier.size(16.dp))
                            Text(
                                text = "Read All",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite,
                            )
                        }
                    }
                }
            }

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
                // Filter & Manage Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterTabPill(
                        label = "All (${notifications.size})",
                        selected = !showUnreadOnly,
                        accent = primaryBlue,
                        onClick = { showUnreadOnly = false },
                        modifier = Modifier.testTag("notifications_filter_all"),
                    )
                    FilterTabPill(
                        label = "Unread ($unreadCount)",
                        selected = showUnreadOnly,
                        accent = primaryBlue,
                        onClick = { showUnreadOnly = true },
                        modifier = Modifier.testTag("notifications_filter_unread"),
                    )
                    Spacer(Modifier.weight(1f))
                    if (notifications.any { !it.isUnread }) {
                        TextButton(
                            onClick = onClearRead,
                            modifier = Modifier.testTag("notifications_clear_read_button"),
                        ) {
                            Text("Clear Read", color = palette.textSecondary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    if (notifications.isNotEmpty()) {
                        IconButton(
                            onClick = { confirmClearAll = true },
                            modifier = Modifier.testTag("notifications_clear_all_button"),
                        ) {
                            Icon(Icons.Rounded.DeleteSweep, "Clear all notifications", tint = CoralRed)
                        }
                    }
                }

                if (displayed.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = palette.card,
                        border = BorderStroke(1.3.dp, palette.softBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = primaryBlue.copy(alpha = 0.12f),
                                modifier = Modifier.size(64.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.NotificationsNone,
                                        contentDescription = "No notifications",
                                        tint = primaryBlue,
                                        modifier = Modifier.size(32.dp),
                                    )
                                }
                            }
                            Text(
                                text = if (showUnreadOnly) "No unread notifications" else "No notifications yet",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                            val emptyItems = buildList {
                                add("Exam reminders")
                                if (paymentEnabled) add("payment approvals")
                                if (referralEnabled) add("referral rewards")
                            }
                            val emptyCopy = when (emptyItems.size) {
                                1 -> "${emptyItems[0]} will appear here."
                                2 -> "${emptyItems[0]} and ${emptyItems[1]} will appear here."
                                else -> "${emptyItems.dropLast(1).joinToString(", ")}, and ${emptyItems.last()} will appear here."
                            }
                            Text(
                                text = emptyCopy,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                } else {
                    displayed.forEach { item ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (item.isUnread) primaryBlue.copy(alpha = 0.08f) else palette.card,
                            border = BorderStroke(
                                if (item.isUnread) 1.8.dp else 1.2.dp,
                                if (item.isUnread) primaryBlue.copy(alpha = 0.65f) else palette.softBorder,
                            ),
                            onClick = { onMarkRead(item.id) },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (item.isUnread) primaryBlue else palette.softBorder.copy(alpha = 0.5f),
                                    modifier = Modifier.size(40.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = if (item.isUnread) Icons.Rounded.NotificationsActive else Icons.Rounded.Notifications,
                                            contentDescription = null,
                                            tint = if (item.isUnread) PureWhite else palette.textSecondary,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                }
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = if (item.isUnread) FontWeight.ExtraBold else FontWeight.SemiBold,
                                            ),
                                            color = palette.textPrimary,
                                            modifier = Modifier.weight(1f),
                                        )
                                        if (item.isUnread) {
                                            Box(
                                                modifier = Modifier
                                                    .size(9.dp)
                                                    .clip(CircleShape)
                                                    .background(primaryBlue),
                                            )
                                        }
                                    }
                                    Text(
                                        text = item.message,
                                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                                        color = palette.textSecondary,
                                    )
                                    Text(
                                        text = item.timeAgo,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (item.isUnread) primaryBlue else palette.textMuted,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Confirmation dialog (retained as appropriate for destructive Clear All action)
    if (confirmClearAll) {
        AlertDialog(
            onDismissRequest = { confirmClearAll = false },
            containerColor = palette.card,
            title = { Text("Clear all notifications?", fontWeight = FontWeight.Bold, color = palette.textPrimary) },
            text = { Text("This will remove all ${notifications.size} notifications from your inbox.", color = palette.textSecondary) },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirmClearAll = false
                        onClearAll()
                    },
                ) {
                    Text("Clear All", color = CoralRed, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClearAll = false }) {
                    Text("Cancel", color = palette.textPrimary)
                }
            },
        )
    }
}

@Composable
fun AppSettingsScreen(
    isDarkMode: Boolean,
    themeMode: AppThemeMode = if (isDarkMode) AppThemeMode.DARK else AppThemeMode.LIGHT,
    selectedLanguage: AppLanguage,
    examTimerAlerts: Boolean,
    studyReminders: Boolean,
    streakNotifs: Boolean,
    autoUnlockLessons: Boolean,
    achievements: List<AchievementBadge> = emptyList(),
    unreadNotifications: Int = 0,
    onOpenAchievements: () -> Unit = {},
    onOpenNotifications: () -> Unit = {},
    onOpenHelpSupport: () -> Unit = {},
    onOpenPrivacySecurity: () -> Unit = {},
    onOpenPrivacyPolicy: () -> Unit = onOpenPrivacySecurity,
    onOpenTerms: () -> Unit = {},
    onOpenAccountDeletion: () -> Unit = onOpenPrivacySecurity,
    onOpenAbout: () -> Unit = {},
    onSelectThemeMode: (AppThemeMode) -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggle: (Boolean?, Boolean?, Boolean?, Boolean?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("settings_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = strings.appSettings,
                subtitle = "Theme, language, alerts & preferences",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "settings_back_button",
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
                InfoSectionHeader(title = "Appearance Theme", accent = primaryBlue)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.3.dp, palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            listOf(
                                Triple(AppThemeMode.LIGHT, "Light", RoyalBlue),
                                Triple(AppThemeMode.DARK, "Dark", Color(0xFF1E293B)),
                                Triple(AppThemeMode.GREEN, "Green", PrimaryGreen),
                                Triple(AppThemeMode.RED, "Red", CoralRed),
                                Triple(AppThemeMode.BRAND, "Brand", GoldAccent),
                            ).forEach { (mode, label, swatch) ->
                                val selected = themeMode == mode
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (selected) swatch else swatch.copy(alpha = 0.12f),
                                    border = BorderStroke(
                                        if (selected) 2.dp else 1.2.dp,
                                        if (selected) swatch else swatch.copy(alpha = 0.45f),
                                    ),
                                    onClick = { onSelectThemeMode(mode) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("settings_mode_${mode.name.lowercase()}"),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .clip(CircleShape)
                                                .background(if (selected) PureWhite else swatch),
                                        )
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = if (selected) PureWhite else palette.textPrimary,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                InfoSectionHeader(title = "Language / Afaan / ቋንቋ", accent = PrimaryGreen)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.3.dp, palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AppLanguage.entries.forEach { lang ->
                            val selected = selectedLanguage == lang
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) primaryBlue.copy(alpha = 0.12f) else palette.canvas,
                                border = BorderStroke(
                                    if (selected) 2.dp else 1.dp,
                                    if (selected) primaryBlue else palette.softBorder,
                                ),
                                onClick = { onSelectLanguage(lang) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 52.dp)
                                    .testTag("settings_lang_${lang.code}"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    LanguageFlagBadge(language = lang, width = 42.dp, height = 30.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = localizedLanguageNativeName(lang),
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                        Text(
                                            text = lang.englishName,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.textSecondary,
                                        )
                                    }
                                    if (selected) {
                                        Icon(Icons.Rounded.CheckCircle, "Selected", tint = primaryBlue, modifier = Modifier.size(22.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                InfoSectionHeader(title = "Study & Alert Preferences", accent = primaryBlue)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.3.dp, palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        SettingsSwitchRow(
                            icon = Icons.Rounded.Timer,
                            title = "Exam Timer Alerts",
                            subtitle = "Notify when 10 & 5 minutes remain",
                            checked = examTimerAlerts,
                            onCheckedChange = { onToggle(it, null, null, null) },
                        )
                        HorizontalDivider(color = palette.softBorder.copy(alpha = 0.5f))
                        SettingsSwitchRow(
                            icon = Icons.Rounded.Alarm,
                            title = "Daily Study Reminders",
                            subtitle = "Gentle reminder for your planned sessions",
                            checked = studyReminders,
                            onCheckedChange = { onToggle(null, it, null, null) },
                        )
                        HorizontalDivider(color = palette.softBorder.copy(alpha = 0.5f))
                        SettingsSwitchRow(
                            icon = Icons.Rounded.LocalFireDepartment,
                            title = "Streak Notifications",
                            subtitle = "Keep your daily learning streak alive",
                            checked = streakNotifs,
                            onCheckedChange = { onToggle(null, null, it, null) },
                        )
                        HorizontalDivider(color = palette.softBorder.copy(alpha = 0.5f))
                        SettingsSwitchRow(
                            icon = Icons.Rounded.LockOpen,
                            title = "Auto-Unlock Next Lessons",
                            subtitle = "Proceed smoothly inside unlocked units",
                            checked = autoUnlockLessons,
                            onCheckedChange = { onToggle(null, null, null, it) },
                        )
                    }
                }

                InfoSectionHeader(title = "More Options", accent = PrimaryGreen)
                val unlockedCount = achievements.count { it.isUnlocked }
                SettingsNavRow(
                    icon = Icons.Rounded.EmojiEvents,
                    iconBg = GoldAccent,
                    title = "Achievements",
                    subtitle = "$unlockedCount of ${achievements.size} badges unlocked",
                    onClick = onOpenAchievements,
                    testTag = "settings_open_achievements_button",
                )
                SettingsNavRow(
                    icon = Icons.Rounded.Notifications,
                    iconBg = primaryBlue,
                    title = strings.notificationsTitle,
                    subtitle = if (unreadNotifications > 0) "$unreadNotifications unread" else "View & manage alerts",
                    onClick = onOpenNotifications,
                )
                SettingsNavRow(
                    icon = Icons.Rounded.Security,
                    iconBg = PrimaryGreen,
                    title = "Privacy & Security",
                    subtitle = "Data protection & permissions",
                    onClick = onOpenPrivacySecurity,
                )
                SettingsNavRow(
                    icon = Icons.Rounded.Policy,
                    iconBg = primaryBlue,
                    title = "Privacy Policy",
                    subtitle = "View our official privacy policy",
                    onClick = onOpenPrivacyPolicy,
                    testTag = "settings_open_privacy_policy_button",
                )
                SettingsNavRow(
                    icon = Icons.Rounded.Gavel,
                    iconBg = primaryBlue,
                    title = "Terms & Conditions",
                    subtitle = "Service rules & usage terms",
                    onClick = onOpenTerms,
                    testTag = "settings_open_terms_button",
                )
                SettingsNavRow(
                    icon = Icons.Rounded.DeleteForever,
                    iconBg = CoralRed,
                    title = "Account Deletion",
                    subtitle = "Permanently delete your account",
                    onClick = onOpenAccountDeletion,
                    testTag = "settings_open_account_deletion_button",
                )
                SettingsNavRow(
                    icon = Icons.Rounded.HeadsetMic,
                    iconBg = Color(0xFF0088CC),
                    title = "Help & Support",
                    subtitle = "Email, phone & Telegram support",
                    onClick = onOpenHelpSupport,
                )
                SettingsNavRow(
                    icon = Icons.Rounded.Info,
                    iconBg = primaryBlue,
                    title = "About Smart Student",
                    subtitle = "Version info & Basirah Infinity",
                    onClick = onOpenAbout,
                )

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun AchievementsScreen(
    achievements: List<AchievementBadge>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    val unlockedCount = remember(achievements) { achievements.count { it.isUnlocked } }
    val overallProgress = if (achievements.isEmpty()) 0f else unlockedCount.toFloat() / achievements.size.toFloat()
    var filterMode by remember { mutableIntStateOf(0) } // 0=All, 1=Unlocked, 2=Locked
    val filtered = remember(achievements, filterMode) {
        when (filterMode) {
            1 -> achievements.filter { it.isUnlocked }
            2 -> achievements.filter { !it.isUnlocked }
            else -> achievements
        }
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("achievements_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Achievements",
                subtitle = "$unlockedCount of ${achievements.size} milestones unlocked",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "achievements_back_button",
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
                // Hero Progress Card
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = GoldAccent.copy(alpha = 0.16f),
                                modifier = Modifier.size(54.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Rounded.EmojiEvents, "Achievements trophy", tint = GoldAccent, modifier = Modifier.size(30.dp))
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "$unlockedCount / ${achievements.size} Unlocked",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = "${(overallProgress * 100).toInt()}% of all study badges earned",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { overallProgress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            color = GoldAccent,
                            trackColor = GoldAccent.copy(alpha = 0.18f),
                        )
                    }
                }

                // Filter Pills
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterTabPill("All (${achievements.size})", filterMode == 0, primaryBlue, { filterMode = 0 })
                    FilterTabPill("Unlocked ($unlockedCount)", filterMode == 1, PrimaryGreen, { filterMode = 1 })
                    FilterTabPill("Locked (${achievements.size - unlockedCount})", filterMode == 2, GoldAccent, { filterMode = 2 })
                }

                filtered.forEach { badge ->
                    val statusTint = if (badge.isUnlocked) PrimaryGreen else palette.textMuted
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(
                            if (badge.isUnlocked) 1.8.dp else 1.2.dp,
                            if (badge.isUnlocked) PrimaryGreen.copy(alpha = 0.65f) else palette.softBorder,
                        ),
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
                                shape = CircleShape,
                                color = if (badge.isUnlocked) PrimaryGreen.copy(alpha = 0.15f) else palette.softBorder.copy(alpha = 0.35f),
                                modifier = Modifier.size(48.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (badge.isUnlocked) Icons.Rounded.WorkspacePremium else Icons.Rounded.Lock,
                                        contentDescription = if (badge.isUnlocked) "Unlocked" else "Locked",
                                        tint = statusTint,
                                        modifier = Modifier.size(24.dp),
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = badge.title,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = badge.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                                LinearProgressIndicator(
                                    progress = { if (badge.isUnlocked) 1f else 0.2f },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = if (badge.isUnlocked) PrimaryGreen else primaryBlue.copy(alpha = 0.45f),
                                    trackColor = palette.softBorder.copy(alpha = 0.4f),
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = statusTint.copy(alpha = 0.14f),
                            ) {
                                Text(
                                    text = if (badge.isUnlocked) "Unlocked" else "Locked",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = statusTint,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LanguagePickerScreen(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("language_picker_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Choose Language",
                subtitle = "Afaan Oromoo • አማርኛ • English • العربية",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "language_picker_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                AppLanguage.entries.forEach { lang ->
                    val selected = selectedLanguage == lang
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) primaryBlue.copy(alpha = 0.12f) else palette.card,
                        border = BorderStroke(
                            if (selected) 2.2.dp else 1.3.dp,
                            if (selected) primaryBlue else palette.softBorder,
                        ),
                        onClick = {
                            onSelectLanguage(lang)
                            onBack()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 68.dp)
                            .testTag("lang_picker_${lang.name.lowercase()}"),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            LanguageFlagBadge(language = lang, width = 48.dp, height = 34.dp)
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = localizedLanguageNativeName(lang),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = lang.englishName,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                            }
                            if (selected) {
                                Icon(Icons.Rounded.CheckCircle, "Selected", tint = primaryBlue, modifier = Modifier.size(26.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GradeAccessRestrictedScreen(
    registeredGrade: GradeLevel,
    targetGrade: GradeLevel,
    onUpgradeToPremium: () -> Unit,
    onRegisterForGrade: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)
    val palette = LocalSmartPalette.current
    val ext = LocalExtendedStrings.current
    val lang = LocalAppLanguage.current
    val targetLabel = localizedGradeLabel(targetGrade, lang)
    val registeredLabel = localizedGradeLabel(registeredGrade, lang)

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("grade_access_restricted_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = ext.accessRestrictedTitle,
                subtitle = "$targetLabel • Requires Upgrade",
                centerTitle = false,
                onBack = onBack,
                backTestTag = "grade_restriction_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Surface(
                    shape = CircleShape,
                    color = CoralRed.copy(alpha = 0.14f),
                    modifier = Modifier.size(92.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = ext.accessRestrictedTitle,
                            tint = CoralRed,
                            modifier = Modifier.size(46.dp),
                        )
                    }
                }
                Text(
                    text = "$targetLabel • ${ext.accessRestrictedTitle}",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center,
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = palette.card,
                    border = BorderStroke(1.3.dp, palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Your Basic Package is registered for $registeredLabel. Upgrade to Premium (500 Birr) to unlock Grades 9–12, all Entrance years (1995–2018 E.C.), and all Model exams.",
                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                        color = palette.textSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(18.dp),
                    )
                }
                PrimaryGreenButton(
                    text = ext.upgradeFullLabel,
                    leadingIcon = Icons.Rounded.WorkspacePremium,
                    showTrailingArrow = false,
                    onClick = onUpgradeToPremium,
                    modifier = Modifier.fillMaxWidth(),
                    height = 54.dp,
                    testTag = "grade_restriction_upgrade_button",
                )
                SecondaryGreenButton(
                    text = "${ext.registerGradeLabel} $targetLabel",
                    onClick = onRegisterForGrade,
                    modifier = Modifier.fillMaxWidth(),
                    height = 52.dp,
                    testTag = "grade_restriction_register_button",
                )
                TextButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("grade_restriction_dismiss_button"),
                ) {
                    Text("${ext.stayInGradeLabel} $registeredLabel", color = palette.textSecondary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun FilterTabPill(
    label: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) accent else palette.card,
        border = BorderStroke(1.2.dp, if (selected) accent else palette.softBorder),
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = if (selected) PureWhite else palette.textPrimary,
            )
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(icon, contentDescription = null, tint = palette.accentPrimary, modifier = Modifier.size(22.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                color = palette.textPrimary,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = palette.textSecondary,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}

@Composable
private fun SettingsNavRow(
    icon: ImageVector,
    iconBg: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String? = null,
) {
    val palette = LocalSmartPalette.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = palette.card,
        border = BorderStroke(1.2.dp, palette.softBorder),
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 60.dp)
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
                shape = RoundedCornerShape(10.dp),
                color = iconBg,
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = PureWhite, modifier = Modifier.size(20.dp))
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textSecondary,
                )
            }
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = palette.textMuted)
        }
    }
}
