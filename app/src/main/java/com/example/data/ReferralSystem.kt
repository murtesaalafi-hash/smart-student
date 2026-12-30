package com.example.data

import com.example.model.ExamItem
import com.example.model.ExamType
import com.example.model.PaymentStatus
import com.example.model.StudentProfile
import com.example.model.SubscriptionPackage
import kotlin.math.ceil
import kotlin.random.Random

/**
 * Admin-configurable referral & commission system settings including scheduler window.
 */
data class ReferralSettings(
    val enabled: Boolean = true,
    val commissionPercent: Int = 10,
    val durationDays: Int = 30,
    val startsAtMillis: Long = DEFAULT_START_MILLIS,
    val expiresAtMillis: Long = DEFAULT_START_MILLIS + 30L * MILLIS_PER_DAY,
    val rewardPaidInvitesTarget: Int = 25,
) {
    fun isCurrentlyActive(nowMillis: Long = System.currentTimeMillis()): Boolean {
        if (!enabled) return false
        if (expiresAtMillis <= 0L) return true
        return nowMillis in startsAtMillis..expiresAtMillis || nowMillis < expiresAtMillis
    }

    fun isExpired(nowMillis: Long = System.currentTimeMillis()): Boolean =
        expiresAtMillis > 0L && nowMillis > expiresAtMillis

    fun remainingDays(nowMillis: Long = System.currentTimeMillis()): Int {
        if (expiresAtMillis <= 0L) return durationDays
        val diff = expiresAtMillis - nowMillis
        if (diff <= 0L) return 0
        return ceil(diff.toDouble() / MILLIS_PER_DAY.toDouble()).toInt()
    }

    fun remainingHours(nowMillis: Long = System.currentTimeMillis()): Long {
        if (expiresAtMillis <= 0L) return 0L
        return ((expiresAtMillis - nowMillis) / (60L * 60L * 1000L)).coerceAtLeast(0L)
    }

    fun remainingLabel(nowMillis: Long = System.currentTimeMillis()): String {
        if (!enabled) return "Disabled by Admin"
        if (isExpired(nowMillis)) return "Schedule Expired"
        val days = remainingDays(nowMillis)
        val hours = remainingHours(nowMillis)
        return when {
            days > 1 -> "$days days left"
            hours > 1 -> "$hours hrs left"
            else -> "Ending soon"
        }
    }

    fun calculateCommissionBirr(paidAmountBirr: Int): Int =
        AccessPolicy.calculateCommissionBirr(paidAmountBirr, commissionPercent)

    fun calculateTenStudentCommissionBirr(paidAmountBirr: Int): Int =
        AccessPolicy.calculateTenStudentCommission(paidAmountBirr, commissionPercent)

    companion object {
        const val MILLIS_PER_DAY: Long = 24L * 60L * 60L * 1000L
        const val DEFAULT_COMMISSION_PERCENT: Int = 10
        const val DEFAULT_REWARD_TARGET: Int = 25
        // Default anchor aligned to active campaign window; scheduler overwrites with live timestamps.
        val DEFAULT_START_MILLIS: Long = System.currentTimeMillis()

        fun scheduled(
            enabled: Boolean = true,
            commissionPercent: Int = DEFAULT_COMMISSION_PERCENT,
            durationDays: Int = 30,
            rewardPaidInvitesTarget: Int = DEFAULT_REWARD_TARGET,
            nowMillis: Long = System.currentTimeMillis(),
        ): ReferralSettings {
            val safeDays = durationDays.coerceIn(1, 365)
            val safeRate = commissionPercent.coerceIn(1, 50)
            val safeTarget = rewardPaidInvitesTarget.coerceIn(1, 500)
            return ReferralSettings(
                enabled = enabled,
                commissionPercent = safeRate,
                durationDays = safeDays,
                startsAtMillis = nowMillis,
                expiresAtMillis = nowMillis + safeDays * MILLIS_PER_DAY,
                rewardPaidInvitesTarget = safeTarget,
            )
        }
    }
}

/**
 * Tracks a single student signup linked to a referral/commission code owner.
 */
data class ReferralRecord(
    val id: String,
    val referralCode: String,
    val ownerAccountId: String,
    val ownerName: String,
    val referredAccountId: String,
    val referredName: String,
    val referredPhone: String,
    val paidAmountBirr: Int = 0,
    val commissionPercent: Int = ReferralSettings.DEFAULT_COMMISSION_PERCENT,
    val commissionBirr: Int = 0,
    val isApprovedAndPaid: Boolean = false,
    val createdAtLabel: String = "Just now",
    val updatedAtMillis: Long = System.currentTimeMillis(),
)

/**
 * Aggregated commission owner summary for Admin Dashboard leaderboard/ledger.
 */
data class ReferralOwnerSummary(
    val ownerAccountId: String,
    val ownerName: String,
    val referralCode: String,
    val totalInvitedCount: Int,
    val pendingCount: Int,
    val approvedPaidCount: Int,
    val totalRevenueBirr: Int,
    val totalCommissionBirr: Int,
    val basicUnlocked: Boolean,
)

/**
 * Generates simple, unique referral codes:
 * First 3 uppercase ASCII letters from the student's name (padded with 'X' if shorter)
 * followed by 3 random digits (100..999), e.g., YAD482.
 */
object ReferralCodeGenerator {
    fun extractNamePrefix(fullName: String): String {
        val letters = fullName.uppercase().filter { it in 'A'..'Z' }
        return when {
            letters.length >= 3 -> letters.substring(0, 3)
            letters.isEmpty() -> "STU"
            else -> letters.padEnd(3, 'X')
        }
    }

    fun normalizeCode(raw: String): String =
        raw.trim().uppercase().filter { it.isLetterOrDigit() }

    fun generateUniqueCode(
        fullName: String,
        existingCodes: Set<String>,
        random: Random = Random.Default,
        excludeCode: String = "",
    ): String {
        val prefix = extractNamePrefix(fullName)
        val forbidden = existingCodes.map { normalizeCode(it) }.toMutableSet()
        val normalizedExclude = normalizeCode(excludeCode)
        if (normalizedExclude.isNotEmpty()) forbidden.add(normalizedExclude)

        // Try random 3-digit suffixes first for a genuinely random, memorable code.
        repeat(900) {
            val digits = random.nextInt(100, 1000)
            val candidate = "$prefix$digits"
            if (candidate !in forbidden) return candidate
        }
        // Deterministic exhaustive fallback if almost all 900 slots for the prefix are taken.
        for (digits in 100..999) {
            val candidate = "$prefix$digits"
            if (candidate !in forbidden) return candidate
        }
        // Extreme overflow fallback when >900 users share the exact same 3-letter prefix.
        val suffix = (System.currentTimeMillis() % 900 + 100).toInt()
        return "$prefix$suffix"
    }

    fun buildShareMessage(code: String, ownerName: String, targetInvites: Int = 25): String =
        "Join me on SmartStudent (Ethiopian Grades 9–12 New Curriculum)! " +
            "Use my referral code $code when you register. " +
            "Invited by $ownerName. Unlock full exams, quizzes & textbooks (Basic Mode is 300 Birr or free after $targetInvites paid invites)."
}

/**
 * Central access-control & commission calculation policy for Free vs Basic (300 Birr / 25 paid invites) vs Premium (500 Birr).
 */
object AccessPolicy {
    const val FREE_UNIT_LIMIT: Int = 1
    const val FREE_NOTE_LIMIT: Int = 1
    const val FREE_FLASHCARD_LIMIT: Int = 15
    const val FREE_QUIZ_LIMIT: Int = 9
    const val FREE_2013_EXAM_QUESTION_LIMIT: Int = 10
    const val FREE_ENTRANCE_YEAR: Int = 2013
    val BASIC_ENTRANCE_YEARS: Set<Int> = setOf(2013, 2016, 2017, 2018)
    const val BASIC_INVITE_UNLOCK_TARGET: Int = 25

    fun hasPaidOrEarnedBasicAccess(profile: StudentProfile): Boolean =
        profile.isAdmin ||
            profile.paymentStatus == PaymentStatus.APPROVED ||
            profile.basicUnlockedByReferrals

    fun isFreeRegisteredStudent(profile: StudentProfile, isSignedIn: Boolean): Boolean =
        isSignedIn && !hasPaidOrEarnedBasicAccess(profile)

    fun hasBasicOrHigherAccess(profile: StudentProfile): Boolean =
        hasPaidOrEarnedBasicAccess(profile)

    fun hasPremiumOrAdminAccess(profile: StudentProfile): Boolean =
        profile.isAdmin ||
            (profile.paymentStatus == PaymentStatus.APPROVED && profile.subscriptionPackage == SubscriptionPackage.PREMIUM)

    fun isLessonUnlocked(
        profile: StudentProfile,
        lessonNumber: Int,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Boolean {
        if (!isFreeRegisteredStudent(profile, isSignedIn)) return true
        if (!freePreviewEnabled) return false
        return lessonNumber <= FREE_UNIT_LIMIT
    }

    fun isNoteUnlocked(
        profile: StudentProfile,
        noteIndexZeroBased: Int,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Boolean {
        if (!isFreeRegisteredStudent(profile, isSignedIn)) return true
        if (!freePreviewEnabled) return false
        return noteIndexZeroBased in 0 until FREE_NOTE_LIMIT
    }

    fun maxFlashcardsFor(
        profile: StudentProfile,
        totalCards: Int,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Int {
        if (totalCards <= 0) return 0
        if (!isFreeRegisteredStudent(profile, isSignedIn)) return totalCards
        if (!freePreviewEnabled) return 0
        return totalCards
    }

    fun maxQuizQuestionsFor(
        profile: StudentProfile,
        totalQuestions: Int,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Int {
        if (totalQuestions <= 0) return 0
        if (!isFreeRegisteredStudent(profile, isSignedIn)) return totalQuestions
        if (!freePreviewEnabled) return 0
        return FREE_QUIZ_LIMIT.coerceAtMost(totalQuestions)
    }

    fun maxExamQuestionsFor(
        profile: StudentProfile,
        exam: ExamItem,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Int {
        val total = exam.questions.size
        if (total <= 0) return 0
        if (isFreeRegisteredStudent(profile, isSignedIn)) {
            if (!freePreviewEnabled) return 0
            if (exam.examType == ExamType.ENTRANCE && exam.examYear == FREE_ENTRANCE_YEAR) {
                return FREE_2013_EXAM_QUESTION_LIMIT.coerceAtMost(total)
            }
        }
        return total
    }

    fun canAttemptExam(
        profile: StudentProfile,
        exam: ExamItem,
        isSignedIn: Boolean,
        freePreviewEnabled: Boolean = true,
    ): Boolean {
        if (profile.isAdmin || !isSignedIn) return true
        if (hasPremiumOrAdminAccess(profile)) return true
        if (isFreeRegisteredStudent(profile, isSignedIn)) {
            if (!freePreviewEnabled) return false
            return exam.examType == ExamType.ENTRANCE && exam.examYear == FREE_ENTRANCE_YEAR
        }
        // Paid Basic (300 Birr) or unlocked via 25 paid invites:
        // All Model exam years + 2013, 2016, 2017, 2018 Entrance Exams + own-grade Mid/Final
        return when (exam.examType) {
            ExamType.MODEL -> true
            ExamType.ENTRANCE -> (exam.examYear ?: 0) in BASIC_ENTRANCE_YEARS
            ExamType.MID, ExamType.FINAL -> exam.grade == profile.grade
        }
    }

    fun isBasicEntranceYearUnlocked(year: Int): Boolean = year in BASIC_ENTRANCE_YEARS

    fun calculateCommissionBirr(amountBirr: Int, ratePercent: Int = ReferralSettings.DEFAULT_COMMISSION_PERCENT): Int {
        if (amountBirr <= 0 || ratePercent <= 0) return 0
        return (amountBirr * ratePercent) / 100
    }

    fun calculateTenStudentCommission(amountBirr: Int, ratePercent: Int = ReferralSettings.DEFAULT_COMMISSION_PERCENT): Int =
        calculateCommissionBirr(amountBirr, ratePercent) * 10

    fun buildOwnerSummaries(
        records: List<ReferralRecord>,
        rewardTarget: Int = BASIC_INVITE_UNLOCK_TARGET,
    ): List<ReferralOwnerSummary> {
        return records
            .groupBy { it.ownerAccountId.ifBlank { it.referralCode } }
            .map { (_, ownerRecords) ->
                val sample = ownerRecords.first()
                val approved = ownerRecords.filter { it.isApprovedAndPaid }
                val pending = ownerRecords.size - approved.size
                ReferralOwnerSummary(
                    ownerAccountId = sample.ownerAccountId,
                    ownerName = sample.ownerName.ifBlank { "Student" },
                    referralCode = sample.referralCode,
                    totalInvitedCount = ownerRecords.size,
                    pendingCount = pending.coerceAtLeast(0),
                    approvedPaidCount = approved.size,
                    totalRevenueBirr = approved.sumOf { it.paidAmountBirr },
                    totalCommissionBirr = approved.sumOf { it.commissionBirr },
                    basicUnlocked = approved.size >= rewardTarget,
                )
            }
            .sortedWith(
                compareByDescending<ReferralOwnerSummary> { it.approvedPaidCount }
                    .thenByDescending { it.totalInvitedCount }
                    .thenBy { it.ownerName },
            )
    }
}
