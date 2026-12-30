package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.*
import com.example.ui.components.EmeraldBorderBrush
import com.example.ui.components.GlassCard
import com.example.ui.components.LanguageFlagBadge
import com.example.ui.components.PrimaryGreenButton
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SecondaryGreenButton
import com.example.ui.components.SmartBlueCurvedHeader
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedLanguageNativeName
import com.example.ui.theme.*
import com.example.util.PaymentImageUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun NotificationsDialog(
    notifications: List<NotificationItem>,
    onMarkAllRead: () -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.card,
        shape = RoundedCornerShape(SmartCardCorner),
        modifier = Modifier.border(SmartBorderWidthBold, palette.softBorder, RoundedCornerShape(SmartCardCorner)),
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(strings.notificationsTitle, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = palette.textPrimary)
                SecondaryGreenButton(
                    text = "Mark Read",
                    onClick = onMarkAllRead,
                    height = 48.dp,
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                notifications.forEach { item ->
                    GlassCard(
                        cornerRadius = SmartButtonCorner,
                        containerColor = if (item.isUnread) palette.glassMint else palette.card,
                        borderWidth = SmartBorderWidth,
                        elevation = 2.dp,
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(item.title, style = MaterialTheme.typography.titleSmall, color = palette.textPrimary, modifier = Modifier.weight(1f))
                                Text(item.timeAgo, style = MaterialTheme.typography.labelSmall, color = palette.emeraldText)
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(item.message, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                        }
                    }
                }
            }
        },
        confirmButton = {
            PrimaryGreenButton(
                text = strings.doneLabel,
                showTrailingArrow = false,
                onClick = onDismiss,
                height = 50.dp,
            )
        },
    )
}

@Composable
fun SettingsDialog(
    isDarkMode: Boolean,
    themeMode: AppThemeMode = if (isDarkMode) AppThemeMode.DARK else AppThemeMode.LIGHT,
    selectedLanguage: AppLanguage,
    examTimerAlerts: Boolean,
    studyReminders: Boolean,
    streakNotifs: Boolean,
    autoUnlockLessons: Boolean,
    achievements: List<AchievementBadge> = emptyList(),
    onOpenAchievements: () -> Unit = {},
    onToggleDarkMode: (Boolean) -> Unit,
    onCycleThemeMode: () -> Unit = { onToggleDarkMode(!isDarkMode) },
    onSelectThemeMode: (AppThemeMode) -> Unit = { onToggleDarkMode(it.isDark) },
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggle: (examAlerts: Boolean?, studyReminders: Boolean?, streakNotifs: Boolean?, autoUnlock: Boolean?) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val unlockedCount = achievements.count { it.isUnlocked }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.card,
        shape = RoundedCornerShape(6.dp),
        title = { Text(strings.appSettings, style = MaterialTheme.typography.titleLarge, color = palette.textPrimary) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                GlassCard(
                    cornerRadius = 6.dp,
                    containerColor = palette.card,
                    elevation = 1.dp,
                    onClick = onCycleThemeMode,
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(strings.themeModeLabel, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                            Text(themeMode.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = palette.emeraldText)
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AppThemeMode.entries.chunked(3).forEach { rowModes ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    rowModes.forEach { mode ->
                                        val selected = mode == themeMode
                                        val swatch = when (mode) {
                                            AppThemeMode.LIGHT -> RoyalBlue
                                            AppThemeMode.DARK -> DarkNightCanvas
                                            AppThemeMode.GREEN -> GreenVibrantPrimary
                                            AppThemeMode.RED -> RubyPrimary
                                            AppThemeMode.BRAND -> BrandEmeraldPrimary
                                        }
                                        val swatchBorder = when {
                                            mode == AppThemeMode.BRAND -> BrandGoldBright
                                            selected -> PureWhite
                                            else -> palette.textSecondary
                                        }
                                        val label = when (mode) {
                                            AppThemeMode.LIGHT -> "Light"
                                            AppThemeMode.DARK -> "Dark"
                                            AppThemeMode.GREEN -> "Green"
                                            AppThemeMode.RED -> "Red"
                                            AppThemeMode.BRAND -> "Brand"
                                        }
                                        Surface(
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 48.dp)
                                                .testTag("settings_mode_${mode.name.lowercase()}"),
                                            shape = RoundedCornerShape(6.dp),
                                            color = if (selected) palette.accentPrimary else palette.glassMint,
                                            border = BorderStroke(
                                                2.dp,
                                                if (selected) {
                                                    if (mode == AppThemeMode.BRAND) BrandGoldBright else palette.accentBright
                                                } else {
                                                    palette.softBorder
                                                },
                                            ),
                                            onClick = { onSelectThemeMode(mode) },
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                            ) {
                                                Surface(
                                                    modifier = Modifier.size(14.dp),
                                                    shape = RoundedCornerShape(3.dp),
                                                    color = swatch,
                                                    border = BorderStroke(1.dp, swatchBorder),
                                                ) {}
                                                Text(
                                                    text = label,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = if (selected) PureWhite else palette.textPrimary,
                                                    maxLines = 1,
                                                )
                                            }
                                        }
                                    }
                                    repeat(3 - rowModes.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }

                GlassCard(cornerRadius = SmartCardCorner, containerColor = palette.card, borderWidth = SmartBorderWidthBold, elevation = 2.dp) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(strings.languageSetting, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold), color = palette.textPrimary)
                        AppLanguage.entries.forEach { lang ->
                            val selected = lang == selectedLanguage
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 52.dp)
                                    .testTag("settings_lang_${lang.code}"),
                                shape = RoundedCornerShape(SmartButtonCorner),
                                color = if (selected) palette.accentPrimary else palette.glassMint,
                                border = BorderStroke(SmartBorderWidthBold, if (selected) palette.textPrimary else palette.softBorder),
                                onClick = { onSelectLanguage(lang) },
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    LanguageFlagBadge(language = lang, width = 36.dp, height = 25.dp)
                                    Spacer(Modifier.width(10.dp))
                                    Text(
                                        text = localizedLanguageNativeName(lang),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                        color = if (selected) PureWhite else palette.textPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f),
                                    )
                                    if (selected) {
                                        Icon(Icons.Rounded.CheckCircle, null, tint = PureWhite, modifier = Modifier.size(22.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                GlassCard(cornerRadius = SmartCardCorner, containerColor = palette.card, borderWidth = SmartBorderWidthBold, elevation = 2.dp) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Rounded.EmojiEvents, null, tint = GoldAccent, modifier = Modifier.size(20.dp))
                                Text(
                                    text = strings.achievementsTitle,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                            }
                            Text(
                                text = "$unlockedCount/${achievements.size.coerceAtLeast(1)} Unlocked",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.emeraldText,
                            )
                        }
                        if (achievements.isNotEmpty()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                achievements.take(4).forEach { badge ->
                                    val badgeColor = Color(badge.tierColorHex)
                                    Surface(
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (badge.isUnlocked) badgeColor.copy(alpha = 0.14f) else palette.lockedBg,
                                        border = BorderStroke(1.dp, if (badge.isUnlocked) badgeColor else palette.neutralBorder),
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(
                                                imageVector = if (badge.isUnlocked) Icons.Rounded.WorkspacePremium else Icons.Rounded.Lock,
                                                contentDescription = badge.title,
                                                tint = if (badge.isUnlocked) badgeColor else palette.textMuted,
                                                modifier = Modifier.size(18.dp),
                                            )
                                            Text(
                                                text = badge.title,
                                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                                                color = if (badge.isUnlocked) palette.textPrimary else palette.textSecondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        SecondaryGreenButton(
                            text = "${strings.seeAll} ${strings.achievementsTitle}",
                            onClick = onOpenAchievements,
                            modifier = Modifier.fillMaxWidth(),
                            height = 46.dp,
                            testTag = "settings_open_achievements_button",
                        )
                    }
                }

                SettingSwitchRow("Exam Timer Alerts", examTimerAlerts) { onToggle(it, null, null, null) }
                SettingSwitchRow("Daily Study Reminders", studyReminders) { onToggle(null, it, null, null) }
                SettingSwitchRow("Streak Notifications", streakNotifs) { onToggle(null, null, it, null) }
                SettingSwitchRow("Auto-Unlock Next Lesson", autoUnlockLessons) { onToggle(null, null, null, it) }
            }
        },
        confirmButton = {
            PrimaryGreenButton(
                text = strings.saveLabel,
                showTrailingArrow = false,
                onClick = onDismiss,
                height = 50.dp,
            )
        },
    )
}

@Composable
private fun SettingSwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    val palette = LocalSmartPalette.current
    GlassCard(cornerRadius = 6.dp, containerColor = palette.card, elevation = 1.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary, modifier = Modifier.weight(1f))
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = palette.accentPrimary,
                    checkedThumbColor = PureWhite,
                    uncheckedBorderColor = palette.softBorder,
                ),
            )
        }
    }
}

@Composable
fun EditProfileDialog(
    profile: StudentProfile,
    onSave: (
        firstName: String,
        lastName: String,
        gender: Gender,
        grade: GradeLevel,
        school: String,
        stream: AcademicStream,
    ) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    var firstName by remember { mutableStateOf(profile.firstName) }
    var lastName by remember {
        mutableStateOf(
            profile.lastName.ifBlank { profile.name.substringAfter(" ", "") },
        )
    }
    var gender by remember { mutableStateOf(profile.gender) }
    var school by remember { mutableStateOf(profile.schoolName) }
    var grade by remember { mutableStateOf(profile.grade) }
    var stream by remember { mutableStateOf(profile.stream) }

    BackHandler(onBack = onDismiss)
    val primaryBlue = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) RoyalBlue else palette.accentPrimary
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("edit_profile_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Edit Student Profile",
                subtitle = "Update your name, school & details",
                centerTitle = false,
                onBack = onDismiss,
                backTestTag = "edit_profile_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = { Text("First Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.fillMaxWidth().testTag("edit_profile_first_name"),
                )
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = { Text("Last Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.fillMaxWidth().testTag("edit_profile_last_name"),
                )
                if (profile.phoneNumber.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.glassMint,
                        border = BorderStroke(1.dp, palette.softBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.Phone, null, tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Registered Phone", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                                Text(profile.phoneNumber, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                            }
                            Icon(Icons.Rounded.Verified, null, tint = PrimaryGreen, modifier = Modifier.size(18.dp))
                        }
                    }
                }
                OutlinedTextField(
                    value = school,
                    onValueChange = { school = it },
                    label = { Text("School Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(strings.selectGenderLabel, style = MaterialTheme.typography.labelLarge, color = palette.textPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Gender.entries.forEach { g ->
                        FilterChip(
                            selected = gender == g,
                            onClick = { gender = g },
                            shape = RoundedCornerShape(6.dp),
                            label = { Text(if (g == Gender.MALE) strings.maleLabel else strings.femaleLabel) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.accentPrimary,
                                selectedLabelColor = PureWhite,
                            ),
                        )
                    }
                }
                if (profile.isAdmin) {
                    Text(strings.selectGradeLabel, style = MaterialTheme.typography.labelLarge, color = palette.textPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        GradeLevel.entries.forEach { g ->
                            FilterChip(
                                selected = grade == g,
                                onClick = {
                                    grade = g
                                    val allowed = AcademicStream.availableFor(g)
                                    if (stream !in allowed) stream = allowed.first()
                                },
                                shape = RoundedCornerShape(6.dp),
                                label = { Text("G${g.number}") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = palette.accentPrimary,
                                    selectedLabelColor = PureWhite,
                                ),
                            )
                        }
                    }
                }
            }
            Surface(
                color = palette.card,
                shadowElevation = 1.5.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SecondaryGreenButton(
                        text = strings.cancelLabel,
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        height = 50.dp,
                    )
                    PrimaryGreenButton(
                        text = strings.saveLabel,
                        showTrailingArrow = false,
                        onClick = { onSave(firstName, lastName, gender, grade, school, stream) },
                        modifier = Modifier.weight(1.3f),
                        height = 50.dp,
                        testTag = "edit_profile_save_button",
                    )
                }
            }
        }
    }
}

@Composable
fun PaymentGateDialog(
    settings: PaymentSettings,
    currentStatus: PaymentStatus,
    latestRequest: PaymentRequestRecord?,
    isSubmitting: Boolean,
    errorMessage: String?,
    initialPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    onSubmitPayment: (PaymentMethod, String, String, String, SubscriptionPackage, String, String) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    val enabledBanks = remember(settings.bankAccounts) {
        settings.bankAccounts.filter { it.isEnabled && it.bankName.isNotBlank() && it.accountNumber.isNotBlank() }
    }
    val enabledMethods = remember(settings, enabledBanks) {
        buildList {
            if (settings.ebirrEnabled) add(PaymentMethod.EBIRR)
            if (settings.telebirrEnabled) add(PaymentMethod.TELEBIRR)
            if (enabledBanks.isNotEmpty()) add(PaymentMethod.BANK_TRANSFER)
        }.ifEmpty { listOf(PaymentMethod.EBIRR, PaymentMethod.TELEBIRR) }
    }
    var selectedPackage by remember(initialPackage) { mutableStateOf(initialPackage) }
    val packageAmountBirr = selectedPackage.priceBirr
    var selectedMethod by remember(enabledMethods) {
        mutableStateOf(enabledMethods.firstOrNull() ?: PaymentMethod.EBIRR)
    }
    var selectedBankId by remember(enabledBanks) { mutableStateOf(enabledBanks.firstOrNull()?.id.orEmpty()) }
    val selectedBank = enabledBanks.firstOrNull { it.id == selectedBankId } ?: enabledBanks.firstOrNull()
    var copiedAccountFeedback by remember { mutableStateOf(false) }
    var transactionRef by remember { mutableStateOf("") }
    var screenshotBase64 by remember { mutableStateOf("") }
    var screenshotFileName by remember { mutableStateOf("") }
    var isProcessingImage by remember { mutableStateOf(false) }
    var imagePickError by remember { mutableStateOf<String?>(null) }
    var zoomReceiptBitmap by remember { mutableStateOf<ImageBitmap?>(null) }

    val decodedPreview by produceState<ImageBitmap?>(initialValue = null, screenshotBase64) {
        value = if (screenshotBase64.isBlank()) null else withContext(Dispatchers.Default) {
            PaymentImageUtils.decodeBase64ToImageBitmap(screenshotBase64)
        }
    }
    val pendingRequestShot = latestRequest?.screenshotBase64.orEmpty()
    val decodedPendingShot by produceState<ImageBitmap?>(initialValue = null, pendingRequestShot) {
        value = if (pendingRequestShot.isBlank()) null else withContext(Dispatchers.Default) {
            PaymentImageUtils.decodeBase64ToImageBitmap(pendingRequestShot)
        }
    }
    LaunchedEffect(latestRequest?.id) {
        if (latestRequest != null && screenshotBase64.isNotBlank() && latestRequest.screenshotBase64 == screenshotBase64) {
            transactionRef = ""
            screenshotBase64 = ""
            screenshotFileName = ""
        }
    }

    fun handlePickedImage(uri: android.net.Uri?) {
        if (uri == null) return
        isProcessingImage = true
        imagePickError = null
        scope.launch {
            val encoded = withContext(Dispatchers.IO) {
                PaymentImageUtils.encodeUriToBase64(context, uri)
            }
            encoded.onSuccess { res ->
                screenshotBase64 = res.base64
                screenshotFileName = res.fileName
                imagePickError = null
            }.onFailure { err ->
                imagePickError = err.message ?: "Could not load screenshot image."
            }
            isProcessingImage = false
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri -> handlePickedImage(uri) }

    val legacyGalleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
    ) { uri -> handlePickedImage(uri) }

    BackHandler(onBack = onDismiss)
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("payment_gate_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = "Course & Exam Access",
                subtitle = "${selectedPackage.label} • $packageAmountBirr Birr",
                centerTitle = false,
                onBack = onDismiss,
                backTestTag = "payment_gate_back_button",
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
                Text(
                    text = "Choose Subscription Package",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SubscriptionPackage.entries.forEach { pkg ->
                        val isChosen = selectedPackage == pkg
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("payment_package_${pkg.name.lowercase()}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (isChosen) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (isChosen) palette.accentBright else palette.softBorder),
                            onClick = { selectedPackage = pkg },
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp),
                            ) {
                                Text(
                                    text = pkg.label,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = if (isChosen) PureWhite else palette.textPrimary,
                                )
                                Text(
                                    text = "${pkg.priceBirr} Birr",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (isChosen) PureWhite else palette.emeraldText,
                                )
                                Text(
                                    text = if (pkg == SubscriptionPackage.BASIC) {
                                        "Registered grade + 2-yr Entrance"
                                    } else {
                                        "All grades + All Exams & Models"
                                    },
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = if (isChosen) PureWhite.copy(alpha = 0.90f) else palette.textSecondary,
                                    maxLines = 2,
                                )
                            }
                        }
                    }
                }

                when (currentStatus) {
                    PaymentStatus.APPROVED -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SuccessGreen.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, SuccessGreen),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Verified,
                                        contentDescription = "Payment approved",
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(22.dp),
                                    )
                                    Text(
                                        text = "Payment Approved • Access Unlocked",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.textPrimary,
                                    )
                                }
                                Text(
                                    text = if (selectedPackage == SubscriptionPackage.PREMIUM) {
                                        "Your current plan is active. To upgrade to Premium (500 Birr) for all grades and all years, submit your upgrade receipt below."
                                    } else {
                                        "Your payment has been approved by Admin. All unlocked lessons, notes, flashcards, quizzes, and exams are ready to use."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                                PrimaryGreenButton(
                                    text = "Continue Learning",
                                    leadingIcon = Icons.Rounded.CheckCircle,
                                    showTrailingArrow = false,
                                    onClick = onDismiss,
                                    modifier = Modifier.fillMaxWidth(),
                                    height = 48.dp,
                                    testTag = "payment_approved_continue_button",
                                )
                            }
                        }
                    }
                    PaymentStatus.PENDING -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = palette.goldContainer.copy(alpha = 0.75f),
                            border = BorderStroke(1.dp, GoldAccent),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Verification Pending",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                val reqMethodLabel = if (latestRequest?.method == PaymentMethod.BANK_TRANSFER && latestRequest.bankName.isNotBlank()) {
                                    "${latestRequest.bankName} (${latestRequest.method.label})"
                                } else {
                                    latestRequest?.method?.label ?: "payment"
                                }
                                Text(
                                    text = "Your $reqMethodLabel reference (${latestRequest?.transactionRef ?: ""}) for ${latestRequest?.amountBirr ?: packageAmountBirr} Birr (${latestRequest?.subscriptionPackage?.label ?: selectedPackage.label}) is awaiting admin confirmation.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                                if (pendingRequestShot.isNotBlank()) {
                                    Text(
                                        text = "Payment screenshot attached ✓ (tap to zoom)",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen,
                                    )
                                    decodedPendingShot?.let { pendingBitmap ->
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(140.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(Color.Black.copy(alpha = 0.08f))
                                                .clickable { zoomReceiptBitmap = pendingBitmap },
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Image(
                                                bitmap = pendingBitmap,
                                                contentDescription = "Submitted receipt screenshot",
                                                contentScale = ContentScale.Fit,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(4.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    PaymentStatus.REJECTED -> {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = palette.dangerContainer,
                            border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.65f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = "Previous payment reference was rejected. Please transfer $packageAmountBirr Birr (${selectedPackage.label}), enter your transaction reference, and upload your screenshot.",
                                style = MaterialTheme.typography.bodySmall,
                                color = CoralRed,
                                modifier = Modifier.padding(10.dp),
                            )
                        }
                    }
                    else -> {
                        val methodDesc = if (enabledBanks.isNotEmpty()) {
                            "eBirr, Telebirr, or Bank Transfer"
                        } else {
                            "eBirr or Telebirr"
                        }
                        Text(
                            text = "Pay $packageAmountBirr ETB for ${selectedPackage.label} using $methodDesc, enter your reference ID, and attach your receipt screenshot for admin verification.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                        )
                    }
                }

                Text(
                    text = "Select Payment Method",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    enabledMethods.forEach { method ->
                        val selected = selectedMethod == method
                        val methodIcon = if (method == PaymentMethod.BANK_TRANSFER) {
                            Icons.Rounded.AccountBalance
                        } else {
                            Icons.Rounded.AccountBalanceWallet
                        }
                        Surface(
                            modifier = Modifier
                                .widthIn(min = 104.dp)
                                .testTag("payment_method_${method.name.lowercase()}"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.2.dp, if (selected) palette.accentBright else palette.softBorder),
                            onClick = {
                                selectedMethod = method
                                copiedAccountFeedback = false
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    imageVector = methodIcon,
                                    contentDescription = method.label,
                                    tint = if (selected) PureWhite else palette.emeraldText,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = method.label,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = if (selected) PureWhite else palette.textPrimary,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }

                if (selectedMethod == PaymentMethod.BANK_TRANSFER && enabledBanks.isNotEmpty()) {
                    Text(
                        text = "Select Bank",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = palette.textPrimary,
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        enabledBanks.forEach { bank ->
                            val isChosenBank = selectedBank?.id == bank.id
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isChosenBank) palette.accentPrimary.copy(alpha = 0.14f) else palette.card,
                                border = BorderStroke(
                                    width = if (isChosenBank) 1.6.dp else 1.dp,
                                    color = if (isChosenBank) palette.accentPrimary else palette.softBorder,
                                ),
                                onClick = {
                                    selectedBankId = bank.id
                                    copiedAccountFeedback = false
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("payment_bank_option_${bank.id}"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AccountBalance,
                                        contentDescription = bank.bankName,
                                        tint = if (isChosenBank) palette.accentPrimary else palette.emeraldText,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = bank.bankName,
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                        if (bank.accountHolderName.isNotBlank()) {
                                            Text(
                                                text = bank.accountHolderName,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.textSecondary,
                                            )
                                        }
                                    }
                                    if (isChosenBank) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Selected bank",
                                            tint = palette.accentPrimary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                val accountTitle: String
                val targetAccount: String
                val accountHolderLine: String
                when {
                    selectedMethod == PaymentMethod.BANK_TRANSFER && selectedBank != null -> {
                        accountTitle = "${selectedBank.bankName} Account"
                        targetAccount = selectedBank.accountNumber
                        accountHolderLine = selectedBank.accountHolderName
                    }
                    selectedMethod == PaymentMethod.EBIRR -> {
                        accountTitle = "${selectedMethod.label} Merchant / Phone Account"
                        targetAccount = settings.ebirrAccount.ifBlank { "+251 91 000 0001" }
                        accountHolderLine = ""
                    }
                    else -> {
                        accountTitle = "${selectedMethod.label} Merchant / Phone Account"
                        targetAccount = settings.telebirrAccount.ifBlank { "+251 91 000 0002" }
                        accountHolderLine = ""
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = palette.glassMint.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Text(
                            text = accountTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = targetAccount,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.emeraldText,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(targetAccount))
                                    copiedAccountFeedback = true
                                },
                                modifier = Modifier.testTag("payment_copy_account_button"),
                            ) {
                                Icon(
                                    imageVector = if (copiedAccountFeedback) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                    contentDescription = "Copy account number",
                                    tint = palette.emeraldText,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                        if (accountHolderLine.isNotBlank()) {
                            Text(
                                text = "Account Name: $accountHolderLine",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = palette.textPrimary,
                            )
                        }
                        Text(
                            text = "Amount: $packageAmountBirr Birr (${selectedPackage.label})",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = palette.textPrimary,
                        )
                    }
                }

                val refLabel = if (selectedMethod == PaymentMethod.BANK_TRANSFER && selectedBank != null) {
                    "${selectedBank.bankName} Transaction ID / Ref"
                } else {
                    "${selectedMethod.label} Transaction ID / Ref"
                }
                OutlinedTextField(
                    value = transactionRef,
                    onValueChange = { transactionRef = it },
                    label = { Text(refLabel) },
                    placeholder = { Text("e.g. TXN849201") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("payment_transaction_ref_input"),
                )

                // Screenshot Upload Section (Zero-Permission Photo Picker)
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = palette.glassMint.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, if (screenshotBase64.isNotBlank()) SuccessGreen else palette.softBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AddPhotoAlternate,
                                contentDescription = "Payment Screenshot",
                                tint = if (screenshotBase64.isNotBlank()) SuccessGreen else palette.emeraldText,
                                modifier = Modifier.size(20.dp),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Payment Receipt Screenshot",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                )
                                Text(
                                    text = if (screenshotBase64.isNotBlank()) {
                                        "Attached: $screenshotFileName"
                                    } else {
                                        val transferSource = if (selectedMethod == PaymentMethod.BANK_TRANSFER && selectedBank != null) {
                                            selectedBank.bankName
                                        } else {
                                            selectedMethod.label
                                        }
                                        "Upload proof of $transferSource transfer"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (screenshotBase64.isNotBlank()) SuccessGreen else palette.textSecondary,
                                )
                            }
                        }

                            val previewBitmap = decodedPreview
                            if (previewBitmap != null) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color.Black.copy(alpha = 0.08f))
                                        .clickable { zoomReceiptBitmap = previewBitmap },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Image(
                                        bitmap = previewBitmap,
                                        contentDescription = "Uploaded payment screenshot preview",
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(4.dp),
                                    )
                                }
                                Text(
                                    text = "Tap screenshot to inspect full receipt",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        imagePickError = null
                                        val launchedModern = if (ActivityResultContracts.PickVisualMedia.isPhotoPickerAvailable(context)) {
                                            runCatching {
                                                photoPickerLauncher.launch(
                                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                                                )
                                            }.isSuccess
                                        } else {
                                            false
                                        }
                                        if (!launchedModern) {
                                            val launchedLegacy = runCatching {
                                                legacyGalleryLauncher.launch("image/*")
                                            }.isSuccess
                                            if (!launchedLegacy) {
                                                imagePickError = "No photo gallery or file picker found on this device. Please enter the transaction reference."
                                            }
                                        }
                                    },
                                    enabled = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("payment_upload_screenshot_button"),
                                ) {
                                Icon(
                                    imageVector = Icons.Rounded.PhotoLibrary,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = if (screenshotBase64.isNotBlank()) "Change Screenshot" else "Upload Screenshot",
                                )
                            }
                            if (screenshotBase64.isNotBlank()) {
                                OutlinedButton(
                                    onClick = {
                                        screenshotBase64 = ""
                                        screenshotFileName = ""
                                    },
                                    modifier = Modifier.heightIn(min = 48.dp),
                                ) {
                                    Text("Remove")
                                }
                            }
                        }
                    }
                }

                val combinedError = imagePickError ?: errorMessage
                if (combinedError != null) {
                    Text(
                        text = combinedError,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = CoralRed,
                    )
                }
            }
            Surface(
                color = palette.card,
                shadowElevation = 1.5.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SecondaryGreenButton(
                        text = "Later",
                        onClick = onDismiss,
                        modifier = Modifier.weight(0.9f),
                        height = 50.dp,
                        testTag = "payment_dismiss_button",
                    )
                    PrimaryGreenButton(
                        text = "Submit Payment",
                        showTrailingArrow = false,
                        enabled = transactionRef.trim().length >= 2 || screenshotBase64.isNotBlank(),
                        onClick = {
                            val effectiveRef = transactionRef.trim().ifBlank { "SCREENSHOT-${System.currentTimeMillis() % 100000}" }
                            val bankNameArg = if (selectedMethod == PaymentMethod.BANK_TRANSFER) selectedBank?.bankName.orEmpty() else ""
                            val bankAccountArg = if (selectedMethod == PaymentMethod.BANK_TRANSFER) selectedBank?.accountNumber.orEmpty() else ""
                            onSubmitPayment(selectedMethod, effectiveRef, screenshotBase64, screenshotFileName, selectedPackage, bankNameArg, bankAccountArg)
                        },
                        modifier = Modifier.weight(1.4f),
                        height = 50.dp,
                        testTag = "payment_submit_button",
                    )
                }
            }
        }
    }

    val fullZoomBitmap = zoomReceiptBitmap
    if (fullZoomBitmap != null) {
        var scale by remember(fullZoomBitmap) { mutableFloatStateOf(1f) }
        Dialog(
            onDismissRequest = { zoomReceiptBitmap = null },
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.94f)),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    bitmap = fullZoomBitmap,
                    contentDescription = "Full payment receipt screenshot",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(scaleX = scale, scaleY = scale)
                        .pointerInput(Unit) {
                            detectTransformGestures { _, _, zoom, _ ->
                                scale = (scale * zoom).coerceIn(1f, 4f)
                            }
                        },
                )
                IconButton(
                    onClick = { zoomReceiptBitmap = null },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(16.dp)
                        .size(48.dp),
                ) {
                    Icon(Icons.Rounded.Close, "Close receipt preview", tint = PureWhite, modifier = Modifier.size(28.dp))
                }
            }
        }
    }
}

@Composable
fun LanguagePickerDialog(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val ext = LocalExtendedStrings.current
    val shape = RoundedCornerShape(SmartCardCorner)

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(SmartBorderWidthBold, palette.softBorder, shape),
            shape = shape,
            color = palette.card,
            shadowElevation = 8.dp,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(RoundedCornerShape(SmartChipCorner))
                                .background(palette.glassMint)
                                .border(SmartBorderWidth, palette.softBorder, RoundedCornerShape(SmartChipCorner)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = ext.switchLanguageTitle,
                                tint = palette.accentPrimary,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Column {
                            Text(
                                text = ext.switchLanguageTitle,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = ext.tapToSwitchLanguage,
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = ext.closeLabel, tint = palette.textPrimary)
                    }
                }

                AppLanguage.entries.forEach { lang ->
                    val selected = lang == selectedLanguage
                    val rowShape = RoundedCornerShape(SmartButtonCorner)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .testTag("lang_picker_${lang.code}"),
                        shape = rowShape,
                        color = if (selected) palette.accentPrimary else palette.glassMint,
                        border = BorderStroke(
                            width = SmartBorderWidthBold,
                            color = if (selected) palette.textPrimary else palette.softBorder,
                        ),
                        shadowElevation = if (selected) 4.dp else 1.dp,
                        onClick = {
                            onSelectLanguage(lang)
                            onDismiss()
                        },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            LanguageFlagBadge(language = lang, width = 42.dp, height = 28.dp)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = localizedLanguageNativeName(lang),
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                    ),
                                    color = if (selected) PureWhite else palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = when (lang) {
                                        AppLanguage.ENGLISH -> "Full interface in English"
                                        AppLanguage.AFAAN_OROMOO -> "Guutuu appii Afaan Oromootiin"
                                        AppLanguage.AMHARIC -> "ሙሉ መተግበሪያ በአማርኛ"
                                        AppLanguage.ARABIC -> "واجهة كاملة باللغة العربية"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) PureWhite.copy(alpha = 0.90f) else palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            if (selected) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = PureWhite,
                                ) {
                                    Text(
                                        text = ext.activeBadge,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = palette.accentPrimary,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.ChevronRight,
                                    contentDescription = null,
                                    tint = palette.accentPrimary,
                                    modifier = Modifier.size(22.dp),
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
fun StudyTaskEditorDialog(
    editingTask: StudyTask?,
    onSave: (title: String, subject: String, dueLabel: String, durationMinutes: Int, priority: TaskPriority, bucket: PlannerFilter) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    var title by remember { mutableStateOf(editingTask?.title ?: "") }
    var subject by remember { mutableStateOf(editingTask?.subject ?: "Mathematics") }
    var dueLabel by remember { mutableStateOf(editingTask?.dueLabel ?: "Today • 6:00 PM") }
    var durationText by remember { mutableStateOf((editingTask?.durationMinutes ?: 30).toString()) }
    var priority by remember { mutableStateOf(editingTask?.priority ?: TaskPriority.MEDIUM) }
    var bucket by remember { mutableStateOf(editingTask?.filterBucket ?: PlannerFilter.TODAY) }

    BackHandler(onBack = onDismiss)
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("task_editor_fullscreen_page"),
        color = if (!palette.isDark && palette.themeMode == AppThemeMode.LIGHT) Color(0xFFF3F7FF) else palette.canvas,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            SmartBlueCurvedHeader(
                title = if (editingTask == null) "New Study Task" else "Edit Study Task",
                subtitle = "Plan your study schedule effectively",
                centerTitle = false,
                onBack = onDismiss,
                backTestTag = "task_editor_back_button",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 680.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ScreenBorderMargin, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Task Title") }, singleLine = true, shape = RoundedCornerShape(6.dp))
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, singleLine = true, shape = RoundedCornerShape(6.dp))
                OutlinedTextField(value = dueLabel, onValueChange = { dueLabel = it }, label = { Text("Schedule / Time") }, singleLine = true, shape = RoundedCornerShape(6.dp))
                OutlinedTextField(value = durationText, onValueChange = { durationText = it.filter { ch -> ch.isDigit() } }, label = { Text("Duration (minutes)") }, singleLine = true, shape = RoundedCornerShape(6.dp))
                Text("Priority", style = MaterialTheme.typography.labelLarge, color = palette.textPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TaskPriority.entries.forEach { p ->
                        FilterChip(
                            selected = priority == p,
                            onClick = { priority = p },
                            shape = RoundedCornerShape(6.dp),
                            label = { Text(p.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.accentPrimary,
                                selectedLabelColor = PureWhite,
                            ),
                        )
                    }
                }
                Text("Schedule Bucket", style = MaterialTheme.typography.labelLarge, color = palette.textPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(PlannerFilter.TODAY, PlannerFilter.UPCOMING).forEach { b ->
                        FilterChip(
                            selected = bucket == b,
                            onClick = { bucket = b },
                            shape = RoundedCornerShape(6.dp),
                            label = { Text(b.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.accentPrimary,
                                selectedLabelColor = PureWhite,
                            ),
                        )
                    }
                }
            }
            Surface(
                color = palette.card,
                shadowElevation = 1.5.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SecondaryGreenButton(
                        text = strings.cancelLabel,
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        height = 50.dp,
                    )
                    PrimaryGreenButton(
                        text = strings.saveLabel,
                        showTrailingArrow = false,
                        onClick = {
                            val mins = durationText.toIntOrNull() ?: 30
                            onSave(title, subject, dueLabel, mins, priority, bucket)
                        },
                        modifier = Modifier.weight(1.3f),
                        height = 50.dp,
                    )
                }
            }
        }
    }
}

@Composable
fun AchievementsDialog(
    achievements: List<AchievementBadge>,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.card,
        shape = RoundedCornerShape(6.dp),
        title = { Text(strings.achievementsTitle, style = MaterialTheme.typography.titleLarge, color = palette.textPrimary) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                achievements.forEach { badge ->
                    val tint = Color(badge.tierColorHex)
                    GlassCard(
                        cornerRadius = 6.dp,
                        containerColor = if (badge.isUnlocked) palette.glassMint else palette.lockedBg,
                        borderColor = if (badge.isUnlocked) null else palette.neutralBorder,
                        elevation = 1.dp,
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = if (badge.isUnlocked) Icons.Rounded.WorkspacePremium else Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = tint,
                                modifier = Modifier.size(28.dp),
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(badge.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                Text(badge.description, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            PrimaryGreenButton(
                text = strings.doneLabel,
                showTrailingArrow = false,
                onClick = onDismiss,
                height = 50.dp,
            )
        },
    )
}

@Composable
fun ProfileInfoMenuDialog(
    menuTitle: String,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    val body = when (menuTitle) {
        "Privacy & Security" -> "SMART STUDENT (by DARBI TECH) uses Google Firebase (Authentication, Cloud Firestore, and Cloud Functions) with HTTPS/TLS in transit, salted scrypt password hashing on the server, and Android private app storage (MODE_PRIVATE). No ads or analytics SDKs are included. You can view the full Privacy Policy or delete your account under Profile → Privacy & Security."
        "Help & Support" -> "Need assistance with Grades 9–12 lessons, Model Exams, or Study Plans? Reach our support team at basirahinfinity@gmail.com."
        else -> "Smart Student v${com.example.BuildConfig.VERSION_NAME}\n${strings.appTagline}\n\nDesigned specifically for Grades 9–12 high school mastery with interactive courses, notes, flashcards, video lessons, and grade-tailored exams."
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.card,
        shape = RoundedCornerShape(6.dp),
        title = { Text(menuTitle, style = MaterialTheme.typography.titleLarge, color = palette.textPrimary) },
        text = {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = palette.glassMint.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, EmeraldBorderBrush),
            ) {
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textPrimary,
                    modifier = Modifier.padding(14.dp),
                )
            }
        },
        confirmButton = {
            PrimaryGreenButton(
                text = strings.doneLabel,
                showTrailingArrow = false,
                onClick = onDismiss,
                height = 50.dp,
            )
        },
    )
}
