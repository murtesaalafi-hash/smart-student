package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AccessPolicy
import com.example.data.ReferralCodeGenerator
import com.example.data.ReferralRecord
import com.example.data.ReferralSettings
import com.example.model.StudentProfile
import com.example.model.SubscriptionPackage
import com.example.ui.theme.*

@Composable
fun ReferralHubCard(
    profile: StudentProfile,
    referralSettings: ReferralSettings,
    referralRecords: List<ReferralRecord>,
    onRegenerateCode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    var copiedFeedback by remember { mutableStateOf(false) }

    val myCode = remember(profile.referralCode, profile.name) {
        profile.referralCode.ifBlank {
            ReferralCodeGenerator.generateUniqueCode(profile.name.ifBlank { "SmartStudent" }, emptySet())
        }
    }
    val myRecords = remember(referralRecords, profile.uid, myCode) {
        val normCode = ReferralCodeGenerator.normalizeCode(myCode)
        referralRecords.filter { rec ->
            (profile.uid.isNotBlank() && rec.ownerAccountId == profile.uid) ||
                ReferralCodeGenerator.normalizeCode(rec.referralCode) == normCode
        }
    }
    val totalInvited = myRecords.size
    val approvedPaidCount = myRecords.count { it.isApprovedAndPaid }
    val pendingCount = (totalInvited - approvedPaidCount).coerceAtLeast(0)
    val totalEarnedBirr = myRecords.filter { it.isApprovedAndPaid }.sumOf { it.commissionBirr }
    val basicTarget = referralSettings.rewardPaidInvitesTarget.coerceAtLeast(1)
    val progressFraction = (approvedPaidCount.toFloat() / basicTarget.toFloat()).coerceIn(0f, 1f)
    val basicUnlocked = profile.basicUnlockedByReferrals || approvedPaidCount >= basicTarget
    val isActive = referralSettings.isCurrentlyActive()
    val perBasicBirr = referralSettings.calculateCommissionBirr(SubscriptionPackage.BASIC.priceBirr)
    val tenStudentsBirr = referralSettings.calculateTenStudentCommissionBirr(SubscriptionPackage.BASIC.priceBirr)

    val headerGradient = Brush.linearGradient(
        colors = if (isActive) {
            listOf(Color(0xFF0F2E6B), Color(0xFF1D4ED8), Color(0xFF0D9488))
        } else {
            listOf(Color(0xFF334155), Color(0xFF475569))
        },
    )

    val accentColor by animateColorAsState(
        targetValue = if (basicUnlocked) PrimaryGreen else GoldAccent,
        label = "referralAccent",
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("referral_hub_card"),
        shape = RoundedCornerShape(14.dp),
        color = palette.card,
        border = BorderStroke(1.dp, if (isActive) GoldAccent.copy(alpha = 0.72f) else palette.softBorder),
        shadowElevation = 1.5.dp,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Hero Banner Header with Individual Glowing Character Tiles
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerGradient)
                    .padding(16.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(GoldAccent.copy(alpha = 0.25f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CardGiftcard,
                                    contentDescription = "Referral Rewards",
                                    tint = GoldAccent,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Column {
                                Text(
                                    text = "Referral & Commission Code",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 15.5.sp,
                                    ),
                                    color = PureWhite,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "3 letters of your name + 3 random numbers",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite.copy(alpha = 0.85f),
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isActive) PrimaryGreen.copy(alpha = 0.28f) else CoralRed.copy(alpha = 0.30f),
                            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.45f)),
                        ) {
                            Text(
                                text = referralSettings.remainingLabel(),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = PureWhite,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            )
                        }
                    }

                    // Stylized individual character tiles
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        myCode.take(6).forEachIndexed { idx, ch ->
                            val isLetter = idx < 3
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(54.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = PureWhite.copy(alpha = if (isLetter) 0.18f else 0.24f),
                                border = BorderStroke(
                                    1.6.dp,
                                    if (isLetter) PureWhite.copy(alpha = 0.55f) else GoldAccent,
                                ),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = ch.toString(),
                                        style = MaterialTheme.typography.headlineSmall.copy(
                                            fontWeight = FontWeight.Black,
                                            fontSize = 23.sp,
                                        ),
                                        color = if (isLetter) PureWhite else Color(0xFFFFE082),
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                    }

                    // Action Buttons Row (48.dp touch targets!)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("referral_regenerate_button"),
                            shape = RoundedCornerShape(8.dp),
                            color = PureWhite.copy(alpha = 0.16f),
                            border = BorderStroke(1.2.dp, PureWhite.copy(alpha = 0.48f)),
                            onClick = {
                                copiedFeedback = false
                                onRegenerateCode()
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Rounded.Casino, "Generate new code", tint = GoldAccent, modifier = Modifier.size(17.dp))
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = "New Code",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = PureWhite,
                                    maxLines = 1,
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("referral_copy_button"),
                            shape = RoundedCornerShape(8.dp),
                            color = if (copiedFeedback) PrimaryGreen else PureWhite,
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                                clipboard?.setPrimaryClip(ClipData.newPlainText("SmartStudent Referral Code", myCode))
                                copiedFeedback = true
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = if (copiedFeedback) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                    contentDescription = "Copy referral code",
                                    tint = if (copiedFeedback) PureWhite else Color(0xFF0F2E6B),
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = if (copiedFeedback) "Copied!" else "Copy",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (copiedFeedback) PureWhite else Color(0xFF0F2E6B),
                                    maxLines = 1,
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("referral_share_button"),
                            shape = RoundedCornerShape(8.dp),
                            color = GoldAccent,
                            onClick = {
                                val shareMsg = ReferralCodeGenerator.buildShareMessage(
                                    code = myCode,
                                    ownerName = profile.name.ifBlank { profile.firstName },
                                    targetInvites = basicTarget,
                                )
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, shareMsg)
                                }
                                runCatching {
                                    context.startActivity(Intent.createChooser(intent, "Share Referral Code"))
                                }
                            },
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(Icons.Rounded.Share, "Share referral code", tint = Color(0xFF0F172A), modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = "Share",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = Color(0xFF0F172A),
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }

            // Stats & 25-Invite Basic Mode Reward Tracker
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (profile.referredByName.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PrimaryGreen.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(Icons.Rounded.Verified, null, tint = PrimaryGreen, modifier = Modifier.size(16.dp))
                            Text(
                                text = "Referred by ${profile.referredByName} (${profile.referredByCode})",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.emeraldText,
                            )
                        }
                    }
                }

                // 3-Column Metrics
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ReferralMiniStatBox(
                        label = "Invited",
                        value = "$totalInvited",
                        sub = "$pendingCount pending",
                        tint = palette.accentPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    ReferralMiniStatBox(
                        label = "Paid & Approved",
                        value = "$approvedPaidCount",
                        sub = "of $basicTarget goal",
                        tint = PrimaryGreen,
                        modifier = Modifier.weight(1f),
                    )
                    ReferralMiniStatBox(
                        label = "Earned",
                        value = "$totalEarnedBirr Br",
                        sub = "${referralSettings.commissionPercent}% rate",
                        tint = GoldAccent,
                        modifier = Modifier.weight(1f),
                    )
                }

                // Commission Estimator Banner (10 students preview!)
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = GoldAccent.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.50f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(Icons.Rounded.Payments, null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                            Text(
                                text = "${referralSettings.commissionPercent}% Commission • $perBasicBirr Br/student",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                        }
                        Text(
                            text = "10 paid = $tenStudentsBirr Br",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                            color = palette.emeraldText,
                        )
                    }
                }

                // 25 Paid Invites → Free Basic Mode Unlock Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = if (basicUnlocked) {
                                "BASIC MODE UNLOCKED!"
                            } else {
                                "Invite $basicTarget Paid Students → Free Basic Mode"
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (basicUnlocked) PrimaryGreen else palette.textPrimary,
                        )
                        Text(
                            text = "${approvedPaidCount.coerceAtMost(basicTarget)}/$basicTarget",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Black),
                            color = accentColor,
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = accentColor,
                        trackColor = palette.mintSurface,
                    )
                    Text(
                        text = if (basicUnlocked) {
                            "Congratulations! You earned full Basic Mode access (all units, quizzes, Mid/Final, and 2013/2016/2017/2018 E.C. exams)."
                        } else {
                            "Only ${(basicTarget - approvedPaidCount).coerceAtLeast(0)} more approved & paid student(s) needed to unlock Basic Mode automatically."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                    )
                }

                if (AccessPolicy.isFreeRegisteredStudent(profile, isSignedIn = true)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = palette.accentPrimary.copy(alpha = 0.08f),
                        border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = "Free Tier: Unit 1 in all courses • 9 quiz Qs • Ch 1 flashcards • 10 Qs from 2013 E.C. exams. Pay 300 Birr or invite 25 paid students to unlock Basic Mode.",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReferralMiniStatBox(
    label: String,
    value: String,
    sub: String,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = tint.copy(alpha = 0.10f),
        border = BorderStroke(1.2.dp, tint.copy(alpha = 0.42f)),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                color = tint,
                maxLines = 1,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = palette.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = sub,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = palette.textSecondary,
                maxLines = 1,
            )
        }
    }
}
