package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AccessPolicy
import com.example.data.ReferralRecord
import com.example.data.ReferralSettings
import com.example.model.SubscriptionPackage
import com.example.ui.theme.*

@Composable
fun AdminReferralControlCard(
    currentSettings: ReferralSettings,
    referralRecords: List<ReferralRecord>,
    registrationFeeBirr: Int = SubscriptionPackage.BASIC.priceBirr,
    onSaveSettings: (ReferralSettings) -> Unit,
    onToggleEnabled: (Boolean) -> Unit,
    onScheduleWindow: (durationDays: Int, commissionPercent: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    var commissionText by remember(currentSettings.commissionPercent) {
        mutableStateOf(currentSettings.commissionPercent.toString())
    }
    var customDaysText by remember(currentSettings.durationDays) {
        mutableStateOf(currentSettings.durationDays.toString())
    }
    var targetInvitesText by remember(currentSettings.rewardPaidInvitesTarget) {
        mutableStateOf(currentSettings.rewardPaidInvitesTarget.toString())
    }

    val liveRate = commissionText.toIntOrNull()?.coerceIn(1, 50) ?: currentSettings.commissionPercent
    val liveDays = customDaysText.toIntOrNull()?.coerceIn(1, 365) ?: currentSettings.durationDays
    val liveTarget = targetInvitesText.toIntOrNull()?.coerceIn(1, 500) ?: currentSettings.rewardPaidInvitesTarget
    val perStudentBirr = AccessPolicy.calculateCommissionBirr(registrationFeeBirr, liveRate)
    val tenStudentsBirr = AccessPolicy.calculateTenStudentCommission(registrationFeeBirr, liveRate)
    val isActiveNow = currentSettings.isCurrentlyActive()
    val ownerSummaries = remember(referralRecords, liveTarget) {
        AccessPolicy.buildOwnerSummaries(referralRecords, liveTarget)
    }

    ComponentSectionBox(modifier = modifier) {
        SectionTitleRow(
            title = "Referral & Commission System",
            icon = Icons.Rounded.CardGiftcard,
            actionText = if (isActiveNow) "Active" else if (!currentSettings.enabled) "Disabled" else "Expired",
        )

        // Enable / Disable Switch
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = if (currentSettings.enabled) PrimaryGreen.copy(alpha = 0.10f) else CoralRed.copy(alpha = 0.10f),
            border = BorderStroke(
                1.4.dp,
                if (currentSettings.enabled) PrimaryGreen.copy(alpha = 0.50f) else CoralRed.copy(alpha = 0.50f),
            ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (currentSettings.enabled) "Referral & Commission Enabled" else "Referral & Commission Disabled",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = palette.textPrimary,
                    )
                    Text(
                        text = currentSettings.remainingLabel(),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = if (isActiveNow) palette.emeraldText else CoralRed,
                    )
                }
                Switch(
                    checked = currentSettings.enabled,
                    onCheckedChange = onToggleEnabled,
                    modifier = Modifier.testTag("admin_referral_enabled_switch"),
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = PureWhite,
                        checkedTrackColor = PrimaryGreen,
                    ),
                )
            }
        }

        // Scheduler Duration Presets
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(Icons.Rounded.Schedule, null, tint = palette.accentPrimary, modifier = Modifier.size(18.dp))
                Text(
                    text = "Referral Stay Scheduler (Duration)",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf(7, 14, 30, 60, 90).forEach { days ->
                    val selected = liveDays == days
                    Surface(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("admin_referral_preset_${days}d"),
                        shape = RoundedCornerShape(8.dp),
                        color = if (selected) palette.accentPrimary else palette.glassMint,
                        border = BorderStroke(1.4.dp, if (selected) palette.accentPrimary else palette.softBorder),
                        onClick = { customDaysText = days.toString() },
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        ) {
                            Text(
                                text = "${days}d",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (selected) PureWhite else palette.textPrimary,
                            )
                        }
                    }
                }
            }
        }

        // Rate %, Custom Days, and Invite Target Inputs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = commissionText,
                onValueChange = { next -> if (next.all { it.isDigit() } && next.length <= 2) commissionText = next },
                label = { Text("Rate %") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .weight(1f)
                    .testTag("admin_referral_rate_input"),
                shape = RoundedCornerShape(8.dp),
            )
            OutlinedTextField(
                value = customDaysText,
                onValueChange = { next -> if (next.all { it.isDigit() } && next.length <= 3) customDaysText = next },
                label = { Text("Days") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .weight(1f)
                    .testTag("admin_referral_days_input"),
                shape = RoundedCornerShape(8.dp),
            )
            OutlinedTextField(
                value = targetInvitesText,
                onValueChange = { next -> if (next.all { it.isDigit() } && next.length <= 3) targetInvitesText = next },
                label = { Text("Unlock Goal") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .weight(1f)
                    .testTag("admin_referral_goal_input"),
                shape = RoundedCornerShape(8.dp),
            )
        }

        // Live Commission Calculator Card (Per student & 10-student total!)
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = GoldAccent.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.65f)),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(Icons.Rounded.Calculate, null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                    Text(
                        text = "Commission Calculator ($liveRate% on $registrationFeeBirr Birr Fee)",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = palette.textPrimary,
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text("Per Student Paid", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                        Text(
                            text = "$perStudentBirr Birr",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = palette.emeraldText,
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("10 Students Total", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                        Text(
                            text = "$tenStudentsBirr Birr",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = GoldAccent,
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PrimaryGreenButton(
                text = "Start / Extend ${liveDays}d",
                leadingIcon = Icons.Rounded.EventAvailable,
                showTrailingArrow = false,
                onClick = { onScheduleWindow(liveDays, liveRate) },
                modifier = Modifier.weight(1f),
                height = 48.dp,
                testTag = "admin_referral_schedule_button",
            )
            SecondaryGreenButton(
                text = "Save Rules",
                leadingIcon = Icons.Rounded.Save,
                onClick = {
                    onSaveSettings(
                        currentSettings.copy(
                            commissionPercent = liveRate,
                            durationDays = liveDays,
                            rewardPaidInvitesTarget = liveTarget,
                        ),
                    )
                },
                modifier = Modifier.weight(0.75f),
                height = 48.dp,
                testTag = "admin_referral_save_button",
            )
        }

        // Commission Owners Ledger / Leaderboard
        if (ownerSummaries.isNotEmpty()) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Commission Owners Ledger (${ownerSummaries.size})",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = palette.textPrimary,
            )
            ownerSummaries.forEach { summary ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = palette.glassMint.copy(alpha = 0.55f),
                    border = BorderStroke(
                        1.2.dp,
                        if (summary.basicUnlocked) PrimaryGreen else palette.softBorder,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = summary.ownerName,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Code: ${summary.referralCode} • ${summary.approvedPaidCount} paid / ${summary.pendingCount} pending",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "${summary.totalCommissionBirr} Br owed",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Black),
                                    color = palette.emeraldText,
                                )
                                Text(
                                    text = "Rev: ${summary.totalRevenueBirr} Br",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                )
                            }
                        }
                        LinearProgressIndicator(
                            progress = { (summary.approvedPaidCount.toFloat() / liveTarget.toFloat()).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = if (summary.basicUnlocked) PrimaryGreen else GoldAccent,
                            trackColor = palette.card,
                        )
                        if (summary.basicUnlocked) {
                            Text(
                                text = "Basic Mode Unlocked (${summary.approvedPaidCount}/$liveTarget paid invites)",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = PrimaryGreen,
                            )
                        }
                    }
                }
            }
        }
    }
}
