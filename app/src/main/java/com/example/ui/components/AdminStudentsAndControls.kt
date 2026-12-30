package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AdminStudentSortOrder
import com.example.data.AdminStudentSummary
import com.example.data.AppControlSettings
import com.example.data.ReferralSettings
import com.example.model.PaymentStatus
import com.example.ui.theme.*

private enum class StudentStatusFilter(val label: String) {
    ALL("All"),
    PAID("Paid"),
    PENDING("Pending"),
    FREE("Free"),
    EARNED("Earned 25+"),
    REJECTED("Rejected"),
}

@Composable
fun AdminStudentsDirectorySection(
    students: List<AdminStudentSummary>,
    modifier: Modifier = Modifier,
    onApproveStudent: ((AdminStudentSummary) -> Unit)? = null,
) {
    val palette = LocalSmartPalette.current
    var searchQuery by remember { mutableStateOf("") }
    var statusFilter by remember { mutableStateOf(StudentStatusFilter.ALL) }
    var sortOrder by remember { mutableStateOf(AdminStudentSortOrder.NAME_ASC) }

    val paidCount = remember(students) { students.count { it.paymentStatus == PaymentStatus.APPROVED } }
    val pendingCount = remember(students) { students.count { it.paymentStatus == PaymentStatus.PENDING } }
    val earnedCount = remember(students) { students.count { it.basicUnlockedByReferrals } }
    val freeCount = remember(students) {
        students.count {
            it.paymentStatus != PaymentStatus.APPROVED &&
                it.paymentStatus != PaymentStatus.PENDING &&
                !it.basicUnlockedByReferrals
        }
    }

    val filteredSorted = remember(students, searchQuery, statusFilter, sortOrder) {
        val q = searchQuery.trim().lowercase()
        val filtered = students.filter { s ->
            val matchesFilter = when (statusFilter) {
                StudentStatusFilter.ALL -> true
                StudentStatusFilter.PAID -> s.paymentStatus == PaymentStatus.APPROVED
                StudentStatusFilter.PENDING -> s.paymentStatus == PaymentStatus.PENDING
                StudentStatusFilter.EARNED -> s.basicUnlockedByReferrals
                StudentStatusFilter.REJECTED -> s.paymentStatus == PaymentStatus.REJECTED
                StudentStatusFilter.FREE -> s.paymentStatus != PaymentStatus.APPROVED &&
                    s.paymentStatus != PaymentStatus.PENDING &&
                    !s.basicUnlockedByReferrals
            }
            val matchesSearch = q.isEmpty() ||
                s.fullName.lowercase().contains(q) ||
                s.identifier.lowercase().contains(q) ||
                s.email.lowercase().contains(q) ||
                s.schoolName.lowercase().contains(q) ||
                s.referralCode.lowercase().contains(q) ||
                s.referredByName.lowercase().contains(q) ||
                s.grade.label.lowercase().contains(q)
            matchesFilter && matchesSearch
        }

        when (sortOrder) {
            AdminStudentSortOrder.NAME_ASC -> filtered.sortedBy { it.fullName.lowercase() }
            AdminStudentSortOrder.STATUS_PAID_FIRST -> filtered.sortedWith(
                compareBy<AdminStudentSummary> {
                    when {
                        it.paymentStatus == PaymentStatus.APPROVED -> 0
                        it.basicUnlockedByReferrals -> 1
                        it.paymentStatus == PaymentStatus.PENDING -> 2
                        it.paymentStatus == PaymentStatus.NONE -> 3
                        else -> 4
                    }
                }.thenBy { it.fullName.lowercase() },
            )
            AdminStudentSortOrder.GRADE_ASC -> filtered.sortedWith(
                compareBy<AdminStudentSummary> { it.grade.number }
                    .thenBy { it.stream.label }
                    .thenBy { it.fullName.lowercase() },
            )
            AdminStudentSortOrder.RECENT -> filtered.sortedByDescending { it.createdAtMillis }
            AdminStudentSortOrder.REFERRALS_DESC -> filtered.sortedWith(
                compareByDescending<AdminStudentSummary> { it.paidInvitesCount }
                    .thenByDescending { it.totalInvitesCount }
                    .thenBy { it.fullName.lowercase() },
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenBorderMargin),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Overview KPI Summary Card
        GlassCard(cornerRadius = 10.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SectionTitleRow(
                    title = "Registered Students Directory",
                    icon = Icons.Rounded.Groups,
                    actionText = "${students.size} Total",
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    StudentKpiTile("Total", students.size.toString(), palette.accentPrimary, Modifier.weight(1f))
                    StudentKpiTile("Paid", paidCount.toString(), PrimaryGreen, Modifier.weight(1f))
                    StudentKpiTile("Pending", pendingCount.toString(), GoldAccent, Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    StudentKpiTile("Free", freeCount.toString(), palette.textSecondary, Modifier.weight(1f))
                    StudentKpiTile("Earned 25+", earnedCount.toString(), EmeraldGreen, Modifier.weight(1f))
                    StudentKpiTile(
                        "Conversion",
                        if (students.isEmpty()) "0%" else "${((paidCount + earnedCount) * 100) / students.size}%",
                        palette.accentPrimary,
                        Modifier.weight(1f),
                    )
                }
            }
        }

        // Search input
        GlassCard(cornerRadius = 8.dp, elevation = 1.dp) {
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        "Search name, phone, grade, school or referral...",
                        color = palette.textMuted,
                    )
                },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search students", tint = palette.accentPrimary) },
                trailingIcon = if (searchQuery.isNotEmpty()) {
                    {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Clear search", tint = palette.textSecondary)
                        }
                    }
                } else null,
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = palette.textPrimary,
                    unfocusedTextColor = palette.textPrimary,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_students_search_input"),
            )
        }

        // Status filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            StudentStatusFilter.entries.forEach { filter ->
                val selected = statusFilter == filter
                val count = when (filter) {
                    StudentStatusFilter.ALL -> students.size
                    StudentStatusFilter.PAID -> paidCount
                    StudentStatusFilter.PENDING -> pendingCount
                    StudentStatusFilter.FREE -> freeCount
                    StudentStatusFilter.EARNED -> earnedCount
                    StudentStatusFilter.REJECTED -> students.count { it.paymentStatus == PaymentStatus.REJECTED }
                }
                val accent = when (filter) {
                    StudentStatusFilter.PAID, StudentStatusFilter.EARNED -> PrimaryGreen
                    StudentStatusFilter.PENDING -> GoldAccent
                    StudentStatusFilter.REJECTED -> CoralRed
                    else -> palette.accentPrimary
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (selected) accent else palette.glassMint,
                    border = BorderStroke(1.dp, if (selected) accent else palette.softBorder),
                    onClick = { statusFilter = filter },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("admin_students_filter_${filter.name.lowercase()}"),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Text(
                            text = "${filter.label} ($count)",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (selected) PureWhite else palette.textPrimary,
                            maxLines = 1,
                        )
                    }
                }
            }
        }

        // Sort order row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.Sort,
                contentDescription = "Sort order",
                tint = palette.textSecondary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = "Order:",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = palette.textSecondary,
            )
            AdminStudentSortOrder.entries.forEach { order ->
                val selected = sortOrder == order
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (selected) palette.accentDeep else palette.card,
                    border = BorderStroke(1.2.dp, if (selected) palette.accentBright else palette.softBorder),
                    onClick = { sortOrder = order },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("admin_students_sort_${order.name.lowercase()}"),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Text(
                            text = order.label,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (selected) PureWhite else palette.textPrimary,
                            maxLines = 1,
                        )
                    }
                }
            }
        }

        // Results count header
        Text(
            text = "Showing ${filteredSorted.size} of ${students.size} registered student(s)",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = palette.textSecondary,
        )

        if (filteredSorted.isEmpty()) {
            GlassCard(cornerRadius = 10.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PersonSearch,
                        contentDescription = null,
                        tint = palette.accentPrimary,
                        modifier = Modifier.size(36.dp),
                    )
                    Text(
                        text = if (students.isEmpty()) {
                            "No students have registered yet. New registrations appear here automatically in order."
                        } else {
                            "No students match the selected search or filter."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                    )
                }
            }
        } else {
            filteredSorted.forEachIndexed { idx, student ->
                AdminStudentCard(
                    rankNumber = idx + 1,
                    student = student,
                    onApproveStudent = onApproveStudent,
                )
            }
        }
    }
}

@Composable
private fun StudentKpiTile(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = accent.copy(alpha = 0.09f),
        border = BorderStroke(1.3.dp, accent.copy(alpha = 0.45f)),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = accent,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = palette.textSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun AdminStudentCard(
    rankNumber: Int,
    student: AdminStudentSummary,
    onApproveStudent: ((AdminStudentSummary) -> Unit)? = null,
) {
    val palette = LocalSmartPalette.current
    val badgeColor = when {
        student.paymentStatus == PaymentStatus.APPROVED -> PrimaryGreen
        student.basicUnlockedByReferrals -> EmeraldGreen
        student.paymentStatus == PaymentStatus.PENDING -> GoldAccent
        student.paymentStatus == PaymentStatus.REJECTED -> CoralRed
        else -> palette.textSecondary
    }
    GlassCard(
        cornerRadius = 10.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("admin_student_card_${student.accountId}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(badgeColor.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "#$rankNumber",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = badgeColor,
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = student.fullName,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = buildString {
                            append(student.identifier)
                            if (student.email.isNotBlank()) {
                                append(" • ")
                                append(student.email)
                            }
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeColor.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.55f)),
                ) {
                    Text(
                        text = student.statusBucketLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = badgeColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                StudentInfoChip(Icons.Rounded.School, "${student.grade.label} • ${student.stream.shortLabel}")
                if (student.schoolName.isNotBlank()) {
                    StudentInfoChip(Icons.Rounded.Apartment, student.schoolName)
                }
                if (student.referralCode.isNotBlank()) {
                    StudentInfoChip(Icons.Rounded.ConfirmationNumber, "Code: ${student.referralCode}")
                }
                if (student.paidInvitesCount > 0 || student.totalInvitesCount > 0) {
                    StudentInfoChip(
                        Icons.Rounded.GroupAdd,
                        "Invites: ${student.paidInvitesCount}/${student.totalInvitesCount} • ${student.commissionEarnedBirr} Br",
                    )
                }
            }

            if (student.referredByName.isNotBlank() || student.referredByCode.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = palette.glassMint.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.35f)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CardGiftcard,
                            contentDescription = null,
                            tint = PrimaryGreen,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "Referred by: ${student.referredByName.ifBlank { "Member" }}" +
                                if (student.referredByCode.isNotBlank()) " (${student.referredByCode})" else "",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = palette.emeraldText,
                        )
                    }
                }
            }

            if (student.paymentStatus != PaymentStatus.APPROVED && onApproveStudent != null) {
                PrimaryGreenButton(
                    text = "Approve Paid (${student.subscriptionPackage.label})",
                    leadingIcon = Icons.Rounded.Verified,
                    showTrailingArrow = false,
                    onClick = { onApproveStudent(student) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 48.dp,
                    testTag = "admin_approve_student_${student.accountId}",
                )
            }
        }
    }
}

@Composable
private fun StudentInfoChip(
    icon: ImageVector,
    label: String,
) {
    val palette = LocalSmartPalette.current
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = palette.canvas,
        border = BorderStroke(1.dp, palette.softBorder),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(icon, contentDescription = null, tint = palette.accentPrimary, modifier = Modifier.size(13.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = palette.textPrimary,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun AdminControlsAndTelegramSection(
    appControls: AppControlSettings,
    referralSettings: ReferralSettings,
    onSaveControls: (AppControlSettings) -> Unit,
    onToggleReferralEnabled: (Boolean) -> Unit,
    onTestOpenTelegram: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    var paymentsEnabled by remember(appControls) { mutableStateOf(appControls.paymentsEnabled) }
    var registrationEnabled by remember(appControls) { mutableStateOf(appControls.registrationEnabled) }
    var freePreviewEnabled by remember(appControls) { mutableStateOf(appControls.freePreviewEnabled) }
    var quizzesEnabled by remember(appControls) { mutableStateOf(appControls.quizzesEnabled) }
    var examsEnabled by remember(appControls) { mutableStateOf(appControls.examsEnabled) }
    var textbooksEnabled by remember(appControls) { mutableStateOf(appControls.textbooksEnabled) }
    var notesAndFlashcardsEnabled by remember(appControls) { mutableStateOf(appControls.notesAndFlashcardsEnabled) }
    var aiAssistantEnabled by remember(appControls) { mutableStateOf(appControls.aiAssistantEnabled) }
    var studyPlannerEnabled by remember(appControls) { mutableStateOf(appControls.studyPlannerEnabled) }
    var telegramAutoJoin by remember(appControls) { mutableStateOf(appControls.telegramAutoJoinOnRegister) }
    var showTelegramBanner by remember(appControls) { mutableStateOf(appControls.showTelegramBannerOnAuth) }
    var telegramHandle by remember(appControls) { mutableStateOf(appControls.telegramChannelHandle) }
    var telegramUrl by remember(appControls) { mutableStateOf(appControls.telegramChannelUrl) }
    var maintenanceMessage by remember(appControls) { mutableStateOf(appControls.maintenanceBannerMessage) }

    fun currentDraft(): AppControlSettings = AppControlSettings(
        paymentsEnabled = paymentsEnabled,
        registrationEnabled = registrationEnabled,
        freePreviewEnabled = freePreviewEnabled,
        quizzesEnabled = quizzesEnabled,
        examsEnabled = examsEnabled,
        textbooksEnabled = textbooksEnabled,
        notesAndFlashcardsEnabled = notesAndFlashcardsEnabled,
        aiAssistantEnabled = aiAssistantEnabled,
        studyPlannerEnabled = studyPlannerEnabled,
        telegramAutoJoinOnRegister = telegramAutoJoin,
        showTelegramBannerOnAuth = showTelegramBanner,
        telegramChannelHandle = telegramHandle.trim(),
        telegramChannelUrl = telegramUrl.trim(),
        maintenanceBannerMessage = maintenanceMessage.trim(),
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenBorderMargin),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // 1. Telegram Channel Auto-Join Management
        GlassCard(cornerRadius = 10.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SectionTitleRow(
                    title = "Telegram Channel Management",
                    icon = Icons.Rounded.Campaign,
                    actionText = if (telegramAutoJoin) "Auto-Join ON" else "Manual Only",
                )
                AdminControlSwitchRow(
                    title = "Auto-Open Channel on Registration",
                    subtitle = "Immediately launches your official Telegram channel the second a student registers.",
                    checked = telegramAutoJoin,
                    onCheckedChange = {
                        telegramAutoJoin = it
                        onSaveControls(currentDraft().copy(telegramAutoJoinOnRegister = it))
                    },
                    testTag = "admin_ctrl_telegram_autojoin_switch",
                )
                AdminControlSwitchRow(
                    title = "Show Channel Banner on Sign-Up",
                    subtitle = "Displays the join card inside the registration screen.",
                    checked = showTelegramBanner,
                    onCheckedChange = {
                        showTelegramBanner = it
                        onSaveControls(currentDraft().copy(showTelegramBannerOnAuth = it))
                    },
                    testTag = "admin_ctrl_telegram_banner_switch",
                )
                OutlinedTextField(
                    value = telegramHandle,
                    onValueChange = { telegramHandle = it },
                    label = { Text("Telegram Channel Handle") },
                    placeholder = { Text("@Smart_Student_channel") },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_ctrl_telegram_handle_input"),
                )
                OutlinedTextField(
                    value = telegramUrl,
                    onValueChange = { telegramUrl = it },
                    label = { Text("Telegram Channel URL") },
                    placeholder = { Text("https://t.me/Smart_Student_channel") },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_ctrl_telegram_url_input"),
                )
                SecondaryGreenButton(
                    text = "Test Open Channel",
                    leadingIcon = Icons.Rounded.OpenInNew,
                    onClick = { onTestOpenTelegram(currentDraft().normalizedTelegramUrl()) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 48.dp,
                    testTag = "admin_ctrl_test_telegram_btn",
                )
            }
        }

        // 2. Master App & Payment Controls
        GlassCard(cornerRadius = 10.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SectionTitleRow(
                    title = "Master System & Feature Controls",
                    icon = Icons.Rounded.AdminPanelSettings,
                    actionText = "Instant Apply",
                )
                Text(
                    text = "Admin always retains full access. Toggling these switches enables or disables each function for students right away.",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )

                AdminControlSwitchRow(
                    title = "Payments & Payment Gate",
                    subtitle = "Disable to temporarily remove payment prompts across the app.",
                    checked = paymentsEnabled,
                    onCheckedChange = {
                        paymentsEnabled = it
                        onSaveControls(currentDraft().copy(paymentsEnabled = it))
                    },
                    testTag = "admin_ctrl_payments_switch",
                )
                AdminControlSwitchRow(
                    title = "Student Registration",
                    subtitle = "Allow or pause new student account registrations.",
                    checked = registrationEnabled,
                    onCheckedChange = {
                        registrationEnabled = it
                        onSaveControls(currentDraft().copy(registrationEnabled = it))
                    },
                    testTag = "admin_ctrl_registration_switch",
                )
                AdminControlSwitchRow(
                    title = "Referral & Commission System",
                    subtitle = "Enable or pause friend invites and 10% commission tracking.",
                    checked = referralSettings.enabled,
                    onCheckedChange = onToggleReferralEnabled,
                    testTag = "admin_ctrl_referral_switch",
                )
                AdminControlSwitchRow(
                    title = "Free Preview Mode",
                    subtitle = "Allow unpaid students to view Unit 1, 9 quiz Qs, Ch 1 flashcards, Ch 1 notes/textbook, and 10 Qs from 2013 exams.",
                    checked = freePreviewEnabled,
                    onCheckedChange = {
                        freePreviewEnabled = it
                        onSaveControls(currentDraft().copy(freePreviewEnabled = it))
                    },
                    testTag = "admin_ctrl_free_preview_switch",
                )

                HorizontalDivider(color = palette.softBorder)

                AdminControlSwitchRow(
                    title = "Quizzes Module",
                    subtitle = "Enable or disable instant lesson quizzes.",
                    checked = quizzesEnabled,
                    onCheckedChange = {
                        quizzesEnabled = it
                        onSaveControls(currentDraft().copy(quizzesEnabled = it))
                    },
                    testTag = "admin_ctrl_quizzes_switch",
                )
                AdminControlSwitchRow(
                    title = "Exams Module (Entrance, Model, Mid & Final)",
                    subtitle = "Enable or disable all exam screens for students.",
                    checked = examsEnabled,
                    onCheckedChange = {
                        examsEnabled = it
                        onSaveControls(currentDraft().copy(examsEnabled = it))
                    },
                    testTag = "admin_ctrl_exams_switch",
                )
                AdminControlSwitchRow(
                    title = "Digital Textbooks",
                    subtitle = "Enable or disable MOET textbook browsing and reading.",
                    checked = textbooksEnabled,
                    onCheckedChange = {
                        textbooksEnabled = it
                        onSaveControls(currentDraft().copy(textbooksEnabled = it))
                    },
                    testTag = "admin_ctrl_textbooks_switch",
                )
                AdminControlSwitchRow(
                    title = "Notes & Flashcards",
                    subtitle = "Enable or disable course notes and flashcards decks.",
                    checked = notesAndFlashcardsEnabled,
                    onCheckedChange = {
                        notesAndFlashcardsEnabled = it
                        onSaveControls(currentDraft().copy(notesAndFlashcardsEnabled = it))
                    },
                    testTag = "admin_ctrl_notes_flashcards_switch",
                )
                AdminControlSwitchRow(
                    title = "Smart AI Tutor Assistant",
                    subtitle = "Enable or disable the AI tutoring assistant.",
                    checked = aiAssistantEnabled,
                    onCheckedChange = {
                        aiAssistantEnabled = it
                        onSaveControls(currentDraft().copy(aiAssistantEnabled = it))
                    },
                    testTag = "admin_ctrl_ai_switch",
                )
                AdminControlSwitchRow(
                    title = "Study Planner & Analytics",
                    subtitle = "Enable or disable Results, Analytics & Study Planner.",
                    checked = studyPlannerEnabled,
                    onCheckedChange = {
                        studyPlannerEnabled = it
                        onSaveControls(currentDraft().copy(studyPlannerEnabled = it))
                    },
                    testTag = "admin_ctrl_planner_switch",
                )
            }
        }

        // 3. Global Maintenance / Announcement Banner
        GlassCard(cornerRadius = 10.dp) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SectionTitleRow(
                    title = "Student Announcement Banner",
                    icon = Icons.Rounded.Announcement,
                    actionText = if (maintenanceMessage.isBlank()) "Hidden" else "Visible",
                )
                OutlinedTextField(
                    value = maintenanceMessage,
                    onValueChange = { maintenanceMessage = it },
                    label = { Text("Banner Message (leave blank to hide)") },
                    placeholder = { Text("e.g. Scheduled update tonight at 10 PM EAT.") },
                    minLines = 2,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_ctrl_banner_input"),
                )
                PrimaryGreenButton(
                    text = "Save All Controls & Telegram",
                    leadingIcon = Icons.Rounded.Save,
                    showTrailingArrow = false,
                    onClick = { onSaveControls(currentDraft()) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 50.dp,
                    testTag = "admin_ctrl_save_all_btn",
                )
            }
        }
    }
}

@Composable
private fun AdminControlSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String,
) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Column(modifier = Modifier.weight(1f)) {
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
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag),
            colors = SwitchDefaults.colors(
                checkedThumbColor = PureWhite,
                checkedTrackColor = PrimaryGreen,
            ),
        )
    }
}
