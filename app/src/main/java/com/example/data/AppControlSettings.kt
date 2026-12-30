package com.example.data

import com.example.model.AcademicStream
import com.example.model.GradeLevel
import com.example.model.PaymentStatus
import com.example.model.SubscriptionPackage
import com.example.util.ContactLinks

/**
 * Admin-managed global controls for payments, app features, maintenance banner,
 * and automatic Telegram channel redirect after student registration.
 */
data class AppControlSettings(
    val paymentsEnabled: Boolean = true,
    val registrationEnabled: Boolean = true,
    val freePreviewEnabled: Boolean = true,
    val quizzesEnabled: Boolean = true,
    val examsEnabled: Boolean = true,
    val textbooksEnabled: Boolean = true,
    val notesAndFlashcardsEnabled: Boolean = true,
    val aiAssistantEnabled: Boolean = true,
    val studyPlannerEnabled: Boolean = true,
    val telegramAutoJoinOnRegister: Boolean = true,
    val showTelegramBannerOnAuth: Boolean = true,
    val telegramChannelHandle: String = ContactLinks.TELEGRAM_CHANNEL_HANDLE,
    val telegramChannelUrl: String = ContactLinks.TELEGRAM_CHANNEL_URL,
    val maintenanceBannerMessage: String = "",
) {
    fun normalizedTelegramUrl(): String {
        val raw = telegramChannelUrl.trim()
        return when {
            raw.isBlank() -> ContactLinks.TELEGRAM_CHANNEL_URL
            raw.startsWith("http://") || raw.startsWith("https://") -> raw
            raw.startsWith("@") -> "https://t.me/${raw.removePrefix("@")}"
            raw.startsWith("t.me/") -> "https://$raw"
            else -> "https://t.me/$raw"
        }
    }

    fun normalizedTelegramHandle(): String {
        val raw = telegramChannelHandle.trim()
        return when {
            raw.isBlank() -> ContactLinks.TELEGRAM_CHANNEL_HANDLE
            raw.startsWith("@") -> raw
            else -> "@$raw"
        }
    }
}

enum class AdminStudentSortOrder(val label: String) {
    NAME_ASC("Name (A–Z)"),
    STATUS_PAID_FIRST("Status"),
    GRADE_ASC("Grade"),
    RECENT("Most Recent"),
    REFERRALS_DESC("Most Invites"),
}

data class AdminStudentSummary(
    val accountId: String,
    val fullName: String,
    val identifier: String,
    val email: String,
    val grade: GradeLevel,
    val stream: AcademicStream,
    val schoolName: String,
    val subscriptionPackage: SubscriptionPackage,
    val paymentStatus: PaymentStatus,
    val basicUnlockedByReferrals: Boolean,
    val referralCode: String,
    val referredByCode: String,
    val referredByName: String,
    val paidInvitesCount: Int,
    val totalInvitesCount: Int,
    val commissionEarnedBirr: Int,
    val createdAtMillis: Long,
) {
    val isPaidOrEarnedBasic: Boolean
        get() = paymentStatus == PaymentStatus.APPROVED || basicUnlockedByReferrals

    val statusBucketLabel: String
        get() = when {
            paymentStatus == PaymentStatus.APPROVED && subscriptionPackage == SubscriptionPackage.PREMIUM -> "Paid Premium"
            paymentStatus == PaymentStatus.APPROVED -> "Paid Basic"
            basicUnlockedByReferrals -> "Earned Basic (25+)"
            paymentStatus == PaymentStatus.PENDING -> "Pending Review"
            paymentStatus == PaymentStatus.REJECTED -> "Rejected"
            else -> "Free (Not Paid)"
        }
}
