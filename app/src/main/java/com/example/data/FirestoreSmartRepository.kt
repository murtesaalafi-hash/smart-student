package com.example.data

import android.content.Context
import android.util.Log
import androidx.annotation.Keep
import com.example.R
import com.example.ai.EnglishLessonEntry
import com.example.ai.GeneralKnowledgeEntry
import com.example.model.*
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.PersistentCacheSettings
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.WriteBatch
import com.google.firebase.firestore.firestoreSettings
import kotlinx.coroutines.tasks.await
import org.json.JSONObject

@Keep
@IgnoreExtraProperties
data class FirestoreUserSnapshot(
    val uid: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val name: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val grade: Int = 12,
    val stream: String = "NATURAL_SCIENCE",
    val gender: String = "MALE",
    val schoolName: String = "High School",
    val role: String = "student",
    val paymentStatus: String = "NONE",
    val subscriptionPackage: String = "BASIC",
    val isVerified: Boolean = true,
    val referralCode: String = "",
    val referredByCode: String = "",
    val referredByName: String = "",
    val basicUnlockedByReferrals: Boolean = false,
)

@Keep
data class FirestoreAnnouncement(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val isActive: Boolean = true,
    val createdBy: String = "",
    val updatedAtMillis: Long = System.currentTimeMillis(),
)

@Keep
@IgnoreExtraProperties
data class FirestoreUserProgressSnapshot(
    val userId: String = "",
    val completedLessonKeys: List<String> = emptyList(),
    val readNoteKeys: List<String> = emptyList(),
    val bookmarkedNoteKeys: List<String> = emptyList(),
    val knownFlashcardKeys: List<String> = emptyList(),
    val revisionFlashcardKeys: List<String> = emptyList(),
    val completedVideoKeys: List<String> = emptyList(),
    val favoriteCourseIds: List<String> = emptyList(),
    val enrolledCourseIds: List<String> = emptyList(),
    val dayStreak: Int = 0,
    val selectedLanguage: String = AppLanguage.ENGLISH.code,
    val themeMode: String = AppThemeMode.LIGHT.name,
    val studyTasks: List<StudyTask> = emptyList(),
    val updatedAtMillis: Long = 0L,
)

enum class FirestoreOpType { GET, LIST, WRITE, DELETE }

enum class FirestoreFailureKind {
    UNAUTHENTICATED,
    AUTHORIZATION_DENIED,
    OFFLINE,
    INVALID_DATA,
    NOT_FOUND,
    UNKNOWN,
}

class FirestoreSyncException(
    val kind: FirestoreFailureKind,
    val path: String,
    val operation: FirestoreOpType,
    override val message: String,
    cause: Throwable? = null,
) : IllegalStateException(message, cause) {
    val isRetryable: Boolean
        get() = kind == FirestoreFailureKind.OFFLINE || kind == FirestoreFailureKind.UNKNOWN
}

interface SmartFirestoreGateway {
    val isRealFirebaseBackend: Boolean get() = false
    fun observeUserProfile(uid: String, onUpdate: (FirestoreUserSnapshot?) -> Unit): ListenerRegistration?
    fun observePaymentSettings(onUpdate: (PaymentSettings) -> Unit): ListenerRegistration?
    fun observeCatalogMeta(onUpdate: (CatalogMeta) -> Unit): ListenerRegistration? = null
    fun observeAppControls(onUpdate: (AppControlSettings) -> Unit): ListenerRegistration? = null
    fun observeReferralSettings(onUpdate: (ReferralSettings) -> Unit): ListenerRegistration? = null
    fun observeAnnouncements(isAdmin: Boolean = false, onUpdate: (List<FirestoreAnnouncement>) -> Unit): ListenerRegistration? = null
    fun observeStudentNotifications(uid: String, onUpdate: (List<NotificationItem>) -> Unit): ListenerRegistration? = null
    fun observeStudentPaymentRequests(uid: String, onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration?
    fun observeAdminPaymentRequests(onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration?
    fun observeAllUsersForAdmin(onUpdate: (List<FirestoreUserSnapshot>) -> Unit): ListenerRegistration? = null
    fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration?
    fun observeCustomCoursesForAdmin(onUpdate: (List<Course>) -> Unit): ListenerRegistration? = observeCustomCourses(onUpdate)
    fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration?
    fun observeTextbooks(onUpdate: (List<TextbookItem>) -> Unit): ListenerRegistration? = null
    fun observeAiKnowledge(
        onUpdate: (Pair<List<GeneralKnowledgeEntry>, List<EnglishLessonEntry>>) -> Unit,
    ): ListenerRegistration? = null
    fun observeAdditionalKnowledge(
        onUpdate: (List<AdditionalKnowledgeItem>) -> Unit,
    ): ListenerRegistration? = null
    fun observeUserProgress(
        uid: String,
        onUpdate: (FirestoreUserProgressSnapshot?) -> Unit,
    ): ListenerRegistration? = null
    fun observeExamResults(uid: String, isAdmin: Boolean = false, onUpdate: (List<ExamResultRecord>) -> Unit): ListenerRegistration? = null
    fun observeReferrals(uid: String, isAdmin: Boolean = false, onUpdate: (List<ReferralRecord>) -> Unit): ListenerRegistration? = null

    suspend fun fetchCourseChunks(courseId: String): Result<List<CourseContentChunk>> = Result.success(emptyList())
    suspend fun fetchExamChunks(examId: String): Result<List<ExamQuestionChunk>> = Result.success(emptyList())
    suspend fun fetchTextbookBook(bookSlug: String): Result<TextbookBookData?> = Result.success(null)

    suspend fun fetchAllCourseChunksForSync(): Result<Map<String, List<CourseContentChunk>>> = Result.success(emptyMap())
    suspend fun fetchAllExamChunksForSync(): Result<Map<String, List<ExamQuestionChunk>>> = Result.success(emptyMap())
    suspend fun fetchAllTextbookBooksForSync(): Result<List<TextbookBookData>> = Result.success(emptyList())

    suspend fun updateStudentProfile(
        uid: String,
        firstName: String,
        lastName: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String? = null,
    ): Result<Unit>

    suspend fun adminUpdateStudentProfile(
        studentUid: String,
        firstName: String,
        lastName: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String = "",
        phoneNumber: String = "",
        paymentStatus: PaymentStatus? = null,
        subscriptionPackage: SubscriptionPackage? = null,
        basicUnlockedByReferrals: Boolean? = null,
    ): Result<Unit> = Result.success(Unit)

    suspend fun submitPaymentRequest(
        uid: String,
        studentName: String,
        phoneNumber: String,
        method: PaymentMethod,
        amountBirr: Int,
        transactionRef: String,
        screenshotBase64: String = "",
        screenshotFileName: String = "",
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    ): Result<PaymentRequestRecord>

    suspend fun submitPaymentRequestWithDetails(
        uid: String,
        studentName: String,
        phoneNumber: String,
        method: PaymentMethod,
        amountBirr: Int,
        transactionRef: String,
        screenshotBase64: String = "",
        screenshotFileName: String = "",
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
        bankName: String = "",
        bankAccountNumber: String = "",
    ): Result<PaymentRequestRecord> = submitPaymentRequest(
        uid = uid,
        studentName = studentName,
        phoneNumber = phoneNumber,
        method = method,
        amountBirr = amountBirr,
        transactionRef = transactionRef,
        screenshotBase64 = screenshotBase64,
        screenshotFileName = screenshotFileName,
        subscriptionPackage = subscriptionPackage,
    )

    suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit>
    suspend fun saveAppControlSettings(settings: AppControlSettings): Result<Unit> = Result.success(Unit)
    suspend fun saveReferralSettings(settings: ReferralSettings): Result<Unit> = Result.success(Unit)
    suspend fun saveCatalogMeta(meta: CatalogMeta): Result<Unit> = Result.success(Unit)
    suspend fun saveAnnouncement(announcement: FirestoreAnnouncement): Result<Unit> = Result.success(Unit)
    suspend fun deleteAnnouncement(announcementId: String): Result<Unit> = Result.success(Unit)
    suspend fun saveNotification(userId: String, notification: NotificationItem, source: String = "student"): Result<Unit> = Result.success(Unit)
    suspend fun markNotificationRead(notificationId: String): Result<Unit> = Result.success(Unit)
    suspend fun saveExamResult(userId: String, record: ExamResultRecord): Result<Unit> = Result.success(Unit)
    suspend fun saveReferralRecord(record: ReferralRecord): Result<Unit> = Result.success(Unit)
    suspend fun updateReferralApproval(
        referralId: String,
        isApprovedAndPaid: Boolean,
        paidAmountBirr: Int,
        commissionPercent: Int,
        commissionBirr: Int,
    ): Result<Unit> = Result.success(Unit)

    suspend fun reviewPaymentRequest(
        requestId: String,
        studentUid: String,
        approve: Boolean,
        reviewerUid: String,
        subscriptionPackage: SubscriptionPackage? = null,
    ): Result<Unit>

    suspend fun approveStudentDirect(
        studentUid: String,
        approve: Boolean,
        reviewerUid: String,
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    ): Result<Unit> = Result.success(Unit)

    suspend fun saveCustomCourse(course: Course): Result<Unit>
    suspend fun deleteCustomCourse(courseId: String): Result<Unit>
    suspend fun saveCustomExam(exam: ExamItem): Result<Unit>
    suspend fun deleteCustomExam(examId: String): Result<Unit>
    suspend fun saveTextbook(book: TextbookItem): Result<Unit> = Result.success(Unit)
    suspend fun deleteTextbook(bookId: String): Result<Unit> = Result.success(Unit)
    suspend fun saveUserProgress(snapshot: FirestoreUserProgressSnapshot): Result<Unit> = Result.success(Unit)
    suspend fun saveAdditionalKnowledge(item: AdditionalKnowledgeItem): Result<Unit> = Result.success(Unit)
    suspend fun deleteAdditionalKnowledge(itemId: String): Result<Unit> = Result.success(Unit)
}

class FirestoreSmartRepository(
    context: Context,
) : SmartFirestoreGateway {

    override val isRealFirebaseBackend: Boolean = true

    private val appContext: Context = context.applicationContext ?: context
    private val auth by lazy { Firebase.auth }
    private val noOpRegistration = ListenerRegistration {}
    private val validIdRegex = Regex("^[a-zA-Z0-9_\\-.]+$")

    private val db: FirebaseFirestore by lazy {
        val dbId = appContext.getString(R.string.firestore_database_id)
        val instance = if (dbId.isNotBlank() && dbId != "(default)") {
            FirebaseFirestore.getInstance(dbId)
        } else {
            FirebaseFirestore.getInstance()
        }
        runCatching {
            instance.firestoreSettings = firestoreSettings {
                setLocalCacheSettings(
                    PersistentCacheSettings.newBuilder()
                        .setSizeBytes(100L * 1024L * 1024L)
                        .build(),
                )
            }
        }
        instance
    }

    private fun sanitizeDocId(rawId: String, fallbackPrefix: String): String {
        val cleaned = rawId.trim()
            .replace(Regex("[^a-zA-Z0-9_\\-.]"), "_")
            .trim('_')
            .take(128)
        return if (cleaned.isNotEmpty() && validIdRegex.matches(cleaned)) {
            cleaned
        } else {
            "${fallbackPrefix}_${System.currentTimeMillis()}"
        }
    }

    private fun classifyFirestoreError(
        error: Throwable?,
        operation: FirestoreOpType,
        path: String,
    ): FirestoreSyncException {
        if (error is FirestoreSyncException) return error
        val rawMsg = error?.message ?: "Unknown Firestore error"
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        val code = (error as? FirebaseFirestoreException)?.code
        val payload = JSONObject().apply {
            put("error", rawMsg)
            put("code", code?.name ?: "")
            put("operationType", operation.name.lowercase())
            put("path", path)
            put(
                "authInfo",
                JSONObject().apply {
                    put("signedIn", currentUser != null)
                    put("userId", currentUser?.uid ?: "")
                    put("email", currentUser?.email ?: "")
                    put("phoneNumber", currentUser?.phoneNumber ?: "")
                },
            )
        }.toString()
        Log.e("SmartFirestoreRepo", "Firestore Error: $payload", error)

        return when {
            code == FirebaseFirestoreException.Code.UNAUTHENTICATED ||
                currentUser == null && (code == FirebaseFirestoreException.Code.PERMISSION_DENIED || rawMsg.contains("PERMISSION_DENIED", ignoreCase = true)) -> {
                FirestoreSyncException(
                    kind = FirestoreFailureKind.UNAUTHENTICATED,
                    path = path,
                    operation = operation,
                    message = "Your session is not signed in to Firebase. Sign in with your account to sync $path.",
                    cause = error,
                )
            }
            code == FirebaseFirestoreException.Code.PERMISSION_DENIED ||
                rawMsg.contains("PERMISSION_DENIED", ignoreCase = true) -> {
                val uidHint = currentUser?.uid?.takeIf { it.isNotBlank() }?.let { " (UID: $it)" }.orEmpty()
                val adminHint = if (path.startsWith("app_config/") || path.startsWith("admins/")) {
                    " Deploy updated firestore.rules and run backend/scripts/grant_admin_role.mjs for this account."
                } else {
                    ""
                }
                FirestoreSyncException(
                    kind = FirestoreFailureKind.AUTHORIZATION_DENIED,
                    path = path,
                    operation = operation,
                    message = "Firestore permission denied for $path$uidHint. Your signed-in account does not have permission for this action.$adminHint",
                    cause = error,
                )
            }
            code == FirebaseFirestoreException.Code.UNAVAILABLE ||
                code == FirebaseFirestoreException.Code.DEADLINE_EXCEEDED ||
                rawMsg.contains("UNAVAILABLE", ignoreCase = true) -> {
                FirestoreSyncException(
                    kind = FirestoreFailureKind.OFFLINE,
                    path = path,
                    operation = operation,
                    message = "Cloud sync unavailable offline. Saved locally and queued to retry when online.",
                    cause = error,
                )
            }
            code == FirebaseFirestoreException.Code.INVALID_ARGUMENT ||
                code == FirebaseFirestoreException.Code.FAILED_PRECONDITION -> {
                FirestoreSyncException(
                    kind = FirestoreFailureKind.INVALID_DATA,
                    path = path,
                    operation = operation,
                    message = "Cloud sync rejected invalid data at $path: ${error?.localizedMessage ?: rawMsg}",
                    cause = error,
                )
            }
            code == FirebaseFirestoreException.Code.NOT_FOUND -> {
                FirestoreSyncException(
                    kind = FirestoreFailureKind.NOT_FOUND,
                    path = path,
                    operation = operation,
                    message = "Requested cloud document not found at $path.",
                    cause = error,
                )
            }
            else -> {
                FirestoreSyncException(
                    kind = FirestoreFailureKind.UNKNOWN,
                    path = path,
                    operation = operation,
                    message = error?.localizedMessage?.takeIf { it.isNotBlank() } ?: rawMsg,
                    cause = error,
                )
            }
        }
    }

    private fun handleFirestoreError(
        error: Throwable?,
        operation: FirestoreOpType,
        path: String?,
    ): String = classifyFirestoreError(error, operation, path.orEmpty()).message

    /**
     * Executes a Firestore operation with automatic single-retry after refreshing an expired or stale ID token.
     * Distinguishes UNAUTHENTICATED (no session / expired token) from AUTHORIZATION_DENIED (Firestore rule rejection).
     */
    private suspend fun <T> executeWithTokenRefresh(
        operation: FirestoreOpType,
        path: String,
        requireAuth: Boolean = true,
        block: suspend () -> T,
    ): Result<T> {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        if (requireAuth && currentUser == null) {
            return Result.failure(
                FirestoreSyncException(
                    kind = FirestoreFailureKind.UNAUTHENTICATED,
                    path = path,
                    operation = operation,
                    message = "Not signed in to Firebase. Sign in with your account to sync $path.",
                ),
            )
        }
        return try {
            Result.success(block())
        } catch (firstErr: Throwable) {
            val code = (firstErr as? FirebaseFirestoreException)?.code
            val shouldRefreshAndRetry = currentUser != null && (
                code == FirebaseFirestoreException.Code.UNAUTHENTICATED ||
                    code == FirebaseFirestoreException.Code.PERMISSION_DENIED
                )
            if (!shouldRefreshAndRetry) {
                return Result.failure(classifyFirestoreError(firstErr, operation, path))
            }
            val refreshed = runCatching { currentUser.getIdToken(true).await() }.isSuccess
            if (!refreshed) {
                return Result.failure(
                    FirestoreSyncException(
                        kind = FirestoreFailureKind.UNAUTHENTICATED,
                        path = path,
                        operation = operation,
                        message = "Failed to refresh your authentication token. Please sign in again.",
                        cause = firstErr,
                    ),
                )
            }
            try {
                Result.success(block())
            } catch (retryErr: Throwable) {
                Result.failure(classifyFirestoreError(retryErr, operation, path))
            }
        }
    }

    private suspend fun commitOperationsInChunks(
        operations: List<(WriteBatch) -> Unit>,
        maxOpsPerBatch: Int = 400,
    ) {
        if (operations.isEmpty()) return
        operations.chunked(maxOpsPerBatch.coerceIn(1, 450)).forEach { slice ->
            val batch = db.batch()
            slice.forEach { applyOp -> applyOp(batch) }
            batch.commit().await()
        }
    }

    private fun isExpectedOfflineError(error: FirebaseFirestoreException): Boolean =
        error.code == FirebaseFirestoreException.Code.UNAVAILABLE ||
            error.code == FirebaseFirestoreException.Code.DEADLINE_EXCEEDED

    override fun observeUserProfile(
        uid: String,
        onUpdate: (FirestoreUserSnapshot?) -> Unit,
    ): ListenerRegistration {
        val currentUid = runCatching { auth.currentUser?.uid }.getOrNull()
        if (uid.isBlank() || currentUid.isNullOrBlank()) {
            return noOpRegistration
        }
        val docRef = db.collection("users").document(uid)
        return docRef.addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, "users/$uid")
                }
                return@addSnapshotListener
            }
            if (snapshot == null || !snapshot.exists()) {
                onUpdate(null)
                return@addSnapshotListener
            }
            onUpdate(mapUserSnapshot(uid, snapshot))
        }
    }

    override fun observeAllUsersForAdmin(
        onUpdate: (List<FirestoreUserSnapshot>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        if (currentUser == null) {
            return noOpRegistration
        }
        return db.collection("users")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "users(admin)")
                    }
                    return@addSnapshotListener
                }
                val list = snapshots?.documents?.map { doc ->
                    mapUserSnapshot(doc.id, doc)
                } ?: emptyList()
                onUpdate(list)
            }
    }

    private fun mapUserSnapshot(
        fallbackUid: String,
        snapshot: DocumentSnapshot,
    ): FirestoreUserSnapshot {
        val resolvedUid = snapshot.getString("uid")?.takeIf { it.isNotBlank() } ?: fallbackUid
        return FirestoreUserSnapshot(
            uid = resolvedUid,
            firstName = snapshot.getString("firstName") ?: "",
            lastName = snapshot.getString("lastName") ?: "",
            name = snapshot.getString("name") ?: "",
            email = snapshot.getString("email") ?: "",
            phoneNumber = snapshot.getString("phoneNumber") ?: "",
            grade = ((snapshot.get("grade") as? Number)?.toInt() ?: 12),
            stream = snapshot.getString("stream") ?: "NATURAL_SCIENCE",
            gender = snapshot.getString("gender") ?: "MALE",
            schoolName = snapshot.getString("schoolName") ?: "High School",
            role = snapshot.getString("role") ?: "student",
            paymentStatus = snapshot.getString("paymentStatus") ?: "NONE",
            subscriptionPackage = snapshot.getString("subscriptionPackage") ?: "BASIC",
            isVerified = snapshot.getBoolean("isVerified") ?: true,
            referralCode = snapshot.getString("referralCode") ?: "",
            referredByCode = snapshot.getString("referredByCode") ?: "",
            referredByName = snapshot.getString("referredByName") ?: "",
            basicUnlockedByReferrals = snapshot.getBoolean("basicUnlockedByReferrals") ?: false,
        )
    }

    override fun observePaymentSettings(
        onUpdate: (PaymentSettings) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val path = "app_config/payment_settings"
        return db.document(path).addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, path)
                }
                return@addSnapshotListener
            }
            if (snapshot == null || !snapshot.exists()) {
                onUpdate(PaymentSettings())
                return@addSnapshotListener
            }
            val rawSubjMap = snapshot.get("subjectPaymentEnabled") as? Map<*, *>
            val subjMap = rawSubjMap?.entries
                ?.mapNotNull { (k, v) ->
                    val key = k as? String ?: return@mapNotNull null
                    val enabled = v as? Boolean ?: return@mapNotNull null
                    key to enabled
                }?.toMap().orEmpty()
            val rawEntranceMap = snapshot.get("entranceExamSubjectYearPaymentEnabled") as? Map<*, *>
            val entranceExamMap = rawEntranceMap?.entries
                ?.mapNotNull { (k, v) ->
                    val key = k as? String ?: return@mapNotNull null
                    val enabled = v as? Boolean ?: return@mapNotNull null
                    key to enabled
                }?.toMap().orEmpty()
            val rawBanks = snapshot.get("bankAccounts") as? List<*>
            val bankAccountsList = rawBanks?.mapNotNull { entry ->
                val bm = entry as? Map<*, *> ?: return@mapNotNull null
                val bankName = (bm["bankName"] as? String)?.trim().orEmpty()
                val accountNumber = (bm["accountNumber"] as? String)?.trim().orEmpty()
                if (bankName.isBlank() || accountNumber.isBlank()) return@mapNotNull null
                BankPaymentAccount(
                    id = (bm["id"] as? String)?.takeIf { it.isNotBlank() } ?: "bank_${bankName.lowercase().hashCode()}",
                    bankName = bankName,
                    accountNumber = accountNumber,
                    accountHolderName = (bm["accountHolderName"] as? String)?.trim().orEmpty(),
                    isEnabled = bm["isEnabled"] as? Boolean ?: true,
                )
            }.orEmpty()
            onUpdate(
                PaymentSettings(
                    paymentEnabled = snapshot.getBoolean("paymentEnabled") ?: false,
                    amountBirr = (snapshot.getLong("amountBirr") ?: 300L).toInt(),
                    ebirrEnabled = snapshot.getBoolean("ebirrEnabled") ?: true,
                    ebirrAccount = snapshot.getString("ebirrAccount") ?: "+251 91 000 0001",
                    telebirrEnabled = snapshot.getBoolean("telebirrEnabled") ?: true,
                    telebirrAccount = snapshot.getString("telebirrAccount") ?: "+251 91 000 0002",
                    bankAccounts = bankAccountsList,
                    subjectPaymentEnabled = subjMap,
                    entranceExamSubjectYearPaymentEnabled = entranceExamMap,
                ),
            )
        }
    }

    override fun observeCatalogMeta(
        onUpdate: (CatalogMeta) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val path = "app_config/catalog_meta"
        return db.document(path).addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, path)
                }
                return@addSnapshotListener
            }
            val data = snapshot?.data ?: return@addSnapshotListener
            onUpdate(CurriculumMapper.catalogMetaFromMap(data))
        }
    }

    override fun observeAppControls(
        onUpdate: (AppControlSettings) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val path = "app_config/app_controls"
        return db.document(path).addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, path)
                }
                return@addSnapshotListener
            }
            if (snapshot == null || !snapshot.exists()) return@addSnapshotListener
            val defaults = AppControlSettings()
            onUpdate(
                AppControlSettings(
                    paymentsEnabled = snapshot.getBoolean("paymentsEnabled") ?: defaults.paymentsEnabled,
                    registrationEnabled = snapshot.getBoolean("registrationEnabled") ?: defaults.registrationEnabled,
                    freePreviewEnabled = snapshot.getBoolean("freePreviewEnabled") ?: defaults.freePreviewEnabled,
                    quizzesEnabled = snapshot.getBoolean("quizzesEnabled") ?: defaults.quizzesEnabled,
                    examsEnabled = snapshot.getBoolean("examsEnabled") ?: defaults.examsEnabled,
                    textbooksEnabled = snapshot.getBoolean("textbooksEnabled") ?: defaults.textbooksEnabled,
                    notesAndFlashcardsEnabled = snapshot.getBoolean("notesAndFlashcardsEnabled") ?: defaults.notesAndFlashcardsEnabled,
                    aiAssistantEnabled = snapshot.getBoolean("aiAssistantEnabled") ?: defaults.aiAssistantEnabled,
                    studyPlannerEnabled = snapshot.getBoolean("studyPlannerEnabled") ?: defaults.studyPlannerEnabled,
                    telegramAutoJoinOnRegister = snapshot.getBoolean("telegramAutoJoinOnRegister") ?: defaults.telegramAutoJoinOnRegister,
                    showTelegramBannerOnAuth = snapshot.getBoolean("showTelegramBannerOnAuth") ?: defaults.showTelegramBannerOnAuth,
                    telegramChannelHandle = snapshot.getString("telegramChannelHandle") ?: defaults.telegramChannelHandle,
                    telegramChannelUrl = snapshot.getString("telegramChannelUrl") ?: defaults.telegramChannelUrl,
                    maintenanceBannerMessage = snapshot.getString("maintenanceBannerMessage") ?: defaults.maintenanceBannerMessage,
                ),
            )
        }
    }

    override fun observeReferralSettings(
        onUpdate: (ReferralSettings) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val path = "app_config/referral_settings"
        return db.document(path).addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, path)
                }
                return@addSnapshotListener
            }
            if (snapshot == null || !snapshot.exists()) return@addSnapshotListener
            val defaults = ReferralSettings()
            onUpdate(
                ReferralSettings(
                    enabled = snapshot.getBoolean("enabled") ?: defaults.enabled,
                    commissionPercent = (snapshot.getLong("commissionPercent") ?: defaults.commissionPercent.toLong()).toInt(),
                    durationDays = (snapshot.getLong("durationDays") ?: defaults.durationDays.toLong()).toInt(),
                    startsAtMillis = (snapshot.getLong("startsAtMillis") ?: defaults.startsAtMillis),
                    expiresAtMillis = (snapshot.getLong("expiresAtMillis") ?: defaults.expiresAtMillis),
                    rewardPaidInvitesTarget = (snapshot.getLong("rewardPaidInvitesTarget") ?: defaults.rewardPaidInvitesTarget.toLong()).toInt(),
                ),
            )
        }
    }

    override fun observeAnnouncements(
        isAdmin: Boolean,
        onUpdate: (List<FirestoreAnnouncement>) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val query = if (isAdmin) {
            db.collection("announcements")
        } else {
            db.collection("announcements").whereEqualTo("isActive", true)
        }
        return query.addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "announcements")
                }
                return@addSnapshotListener
            }
            val list = snapshots?.documents?.map { doc ->
                FirestoreAnnouncement(
                    id = doc.id,
                    title = doc.getString("title") ?: "",
                    message = doc.getString("message") ?: "",
                    isActive = doc.getBoolean("isActive") ?: true,
                    createdBy = doc.getString("createdBy") ?: "",
                    updatedAtMillis = doc.getLong("updatedAtMillis") ?: 0L,
                )
            }?.sortedByDescending { it.updatedAtMillis }.orEmpty()
            onUpdate(list)
        }
    }

    override fun observeStudentNotifications(
        uid: String,
        onUpdate: (List<NotificationItem>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        val effectiveUid = currentUser?.uid?.takeIf { it.isNotBlank() } ?: uid
        if (effectiveUid.isBlank() || currentUser == null) {
            return noOpRegistration
        }
        var ownItems: List<NotificationItem> = emptyList()
        var broadcastItems: List<NotificationItem> = emptyList()
        fun emitMerged() {
            val merged = (ownItems + broadcastItems)
                .distinctBy { it.id }
                .sortedByDescending { it.id }
            onUpdate(merged)
        }
        val ownReg = db.collection("notifications")
            .whereEqualTo("userId", effectiveUid)
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "notifications/$effectiveUid")
                    }
                    return@addSnapshotListener
                }
                ownItems = snapshots?.documents?.map { mapNotificationDoc(it) }.orEmpty()
                emitMerged()
            }
        val broadcastReg = db.collection("notifications")
            .whereEqualTo("userId", "ALL")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "notifications/ALL")
                    }
                    return@addSnapshotListener
                }
                broadcastItems = snapshots?.documents?.map { mapNotificationDoc(it) }.orEmpty()
                emitMerged()
            }
        return ListenerRegistration {
            ownReg.remove()
            broadcastReg.remove()
        }
    }

    private fun mapNotificationDoc(doc: DocumentSnapshot): NotificationItem =
        NotificationItem(
            id = doc.id,
            title = doc.getString("title") ?: "Notification",
            message = doc.getString("message") ?: "",
            timeAgo = doc.getString("timeAgo") ?: "Just now",
            isUnread = doc.getBoolean("isUnread") ?: true,
        )

    override fun observeStudentPaymentRequests(
        uid: String,
        onUpdate: (List<PaymentRequestRecord>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        val effectiveUid = currentUser?.uid?.takeIf { it.isNotBlank() } ?: uid
        if (effectiveUid.isBlank() || currentUser == null) {
            return noOpRegistration
        }
        return db.collection("payment_requests")
            .whereEqualTo("userId", effectiveUid)
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "payment_requests")
                    }
                    return@addSnapshotListener
                }
                val list = snapshots?.documents?.mapNotNull { doc ->
                    mapPaymentRequestDocument(doc, fallbackUid = effectiveUid)
                }?.sortedByDescending { it.createdAtMillis } ?: emptyList()
                onUpdate(list)
            }
    }

    override fun observeAdminPaymentRequests(
        onUpdate: (List<PaymentRequestRecord>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        if (currentUser == null) {
            return noOpRegistration
        }
        // Sort client-side so requests with pending/missing createdAt timestamps are never excluded by orderBy().
        return db.collection("payment_requests")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "payment_requests(admin)")
                    }
                    return@addSnapshotListener
                }
                val list = snapshots?.documents?.mapNotNull { doc ->
                    mapPaymentRequestDocument(doc)
                }?.sortedByDescending { it.createdAtMillis } ?: emptyList()
                onUpdate(list)
            }
    }

    private fun mapPaymentRequestDocument(
        doc: DocumentSnapshot,
        fallbackUid: String = "",
    ): PaymentRequestRecord? {
        val id = doc.id.ifBlank { doc.getString("id") ?: return null }
        val status = runCatching {
            PaymentStatus.valueOf(doc.getString("status") ?: PaymentStatus.PENDING.name)
        }.getOrDefault(PaymentStatus.PENDING)
        val method = runCatching {
            PaymentMethod.valueOf(doc.getString("method") ?: PaymentMethod.TELEBIRR.name)
        }.getOrDefault(PaymentMethod.TELEBIRR)
        val amount = (doc.get("amountBirr") as? Number)?.toInt() ?: 300
        val pkg = runCatching {
            val rawPkg = doc.getString("subscriptionPackage")
            if (!rawPkg.isNullOrBlank()) SubscriptionPackage.valueOf(rawPkg)
            else if (amount >= SubscriptionPackage.PREMIUM.priceBirr) SubscriptionPackage.PREMIUM
            else SubscriptionPackage.BASIC
        }.getOrDefault(SubscriptionPackage.BASIC)
        val createdAtMillis = doc.getTimestamp(
            "createdAt",
            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE,
        )?.toDate()?.time
            ?: (doc.get("createdAtMillis") as? Number)?.toLong()
            ?: 0L
        return PaymentRequestRecord(
            id = id,
            userId = doc.getString("userId") ?: fallbackUid,
            studentName = doc.getString("studentName") ?: "Student",
            phoneNumber = doc.getString("phoneNumber") ?: "",
            method = method,
            amountBirr = amount,
            transactionRef = doc.getString("transactionRef") ?: "",
            status = status,
            createdAtMillis = createdAtMillis,
            screenshotBase64 = doc.getString("screenshotBase64") ?: "",
            screenshotFileName = doc.getString("screenshotFileName") ?: "",
            subscriptionPackage = pkg,
            bankName = doc.getString("bankName") ?: "",
            bankAccountNumber = doc.getString("bankAccountNumber") ?: "",
            referredByCode = doc.getString("referredByCode") ?: "",
            referredByName = doc.getString("referredByName") ?: "",
            commissionBirr = (doc.get("commissionBirr") as? Number)?.toInt() ?: 0,
        )
    }

    override fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration =
        observeCoursesInternal(isAdmin = false, onUpdate = onUpdate)

    override fun observeCustomCoursesForAdmin(onUpdate: (List<Course>) -> Unit): ListenerRegistration =
        observeCoursesInternal(isAdmin = true, onUpdate = onUpdate)

    private fun observeCoursesInternal(
        isAdmin: Boolean,
        onUpdate: (List<Course>) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        val query = if (isAdmin) {
            db.collection("courses")
        } else {
            // Matches hardened Firestore security rules so unpublished/private drafts never cause PERMISSION_DENIED.
            db.collection("courses")
                .whereEqualTo("isPublished", true)
                .whereEqualTo("isAdminPrivate", false)
        }
        return query.addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "courses")
                }
                return@addSnapshotListener
            }
            val parsed = snapshots?.documents?.mapNotNull { doc ->
                val data = doc.data ?: return@mapNotNull null
                val withId = if (data.containsKey("id")) data else data + ("id" to doc.id)
                runCatching { CurriculumMapper.assembleCourse(withId) }.getOrNull()
            }?.sortedWith(compareBy<Course>({ it.grade.number }, { it.curriculumOrder }, { it.title }))
                ?: emptyList()
            if (parsed.isNotEmpty()) {
                onUpdate(parsed)
            }
        }
    }

    override fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        return db.collection("exams").addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "exams")
                }
                return@addSnapshotListener
            }
            val parsed = snapshots?.documents?.mapNotNull { doc ->
                val data = doc.data ?: return@mapNotNull null
                val withId = if (data.containsKey("id")) data else data + ("id" to doc.id)
                runCatching { CurriculumMapper.assembleExam(withId) }.getOrNull()
            } ?: emptyList()
            if (parsed.isNotEmpty()) {
                onUpdate(parsed)
            }
        }
    }

    override fun observeTextbooks(onUpdate: (List<TextbookItem>) -> Unit): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        return db.collection("textbooks").addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "textbooks")
                }
                return@addSnapshotListener
            }
            val parsed = snapshots?.documents?.mapNotNull { doc ->
                val legacyJson = doc.getString("payloadJson")
                val map = if (!legacyJson.isNullOrBlank()) {
                    CurriculumMapper.asMap(runCatching { CurriculumMapper.parseJson(legacyJson) }.getOrNull())
                } else {
                    doc.data
                }
                map?.let { raw ->
                    val withId = if (raw.containsKey("id")) raw else raw + ("id" to doc.id)
                    runCatching { CurriculumMapper.textbookFromMap(withId) }.getOrNull()
                }
            } ?: emptyList()
            if (parsed.isNotEmpty()) {
                onUpdate(parsed)
            }
        }
    }

    override fun observeAiKnowledge(
        onUpdate: (Pair<List<GeneralKnowledgeEntry>, List<EnglishLessonEntry>>) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        return db.collection("ai_knowledge").addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "ai_knowledge")
                }
                return@addSnapshotListener
            }
            val docs = snapshots?.documents.orEmpty()
            if (docs.isEmpty()) return@addSnapshotListener
            val gk = ArrayList<GeneralKnowledgeEntry>()
            val eng = ArrayList<EnglishLessonEntry>()
            docs.forEach { doc ->
                val data = doc.data ?: return@forEach
                val withId = if (data.containsKey("id")) data else data + ("id" to doc.id)
                val kind = (withId["kind"] as? String).orEmpty()
                if (kind.equals("ADDITIONAL", ignoreCase = true)) {
                    return@forEach
                } else if (kind.equals("ENGLISH", ignoreCase = true)) {
                    CurriculumMapper.englishLessonFromMap(withId)?.let { eng.add(it) }
                } else {
                    CurriculumMapper.generalKnowledgeFromMap(withId)?.let { gk.add(it) }
                }
            }
            onUpdate(gk to eng)
        }
    }

    override fun observeAdditionalKnowledge(
        onUpdate: (List<AdditionalKnowledgeItem>) -> Unit,
    ): ListenerRegistration {
        if (runCatching { auth.currentUser }.getOrNull() == null) {
            return noOpRegistration
        }
        return db.collection("ai_knowledge")
            .whereEqualTo("kind", "ADDITIONAL")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    if (!isExpectedOfflineError(error)) {
                        handleFirestoreError(error, FirestoreOpType.LIST, "ai_knowledge(ADDITIONAL)")
                    }
                    return@addSnapshotListener
                }
                val items = snapshots?.documents?.mapNotNull { doc ->
                    runCatching { mapAdditionalKnowledgeDoc(doc) }.getOrNull()
                }?.sortedByDescending { it.updatedAtMillis }.orEmpty()
                onUpdate(items)
            }
    }

    private fun mapAdditionalKnowledgeDoc(doc: DocumentSnapshot): AdditionalKnowledgeItem? {
        val title = doc.getString("title")?.trim().orEmpty()
        val content = doc.getString("content")?.trim().orEmpty()
        if (title.isBlank() && content.isBlank()) return null
        val gradeNum = (doc.getLong("grade") ?: 12L).toInt()
        val grade = GradeLevel.fromNumber(gradeNum)
        val rawKeywords = doc.get("keywords") as? List<*>
        val keywords = rawKeywords?.mapNotNull { (it as? String)?.trim()?.takeIf(String::isNotBlank) }.orEmpty()
        val stream = doc.getString("stream")?.takeIf { it.isNotBlank() }?.let { raw ->
            runCatching { AcademicStream.valueOf(raw) }.getOrNull()
        }
        return AdditionalKnowledgeItem(
            id = doc.id,
            title = title,
            grade = grade,
            subject = doc.getString("subject").orEmpty().ifBlank { "General" },
            topic = doc.getString("topic").orEmpty(),
            content = content,
            keyPoints = doc.getString("keyPoints").orEmpty(),
            exampleOrFormula = doc.getString("exampleOrFormula").orEmpty(),
            keywords = keywords,
            sourceTypeLabel = doc.getString("sourceTypeLabel").orEmpty().ifBlank { "Additional Reference" },
            languageCode = doc.getString("languageCode").orEmpty().ifBlank { "en" },
            createdAtMillis = doc.getLong("createdAtMillis") ?: 0L,
            updatedAtMillis = doc.getLong("updatedAtMillis") ?: 0L,
            stream = stream,
        )
    }

    override fun observeUserProgress(
        uid: String,
        onUpdate: (FirestoreUserProgressSnapshot?) -> Unit,
    ): ListenerRegistration {
        val currentUid = runCatching { auth.currentUser?.uid }.getOrNull()
        if (uid.isBlank() || currentUid.isNullOrBlank()) {
            return noOpRegistration
        }
        val safeUid = sanitizeDocId(uid, "user")
        val path = "user_progress/$safeUid"
        return db.document(path).addSnapshotListener { snapshot, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.GET, path)
                }
                return@addSnapshotListener
            }
            if (snapshot == null || !snapshot.exists()) {
                onUpdate(null)
                return@addSnapshotListener
            }
            onUpdate(mapUserProgressSnapshot(safeUid, snapshot))
        }
    }

    private fun readStringList(snapshot: DocumentSnapshot, field: String): List<String> =
        (snapshot.get(field) as? List<*>)
            ?.mapNotNull { it as? String }
            .orEmpty()

    private fun mapUserProgressSnapshot(
        fallbackUid: String,
        snapshot: DocumentSnapshot,
    ): FirestoreUserProgressSnapshot {
        val rawTasks = snapshot.get("studyTasks") as? List<*>
        val parsedTasks = rawTasks?.mapNotNull { entry ->
            val map = entry as? Map<*, *> ?: return@mapNotNull null
            val id = (map["id"] as? String)?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            val title = (map["title"] as? String)?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            val priority = runCatching {
                TaskPriority.valueOf((map["priority"] as? String).orEmpty())
            }.getOrDefault(TaskPriority.MEDIUM)
            val bucket = runCatching {
                PlannerFilter.valueOf((map["filterBucket"] as? String).orEmpty())
            }.getOrDefault(PlannerFilter.TODAY)
            StudyTask(
                id = id,
                title = title,
                subject = (map["subject"] as? String).orEmpty().ifBlank { "General" },
                dueLabel = (map["dueLabel"] as? String).orEmpty().ifBlank { "Today" },
                durationMinutes = ((map["durationMinutes"] as? Number)?.toInt() ?: 30).coerceAtLeast(10),
                priority = priority,
                filterBucket = bucket,
                isCompleted = map["isCompleted"] as? Boolean ?: false,
                reminderEnabled = map["reminderEnabled"] as? Boolean ?: true,
            )
        }.orEmpty()
        return FirestoreUserProgressSnapshot(
            userId = snapshot.getString("userId")?.takeIf { it.isNotBlank() } ?: fallbackUid,
            completedLessonKeys = readStringList(snapshot, "completedLessonKeys"),
            readNoteKeys = readStringList(snapshot, "readNoteKeys"),
            bookmarkedNoteKeys = readStringList(snapshot, "bookmarkedNoteKeys"),
            knownFlashcardKeys = readStringList(snapshot, "knownFlashcardKeys"),
            revisionFlashcardKeys = readStringList(snapshot, "revisionFlashcardKeys"),
            completedVideoKeys = readStringList(snapshot, "completedVideoKeys"),
            favoriteCourseIds = readStringList(snapshot, "favoriteCourseIds"),
            enrolledCourseIds = readStringList(snapshot, "enrolledCourseIds"),
            dayStreak = (snapshot.getLong("dayStreak") ?: 0L).toInt().coerceAtLeast(0),
            selectedLanguage = snapshot.getString("selectedLanguage").orEmpty().ifBlank { AppLanguage.ENGLISH.code },
            themeMode = snapshot.getString("themeMode").orEmpty().ifBlank { AppThemeMode.LIGHT.name },
            studyTasks = parsedTasks,
            updatedAtMillis = snapshot.getLong("updatedAtMillis") ?: 0L,
        )
    }

    override fun observeExamResults(
        uid: String,
        isAdmin: Boolean,
        onUpdate: (List<ExamResultRecord>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        val effectiveUid = currentUser?.uid?.takeIf { it.isNotBlank() } ?: uid
        if (currentUser == null || (!isAdmin && effectiveUid.isBlank())) {
            return noOpRegistration
        }
        val query = if (isAdmin) {
            db.collection("exam_results")
        } else {
            db.collection("exam_results").whereEqualTo("userId", effectiveUid)
        }
        return query.addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "exam_results")
                }
                return@addSnapshotListener
            }
            val records = snapshots?.documents?.mapNotNull { doc ->
                runCatching {
                    val grade = GradeLevel.fromNumber((doc.getLong("grade") ?: 12L).toInt())
                    val type = runCatching {
                        ExamType.valueOf(doc.getString("examType") ?: ExamType.MODEL.name)
                    }.getOrDefault(ExamType.MODEL)
                    val semester = doc.getString("semester")?.let { raw ->
                        runCatching { Semester.valueOf(raw) }.getOrNull()
                    }
                    val stream = doc.getString("stream")?.let { raw ->
                        runCatching { AcademicStream.valueOf(raw) }.getOrNull()
                    }
                    val theme = runCatching {
                        SubjectTheme.valueOf(doc.getString("theme") ?: SubjectTheme.MATH.name)
                    }.getOrDefault(SubjectTheme.MATH)
                    ExamResultRecord(
                        id = doc.id,
                        examId = doc.getString("examId") ?: "",
                        subject = doc.getString("subject") ?: "General",
                        examTitle = doc.getString("examTitle") ?: "Exam",
                        examType = type,
                        grade = grade,
                        semester = semester,
                        dateLabel = doc.getString("dateLabel") ?: "Today",
                        durationText = doc.getString("durationText") ?: "",
                        timeTakenMinutes = (doc.getLong("timeTakenMinutes") ?: 0L).toInt(),
                        totalMarks = (doc.getLong("totalMarks") ?: 0L).toInt(),
                        marksObtained = (doc.getLong("marksObtained") ?: 0L).toInt(),
                        percentage = (doc.getLong("percentage") ?: 0L).toInt(),
                        correctCount = (doc.getLong("correctCount") ?: 0L).toInt(),
                        incorrectCount = (doc.getLong("incorrectCount") ?: 0L).toInt(),
                        unansweredCount = (doc.getLong("unansweredCount") ?: 0L).toInt(),
                        passed = doc.getBoolean("passed") ?: false,
                        theme = theme,
                        reviews = emptyList(),
                        examYear = doc.getLong("examYear")?.toInt(),
                        stream = stream,
                    )
                }.getOrNull()
            }.orEmpty()
            onUpdate(records)
        }
    }

    override fun observeReferrals(
        uid: String,
        isAdmin: Boolean,
        onUpdate: (List<ReferralRecord>) -> Unit,
    ): ListenerRegistration {
        val currentUser = runCatching { auth.currentUser }.getOrNull()
        val effectiveUid = currentUser?.uid?.takeIf { it.isNotBlank() } ?: uid
        if (currentUser == null || (!isAdmin && effectiveUid.isBlank())) {
            return noOpRegistration
        }
        val query = if (isAdmin) {
            db.collection("referrals")
        } else {
            db.collection("referrals").whereEqualTo("ownerAccountId", effectiveUid)
        }
        return query.addSnapshotListener { snapshots, error ->
            if (error != null) {
                if (!isExpectedOfflineError(error)) {
                    handleFirestoreError(error, FirestoreOpType.LIST, "referrals")
                }
                return@addSnapshotListener
            }
            val list = snapshots?.documents?.map { doc ->
                ReferralRecord(
                    id = doc.id,
                    referralCode = doc.getString("referralCode") ?: "",
                    ownerAccountId = doc.getString("ownerAccountId") ?: "",
                    ownerName = doc.getString("ownerName") ?: "",
                    referredAccountId = doc.getString("referredAccountId") ?: "",
                    referredName = doc.getString("referredName") ?: "",
                    referredPhone = doc.getString("referredPhone") ?: "",
                    paidAmountBirr = (doc.getLong("paidAmountBirr") ?: 0L).toInt(),
                    commissionPercent = (doc.getLong("commissionPercent") ?: 10L).toInt(),
                    commissionBirr = (doc.getLong("commissionBirr") ?: 0L).toInt(),
                    isApprovedAndPaid = doc.getBoolean("isApprovedAndPaid") ?: false,
                    createdAtLabel = doc.getString("createdAtLabel") ?: "Just now",
                    updatedAtMillis = doc.getLong("updatedAtMillis") ?: 0L,
                )
            }?.sortedByDescending { it.updatedAtMillis }.orEmpty()
            onUpdate(list)
        }
    }

    override suspend fun fetchCourseChunks(courseId: String): Result<List<CourseContentChunk>> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching emptyList()
        val snap = db.collection("course_content_chunks")
            .whereEqualTo("courseId", courseId)
            .get()
            .await()
        snap.documents.mapNotNull { doc ->
            doc.data?.let { CurriculumMapper.courseChunkFromMap(it) }
        }.sortedBy { it.chunkIndex }
    }

    override suspend fun fetchExamChunks(examId: String): Result<List<ExamQuestionChunk>> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching emptyList()
        val snap = db.collection("exam_question_chunks")
            .whereEqualTo("examId", examId)
            .get()
            .await()
        snap.documents.mapNotNull { doc ->
            doc.data?.let { CurriculumMapper.examChunkFromMap(it) }
        }.sortedBy { it.chunkIndex }
    }

    override suspend fun fetchTextbookBook(bookSlug: String): Result<TextbookBookData?> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching null
        val snap = db.collection("textbook_units")
            .whereEqualTo("bookSlug", bookSlug)
            .get()
            .await()
        val unitDocs = snap.documents.mapNotNull { it.data }
        CurriculumMapper.textbookBooksFromUnitMaps(unitDocs).firstOrNull()
    }

    override suspend fun fetchAllCourseChunksForSync(): Result<Map<String, List<CourseContentChunk>>> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching emptyMap()
        val snap = db.collection("course_content_chunks").get().await()
        snap.documents.mapNotNull { doc ->
            doc.data?.let { CurriculumMapper.courseChunkFromMap(it) }
        }.filter { it.courseId.isNotBlank() }
            .groupBy { it.courseId }
            .mapValues { (_, list) -> list.sortedBy { it.chunkIndex } }
    }

    override suspend fun fetchAllExamChunksForSync(): Result<Map<String, List<ExamQuestionChunk>>> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching emptyMap()
        val snap = db.collection("exam_question_chunks").get().await()
        snap.documents.mapNotNull { doc ->
            doc.data?.let { CurriculumMapper.examChunkFromMap(it) }
        }.filter { it.examId.isNotBlank() }
            .groupBy { it.examId }
            .mapValues { (_, list) -> list.sortedBy { it.chunkIndex } }
    }

    override suspend fun fetchAllTextbookBooksForSync(): Result<List<TextbookBookData>> = runCatching {
        if (runCatching { auth.currentUser }.getOrNull() == null) return@runCatching emptyList()
        val snap = db.collection("textbook_units").get().await()
        val unitDocs = snap.documents.mapNotNull { it.data }
        CurriculumMapper.textbookBooksFromUnitMaps(unitDocs)
    }

    override suspend fun updateStudentProfile(
        uid: String,
        firstName: String,
        lastName: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String?,
    ): Result<Unit> {
        val safeUid = sanitizeDocId(uid, "user")
        val path = "users/$safeUid"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val fullName = "$firstName $lastName".trim().ifEmpty { firstName.trim() }
            val payload = hashMapOf<String, Any>(
                "firstName" to firstName.trim().take(80),
                "lastName" to lastName.trim().take(80),
                "name" to fullName.take(160),
                "grade" to grade.number,
                "stream" to AcademicStream.effectiveFor(grade, stream).name,
                "gender" to gender.name,
                "schoolName" to schoolName.trim().ifEmpty { "High School" }.take(160),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            if (email != null) {
                payload["email"] = email.trim().lowercase().take(160)
            }
            db.collection("users").document(safeUid).update(payload).await()
        }
    }

    override suspend fun adminUpdateStudentProfile(
        studentUid: String,
        firstName: String,
        lastName: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        email: String,
        phoneNumber: String,
        paymentStatus: PaymentStatus?,
        subscriptionPackage: SubscriptionPackage?,
        basicUnlockedByReferrals: Boolean?,
    ): Result<Unit> {
        val safeUid = sanitizeDocId(studentUid, "user")
        val path = "users/$safeUid"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val fullName = "$firstName $lastName".trim().ifEmpty { firstName.trim() }.ifEmpty { "Student" }
            val userRef = db.collection("users").document(safeUid)
            val updates = hashMapOf<String, Any>(
                "firstName" to firstName.trim().take(80),
                "lastName" to lastName.trim().take(80),
                "name" to fullName.take(160),
                "grade" to grade.number,
                "stream" to AcademicStream.effectiveFor(grade, stream).name,
                "gender" to gender.name,
                "schoolName" to schoolName.trim().ifEmpty { "High School" }.take(160),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            if (email.isNotBlank()) updates["email"] = email.trim().lowercase().take(160)
            if (phoneNumber.isNotBlank()) updates["phoneNumber"] = phoneNumber.trim().take(32)
            if (paymentStatus != null) updates["paymentStatus"] = paymentStatus.name
            if (subscriptionPackage != null) updates["subscriptionPackage"] = subscriptionPackage.name
            if (basicUnlockedByReferrals != null) updates["basicUnlockedByReferrals"] = basicUnlockedByReferrals
            try {
                userRef.update(updates).await()
            } catch (err: FirebaseFirestoreException) {
                if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) {
                    val createPayload = HashMap(updates).apply {
                        put("uid", safeUid)
                        put("role", "student")
                        putIfAbsent("paymentStatus", PaymentStatus.NONE.name)
                    }
                    userRef.set(createPayload, SetOptions.merge()).await()
                } else {
                    throw err
                }
            }
        }
    }

    override suspend fun submitPaymentRequest(
        uid: String,
        studentName: String,
        phoneNumber: String,
        method: PaymentMethod,
        amountBirr: Int,
        transactionRef: String,
        screenshotBase64: String,
        screenshotFileName: String,
        subscriptionPackage: SubscriptionPackage,
    ): Result<PaymentRequestRecord> = submitPaymentRequestWithDetails(
        uid = uid,
        studentName = studentName,
        phoneNumber = phoneNumber,
        method = method,
        amountBirr = amountBirr,
        transactionRef = transactionRef,
        screenshotBase64 = screenshotBase64,
        screenshotFileName = screenshotFileName,
        subscriptionPackage = subscriptionPackage,
    )

    override suspend fun submitPaymentRequestWithDetails(
        uid: String,
        studentName: String,
        phoneNumber: String,
        method: PaymentMethod,
        amountBirr: Int,
        transactionRef: String,
        screenshotBase64: String,
        screenshotFileName: String,
        subscriptionPackage: SubscriptionPackage,
        bankName: String,
        bankAccountNumber: String,
    ): Result<PaymentRequestRecord> {
        val path = "payment_requests"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val authUid = auth.currentUser?.uid?.takeIf { it.isNotBlank() }
                ?: error("Please sign in to upload your payment receipt to admin.")
            val refDoc = db.collection("payment_requests").document()
            val now = System.currentTimeMillis()
            val cleanBase64 = screenshotBase64.trim()
            if (cleanBase64.length > 680_000) {
                error("Receipt screenshot is too large. Please select a smaller screenshot.")
            }
            val safeStudentName = studentName.trim().ifBlank { "Student" }.take(160)
            val safePhone = phoneNumber.trim().take(32)
            val safeRef = transactionRef.trim().ifBlank { "RECEIPT-${now % 100000}" }.let {
                if (it.length < 2) "REF-$it" else it
            }.take(120)
            val safeAmount = amountBirr.coerceIn(1, 100_000)
            val safeFileName = screenshotFileName.trim().take(200)
            val cleanBankName = bankName.trim().take(120)
            val cleanBankAccount = bankAccountNumber.trim().take(80)
            val payload = hashMapOf<String, Any>(
                "id" to refDoc.id,
                "userId" to authUid,
                "studentName" to safeStudentName,
                "phoneNumber" to safePhone,
                "method" to method.name,
                "amountBirr" to safeAmount,
                "transactionRef" to safeRef,
                "screenshotBase64" to cleanBase64,
                "screenshotFileName" to safeFileName,
                "subscriptionPackage" to subscriptionPackage.name,
                "bankName" to cleanBankName,
                "bankAccountNumber" to cleanBankAccount,
                "status" to PaymentStatus.PENDING.name,
                "commissionBirr" to 0,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            refDoc.set(payload).await()
            PaymentRequestRecord(
                id = refDoc.id,
                userId = authUid,
                studentName = safeStudentName,
                phoneNumber = safePhone,
                method = method,
                amountBirr = safeAmount,
                transactionRef = safeRef,
                status = PaymentStatus.PENDING,
                createdAtMillis = now,
                screenshotBase64 = cleanBase64,
                screenshotFileName = safeFileName,
                subscriptionPackage = subscriptionPackage,
                bankName = cleanBankName,
                bankAccountNumber = cleanBankAccount,
            )
        }
    }

    override suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> {
        val path = "app_config/payment_settings"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val serializedBanks = settings.bankAccounts.take(50).map { bank ->
                hashMapOf<String, Any>(
                    "id" to sanitizeDocId(bank.id, "bank"),
                    "bankName" to bank.bankName.trim().take(120),
                    "accountNumber" to bank.accountNumber.trim().take(80),
                    "accountHolderName" to bank.accountHolderName.trim().take(120),
                    "isEnabled" to bank.isEnabled,
                )
            }
            val payload = hashMapOf<String, Any>(
                "paymentEnabled" to settings.paymentEnabled,
                "amountBirr" to settings.amountBirr.coerceIn(0, 100_000),
                "ebirrEnabled" to settings.ebirrEnabled,
                "ebirrAccount" to settings.ebirrAccount.trim().take(120),
                "telebirrEnabled" to settings.telebirrEnabled,
                "telebirrAccount" to settings.telebirrAccount.trim().take(120),
                "bankAccounts" to serializedBanks,
                "subjectPaymentEnabled" to settings.subjectPaymentEnabled,
                "entranceExamSubjectYearPaymentEnabled" to settings.entranceExamSubjectYearPaymentEnabled,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.document(path).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveAppControlSettings(settings: AppControlSettings): Result<Unit> {
        val path = "app_config/app_controls"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "paymentsEnabled" to settings.paymentsEnabled,
                "registrationEnabled" to settings.registrationEnabled,
                "freePreviewEnabled" to settings.freePreviewEnabled,
                "quizzesEnabled" to settings.quizzesEnabled,
                "examsEnabled" to settings.examsEnabled,
                "textbooksEnabled" to settings.textbooksEnabled,
                "notesAndFlashcardsEnabled" to settings.notesAndFlashcardsEnabled,
                "aiAssistantEnabled" to settings.aiAssistantEnabled,
                "studyPlannerEnabled" to settings.studyPlannerEnabled,
                "telegramAutoJoinOnRegister" to settings.telegramAutoJoinOnRegister,
                "showTelegramBannerOnAuth" to settings.showTelegramBannerOnAuth,
                "telegramChannelHandle" to settings.normalizedTelegramHandle().take(120),
                "telegramChannelUrl" to settings.normalizedTelegramUrl().take(300),
                "maintenanceBannerMessage" to settings.maintenanceBannerMessage.trim().take(1000),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.document(path).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveReferralSettings(settings: ReferralSettings): Result<Unit> {
        val path = "app_config/referral_settings"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "enabled" to settings.enabled,
                "commissionPercent" to settings.commissionPercent.coerceIn(1, 50),
                "durationDays" to settings.durationDays.coerceIn(1, 365),
                "startsAtMillis" to settings.startsAtMillis,
                "expiresAtMillis" to settings.expiresAtMillis,
                "rewardPaidInvitesTarget" to settings.rewardPaidInvitesTarget.coerceIn(1, 500),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.document(path).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveCatalogMeta(meta: CatalogMeta): Result<Unit> {
        val path = "app_config/catalog_meta"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = CurriculumMapper.catalogMetaToMap(meta).toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            db.document(path).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveAnnouncement(announcement: FirestoreAnnouncement): Result<Unit> {
        val safeId = sanitizeDocId(announcement.id, "ann")
        val path = "announcements/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "id" to safeId,
                "title" to announcement.title.trim().take(200),
                "message" to announcement.message.trim().take(1500),
                "isActive" to announcement.isActive,
                "createdBy" to announcement.createdBy.ifBlank { auth.currentUser?.uid.orEmpty() },
                "updatedAtMillis" to announcement.updatedAtMillis,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.collection("announcements").document(safeId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun deleteAnnouncement(announcementId: String): Result<Unit> {
        val safeId = sanitizeDocId(announcementId, "ann")
        val path = "announcements/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.DELETE, path) {
            db.collection("announcements").document(safeId).delete().await()
        }
    }

    override suspend fun saveNotification(
        userId: String,
        notification: NotificationItem,
        source: String,
    ): Result<Unit> {
        val safeId = sanitizeDocId(notification.id, "notif")
        val path = "notifications/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "id" to safeId,
                "userId" to userId.ifBlank { auth.currentUser?.uid.orEmpty() },
                "title" to notification.title.trim().take(200),
                "message" to notification.message.trim().take(1000),
                "timeAgo" to notification.timeAgo.ifBlank { "Just now" },
                "isUnread" to notification.isUnread,
                "source" to source,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.collection("notifications").document(safeId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun markNotificationRead(notificationId: String): Result<Unit> {
        val safeId = sanitizeDocId(notificationId, "notif")
        val path = "notifications/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            db.collection("notifications").document(safeId).update(
                mapOf(
                    "isUnread" to false,
                    "readAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            ).await()
        }
    }

    override suspend fun saveExamResult(userId: String, record: ExamResultRecord): Result<Unit> {
        val safeId = sanitizeDocId(record.id, "res")
        val path = "exam_results/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val authUid = auth.currentUser?.uid?.takeIf { it.isNotBlank() } ?: userId
            val payload = hashMapOf<String, Any>(
                "id" to safeId,
                "userId" to authUid,
                "examId" to record.examId,
                "subject" to record.subject,
                "examTitle" to record.examTitle,
                "examType" to record.examType.name,
                "grade" to record.grade.number,
                "dateLabel" to record.dateLabel,
                "durationText" to record.durationText,
                "timeTakenMinutes" to record.timeTakenMinutes,
                "totalMarks" to record.totalMarks,
                "marksObtained" to record.marksObtained,
                "percentage" to record.percentage.coerceIn(0, 100),
                "correctCount" to record.correctCount,
                "incorrectCount" to record.incorrectCount,
                "unansweredCount" to record.unansweredCount,
                "passed" to record.passed,
                "theme" to record.theme.name,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            record.semester?.let { payload["semester"] = it.name }
            record.examYear?.let { payload["examYear"] = it }
            record.stream?.let { payload["stream"] = it.name }
            db.collection("exam_results").document(safeId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveReferralRecord(record: ReferralRecord): Result<Unit> {
        val safeId = sanitizeDocId(record.id, "ref")
        val path = "referrals/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "id" to safeId,
                "referralCode" to record.referralCode,
                "ownerAccountId" to record.ownerAccountId,
                "ownerName" to record.ownerName,
                "referredAccountId" to record.referredAccountId.ifBlank { auth.currentUser?.uid.orEmpty() },
                "referredName" to record.referredName,
                "referredPhone" to record.referredPhone,
                "paidAmountBirr" to record.paidAmountBirr,
                "commissionPercent" to record.commissionPercent,
                "commissionBirr" to record.commissionBirr,
                "isApprovedAndPaid" to record.isApprovedAndPaid,
                "createdAtLabel" to record.createdAtLabel,
                "updatedAtMillis" to record.updatedAtMillis,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.collection("referrals").document(safeId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun updateReferralApproval(
        referralId: String,
        isApprovedAndPaid: Boolean,
        paidAmountBirr: Int,
        commissionPercent: Int,
        commissionBirr: Int,
    ): Result<Unit> {
        val safeId = sanitizeDocId(referralId, "ref")
        val path = "referrals/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            db.collection("referrals").document(safeId).update(
                mapOf(
                    "isApprovedAndPaid" to isApprovedAndPaid,
                    "paidAmountBirr" to paidAmountBirr,
                    "commissionPercent" to commissionPercent,
                    "commissionBirr" to commissionBirr,
                    "updatedAtMillis" to System.currentTimeMillis(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                ),
            ).await()
        }
    }

    override suspend fun reviewPaymentRequest(
        requestId: String,
        studentUid: String,
        approve: Boolean,
        reviewerUid: String,
        subscriptionPackage: SubscriptionPackage?,
    ): Result<Unit> {
        val safeReqId = sanitizeDocId(requestId, "pay")
        val path = "payment_requests/$safeReqId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val newStatus = if (approve) PaymentStatus.APPROVED.name else PaymentStatus.REJECTED.name
            val reqRef = db.collection("payment_requests").document(safeReqId)
            var effectiveStudentUid = studentUid.trim()
            if (!requestId.startsWith("pay_")) {
                if (effectiveStudentUid.isBlank()) {
                    effectiveStudentUid = runCatching { reqRef.get().await().getString("userId").orEmpty() }
                        .getOrDefault("")
                        .trim()
                }
                try {
                    reqRef.update(
                        mapOf(
                            "status" to newStatus,
                            "reviewedBy" to reviewerUid,
                            "updatedAt" to FieldValue.serverTimestamp(),
                        ),
                    ).await()
                } catch (err: FirebaseFirestoreException) {
                    if (err.code != FirebaseFirestoreException.Code.NOT_FOUND) throw err
                }
            }

            if (effectiveStudentUid.isNotBlank() && effectiveStudentUid != "student_local") {
                updateUserPaymentStatusInFirestore(
                    studentUid = effectiveStudentUid,
                    newStatus = newStatus,
                    subscriptionPackage = if (approve) subscriptionPackage else null,
                )
            }
        }
    }

    override suspend fun approveStudentDirect(
        studentUid: String,
        approve: Boolean,
        reviewerUid: String,
        subscriptionPackage: SubscriptionPackage,
    ): Result<Unit> {
        val cleanUid = studentUid.trim()
        if (cleanUid.isBlank() || cleanUid == "student_local") {
            return Result.failure(
                FirestoreSyncException(
                    kind = FirestoreFailureKind.INVALID_DATA,
                    path = "users/$studentUid",
                    operation = FirestoreOpType.WRITE,
                    message = "Student account UID is missing for cloud approval.",
                ),
            )
        }
        val safeUid = sanitizeDocId(cleanUid, "user")
        val path = "users/$safeUid"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val newStatus = if (approve) PaymentStatus.APPROVED.name else PaymentStatus.REJECTED.name
            updateUserPaymentStatusInFirestore(
                studentUid = safeUid,
                newStatus = newStatus,
                subscriptionPackage = if (approve) subscriptionPackage else null,
            )
            val matchingRequests = db.collection("payment_requests")
                .whereEqualTo("userId", safeUid)
                .get()
                .await()
                .documents
            val ops: List<(WriteBatch) -> Unit> = matchingRequests.map { doc ->
                { batch: WriteBatch ->
                    batch.update(
                        doc.reference,
                        mapOf(
                            "status" to newStatus,
                            "reviewedBy" to reviewerUid,
                            "updatedAt" to FieldValue.serverTimestamp(),
                        ),
                    )
                    Unit
                }
            }
            commitOperationsInChunks(ops)
        }
    }

    private suspend fun updateUserPaymentStatusInFirestore(
        studentUid: String,
        newStatus: String,
        subscriptionPackage: SubscriptionPackage?,
    ) {
        val safeUid = sanitizeDocId(studentUid, "user")
        val userRef = db.collection("users").document(safeUid)
        val userUpdates = mutableMapOf<String, Any>(
            "paymentStatus" to newStatus,
            "updatedAt" to FieldValue.serverTimestamp(),
        )
        if (subscriptionPackage != null) {
            userUpdates["subscriptionPackage"] = subscriptionPackage.name
        }
        try {
            userRef.update(userUpdates).await()
        } catch (err: FirebaseFirestoreException) {
            if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) {
                val createPayload = HashMap(userUpdates).apply {
                    put("uid", safeUid)
                    put("role", "student")
                    putIfAbsent("subscriptionPackage", SubscriptionPackage.BASIC.name)
                }
                userRef.set(createPayload, SetOptions.merge()).await()
            } else {
                throw err
            }
        }
    }

    override suspend fun saveCustomCourse(course: Course): Result<Unit> {
        val safeCourseId = sanitizeDocId(course.id, "course")
        val path = "courses/$safeCourseId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val normalizedCourse = if (course.id == safeCourseId) course else course.copy(id = safeCourseId)
            val chunks = CurriculumMapper.courseToContentChunks(normalizedCourse)
            val metaPayload = CurriculumMapper.courseToMetadataMap(normalizedCourse, chunks.size).toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            val existingChunks = try {
                db.collection("course_content_chunks")
                    .whereEqualTo("courseId", safeCourseId)
                    .get()
                    .await()
                    .documents
            } catch (err: FirebaseFirestoreException) {
                if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) emptyList() else throw err
            }

            val ops = mutableListOf<(WriteBatch) -> Unit>()
            val courseRef: DocumentReference = db.collection("courses").document(safeCourseId)
            ops.add { batch -> batch.set(courseRef, metaPayload, SetOptions.merge()) }

            val keepChunkIds = chunks.mapTo(HashSet()) { sanitizeDocId(it.id, "${safeCourseId}_chunk") }
            existingChunks.forEach { oldDoc ->
                if (oldDoc.id !in keepChunkIds) {
                    ops.add { batch -> batch.delete(oldDoc.reference) }
                }
            }
            chunks.forEach { chunk ->
                val chunkId = sanitizeDocId(chunk.id, "${safeCourseId}_chunk")
                val chunkMap = CurriculumMapper.chunkToFirestoreMap(chunk.copy(id = chunkId, courseId = safeCourseId))
                ops.add { batch ->
                    batch.set(db.collection("course_content_chunks").document(chunkId), chunkMap)
                }
            }
            commitOperationsInChunks(ops)
        }
    }

    override suspend fun deleteCustomCourse(courseId: String): Result<Unit> {
        val safeCourseId = sanitizeDocId(courseId, "course")
        val path = "courses/$safeCourseId"
        return executeWithTokenRefresh(FirestoreOpType.DELETE, path) {
            val existingChunks = try {
                db.collection("course_content_chunks")
                    .whereEqualTo("courseId", safeCourseId)
                    .get()
                    .await()
                    .documents
            } catch (err: FirebaseFirestoreException) {
                if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) emptyList() else throw err
            }
            val ops = mutableListOf<(WriteBatch) -> Unit>()
            ops.add { batch -> batch.delete(db.collection("courses").document(safeCourseId)) }
            existingChunks.forEach { doc -> ops.add { batch -> batch.delete(doc.reference) } }
            commitOperationsInChunks(ops)
        }
    }

    override suspend fun saveCustomExam(exam: ExamItem): Result<Unit> {
        val safeExamId = sanitizeDocId(exam.id, "exam")
        val path = "exams/$safeExamId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val normalizedExam = if (exam.id == safeExamId) exam else exam.copy(id = safeExamId)
            val chunks = CurriculumMapper.examToQuestionChunks(normalizedExam)
            val metaPayload = CurriculumMapper.examToMetadataMap(normalizedExam, chunks.size).toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            val existingChunks = try {
                db.collection("exam_question_chunks")
                    .whereEqualTo("examId", safeExamId)
                    .get()
                    .await()
                    .documents
            } catch (err: FirebaseFirestoreException) {
                if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) emptyList() else throw err
            }

            val ops = mutableListOf<(WriteBatch) -> Unit>()
            val examRef = db.collection("exams").document(safeExamId)
            ops.add { batch -> batch.set(examRef, metaPayload, SetOptions.merge()) }

            val keepChunkIds = chunks.mapTo(HashSet()) { sanitizeDocId(it.id, "${safeExamId}_chunk") }
            existingChunks.forEach { oldDoc ->
                if (oldDoc.id !in keepChunkIds) {
                    ops.add { batch -> batch.delete(oldDoc.reference) }
                }
            }
            chunks.forEach { chunk ->
                val chunkId = sanitizeDocId(chunk.id, "${safeExamId}_chunk")
                val chunkMap = CurriculumMapper.examChunkToFirestoreMap(chunk.copy(id = chunkId, examId = safeExamId))
                ops.add { batch ->
                    batch.set(db.collection("exam_question_chunks").document(chunkId), chunkMap)
                }
            }
            commitOperationsInChunks(ops)
        }
    }

    override suspend fun deleteCustomExam(examId: String): Result<Unit> {
        val safeExamId = sanitizeDocId(examId, "exam")
        val path = "exams/$safeExamId"
        return executeWithTokenRefresh(FirestoreOpType.DELETE, path) {
            val existingChunks = try {
                db.collection("exam_question_chunks")
                    .whereEqualTo("examId", safeExamId)
                    .get()
                    .await()
                    .documents
            } catch (err: FirebaseFirestoreException) {
                if (err.code == FirebaseFirestoreException.Code.NOT_FOUND) emptyList() else throw err
            }
            val ops = mutableListOf<(WriteBatch) -> Unit>()
            ops.add { batch -> batch.delete(db.collection("exams").document(safeExamId)) }
            existingChunks.forEach { doc -> ops.add { batch -> batch.delete(doc.reference) } }
            commitOperationsInChunks(ops)
        }
    }

    override suspend fun saveTextbook(book: TextbookItem): Result<Unit> {
        val safeBookId = sanitizeDocId(book.id, "tb")
        val path = "textbooks/$safeBookId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val normalizedBook = if (book.id == safeBookId) book else book.copy(id = safeBookId)
            val payload = CurriculumMapper.textbookToMap(normalizedBook).toMutableMap().apply {
                put("updatedAt", FieldValue.serverTimestamp())
            }
            db.collection("textbooks").document(safeBookId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun deleteTextbook(bookId: String): Result<Unit> {
        val safeBookId = sanitizeDocId(bookId, "tb")
        val path = "textbooks/$safeBookId"
        return executeWithTokenRefresh(FirestoreOpType.DELETE, path) {
            db.collection("textbooks").document(safeBookId).delete().await()
        }
    }

    override suspend fun saveUserProgress(snapshot: FirestoreUserProgressSnapshot): Result<Unit> {
        val resolvedUid = snapshot.userId.trim().ifBlank { auth.currentUser?.uid.orEmpty() }
        val safeUid = sanitizeDocId(resolvedUid, "user")
        val path = "user_progress/$safeUid"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val serializedTasks = snapshot.studyTasks.take(500).map { task ->
                hashMapOf<String, Any>(
                    "id" to task.id.take(128),
                    "title" to task.title.take(240),
                    "subject" to task.subject.take(120),
                    "dueLabel" to task.dueLabel.take(120),
                    "durationMinutes" to task.durationMinutes.coerceIn(1, 1440),
                    "priority" to task.priority.name,
                    "filterBucket" to task.filterBucket.name,
                    "isCompleted" to task.isCompleted,
                    "reminderEnabled" to task.reminderEnabled,
                )
            }
            val payload = hashMapOf<String, Any>(
                "userId" to safeUid,
                "completedLessonKeys" to snapshot.completedLessonKeys.distinct().take(5000),
                "readNoteKeys" to snapshot.readNoteKeys.distinct().take(5000),
                "bookmarkedNoteKeys" to snapshot.bookmarkedNoteKeys.distinct().take(5000),
                "knownFlashcardKeys" to snapshot.knownFlashcardKeys.distinct().take(5000),
                "revisionFlashcardKeys" to snapshot.revisionFlashcardKeys.distinct().take(5000),
                "completedVideoKeys" to snapshot.completedVideoKeys.distinct().take(2000),
                "favoriteCourseIds" to snapshot.favoriteCourseIds.distinct().take(500),
                "enrolledCourseIds" to snapshot.enrolledCourseIds.distinct().take(500),
                "dayStreak" to snapshot.dayStreak.coerceIn(0, 10000),
                "selectedLanguage" to snapshot.selectedLanguage.take(20),
                "themeMode" to snapshot.themeMode.take(20),
                "studyTasks" to serializedTasks,
                "updatedAtMillis" to if (snapshot.updatedAtMillis > 0L) snapshot.updatedAtMillis else System.currentTimeMillis(),
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            db.document(path).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun saveAdditionalKnowledge(item: AdditionalKnowledgeItem): Result<Unit> {
        val safeId = sanitizeDocId(item.id, "ak")
        val path = "ai_knowledge/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.WRITE, path) {
            val payload = hashMapOf<String, Any>(
                "id" to safeId,
                "kind" to "ADDITIONAL",
                "title" to item.title.trim().take(240),
                "grade" to item.grade.number,
                "subject" to item.subject.trim().take(120),
                "topic" to item.topic.trim().take(160),
                "content" to item.content.take(50_000),
                "keyPoints" to item.keyPoints.take(10_000),
                "exampleOrFormula" to item.exampleOrFormula.take(5_000),
                "keywords" to item.keywords.map { it.trim() }.filter { it.isNotBlank() }.take(100),
                "sourceTypeLabel" to item.sourceTypeLabel.trim().take(120),
                "languageCode" to item.languageCode.trim().take(20),
                "createdAtMillis" to item.createdAtMillis,
                "updatedAtMillis" to item.updatedAtMillis,
                "updatedAt" to FieldValue.serverTimestamp(),
            )
            item.stream?.let { payload["stream"] = it.name }
            db.collection("ai_knowledge").document(safeId).set(payload, SetOptions.merge()).await()
        }
    }

    override suspend fun deleteAdditionalKnowledge(itemId: String): Result<Unit> {
        val safeId = sanitizeDocId(itemId, "ak")
        val path = "ai_knowledge/$safeId"
        return executeWithTokenRefresh(FirestoreOpType.DELETE, path) {
            db.collection("ai_knowledge").document(safeId).delete().await()
        }
    }
}
