package com.example

import com.example.data.AuthenticatedPhoneSession
import com.example.data.PasswordResetChallengeResult
import com.example.data.PhoneAuthGateway
import com.example.model.AcademicStream
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentStatus
import com.example.model.SubscriptionPackage
import com.example.ui.SmartStudentViewModel
import com.example.util.InternationalPhoneUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import java.security.MessageDigest

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val dispatcher: TestDispatcher = UnconfinedTestDispatcher(),
) : TestWatcher() {
    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}

class FakePhoneAuthGateway : PhoneAuthGateway {
    private data class StoredRecord(
        val uid: String,
        val passwordHash: String,
        val session: AuthenticatedPhoneSession,
    )

    private val byPhone = mutableMapOf<String, StoredRecord>()
    private val byEmail = mutableMapOf<String, StoredRecord>()
    private val pendingOtpByPhone = mutableMapOf<String, String>()
    private var currentUid: String? = null
    private var seq = 1

    private fun hashPw(raw: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest("salt:$raw".toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    override fun currentFirebaseUid(): String? = currentUid

    override suspend fun registerWithPhone(
        firstName: String,
        lastName: String,
        countryCode: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String,
        subscriptionPackage: SubscriptionPackage,
    ): Result<AuthenticatedPhoneSession> {
        val normalized = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: return Result.failure(IllegalArgumentException("Invalid phone number"))
        val cleanEmail = email.trim().lowercase()
        if (password != confirmPassword) {
            return Result.failure(IllegalArgumentException("Passwords do not match"))
        }
        if (byPhone.containsKey(normalized)) {
            return Result.failure(IllegalStateException("An account with this phone number already exists."))
        }
        if (cleanEmail.isNotEmpty() && byEmail.containsKey(cleanEmail)) {
            return Result.failure(IllegalStateException("An account with this email already exists."))
        }
        val uid = "uid_test_${seq++}"
        val session = AuthenticatedPhoneSession(
            uid = uid,
            firstName = firstName,
            lastName = lastName,
            fullName = "$firstName $lastName".trim(),
            phoneNumber = normalized,
            grade = grade,
            stream = AcademicStream.effectiveFor(grade, stream),
            gender = gender,
            schoolName = schoolName,
            isAdmin = false,
            paymentStatus = PaymentStatus.NONE,
            email = cleanEmail,
            subscriptionPackage = subscriptionPackage,
        )
        val record = StoredRecord(uid, hashPw(password), session)
        byPhone[normalized] = record
        if (cleanEmail.isNotEmpty()) {
            byEmail[cleanEmail] = record
        }
        currentUid = uid
        return Result.success(session)
    }

    override suspend fun loginWithPhone(
        countryCode: String,
        phoneNumber: String,
        password: String,
    ): Result<AuthenticatedPhoneSession> {
        val normalized = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: return Result.failure(IllegalArgumentException("Invalid phone number"))
        val record = byPhone[normalized]
            ?: return Result.failure(IllegalArgumentException("Invalid phone number or password."))
        if (record.passwordHash != hashPw(password)) {
            return Result.failure(IllegalArgumentException("Invalid phone number or password."))
        }
        currentUid = record.uid
        return Result.success(record.session)
    }

    override suspend fun loginWithEmail(
        email: String,
        password: String,
    ): Result<AuthenticatedPhoneSession> {
        val cleanEmail = email.trim().lowercase()
        val record = byEmail[cleanEmail]
            ?: return Result.failure(IllegalArgumentException("Invalid email or password."))
        if (record.passwordHash != hashPw(password)) {
            return Result.failure(IllegalArgumentException("Invalid email or password."))
        }
        currentUid = record.uid
        return Result.success(record.session)
    }

    override suspend fun requestPasswordReset(
        countryCode: String,
        phoneNumber: String,
    ): Result<PasswordResetChallengeResult> {
        val normalized = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: return Result.failure(IllegalArgumentException("Invalid phone number"))
        if (!byPhone.containsKey(normalized)) {
            return Result.failure(IllegalArgumentException("No account found with that phone number."))
        }
        val code = "482910"
        pendingOtpByPhone[normalized] = code
        return Result.success(
            PasswordResetChallengeResult(
                message = "Verification code issued.",
                devVerificationCode = code,
            ),
        )
    }

    override suspend fun requestEmailPasswordReset(
        email: String,
    ): Result<PasswordResetChallengeResult> {
        val cleanEmail = email.trim().lowercase()
        if (!byEmail.containsKey(cleanEmail)) {
            return Result.failure(IllegalArgumentException("No account found with that email address."))
        }
        return Result.success(
            PasswordResetChallengeResult(
                message = "Password reset link sent to $cleanEmail.",
                devVerificationCode = null,
            ),
        )
    }

    override suspend fun confirmPasswordReset(
        countryCode: String,
        phoneNumber: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ): Result<AuthenticatedPhoneSession> {
        val normalized = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: return Result.failure(IllegalArgumentException("Invalid phone number"))
        val expected = pendingOtpByPhone[normalized]
            ?: return Result.failure(IllegalArgumentException("No active reset code."))
        if (verificationCode != expected) {
            return Result.failure(IllegalArgumentException("Invalid verification code."))
        }
        val record = byPhone[normalized]
            ?: return Result.failure(IllegalArgumentException("Account not found."))
        val updated = record.copy(passwordHash = hashPw(newPassword))
        byPhone[normalized] = updated
        if (updated.session.email.isNotEmpty()) {
            byEmail[updated.session.email] = updated
        }
        pendingOtpByPhone.remove(normalized)
        currentUid = updated.uid
        return Result.success(updated.session)
    }

    override suspend fun signOut() {
        currentUid = null
    }
}

fun SmartStudentViewModel.registerStudentForTest(
    gateway: FakePhoneAuthGateway,
    firstName: String = "Test",
    lastName: String = "Student",
    countryCode: String = "+251",
    phoneRaw: String = "0911223344",
    grade: GradeLevel = GradeLevel.GRADE_12,
    stream: AcademicStream = AcademicStream.availableFor(grade).first(),
    gender: Gender = Gender.FEMALE,
    schoolName: String = "Addis Secondary",
    password: String = "pass1234",
    confirmPassword: String = "pass1234",
    rememberMe: Boolean = false,
    email: String = "",
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    firestore: com.example.data.SmartFirestoreGateway? = null,
    approvedPaymentForTest: Boolean = false,
) {
    setAuthGatewayForTest(gateway, firestore)
    registerWithPhone(
        firstName = firstName,
        lastName = lastName,
        countryCode = countryCode,
        phoneRaw = phoneRaw,
        grade = grade,
        stream = stream,
        gender = gender,
        schoolName = schoolName,
        password = password,
        confirmPassword = confirmPassword,
        rememberMe = rememberMe,
        email = email,
        subscriptionPackage = subscriptionPackage,
    )
    // Pump IO & Main looper briefly in both JVM and Robolectric test environments
    val deadline = System.currentTimeMillis() + 2500L
    while (uiState.value.isAuthLoading && System.currentTimeMillis() < deadline) {
        runCatching {
            Class.forName("org.robolectric.shadows.ShadowLooper")
                .getMethod("idleMainLooper")
                .invoke(null)
        }
        Thread.sleep(10L)
    }
    runCatching {
        Class.forName("org.robolectric.shadows.ShadowLooper")
            .getMethod("idleMainLooper")
            .invoke(null)
    }
    if (approvedPaymentForTest && uiState.value.isSignedIn) {
        val prevAdmin = uiState.value.profile.isAdmin
        val testRef = "TEST-PAY-${phoneRaw.filter { it.isDigit() }.takeLast(6)}"
        submitPaymentRequest(
            method = com.example.model.PaymentMethod.TELEBIRR,
            transactionRef = testRef,
            subscriptionPackage = subscriptionPackage,
        )
        val reqDeadline = System.currentTimeMillis() + 1500L
        while (uiState.value.adminPaymentRequests.none { it.transactionRef == testRef } && System.currentTimeMillis() < reqDeadline) {
            runCatching {
                Class.forName("org.robolectric.shadows.ShadowLooper")
                    .getMethod("idleMainLooper")
                    .invoke(null)
            }
            Thread.sleep(10L)
        }
        val req = uiState.value.adminPaymentRequests.firstOrNull { it.transactionRef == testRef }
        if (req != null) {
            toggleAdminMode(true, "admin123")
            adminReviewPaymentRequest(req.id, req.userId, approve = true)
            toggleAdminMode(prevAdmin)
        }
        dismissPaymentGate()
    }
}
