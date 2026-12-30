package com.example.data

import android.content.Context
import android.util.Log
import com.example.R
import com.example.model.AcademicStream
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentStatus
import com.example.model.SubscriptionPackage
import com.example.util.InternationalPhoneUtils
import com.google.firebase.Firebase
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.functions.FirebaseFunctionsException
import com.google.firebase.functions.functions
import kotlinx.coroutines.tasks.await

data class AuthenticatedPhoneSession(
    val uid: String,
    val firstName: String,
    val lastName: String,
    val fullName: String,
    val phoneNumber: String,
    val grade: GradeLevel,
    val stream: AcademicStream,
    val gender: Gender,
    val schoolName: String,
    val isAdmin: Boolean,
    val paymentStatus: PaymentStatus,
    val email: String = "",
    val subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
)

data class PasswordResetChallengeResult(
    val message: String,
    val devVerificationCode: String? = null,
)

interface PhoneAuthGateway {
    fun currentFirebaseUid(): String?
    fun currentAuthEmail(): String? = null
    fun currentAuthDiagnostics(): String = ""
    suspend fun refreshIdToken(forceRefresh: Boolean = true): Result<String?> = Result.success(null)
    suspend fun hasAdminClaim(forceRefresh: Boolean = false): Boolean = false

    suspend fun registerWithPhone(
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
        email: String = "",
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    ): Result<AuthenticatedPhoneSession>

    suspend fun loginWithPhone(
        countryCode: String,
        phoneNumber: String,
        password: String,
    ): Result<AuthenticatedPhoneSession>

    suspend fun loginWithPhone(
        countryCode: String,
        phoneNumber: String,
        password: String,
        fallbackAuthEmail: String,
    ): Result<AuthenticatedPhoneSession> = loginWithPhone(countryCode, phoneNumber, password)

    suspend fun loginWithEmail(
        email: String,
        password: String,
    ): Result<AuthenticatedPhoneSession> =
        Result.failure(UnsupportedOperationException("Email sign-in is not configured on this gateway."))

    suspend fun loginWithEmail(
        email: String,
        password: String,
        fallbackPhoneNumber: String,
    ): Result<AuthenticatedPhoneSession> = loginWithEmail(email, password)

    suspend fun requestPasswordReset(
        countryCode: String,
        phoneNumber: String,
    ): Result<PasswordResetChallengeResult>

    suspend fun requestEmailPasswordReset(
        email: String,
    ): Result<PasswordResetChallengeResult> =
        Result.failure(UnsupportedOperationException("Email password reset is not configured on this gateway."))

    suspend fun confirmPasswordReset(
        countryCode: String,
        phoneNumber: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ): Result<AuthenticatedPhoneSession>

    suspend fun signOut()

    suspend fun deleteCurrentAccount(phoneNumber: String = ""): Result<Unit> = Result.success(Unit)
}

class FirebaseAuthBackendRepository(
    context: Context,
    region: String = "us-central1",
) : PhoneAuthGateway {

    private val appContext: Context = context.applicationContext ?: context
    private val auth = Firebase.auth
    private val functions = Firebase.functions(region)
    private val db: FirebaseFirestore by lazy {
        val dbId = appContext.getString(R.string.firestore_database_id)
        if (dbId.isNotBlank() && dbId != "(default)") {
            FirebaseFirestore.getInstance(dbId)
        } else {
            FirebaseFirestore.getInstance()
        }
    }

    override fun currentFirebaseUid(): String? = auth.currentUser?.uid
    override fun currentAuthEmail(): String? = auth.currentUser?.email

    override fun currentAuthDiagnostics(): String {
        val user = auth.currentUser ?: return "signedIn=false"
        return "uid=${user.uid}, email=${user.email.orEmpty()}, phone=${user.phoneNumber.orEmpty()}"
    }

    override suspend fun refreshIdToken(forceRefresh: Boolean): Result<String?> = runCatching {
        val user = auth.currentUser ?: return@runCatching null
        user.getIdToken(forceRefresh).await().token
    }

    override suspend fun hasAdminClaim(forceRefresh: Boolean): Boolean {
        val user = auth.currentUser ?: return false
        val tokenResult = runCatching { user.getIdToken(forceRefresh).await() }.getOrNull() ?: return false
        val roleClaim = (tokenResult.claims["role"] as? String).orEmpty()
        val email = user.email?.trim()?.lowercase().orEmpty()
        val phone = user.phoneNumber?.trim().orEmpty()
        val isAdmin = roleClaim.equals("admin", ignoreCase = true) ||
            email == syntheticPhoneEmail(ADMIN_PHONE_E164).lowercase() ||
            phone == ADMIN_PHONE_E164
        Log.i(
            "SmartAuthDiag",
            "hasAdminClaim=$isAdmin uid=${user.uid} email=$email phone=$phone roleClaim=$roleClaim",
        )
        return isAdmin
    }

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
    ): Result<AuthenticatedPhoneSession> = runCatching {
        val cleanEmail = email.trim().lowercase()
        val normalizedPhone = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: phoneNumber.trim()
        val effectiveStream = AcademicStream.effectiveFor(grade, stream)
        val payload = hashMapOf<String, Any>(
            "firstName" to firstName.trim(),
            "lastName" to lastName.trim(),
            "countryCode" to countryCode.trim(),
            "phoneNumber" to normalizedPhone,
            "password" to password,
            "confirmPassword" to confirmPassword,
            "grade" to grade.number,
            "stream" to effectiveStream.name,
            "gender" to gender.name,
            "schoolName" to schoolName.trim(),
            "email" to cleanEmail,
            "subscriptionPackage" to subscriptionPackage.name,
        )
        try {
            val result = functions.getHttpsCallable("register").call(payload).await()
            signInWithCustomTokenPayload(result.data)
        } catch (err: Exception) {
            if (!shouldFallbackToDirectFirebaseAuth(err)) throw err
            registerDirectWithFirebaseAuth(
                firstName = firstName.trim(),
                lastName = lastName.trim(),
                phoneNumber = normalizedPhone,
                password = password,
                grade = grade,
                stream = effectiveStream,
                gender = gender,
                schoolName = schoolName.trim(),
                email = cleanEmail,
                subscriptionPackage = subscriptionPackage,
            )
        }
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun loginWithPhone(
        countryCode: String,
        phoneNumber: String,
        password: String,
    ): Result<AuthenticatedPhoneSession> =
        loginWithPhone(countryCode, phoneNumber, password, fallbackAuthEmail = "")

    override suspend fun loginWithPhone(
        countryCode: String,
        phoneNumber: String,
        password: String,
        fallbackAuthEmail: String,
    ): Result<AuthenticatedPhoneSession> = runCatching {
        val normalizedPhone = InternationalPhoneUtils.normalizeE164(phoneNumber, countryCode)
            ?: phoneNumber.trim()
        val payload = hashMapOf<String, Any>(
            "countryCode" to countryCode.trim(),
            "phoneNumber" to normalizedPhone,
            "password" to password,
        )
        try {
            val result = functions.getHttpsCallable("login").call(payload).await()
            signInWithCustomTokenPayload(result.data)
        } catch (err: Exception) {
            if (!shouldFallbackOnLoginCallableError(err)) throw err
            loginDirectWithPhone(
                phoneNumber = normalizedPhone,
                password = password,
                fallbackAuthEmail = fallbackAuthEmail,
            )
        }
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun loginWithEmail(
        email: String,
        password: String,
    ): Result<AuthenticatedPhoneSession> =
        loginWithEmail(email, password, fallbackPhoneNumber = "")

    override suspend fun loginWithEmail(
        email: String,
        password: String,
        fallbackPhoneNumber: String,
    ): Result<AuthenticatedPhoneSession> = runCatching {
        val cleanEmail = email.trim().lowercase()
        val candidates = buildList {
            if (cleanEmail.isNotBlank()) add(cleanEmail)
            val normPhone = InternationalPhoneUtils.normalizeE164(fallbackPhoneNumber)
            if (!normPhone.isNullOrBlank()) add(syntheticPhoneEmail(normPhone))
        }.distinct()

        var lastAuthErr: Exception? = null
        for (candidate in candidates) {
            try {
                val authResult = auth.signInWithEmailAndPassword(candidate, password).await()
                val user = authResult.user ?: error("Authentication did not return a Firebase user.")
                runCatching { user.getIdToken(true).await() }
                val visibleEmail = if (candidate.endsWith("@phone.smartstudent.app")) cleanEmail else (user.email ?: cleanEmail)
                return@runCatching loadOrCreateProfileSession(
                    uid = user.uid,
                    fallbackEmail = visibleEmail,
                    fallbackName = user.displayName.orEmpty(),
                    fallbackPhone = user.phoneNumber.orEmpty().ifBlank { fallbackPhoneNumber },
                )
            } catch (err: FirebaseAuthInvalidUserException) {
                lastAuthErr = err
            } catch (err: FirebaseAuthInvalidCredentialsException) {
                lastAuthErr = err
            }
        }

        // Try backend callable fallback if user exists only via Cloud Function custom auth
        val fnRes = runCatching {
            functions.getHttpsCallable("login").call(
                hashMapOf("email" to cleanEmail, "password" to password),
            ).await()
        }.getOrNull()
        if (fnRes != null) {
            return@runCatching signInWithCustomTokenPayload(fnRes.data)
        }
        throw lastAuthErr ?: IllegalArgumentException("Invalid email or password.")
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun requestPasswordReset(
        countryCode: String,
        phoneNumber: String,
    ): Result<PasswordResetChallengeResult> = runCatching {
        val cleanInput = phoneNumber.trim()
        if (cleanInput.contains('@')) {
            val cleanEmail = cleanInput.lowercase()
            auth.sendPasswordResetEmail(cleanEmail).await()
            return@runCatching PasswordResetChallengeResult(
                message = "Password reset link sent successfully to $cleanEmail. Check your inbox and spam folder.",
                devVerificationCode = null,
            )
        }
        val payload = hashMapOf<String, Any>(
            "countryCode" to countryCode.trim(),
            "phoneNumber" to cleanInput,
        )
        try {
            val result = functions.getHttpsCallable("requestPasswordReset").call(payload).await()
            @Suppress("UNCHECKED_CAST")
            val data = result.data as? Map<String, Any?> ?: emptyMap()
            PasswordResetChallengeResult(
                message = (data["message"] as? String).orEmpty()
                    .ifBlank { "Verification code issued for password reset." },
                devVerificationCode = data["devVerificationCode"] as? String,
            )
        } catch (err: Exception) {
            if (err is FirebaseNetworkException) {
                throw err
            }
            throw Exception(
                "Phone SMS reset is unavailable right now. If you registered an email address, enter your email to receive a reset link.",
                err,
            )
        }
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun requestEmailPasswordReset(
        email: String,
    ): Result<PasswordResetChallengeResult> = runCatching {
        val cleanEmail = email.trim().lowercase()
        auth.sendPasswordResetEmail(cleanEmail).await()
        PasswordResetChallengeResult(
            message = "Password reset link sent to $cleanEmail. Check your email inbox and spam folder.",
            devVerificationCode = null,
        )
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun confirmPasswordReset(
        countryCode: String,
        phoneNumber: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ): Result<AuthenticatedPhoneSession> = runCatching {
        val payload = hashMapOf<String, Any>(
            "countryCode" to countryCode.trim(),
            "phoneNumber" to phoneNumber.trim(),
            "verificationCode" to verificationCode.trim(),
            "newPassword" to newPassword,
            "confirmPassword" to confirmPassword,
        )
        val result = functions.getHttpsCallable("resetPassword").call(payload).await()
        signInWithCustomTokenPayload(result.data)
    }.recoverCatching { err ->
        throw mapFriendlyError(err)
    }

    override suspend fun signOut() {
        auth.signOut()
    }

    override suspend fun deleteCurrentAccount(phoneNumber: String): Result<Unit> = runCatching {
        val currentUser = auth.currentUser
            ?: throw IllegalStateException("Please sign in before deleting your account.")
        val uid = currentUser.uid
        val resolvedPhone = phoneNumber.trim().ifBlank { currentUser.phoneNumber.orEmpty().trim() }
        if (resolvedPhone == ADMIN_PHONE_E164 || currentUser.email.orEmpty().equals(syntheticPhoneEmail(ADMIN_PHONE_E164), ignoreCase = true)) {
            throw IllegalStateException("The primary administrator account cannot be deleted from the self-service flow.")
        }

        val callableError: Exception? = try {
            functions.getHttpsCallable("deleteAccount").call(emptyMap<String, Any>()).await()
            null
        } catch (err: Exception) {
            err
        }

        if (callableError == null) {
            auth.signOut()
            return@runCatching
        }

        if (!shouldFallbackToDirectFirebaseAuth(callableError)) {
            throw callableError
        }

        // Direct fallback when Cloud Functions are unavailable: clean up owner-writable Firestore docs first,
        // then delete the Firebase Auth user account itself.
        val examSnap = runCatching {
            db.collection("exam_results").whereEqualTo("userId", uid).get().await()
        }.getOrNull()
        val notifSnap = runCatching {
            db.collection("notifications").whereEqualTo("userId", uid).get().await()
        }.getOrNull()

        val docsToDelete = buildList {
            examSnap?.documents?.forEach { add(it.reference) }
            notifSnap?.documents?.forEach { add(it.reference) }
            add(db.collection("user_progress").document(uid))
            add(db.collection("users").document(uid))
        }
        docsToDelete.chunked(400).forEach { chunk ->
            val batch = db.batch()
            chunk.forEach { batch.delete(it) }
            batch.commit().await()
        }

        currentUser.delete().await()
        auth.signOut()
    }.recoverCatching { err ->
        if (err is FirebaseAuthRecentLoginRequiredException) {
            throw IllegalStateException(
                "For security, please sign out and sign back in before deleting your account.",
                err,
            )
        }
        throw mapFriendlyError(err)
    }

    private fun shouldFallbackToDirectFirebaseAuth(err: Exception): Boolean {
        val fnErr = err as? FirebaseFunctionsException ?: return false
        return when (fnErr.code) {
            FirebaseFunctionsException.Code.NOT_FOUND,
            FirebaseFunctionsException.Code.UNIMPLEMENTED,
            FirebaseFunctionsException.Code.UNAVAILABLE,
            FirebaseFunctionsException.Code.INTERNAL,
            FirebaseFunctionsException.Code.PERMISSION_DENIED,
            FirebaseFunctionsException.Code.DEADLINE_EXCEEDED,
            -> true
            else -> false
        }
    }

    private fun shouldFallbackOnLoginCallableError(err: Exception): Boolean {
        if (err is FirebaseNetworkException) return false
        val fnErr = err as? FirebaseFunctionsException ?: return true
        return when (fnErr.code) {
            FirebaseFunctionsException.Code.NOT_FOUND,
            FirebaseFunctionsException.Code.UNIMPLEMENTED,
            FirebaseFunctionsException.Code.UNAVAILABLE,
            FirebaseFunctionsException.Code.INTERNAL,
            FirebaseFunctionsException.Code.PERMISSION_DENIED,
            FirebaseFunctionsException.Code.DEADLINE_EXCEEDED,
            FirebaseFunctionsException.Code.UNAUTHENTICATED,
            FirebaseFunctionsException.Code.INVALID_ARGUMENT,
            FirebaseFunctionsException.Code.UNKNOWN,
            FirebaseFunctionsException.Code.FAILED_PRECONDITION,
            -> true
            else -> false
        }
    }

    private suspend fun registerDirectWithFirebaseAuth(
        firstName: String,
        lastName: String,
        phoneNumber: String,
        password: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String,
        subscriptionPackage: SubscriptionPackage,
    ): AuthenticatedPhoneSession {
        val safeFirst = firstName.trim().ifBlank { "Student" }.take(80)
        val safeLast = lastName.trim().ifBlank { "Student" }.take(80)
        val safeSchool = schoolName.trim().ifBlank { "High School" }.take(160)
        val safeEmail = email.trim().lowercase().take(160)
        val fullName = "$safeFirst $safeLast".trim().take(160)
        // Always derive Firebase Auth credential email deterministically from the canonical E.164 phone number
        // so phone-number login works on every device without client reads on server-only phone_index.
        val authEmail = syntheticPhoneEmail(phoneNumber)

        val authRes = try {
            auth.createUserWithEmailAndPassword(authEmail, password).await()
        } catch (collisionErr: FirebaseAuthUserCollisionException) {
            // Check if an aborted earlier registration created the Auth user without a Firestore profile doc
            val recovered = runCatching {
                val signInRes = auth.signInWithEmailAndPassword(authEmail, password).await()
                val existingUser = signInRes.user
                if (existingUser != null) {
                    existingUser.getIdToken(true).await()
                    val existingDoc = runCatching {
                        db.collection("users").document(existingUser.uid).get().await()
                    }.getOrNull()
                    if (existingDoc != null && existingDoc.exists()) {
                        null // Genuine existing account with profile -> report collision
                    } else {
                        signInRes
                    }
                } else null
            }.getOrNull()

            if (recovered == null) {
                throw IllegalStateException("An account with this phone number already exists. Please log in instead.", collisionErr)
            }
            recovered
        }

        val user = authRes.user ?: error("Could not create Firebase user.")
        val uid = user.uid

        // Ensure fresh Firebase ID token is attached before Firestore writes
        runCatching { user.getIdToken(true).await() }

        runCatching {
            val profileUpdate = UserProfileChangeRequest.Builder()
                .setDisplayName(fullName)
                .build()
            user.updateProfile(profileUpdate).await()
        }

        val now = FieldValue.serverTimestamp()
        val profileDoc = hashMapOf<String, Any>(
            "uid" to uid,
            "firstName" to safeFirst,
            "lastName" to safeLast,
            "name" to fullName,
            "email" to safeEmail,
            "phoneNumber" to phoneNumber.take(32),
            "grade" to grade.number,
            "stream" to stream.name,
            "gender" to gender.name,
            "schoolName" to safeSchool,
            "role" to "student",
            "paymentStatus" to PaymentStatus.NONE.name,
            "subscriptionPackage" to subscriptionPackage.name,
            "isVerified" to true,
            "createdAt" to now,
            "updatedAt" to now,
        )

        // Write only the owner's /users/{uid} document directly; phone_index is strictly server-side only.
        try {
            db.collection("users").document(uid).set(profileDoc).await()
        } catch (profileWriteErr: Exception) {
            // Roll back auth user only if profile document creation truly fails
            runCatching { user.delete().await() }
            throw IllegalStateException(
                "Unable to save your student profile: ${profileWriteErr.localizedMessage ?: "Permission denied."}",
                profileWriteErr,
            )
        }

        return AuthenticatedPhoneSession(
            uid = uid,
            firstName = safeFirst,
            lastName = safeLast,
            fullName = fullName,
            phoneNumber = phoneNumber,
            grade = grade,
            stream = stream,
            gender = gender,
            schoolName = safeSchool,
            isAdmin = false,
            paymentStatus = PaymentStatus.NONE,
            email = safeEmail,
            subscriptionPackage = subscriptionPackage,
        )
    }

    private suspend fun loginDirectWithPhone(
        phoneNumber: String,
        password: String,
        fallbackAuthEmail: String = "",
    ): AuthenticatedPhoneSession {
        if (phoneNumber == ADMIN_PHONE_E164) {
            if (password != ADMIN_PASSWORD) {
                throw IllegalArgumentException("Invalid phone number, email, or password.")
            }
            val adminEmail = syntheticPhoneEmail(ADMIN_PHONE_E164)
            val authRes = try {
                auth.signInWithEmailAndPassword(adminEmail, ADMIN_PASSWORD).await()
            } catch (_: FirebaseAuthInvalidUserException) {
                auth.createUserWithEmailAndPassword(adminEmail, ADMIN_PASSWORD).await()
            } catch (credErr: FirebaseAuthInvalidCredentialsException) {
                try {
                    auth.createUserWithEmailAndPassword(adminEmail, ADMIN_PASSWORD).await()
                } catch (_: FirebaseAuthUserCollisionException) {
                    throw IllegalStateException(
                        "Administrator account exists with a different Firebase Auth password. Reset the password in Firebase Auth or sign in via the backend login function.",
                        credErr,
                    )
                }
            }
            val adminUser = authRes.user ?: error("Could not sign in administrator.")
            val tokenResult = runCatching { adminUser.getIdToken(true).await() }.getOrNull()
            val roleClaim = (tokenResult?.claims?.get("role") as? String).orEmpty()
            val uid = adminUser.uid
            Log.i(
                "SmartAuthDiag",
                "Direct admin login uid=$uid email=${adminUser.email.orEmpty()} phone=${adminUser.phoneNumber.orEmpty()} roleClaim=$roleClaim",
            )
            val now = FieldValue.serverTimestamp()
            val adminDoc = hashMapOf<String, Any>(
                "uid" to uid,
                "firstName" to "Smart Student",
                "lastName" to "Admin",
                "name" to "Smart Student Admin",
                "email" to adminEmail,
                "phoneNumber" to ADMIN_PHONE_E164,
                "grade" to 12,
                "stream" to AcademicStream.NATURAL_SCIENCE.name,
                "gender" to Gender.MALE.name,
                "schoolName" to "Smart Student Headquarters",
                "role" to "admin",
                "paymentStatus" to PaymentStatus.APPROVED.name,
                "subscriptionPackage" to SubscriptionPackage.PREMIUM.name,
                "isVerified" to true,
                "updatedAt" to now,
            )
            val adminAllowlistDoc = hashMapOf<String, Any>(
                "uid" to uid,
                "email" to adminEmail,
                "phoneNumber" to ADMIN_PHONE_E164,
                "role" to "admin",
                "updatedAt" to now,
            )
            // Keep /users/{uid} and /admins/{uid} aligned (phone_index is server-only and untouched from client).
            runCatching {
                db.collection("users").document(uid)
                    .set(adminDoc, com.google.firebase.firestore.SetOptions.merge())
                    .await()
            }.onFailure { err ->
                Log.w("SmartAuthDiag", "Admin upsert to users/$uid failed: ${err.message}")
            }
            runCatching {
                db.collection("admins").document(uid)
                    .set(adminAllowlistDoc, com.google.firebase.firestore.SetOptions.merge())
                    .await()
            }.onFailure { err ->
                Log.w("SmartAuthDiag", "Admin upsert to admins/$uid failed: ${err.message}")
            }
            return AuthenticatedPhoneSession(
                uid = uid,
                firstName = "Smart Student",
                lastName = "Admin",
                fullName = "Smart Student Admin",
                phoneNumber = ADMIN_PHONE_E164,
                grade = GradeLevel.GRADE_12,
                stream = AcademicStream.NATURAL_SCIENCE,
                gender = Gender.MALE,
                schoolName = "Smart Student Headquarters",
                isAdmin = true,
                paymentStatus = PaymentStatus.APPROVED,
                email = adminEmail,
                subscriptionPackage = SubscriptionPackage.PREMIUM,
            )
        }

        val hintEmail = fallbackAuthEmail.trim().lowercase()
        val candidateEmails = buildList {
            add(syntheticPhoneEmail(phoneNumber))
            if (hintEmail.contains('@')) add(hintEmail)
        }.distinct()

        var lastAuthErr: Exception? = null
        for (candidate in candidateEmails) {
            try {
                val authRes = auth.signInWithEmailAndPassword(candidate, password).await()
                val user = authRes.user ?: error("Authentication did not return a Firebase user.")
                runCatching { user.getIdToken(true).await() }
                val visibleEmail = if (candidate.endsWith("@phone.smartstudent.app")) "" else candidate
                return loadOrCreateProfileSession(
                    uid = user.uid,
                    fallbackEmail = visibleEmail,
                    fallbackName = user.displayName.orEmpty(),
                    fallbackPhone = phoneNumber,
                )
            } catch (err: FirebaseAuthInvalidUserException) {
                lastAuthErr = err
            } catch (err: FirebaseAuthInvalidCredentialsException) {
                lastAuthErr = err
            }
        }
        throw lastAuthErr ?: IllegalArgumentException("Invalid phone number or password.")
    }

    companion object {
        const val ADMIN_PHONE_E164 = "+251906229717"
        const val ADMIN_PASSWORD = "admin@student"
    }

    private suspend fun loadOrCreateProfileSession(
        uid: String,
        fallbackEmail: String,
        fallbackName: String,
        fallbackPhone: String,
    ): AuthenticatedPhoneSession {
        val snap = runCatching {
            db.collection("users").document(uid).get().await()
        }.getOrNull()

        if (snap != null && snap.exists()) {
            val grade = GradeLevel.fromNumber((snap.getLong("grade") ?: 12L).toInt())
            val rawStream = snap.getString("stream").orEmpty()
            val stream = runCatching { AcademicStream.valueOf(rawStream) }
                .getOrDefault(AcademicStream.availableFor(grade).first())
                .let { AcademicStream.effectiveFor(grade, it) }
            val gender = runCatching { Gender.valueOf(snap.getString("gender").orEmpty()) }
                .getOrDefault(Gender.MALE)
            val paymentStatus = runCatching { PaymentStatus.valueOf(snap.getString("paymentStatus").orEmpty()) }
                .getOrDefault(PaymentStatus.NONE)
            val subscriptionPackage = runCatching { SubscriptionPackage.valueOf(snap.getString("subscriptionPackage").orEmpty()) }
                .getOrDefault(SubscriptionPackage.BASIC)
            val first = snap.getString("firstName").orEmpty().ifBlank {
                fallbackName.substringBefore(" ").ifBlank { "Student" }
            }
            val last = snap.getString("lastName").orEmpty().ifBlank {
                fallbackName.substringAfter(" ", "")
            }
            val full = snap.getString("name").orEmpty().ifBlank { "$first $last".trim() }
            val role = snap.getString("role").orEmpty()
            return AuthenticatedPhoneSession(
                uid = uid,
                firstName = first,
                lastName = last,
                fullName = full,
                phoneNumber = snap.getString("phoneNumber").orEmpty().ifBlank { fallbackPhone },
                grade = grade,
                stream = stream,
                gender = gender,
                schoolName = snap.getString("schoolName").orEmpty(),
                isAdmin = role.equals("admin", ignoreCase = true),
                paymentStatus = paymentStatus,
                email = snap.getString("email").orEmpty().ifBlank { fallbackEmail },
                subscriptionPackage = subscriptionPackage,
            )
        }

        val first = fallbackName.substringBefore(" ").ifBlank { "Student" }
        val last = fallbackName.substringAfter(" ", "")
        return AuthenticatedPhoneSession(
            uid = uid,
            firstName = first,
            lastName = last,
            fullName = fallbackName.ifBlank { first },
            phoneNumber = fallbackPhone,
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "",
            isAdmin = false,
            paymentStatus = PaymentStatus.NONE,
            email = fallbackEmail,
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
    }

    private fun syntheticPhoneEmail(phoneNumber: String): String {
        val digits = phoneNumber.filter { it.isDigit() }
        return "${digits}@phone.smartstudent.app"
    }

    @Suppress("UNCHECKED_CAST")
    private suspend fun signInWithCustomTokenPayload(rawData: Any?): AuthenticatedPhoneSession {
        val map = rawData as? Map<String, Any?>
            ?: error("Unexpected authentication response from server.")
        val customToken = map["customToken"] as? String
            ?: error("Authentication token missing from server response.")
        val userMap = map["user"] as? Map<String, Any?> ?: emptyMap()

        val authRes = auth.signInWithCustomToken(customToken).await()
        runCatching { authRes.user?.getIdToken(true)?.await() }
        val uid = (userMap["uid"] as? String)
            ?: auth.currentUser?.uid
            ?: error("Authenticated user ID missing.")

        val gradeNum = (userMap["grade"] as? Number)?.toInt() ?: 12
        val grade = GradeLevel.fromNumber(gradeNum)
        val rawStream = userMap["stream"] as? String ?: ""
        val parsedStream = runCatching { AcademicStream.valueOf(rawStream) }
            .getOrDefault(AcademicStream.availableFor(grade).first())
        val effectiveStream = AcademicStream.effectiveFor(grade, parsedStream)
        val rawGender = userMap["gender"] as? String ?: "MALE"
        val parsedGender = runCatching { Gender.valueOf(rawGender) }.getOrDefault(Gender.MALE)
        val rawRole = userMap["role"] as? String ?: "student"
        val rawPayStatus = userMap["paymentStatus"] as? String ?: "NONE"
        val paymentStatus = runCatching { PaymentStatus.valueOf(rawPayStatus) }.getOrDefault(PaymentStatus.NONE)
        val subscriptionPackage = runCatching { SubscriptionPackage.valueOf(userMap["subscriptionPackage"] as? String ?: "BASIC") }
            .getOrDefault(SubscriptionPackage.BASIC)

        return AuthenticatedPhoneSession(
            uid = uid,
            firstName = (userMap["firstName"] as? String).orEmpty(),
            lastName = (userMap["lastName"] as? String).orEmpty(),
            fullName = (userMap["fullName"] as? String).orEmpty()
                .ifBlank { (userMap["name"] as? String).orEmpty() },
            phoneNumber = (userMap["phoneNumber"] as? String).orEmpty(),
            grade = grade,
            stream = effectiveStream,
            gender = parsedGender,
            schoolName = (userMap["schoolName"] as? String).orEmpty(),
            isAdmin = rawRole.equals("admin", ignoreCase = true),
            paymentStatus = paymentStatus,
            email = (userMap["email"] as? String).orEmpty(),
            subscriptionPackage = subscriptionPackage,
        )
    }

    private fun mapFriendlyError(err: Throwable): Throwable {
        if (err is FirebaseNetworkException) {
            return IllegalStateException("Network connection unavailable. Check your internet and try again.", err)
        }
        if (err is FirebaseAuthInvalidCredentialsException || err is FirebaseAuthInvalidUserException) {
            return IllegalArgumentException("Invalid phone number, email, or password.", err)
        }
        val fn = err as? FirebaseFunctionsException ?: return err
        val msg = when (fn.code) {
            FirebaseFunctionsException.Code.ALREADY_EXISTS ->
                fn.message?.takeIf { it.isNotBlank() } ?: "An account with this phone number already exists."
            FirebaseFunctionsException.Code.UNAUTHENTICATED ->
                fn.message?.takeIf { it.isNotBlank() } ?: "Invalid phone number or password."
            FirebaseFunctionsException.Code.INVALID_ARGUMENT ->
                fn.message?.takeIf { it.isNotBlank() } ?: "Please check all required fields."
            FirebaseFunctionsException.Code.PERMISSION_DENIED ->
                "Access denied. Please sign in with your registered account."
            FirebaseFunctionsException.Code.FAILED_PRECONDITION ->
                fn.message?.takeIf { it.isNotBlank() } ?: "Verification required before completing this action."
            FirebaseFunctionsException.Code.UNAVAILABLE, FirebaseFunctionsException.Code.DEADLINE_EXCEEDED ->
                "Authentication server unavailable. Check your internet connection."
            else -> fn.message ?: "Authentication request failed."
        }
        return IllegalStateException(msg, err)
    }
}
