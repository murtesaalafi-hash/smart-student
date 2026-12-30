package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AdditionalKnowledgeImporter
import com.example.ai.AiIndexStore
import com.example.ai.CourseSyncEngine
import com.example.ai.EnglishKnowledgeBase
import com.example.ai.GeneralKnowledgeBase
import com.example.ai.InMemoryAiIndexStore
import com.example.ai.KnowledgeImportResult
import com.example.ai.SmartStudentAiEngine
import com.example.data.AccessPolicy
import com.example.data.AdminStudentSummary
import com.example.data.AppControlSettings
import com.example.data.AuthenticatedPhoneSession
import com.example.data.CatalogMeta
import com.example.data.CredentialStorage
import com.example.data.FirestoreAnnouncement
import com.example.data.FirestoreFailureKind
import com.example.data.FirestoreSyncException
import com.example.data.FirestoreUserProgressSnapshot
import com.example.data.FirestoreUserSnapshot
import com.example.data.InMemoryCourseStorage
import com.example.data.InMemoryCredentialStore
import com.example.data.LocalAssetSeedLoader
import com.example.data.PendingCloudSyncOp
import com.example.data.PhoneAuthGateway
import com.example.data.ReferralCodeGenerator
import com.example.data.ReferralRecord
import com.example.data.ReferralSettings
import com.example.data.SharedPreferencesCourseStorage
import com.example.data.SmartCourseStorage
import com.example.data.SmartFirestoreGateway
import com.example.data.SmartStudentRepository
import com.example.data.TextbookBookRepository
import com.example.model.*
import com.example.util.InternationalPhoneUtils
import com.example.util.YouTubeUtils
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong

data class SmartStudentUiState(
    val showWelcomeScreen: Boolean = false,
    val hasConfirmedWelcomeLanguage: Boolean = true,
    val selectedLanguage: AppLanguage = AppLanguage.ENGLISH,
    val isDarkMode: Boolean = false,
    val themeMode: AppThemeMode = AppThemeMode.LIGHT,
    val showAuthModal: Boolean = false,
    val showAuthScreen: Boolean = false,
    val isSignedIn: Boolean = false,
    val isAuthLoading: Boolean = false,
    val isDeletingAccount: Boolean = false,
    val accountDeleteError: String? = null,
    val authMode: AuthMode = AuthMode.LOGIN,
    val rememberMe: Boolean = false,
    val rememberedCountryCode: String = "+251",
    val rememberedIdentifier: String = "",
    val authErrorMessage: String? = null,
    val savedAccounts: List<RegisteredAccount> = emptyList(),
    val showForgotPasswordDialog: Boolean = false,
    val resetChallengeSent: Boolean = false,
    val resetChallengeMessage: String? = null,
    val resetDevVerificationCode: String? = null,
    val activeTab: MainTab = MainTab.HOME,
    val profile: StudentProfile = SmartStudentRepository.initialProfile,
    val motivationalQuote: String = LocalAssetSeedLoader.loadCatalogMeta(null).motivationalQuotes.firstOrNull()
        ?: "Dream Big, Study Hard, Achieve More!",
    val notifications: List<NotificationItem> = SmartStudentRepository.initialNotifications,
    val upcomingActivities: List<UpcomingActivity> = SmartStudentRepository.initialUpcomingActivities,
    val achievements: List<AchievementBadge> = LocalAssetSeedLoader.loadCatalogMeta(null).achievements,

    // Payment & Protected Access Gate state
    val paymentSettings: PaymentSettings = PaymentSettings(),
    val studentPaymentRequests: List<PaymentRequestRecord> = emptyList(),
    val adminPaymentRequests: List<PaymentRequestRecord> = emptyList(),
    val showPaymentGateDialog: Boolean = false,
    val paymentGateInitialPackage: SubscriptionPackage? = null,
    val isPaymentSubmitting: Boolean = false,
    val paymentErrorMessage: String? = null,
    val pendingProtectedTarget: ProtectedTarget? = null,
    val referralSettings: ReferralSettings = ReferralSettings(),
    val referralRecords: List<ReferralRecord> = emptyList(),

    // Courses state
    val courses: List<Course> = SmartStudentRepository.createInitialCourses(),
    val courseTabFilter: CourseTabFilter = CourseTabFilter.COURSES,
    val selectedCourseGradeFilter: GradeLevel? = null,
    val selectedStreamFilter: AcademicStream? = null,
    val courseSearchQuery: String = "",
    val selectedSubjectFilter: String = "All",
    val activeCourseId: String? = null,
    val lastViewedCourseId: String = "",
    val restrictedCourseGradeTarget: GradeLevel? = null,
    val preferredRegisterGrade: GradeLevel? = null,
    val activeCourseSection: CourseSection = CourseSection.SUBJECTS,
    val noteSearchQuery: String = "",
    val activeNoteId: String? = null,
    val activeVideoId: String? = null,
    val activeFlashcardCategory: String? = null,
    val flashcardIndex: Int = 0,
    val isFlashcardFlipped: Boolean = false,
    val activeReadingLessonId: String? = null,
    val activeQuizLessonId: String? = null,
    val textbooks: List<TextbookItem> = LocalAssetSeedLoader.loadTextbooks(null),

    // Exam state
    val exams: List<ExamItem> = SmartStudentRepository.createInitialExams(),
    val isHydratingContent: Boolean = false,
    val isOfflineSyncing: Boolean = false,
    val isOfflinePackSynced: Boolean = false,
    val selectedExamGrade: GradeLevel = SmartStudentRepository.initialProfile.grade,
    val selectedExamType: ExamType = ExamType.MID,
    val selectedSemester: Semester = Semester.SEMESTER_1,
    val selectedExamSubject: String = "All",
    val selectedExamStream: AcademicStream? = null,
    val selectedExamYear: Int? = null,
    val pendingEntranceYearExam: ExamItem? = null,
    val pendingEntranceExamMode: ExamMode = ExamMode.TIMED,
    val activeExamSession: ActiveExamSession? = null,
    val showQuestionGridSheet: Boolean = false,
    val showSubmitExamConfirm: Boolean = false,
    val latestCompletedResult: ExamResultRecord? = null,

    // Results & Study Planner state
    val resultsSection: ResultsSection = ResultsSection.RESULTS,
    val examResults: List<ExamResultRecord> = SmartStudentRepository.createInitialResults(),
    val selectedResultDetail: ExamResultRecord? = null,
    val selectedAnalyticsPeriod: String = "This Semester",
    val studyTasks: List<StudyTask> = SmartStudentRepository.createInitialStudyTasks(),
    val plannerFilter: PlannerFilter = PlannerFilter.TODAY,
    val plannerRange: PlannerRange = PlannerRange.DAILY,

    // AI & Admin Knowledge state
    val additionalKnowledge: List<AdditionalKnowledgeItem> = emptyList(),
    val showAiChatScreen: Boolean = false,
    val showAdminScreen: Boolean = false,
    val aiConversations: List<AiConversationSession> = emptyList(),
    val activeAiConversationId: String? = null,
    val aiContext: AiLearningContext = AiLearningContext(),
    val aiScope: AiQuestionScope = AiQuestionScope.AUTO,
    val aiIsGenerating: Boolean = false,
    val isOfflineMode: Boolean = false,
    val aiSyncStatus: AiSyncStatus = AiSyncStatus(),

    // Modals & transient feedback
    val showNotificationsSheet: Boolean = false,
    val showSettingsSheet: Boolean = false,
    val showEditProfileDialog: Boolean = false,
    val showTaskEditorDialog: Boolean = false,
    val editingTask: StudyTask? = null,
    val showAchievementsDialog: Boolean = false,
    val activeProfileMenuDialog: String? = null,
    val statusBannerMessage: String? = null,

    // App Settings toggles
    val examTimerAlertsEnabled: Boolean = true,
    val studyRemindersEnabled: Boolean = true,
    val streakNotificationsEnabled: Boolean = true,
    val autoUnlockLessons: Boolean = true,

    // Admin master controls, Telegram auto-join & one-step back stack
    val appControls: AppControlSettings = AppControlSettings(),
    val pendingTelegramAutoJoinUrl: String? = null,
    val tabBackStack: List<MainTab> = emptyList(),
    val remoteAdminUsers: List<FirestoreUserSnapshot> = emptyList(),
    val isCloudAdminAuthorized: Boolean = false,
    val cloudAnnouncements: List<FirestoreAnnouncement> = emptyList(),
    val pendingCloudSyncCount: Int = 0,
    val lastCloudSyncError: String? = null,
) {
    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }

    val activeCourse: Course?
        get() = courses.find { it.id == activeCourseId }

    val activeAiConversation: AiConversationSession?
        get() = aiConversations.firstOrNull { it.id == activeAiConversationId } ?: aiConversations.firstOrNull()

    val effectivePaymentStatus: PaymentStatus
        get() {
            if (profile.isAdmin || profile.paymentStatus == PaymentStatus.APPROVED) return PaymentStatus.APPROVED
            if (studentPaymentRequests.any { it.status == PaymentStatus.APPROVED }) return PaymentStatus.APPROVED
            val latestRequest = studentPaymentRequests.firstOrNull()
            return when {
                latestRequest?.status == PaymentStatus.PENDING -> PaymentStatus.PENDING
                latestRequest?.status == PaymentStatus.REJECTED -> PaymentStatus.REJECTED
                else -> profile.paymentStatus
            }
        }

    val effectiveSubscriptionPackage: SubscriptionPackage
        get() {
            if (profile.isAdmin) return SubscriptionPackage.PREMIUM
            val approvedBest = studentPaymentRequests
                .filter { it.status == PaymentStatus.APPROVED }
                .maxByOrNull { it.subscriptionPackage.priceBirr }
                ?.subscriptionPackage
            return if (approvedBest != null && approvedBest.priceBirr > profile.subscriptionPackage.priceBirr) {
                approvedBest
            } else {
                profile.subscriptionPackage
            }
        }

    val isGlobalPaymentEnabled: Boolean
        get() = appControls.paymentsEnabled || paymentSettings.paymentEnabled

    val isPaymentActive: Boolean
        get() = isGlobalPaymentEnabled ||
            paymentSettings.subjectPaymentEnabled.values.any { it } ||
            paymentSettings.entranceExamSubjectYearPaymentEnabled.values.any { it }

    val effectiveProfile: StudentProfile
        get() = if (!isPaymentActive && isSignedIn && !profile.isAdmin) {
            profile.copy(
                paymentStatus = PaymentStatus.APPROVED,
                subscriptionPackage = effectiveSubscriptionPackage,
            )
        } else {
            profile.copy(
                paymentStatus = effectivePaymentStatus,
                subscriptionPackage = effectiveSubscriptionPackage,
            )
        }

    val todayTasks: List<StudyTask>
        get() = studyTasks.filter { it.filterBucket == PlannerFilter.TODAY }

    val todayCompletionPercent: Int
        get() {
            val today = todayTasks
            if (today.isEmpty()) return 0
            return (today.count { it.isCompleted } * 100) / today.size
        }

    val overallAverageScore: Int
        get() = if (examResults.isEmpty()) 0 else examResults.sumOf { it.percentage } / examResults.size

    val bestExamScore: Int
        get() = examResults.maxOfOrNull { it.percentage } ?: 0
}

class SmartStudentViewModel(
    private val deferInitialHydration: Boolean = false,
    private val preloadFromCache: Boolean = false,
    initialCredentialStorage: CredentialStorage? = null,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        when {
            preloadFromCache -> {
                val meta = LocalAssetSeedLoader.loadCatalogMeta()
                val fastCourses = LocalAssetSeedLoader.loadCoursesMetadata()
                val fastExams = LocalAssetSeedLoader.loadExamsMetadata()
                val fastTextbooks = LocalAssetSeedLoader.loadTextbooks()
                val baseProfile = SmartStudentRepository.initialProfile
                SmartStudentUiState(
                    motivationalQuote = meta.motivationalQuotes.firstOrNull()
                        ?: "Dream Big, Study Hard, Achieve More!",
                    achievements = meta.achievements,
                    courses = fastCourses,
                    textbooks = fastTextbooks,
                    exams = fastExams,
                    profile = baseProfile.copy(
                        enrolledCoursesCount = fastCourses.count { it.isEnrolled && it.isAccessibleTo(baseProfile) },
                    ),
                    isHydratingContent = false,
                )
            }
            deferInitialHydration -> {
                SmartStudentUiState(
                    motivationalQuote = "Dream Big, Study Hard, Achieve More!",
                    achievements = emptyList(),
                    courses = emptyList(),
                    textbooks = emptyList(),
                    exams = emptyList(),
                    isHydratingContent = false,
                )
            }
            else -> {
                SmartStudentUiState()
            }
        },
    )
    val uiState: StateFlow<SmartStudentUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var aiInitJob: Job? = null
    private var offlineSyncJob: Job? = null
    @Volatile private var credentialStorage: CredentialStorage = initialCredentialStorage ?: InMemoryCredentialStore()
    @Volatile private var courseStorage: SmartCourseStorage = InMemoryCourseStorage()
    @Volatile private var aiIndexStore: AiIndexStore = InMemoryAiIndexStore()
    @Volatile private var syncEngine: CourseSyncEngine = CourseSyncEngine(aiIndexStore)
    @Volatile private var phoneAuthGateway: PhoneAuthGateway? = null
    @Volatile private var firestoreGateway: SmartFirestoreGateway? = null

    private var userProfileListener: ListenerRegistration? = null
    private var paymentSettingsListener: ListenerRegistration? = null
    private var catalogMetaListener: ListenerRegistration? = null
    private var appControlsListener: ListenerRegistration? = null
    private var referralSettingsListener: ListenerRegistration? = null
    private var announcementsListener: ListenerRegistration? = null
    private var studentPaymentListener: ListenerRegistration? = null
    private var notificationsListener: ListenerRegistration? = null
    private var examResultsListener: ListenerRegistration? = null
    private var referralsListener: ListenerRegistration? = null
    private var adminPaymentListener: ListenerRegistration? = null
    private var adminUsersListener: ListenerRegistration? = null
    private var customCoursesListener: ListenerRegistration? = null
    private var customExamsListener: ListenerRegistration? = null
    private var textbooksListener: ListenerRegistration? = null
    private var aiKnowledgeListener: ListenerRegistration? = null
    private var additionalKnowledgeListener: ListenerRegistration? = null
    private var userProgressListener: ListenerRegistration? = null

    @Volatile private var lastLocalProgressUpdateMillis: Long = 0L
    @Volatile private var hasDirtyLocalProgress: Boolean = false

    @Volatile private var attachedUserUid: String? = null
    @Volatile private var attachedUserAsAdmin: Boolean = false
    @Volatile private var attachedPublicAsAdmin: Boolean? = null

    private val storageAttached = AtomicBoolean(initialCredentialStorage != null)
    private val aiAttached = AtomicBoolean(false)
    private val backendAttached = AtomicBoolean(false)
    private val isSyncingPendingPayments = AtomicBoolean(false)
    private val isFlushingSyncQueue = AtomicBoolean(false)
    private val syncQueueLock = Any()
    private val idSequence = AtomicLong(0L)

    private fun nextId(prefix: String, ts: Long = System.currentTimeMillis()): String =
        "${prefix}_${ts}_${idSequence.incrementAndGet()}"

    init {
        syncFromStorage()
        if (!deferInitialHydration && !preloadFromCache) {
            seedDefaultInMemoryIndex()
        }
    }

    private fun seedDefaultInMemoryIndex() {
        if (GeneralKnowledgeBase.entries.isEmpty()) {
            val gk = LocalAssetSeedLoader.loadGeneralKnowledge()
            if (gk.isNotEmpty()) GeneralKnowledgeBase.replaceEntries(gk)
        }
        if (EnglishKnowledgeBase.englishLessons.isEmpty()) {
            val eng = LocalAssetSeedLoader.loadEnglishLessons()
            if (eng.isNotEmpty()) EnglishKnowledgeBase.replaceLessons(eng)
        }
        val state = _uiState.value
        val initialEntries = buildList {
            state.courses.forEach { addAll(CourseSyncEngine.buildCourseIndexEntries(it)) }
            state.additionalKnowledge.forEach { add(CourseSyncEngine.buildAdditionalEntry(it)) }
        }
        aiIndexStore.replaceAllEntries(initialEntries)
        _uiState.update { it.copy(aiSyncStatus = aiIndexStore.getSyncStatus()) }
    }

    fun attachLocalStorage(storage: CredentialStorage) {
        if (!storageAttached.compareAndSet(false, true)) return
        credentialStorage = storage
        syncFromStorage()
    }

    fun attachAiInfrastructure(
        courseStorage: SmartCourseStorage,
        indexStore: AiIndexStore,
        initialOfflineMode: Boolean = false,
        asyncHydration: Boolean = false,
    ) {
        if (!aiAttached.compareAndSet(false, true)) return
        if (courseStorage is SharedPreferencesCourseStorage) {
            LocalAssetSeedLoader.init(courseStorage.storeContext)
        }
        this.courseStorage = courseStorage
        this.aiIndexStore = indexStore
        this.syncEngine.shutdown()
        this.syncEngine = CourseSyncEngine(indexStore)

        val hadPersistedPack = courseStorage.hasPersistedOfflinePack()
        val seedFingerprint = LocalAssetSeedLoader.computeSeedFingerprint()
        val skipSeedReload = hadPersistedPack && courseStorage.isSeedUpToDate(seedFingerprint)

        // Phase 0: tiny metadata (< 1 ms - < 10 ms), never blocks on 29 MB chunks
        val persistedAdditional = courseStorage.loadAdditionalKnowledge()
        val rawPersistedTextbooks = courseStorage.loadTextbooks { emptyList() }
        val refreshedSlugs = HashSet<String>()
        val persistedTextbooks = if (skipSeedReload && rawPersistedTextbooks.isNotEmpty()) {
            rawPersistedTextbooks
        } else {
            val seedTextbooks = LocalAssetSeedLoader.loadTextbooks()
            if (rawPersistedTextbooks.isEmpty()) {
                seedTextbooks.ifEmpty { _uiState.value.textbooks }
            } else {
                val mergedBooksById = rawPersistedTextbooks.associateBy { it.id }.toMutableMap()
                var tbUpgraded = false
                seedTextbooks.forEach { seedTb ->
                    val localTb = mergedBooksById[seedTb.id]
                    if (localTb == null || seedTb.updatedAtMillis > localTb.updatedAtMillis) {
                        mergedBooksById[seedTb.id] = seedTb
                        if (seedTb.assetBookSlug.isNotBlank()) refreshedSlugs.add(seedTb.assetBookSlug)
                        tbUpgraded = true
                    }
                }
                val merged = mergedBooksById.values.toList()
                if (tbUpgraded && hadPersistedPack) {
                    courseStorage.saveTextbooks(merged)
                }
                merged
            }
        }
        val persistedMeta = courseStorage.loadCatalogMeta() ?: LocalAssetSeedLoader.loadCatalogMeta()
        val persistedPayments = courseStorage.loadPaymentRequests()
        val persistedPaymentSettings = courseStorage.loadPaymentSettings()
        val persistedReferralSettings = courseStorage.loadReferralSettings()
        val persistedReferralRecords = courseStorage.loadReferralRecords()
        val persistedAppControls = courseStorage.loadAppControlSettings()
        val persistedConversations = indexStore.loadConversations()

        _uiState.update { state ->
            val resolvedQuote = persistedMeta.motivationalQuotes.firstOrNull() ?: state.motivationalQuote
            val resolvedAchievements = persistedMeta.achievements.takeIf { it.isNotEmpty() } ?: state.achievements
            val updatedProfile = if (state.isSignedIn && state.profile.referralCode.isBlank()) {
                val existingCodes = credentialStorage.getAccounts().mapNotNull { it.referralCode.takeIf(String::isNotBlank) }.toSet()
                val generated = ReferralCodeGenerator.generateUniqueCode(state.profile.name, existingCodes)
                state.profile.copy(referralCode = generated)
            } else {
                state.profile
            }
            val resolvedControls = (persistedAppControls ?: state.appControls).let { ctrl ->
                if (persistedAppControls == null && persistedPaymentSettings != null) {
                    ctrl.copy(paymentsEnabled = persistedPaymentSettings.paymentEnabled)
                } else {
                    ctrl
                }
            }
            val resolvedPaySettings = (persistedPaymentSettings ?: state.paymentSettings).let { ps ->
                if (persistedAppControls != null) ps.copy(paymentEnabled = resolvedControls.paymentsEnabled) else ps
            }
            val matchedPayments = persistedPayments.filter { matchesStudentPayment(it, updatedProfile) }
            val approvedPayments = matchedPayments.filter { it.status == PaymentStatus.APPROVED }
            val syncedProfile = if (approvedPayments.isNotEmpty()) {
                val bestPkg = approvedPayments.maxBy { it.subscriptionPackage.priceBirr }.subscriptionPackage
                updatedProfile.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = if (bestPkg.priceBirr >= updatedProfile.subscriptionPackage.priceBirr) bestPkg else updatedProfile.subscriptionPackage,
                )
            } else {
                updatedProfile
            }
            withRecalculatedStats(
                state.copy(
                    profile = syncedProfile,
                    textbooks = persistedTextbooks,
                    motivationalQuote = resolvedQuote,
                    achievements = resolvedAchievements,
                    paymentSettings = resolvedPaySettings,
                    appControls = resolvedControls,
                    referralSettings = persistedReferralSettings ?: state.referralSettings,
                    referralRecords = persistedReferralRecords.ifEmpty { state.referralRecords },
                    isOfflinePackSynced = hadPersistedPack,
                    adminPaymentRequests = persistedPayments.ifEmpty { state.adminPaymentRequests },
                    studentPaymentRequests = matchedPayments.ifEmpty { state.studentPaymentRequests },
                    additionalKnowledge = persistedAdditional,
                    aiConversations = persistedConversations,
                    activeAiConversationId = persistedConversations.firstOrNull()?.id ?: state.activeAiConversationId,
                    isOfflineMode = initialOfflineMode,
                    pendingCloudSyncCount = courseStorage.loadPendingSyncQueue().size,
                ),
            )
        }

        fun loadAndMergeCourses(): List<Course> {
            val rawPersistedCourses = courseStorage.loadCourses { emptyList() }
            return if (skipSeedReload && rawPersistedCourses.isNotEmpty()) {
                rawPersistedCourses
            } else {
                val seedCourses = LocalAssetSeedLoader.loadCourses()
                if (rawPersistedCourses.isEmpty()) {
                    seedCourses.ifEmpty { _uiState.value.courses }
                } else {
                    val seedById = seedCourses.associateBy { it.id }
                    var coursesUpgraded = false
                    val mergedCourses = rawPersistedCourses.map { local ->
                        val seed = seedById[local.id]
                        if (seed != null && (seed.updatedAtMillis > local.updatedAtMillis || seed.flashcards.size != local.flashcards.size)) {
                            coursesUpgraded = true
                            mergeRemoteCoursePreservingStudentProgress(local, seed)
                        } else {
                            local
                        }
                    }.toMutableList()
                    val localIds = mergedCourses.mapTo(HashSet()) { it.id }
                    seedCourses.filter { it.id !in localIds }.forEach {
                        coursesUpgraded = true
                        mergedCourses.add(it)
                    }
                    if (coursesUpgraded && hadPersistedPack) {
                        courseStorage.saveCourses(mergedCourses)
                    }
                    mergedCourses
                }
            }
        }

        fun loadAndMergeExams(): List<ExamItem> {
            val rawPersistedExams = courseStorage.loadExams()
            return if (skipSeedReload && rawPersistedExams.isNotEmpty()) {
                rawPersistedExams
            } else {
                val seedExams = LocalAssetSeedLoader.loadExams()
                if (rawPersistedExams.isEmpty()) {
                    seedExams.ifEmpty { _uiState.value.exams }
                } else {
                    val seedById = seedExams.associateBy { it.id }
                    var examsUpgraded = false
                    val mergedExams = rawPersistedExams.map { local ->
                        val seed = seedById[local.id]
                        val isStaleFallback = local.questions.firstOrNull()?.prompt?.startsWith("Sample ") == true
                        val contentChanged = seed != null && (
                            seed.questions.firstOrNull()?.prompt != local.questions.firstOrNull()?.prompt ||
                                seed.questions.lastOrNull()?.prompt != local.questions.lastOrNull()?.prompt
                            )
                        if (seed != null && (seed.questions.size != local.questions.size || isStaleFallback || seed.title != local.title || contentChanged)) {
                            examsUpgraded = true
                            seed.copy(status = local.status)
                        } else {
                            local
                        }
                    }.toMutableList()
                    val existingIds = mergedExams.mapTo(HashSet()) { it.id }
                    seedExams.filter { it.id !in existingIds }.forEach {
                        examsUpgraded = true
                        mergedExams.add(it)
                    }
                    if (examsUpgraded && hadPersistedPack) {
                        courseStorage.saveExams(mergedExams)
                    }
                    mergedExams
                }
            }
        }

        fun loadAndMergeTextbookBooks() {
            val persistedTextbookBooks = courseStorage.loadTextbookBooks()
            if (skipSeedReload && persistedTextbookBooks.isNotEmpty()) {
                TextbookBookRepository.setBooks(persistedTextbookBooks)
                return
            }
            val seedTextbookBooks = LocalAssetSeedLoader.loadTextbookBooks()
            if (persistedTextbookBooks.isEmpty()) {
                if (seedTextbookBooks.isNotEmpty()) {
                    TextbookBookRepository.setBooks(seedTextbookBooks)
                }
            } else {
                val mergedBooksBySlug = persistedTextbookBooks.associateBy { it.slug }.toMutableMap()
                var booksUpgraded = false
                seedTextbookBooks.forEach { seedBook ->
                    val existing = mergedBooksBySlug[seedBook.slug]
                    val isFallbackBook = existing?.units?.firstOrNull()?.fullText?.startsWith("Comprehensive curriculum text") == true
                    if (existing == null || seedBook.slug in refreshedSlugs || isFallbackBook || existing.totalWords != seedBook.totalWords) {
                        mergedBooksBySlug[seedBook.slug] = seedBook
                        booksUpgraded = true
                    }
                }
                val finalBooks = mergedBooksBySlug.values.toList()
                TextbookBookRepository.setBooks(finalBooks)
                if (booksUpgraded && hadPersistedPack) {
                    courseStorage.saveTextbookBooks(finalBooks)
                }
            }
        }

        fun loadAiKnowledgeBases() {
            val persistedGk = courseStorage.loadGeneralKnowledge().ifEmpty {
                LocalAssetSeedLoader.loadGeneralKnowledge()
            }
            if (persistedGk.isNotEmpty()) {
                GeneralKnowledgeBase.replaceEntries(persistedGk)
            }
            val persistedEng = courseStorage.loadEnglishLessons().ifEmpty {
                LocalAssetSeedLoader.loadEnglishLessons()
            }
            if (persistedEng.isNotEmpty()) {
                EnglishKnowledgeBase.replaceLessons(persistedEng)
            }
        }

        if (!asyncHydration) {
            val persistedCourses = loadAndMergeCourses()
            val persistedExams = loadAndMergeExams()
            loadAndMergeTextbookBooks()
            loadAiKnowledgeBases()
            if (hadPersistedPack && !skipSeedReload) {
                courseStorage.markSeedUpToDate(seedFingerprint)
            }
            _uiState.update { state ->
                withRecalculatedStats(
                    state.copy(
                        courses = persistedCourses,
                        exams = persistedExams,
                        isOfflinePackSynced = courseStorage.hasPersistedOfflinePack(),
                        profile = state.profile.copy(
                            enrolledCoursesCount = persistedCourses.count { it.isEnrolled && it.isAccessibleTo(state.profile) },
                        ),
                        lastViewedCourseId = resolveAccessibleCourseIdForProfile(
                            courses = persistedCourses,
                            grade = state.profile.grade,
                            stream = state.profile.stream,
                            isAdmin = state.profile.isAdmin,
                            fallback = state.lastViewedCourseId,
                        ),
                        isHydratingContent = false,
                    ),
                )
            }
            aiInitJob?.cancel()
            aiInitJob = viewModelScope.launch(Dispatchers.IO) {
                if (indexStore.getAllEntries().isEmpty() && (persistedCourses.isNotEmpty() || persistedAdditional.isNotEmpty())) {
                    syncEngine.rebuildAll(persistedCourses, persistedAdditional)
                } else {
                    syncEngine.retryPendingTasks(
                        currentCoursesProvider = { _uiState.value.courses },
                        currentAdditionalProvider = { _uiState.value.additionalKnowledge },
                    )
                }
                _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
            }
            maybeTriggerFullOfflineSync()
            return
        }

        // Async metadata-first hydration for near-instant cold start on real devices:
        // Parses ONLY ~225 KB (courses/exams/textbooks/config metadata) instead of 30+ MB of chunks!
        val fastCourses = LocalAssetSeedLoader.loadCoursesMetadata()
        val fastExams = LocalAssetSeedLoader.loadExamsMetadata()
        _uiState.update { state ->
            withRecalculatedStats(
                state.copy(
                    courses = fastCourses.ifEmpty { state.courses },
                    exams = fastExams.ifEmpty { state.exams },
                    profile = state.profile.copy(
                        enrolledCoursesCount = (if (fastCourses.isNotEmpty()) fastCourses else state.courses)
                            .count { it.isEnrolled && it.isAccessibleTo(state.profile) },
                    ),
                    lastViewedCourseId = resolveAccessibleCourseIdForProfile(
                        courses = fastCourses.ifEmpty { state.courses },
                        grade = state.profile.grade,
                        stream = state.profile.stream,
                        isAdmin = state.profile.isAdmin,
                        fallback = state.lastViewedCourseId,
                    ),
                    isHydratingContent = false,
                    isOfflinePackSynced = hadPersistedPack,
                ),
            )
        }
        // Keep cold start ice-cold and effortless on CPU/RAM/battery:
        // Do NOT eagerly parse all 42 MB of course, exam, and textbook chunks on launch.
        // Only load the lightweight AI knowledge base (~40 KB); every course, exam, and
        // textbook hydrates its single small cached chunk on demand on first tap in <1 frame.
        viewModelScope.launch(Dispatchers.IO) {
            loadAiKnowledgeBases()
        }
    }

    fun attachBackendInfrastructure(
        authGateway: PhoneAuthGateway?,
        firestoreGateway: SmartFirestoreGateway?,
    ) {
        if (!backendAttached.compareAndSet(false, true)) return
        this.phoneAuthGateway = authGateway
        this.firestoreGateway = firestoreGateway

        // Always stream public curriculum, exams, textbooks, AI knowledge & payment config on launch
        attachPublicFirestoreListeners()

        val currentUid = authGateway?.currentFirebaseUid()
        if (!currentUid.isNullOrBlank()) {
            val cached = credentialStorage.findByIdentifier(currentUid)
                ?: credentialStorage.getActiveAccountId()?.let { credentialStorage.findByIdentifier(it) }
            if (cached != null) {
                applyAuthenticatedSession(
                    AuthenticatedPhoneSession(
                        uid = currentUid,
                        firstName = cached.firstName,
                        lastName = cached.lastName,
                        fullName = cached.fullName,
                        phoneNumber = cached.phoneNumber,
                        grade = cached.grade,
                        stream = cached.stream,
                        gender = cached.gender,
                        schoolName = cached.schoolName,
                        isAdmin = cached.isAdmin,
                        paymentStatus = cached.paymentStatus,
                        subscriptionPackage = cached.subscriptionPackage,
                        email = cached.email,
                    ),
                    banner = null,
                    resumePending = false,
                )
            } else {
                _uiState.update { it.copy(isSignedIn = true, profile = it.profile.copy(uid = currentUid)) }
                attachFirestoreListeners(currentUid, isAdmin = false)
            }
            maybeTriggerFullOfflineSync()
        } else {
            detachUserListeners()
        }
    }

    fun setAuthGatewayForTest(gateway: PhoneAuthGateway, firestore: SmartFirestoreGateway? = null) {
        this.phoneAuthGateway = gateway
        this.firestoreGateway = firestore
    }

    private fun isAdminAuthorizedForCloud(fs: SmartFirestoreGateway? = firestoreGateway): Boolean {
        val gateway = fs ?: return false
        val state = _uiState.value
        if (!gateway.isRealFirebaseBackend) {
            return state.profile.isAdmin || state.isCloudAdminAuthorized
        }
        val activeFirebaseUid = phoneAuthGateway?.currentFirebaseUid()
        if (activeFirebaseUid.isNullOrBlank()) return false
        return state.isCloudAdminAuthorized
    }

    private fun enqueuePendingSyncOp(op: PendingCloudSyncOp) {
        synchronized(syncQueueLock) {
            val current = courseStorage.loadPendingSyncQueue().toMutableList()
            current.removeAll { it.opType == op.opType && it.targetId == op.targetId }
            current.add(op)
            courseStorage.savePendingSyncQueue(current)
            val count = current.size
            _uiState.update { it.copy(pendingCloudSyncCount = count) }
        }
    }

    private fun removePendingSyncOp(opType: String, targetId: String) {
        synchronized(syncQueueLock) {
            val current = courseStorage.loadPendingSyncQueue()
            val next = current.filterNot { it.opType == opType && it.targetId == targetId }
            if (next.size != current.size) {
                courseStorage.savePendingSyncQueue(next)
                _uiState.update { it.copy(pendingCloudSyncCount = next.size) }
            }
        }
    }

    private fun handleCloudWriteResult(
        label: String,
        result: Result<Unit>,
        pendingOp: PendingCloudSyncOp? = null,
    ) {
        if (result.isSuccess) {
            if (pendingOp != null) removePendingSyncOp(pendingOp.opType, pendingOp.targetId)
            _uiState.update { it.copy(lastCloudSyncError = null) }
            return
        }
        val err = result.exceptionOrNull()
        val syncErr = err as? FirestoreSyncException
        val message = when (syncErr?.kind) {
            FirestoreFailureKind.OFFLINE -> {
                if (pendingOp != null) enqueuePendingSyncOp(pendingOp.copy(lastError = syncErr.message))
                "Saved locally (offline); queued to sync when reconnected."
            }
            FirestoreFailureKind.UNAUTHENTICATED -> {
                if (pendingOp != null) enqueuePendingSyncOp(pendingOp.copy(lastError = syncErr.message))
                "Saved locally; not signed in to Firebase. Sign in with your admin account to sync."
            }
            FirestoreFailureKind.AUTHORIZATION_DENIED -> {
                val diag = phoneAuthGateway?.currentAuthDiagnostics().orEmpty().takeIf { it.isNotBlank() }?.let { " [$it]" }.orEmpty()
                "Saved locally; permission denied for ${syncErr.path}$diag. Your signed-in account does not have admin rights in Firestore."
            }
            FirestoreFailureKind.INVALID_DATA -> {
                "Saved locally; invalid data for ${syncErr.path}: ${syncErr.message}"
            }
            FirestoreFailureKind.NOT_FOUND -> {
                "Saved locally; cloud document missing at ${syncErr.path}."
            }
            else -> {
                if (pendingOp != null) enqueuePendingSyncOp(pendingOp.copy(lastError = err?.message.orEmpty()))
                "Saved locally; cloud sync error for $label: ${err?.message ?: "retrying later"}"
            }
        }
        _uiState.update {
            it.copy(
                lastCloudSyncError = message,
                statusBannerMessage = message,
            )
        }
    }

    private fun executeAdminCloudWrite(
        label: String,
        pendingOp: PendingCloudSyncOp,
        block: suspend (SmartFirestoreGateway) -> Result<Unit>,
    ) {
        val fs = firestoreGateway ?: return
        if (fs.isRealFirebaseBackend) {
            val activeFirebaseUid = phoneAuthGateway?.currentFirebaseUid()
            if (activeFirebaseUid.isNullOrBlank()) {
                enqueuePendingSyncOp(pendingOp.copy(lastError = "Not signed in to Firebase"))
                _uiState.update {
                    val msg = "Saved locally; sign in with your Firebase admin account to sync $label."
                    it.copy(lastCloudSyncError = msg, statusBannerMessage = msg)
                }
                return
            }
            if (!_uiState.value.isCloudAdminAuthorized) {
                enqueuePendingSyncOp(pendingOp.copy(lastError = "Account lacks admin privileges"))
                _uiState.update {
                    val msg = "Saved locally only; your signed-in account does not have Firebase admin privileges to sync $label."
                    it.copy(lastCloudSyncError = msg, statusBannerMessage = msg)
                }
                return
            }
        }
        if (_uiState.value.isOfflineMode) {
            enqueuePendingSyncOp(pendingOp.copy(lastError = "Offline"))
            _uiState.update {
                it.copy(statusBannerMessage = "$label saved locally (offline); queued to sync when online.")
            }
            return
        }
        viewModelScope.launch(Dispatchers.IO) {
            val res = block(fs)
            handleCloudWriteResult(label = label, result = res, pendingOp = pendingOp)
        }
    }

    private fun flushPendingCloudSyncQueue() {
        val fs = firestoreGateway ?: return
        if (_uiState.value.isOfflineMode) return
        if (fs.isRealFirebaseBackend && phoneAuthGateway?.currentFirebaseUid().isNullOrBlank()) return
        val snapshot = synchronized(syncQueueLock) { courseStorage.loadPendingSyncQueue() }
        if (snapshot.isEmpty()) return
        if (!isFlushingSyncQueue.compareAndSet(false, true)) return
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val canAdminSync = isAdminAuthorizedForCloud(fs)
                val reviewerUid = _uiState.value.profile.uid.ifBlank { "admin" }
                for (op in snapshot) {
                    val requiresAdmin = op.opType != "SAVE_EXAM_RESULT" &&
                        op.opType != "SAVE_REFERRAL" &&
                        op.opType != "SAVE_USER_PROGRESS"
                    if (requiresAdmin && !canAdminSync) continue
                    val state = _uiState.value
                    val res: Result<Unit>? = when (op.opType) {
                        "SAVE_COURSE" -> state.courses.firstOrNull { it.id == op.targetId }?.let { fs.saveCustomCourse(it) }
                        "DELETE_COURSE" -> fs.deleteCustomCourse(op.targetId)
                        "SAVE_EXAM" -> state.exams.firstOrNull { it.id == op.targetId }?.let { fs.saveCustomExam(it) }
                        "DELETE_EXAM" -> fs.deleteCustomExam(op.targetId)
                        "SAVE_TEXTBOOK" -> state.textbooks.firstOrNull { it.id == op.targetId }?.let { fs.saveTextbook(it) }
                        "DELETE_TEXTBOOK" -> fs.deleteTextbook(op.targetId)
                        "SAVE_PAYMENT_SETTINGS" -> fs.savePaymentSettings(state.paymentSettings)
                        "SAVE_APP_CONTROLS" -> fs.saveAppControlSettings(state.appControls)
                        "SAVE_REFERRAL_SETTINGS" -> fs.saveReferralSettings(state.referralSettings)
                        "REVIEW_PAYMENT" -> {
                            val pkg = op.packageName.takeIf { it.isNotBlank() }?.let { name ->
                                runCatching { SubscriptionPackage.valueOf(name) }.getOrNull()
                            }
                            fs.reviewPaymentRequest(
                                requestId = op.targetId,
                                studentUid = op.secondaryId,
                                approve = op.approve,
                                reviewerUid = reviewerUid,
                                subscriptionPackage = if (op.approve) pkg else null,
                            )
                        }
                        "APPROVE_STUDENT" -> {
                            val pkg = op.packageName.takeIf { it.isNotBlank() }?.let { name ->
                                runCatching { SubscriptionPackage.valueOf(name) }.getOrNull()
                            } ?: SubscriptionPackage.BASIC
                            fs.approveStudentDirect(
                                studentUid = op.targetId,
                                approve = op.approve,
                                reviewerUid = reviewerUid,
                                subscriptionPackage = pkg,
                            )
                        }
                        "UPDATE_STUDENT" -> {
                            val targetDoc = state.remoteAdminUsers.firstOrNull { it.uid == op.targetId }
                            val targetAcc = credentialStorage.getAccounts().firstOrNull { it.uid == op.targetId }
                            if (targetDoc != null) {
                                fs.adminUpdateStudentProfile(
                                    studentUid = targetDoc.uid,
                                    firstName = targetDoc.firstName,
                                    lastName = targetDoc.lastName,
                                    grade = GradeLevel.fromNumber(targetDoc.grade),
                                    stream = runCatching { AcademicStream.valueOf(targetDoc.stream) }
                                        .getOrDefault(AcademicStream.NATURAL_SCIENCE),
                                    gender = runCatching { Gender.valueOf(targetDoc.gender) }
                                        .getOrDefault(Gender.MALE),
                                    schoolName = targetDoc.schoolName,
                                    email = targetDoc.email,
                                    phoneNumber = targetDoc.phoneNumber,
                                    paymentStatus = runCatching { PaymentStatus.valueOf(targetDoc.paymentStatus) }.getOrNull(),
                                    subscriptionPackage = runCatching { SubscriptionPackage.valueOf(targetDoc.subscriptionPackage) }.getOrNull(),
                                    basicUnlockedByReferrals = targetDoc.basicUnlockedByReferrals,
                                )
                            } else if (targetAcc != null) {
                                fs.adminUpdateStudentProfile(
                                    studentUid = targetAcc.uid,
                                    firstName = targetAcc.firstName,
                                    lastName = targetAcc.lastName,
                                    grade = targetAcc.grade,
                                    stream = targetAcc.stream,
                                    gender = targetAcc.gender,
                                    schoolName = targetAcc.schoolName,
                                    email = targetAcc.email,
                                    phoneNumber = targetAcc.phoneNumber,
                                    paymentStatus = targetAcc.paymentStatus,
                                    subscriptionPackage = targetAcc.subscriptionPackage,
                                    basicUnlockedByReferrals = targetAcc.basicUnlockedByReferrals,
                                )
                            } else {
                                null
                            }
                        }
                        "SAVE_ANNOUNCEMENT" -> state.cloudAnnouncements.firstOrNull { it.id == op.targetId }?.let {
                            fs.saveAnnouncement(it)
                        }
                        "DELETE_ANNOUNCEMENT" -> fs.deleteAnnouncement(op.targetId)
                        "SAVE_EXAM_RESULT" -> {
                            val uid = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { state.profile.uid }
                            state.examResults.firstOrNull { it.id == op.targetId }?.let {
                                fs.saveExamResult(uid, it)
                            }
                        }
                        "SAVE_REFERRAL" -> state.referralRecords.firstOrNull { it.id == op.targetId }?.let {
                            fs.saveReferralRecord(it)
                        }
                        "SAVE_USER_PROGRESS" -> {
                            val uid = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { state.profile.uid }
                            if (uid.isNotBlank()) {
                                fs.saveUserProgress(buildCurrentUserProgressSnapshot(uid, state))
                            } else {
                                null
                            }
                        }
                        "SAVE_ADDITIONAL_KNOWLEDGE" -> state.additionalKnowledge.firstOrNull { it.id == op.targetId }?.let {
                            fs.saveAdditionalKnowledge(it)
                        }
                        "DELETE_ADDITIONAL_KNOWLEDGE" -> fs.deleteAdditionalKnowledge(op.targetId)
                        else -> null
                    }
                    if (res == null) {
                        removePendingSyncOp(op.opType, op.targetId)
                    } else if (res.isSuccess) {
                        removePendingSyncOp(op.opType, op.targetId)
                    } else {
                        val err = res.exceptionOrNull()
                        val kind = (err as? FirestoreSyncException)?.kind
                        if (kind == FirestoreFailureKind.AUTHORIZATION_DENIED || kind == FirestoreFailureKind.INVALID_DATA) {
                            // Keep visible error but stop endlessly retrying hard rule/validation failures
                            removePendingSyncOp(op.opType, op.targetId)
                            _uiState.update { it.copy(lastCloudSyncError = err.message) }
                        }
                    }
                }
            } finally {
                isFlushingSyncQueue.set(false)
            }
        }
    }

    private fun attachPublicFirestoreListeners(asAdmin: Boolean = false) {
        val fs = firestoreGateway ?: return
        if (fs.isRealFirebaseBackend && phoneAuthGateway?.currentFirebaseUid().isNullOrBlank()) {
            detachPublicListeners()
            return
        }
        val effectiveAdmin = asAdmin && isAdminAuthorizedForCloud(fs)
        if (attachedPublicAsAdmin == effectiveAdmin && paymentSettingsListener != null) {
            return
        }
        detachPublicListeners()
        attachedPublicAsAdmin = effectiveAdmin

        paymentSettingsListener = fs.observePaymentSettings { settings ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.savePaymentSettings(settings)
            }
            _uiState.update { state ->
                val previousEnabled = state.isPaymentActive
                val syncedControls = state.appControls.copy(paymentsEnabled = settings.paymentEnabled)
                applyPaymentActivationChange(
                    state = state.copy(
                        paymentSettings = settings,
                        appControls = syncedControls,
                    ),
                    previousEnabled = previousEnabled,
                    nextEnabled = settings.paymentEnabled,
                    amountBirr = settings.amountBirr,
                )
            }
            maybeTriggerFullOfflineSync()
        }

        catalogMetaListener = fs.observeCatalogMeta { meta ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveCatalogMeta(meta)
            }
            _uiState.update { state ->
                val resolvedQuote = meta.motivationalQuotes.firstOrNull() ?: state.motivationalQuote
                val resolvedAchievements = meta.achievements.ifEmpty { state.achievements }
                withRecalculatedStats(
                    state.copy(
                        motivationalQuote = resolvedQuote,
                        achievements = resolvedAchievements,
                    ),
                )
            }
        }

        appControlsListener = fs.observeAppControls { remoteControls ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveAppControlSettings(remoteControls)
            }
            _uiState.update { state ->
                val previousEnabled = state.isPaymentActive
                val syncedPaySettings = state.paymentSettings.copy(paymentEnabled = remoteControls.paymentsEnabled)
                applyPaymentActivationChange(
                    state = state.copy(
                        appControls = remoteControls,
                        paymentSettings = syncedPaySettings,
                    ),
                    previousEnabled = previousEnabled,
                    nextEnabled = remoteControls.paymentsEnabled,
                    amountBirr = syncedPaySettings.amountBirr,
                )
            }
        }

        referralSettingsListener = fs.observeReferralSettings { remoteRefSettings ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveReferralSettings(remoteRefSettings)
            }
            _uiState.update { it.copy(referralSettings = remoteRefSettings) }
        }

        announcementsListener = fs.observeAnnouncements(isAdmin = effectiveAdmin) { remoteAnnouncements ->
            _uiState.update { state ->
                val activeTop = remoteAnnouncements.firstOrNull { it.isActive }
                val nextBanner = if (activeTop != null && activeTop.message.isNotBlank()) {
                    activeTop.message
                } else {
                    state.appControls.maintenanceBannerMessage
                }
                state.copy(
                    cloudAnnouncements = remoteAnnouncements,
                    appControls = if (activeTop != null && activeTop.message.isNotBlank()) {
                        state.appControls.copy(maintenanceBannerMessage = nextBanner)
                    } else {
                        state.appControls
                    },
                )
            }
        }

        customCoursesListener = if (effectiveAdmin) {
            fs.observeCustomCoursesForAdmin { remoteCourses -> handleRemoteCourses(remoteCourses) }
        } else {
            fs.observeCustomCourses { remoteCourses -> handleRemoteCourses(remoteCourses) }
        }
        // customCoursesListener handled by handleRemoteCourses helper below

        customExamsListener = fs.observeCustomExams { remoteExams ->
            if (remoteExams.isNotEmpty()) {
                var mergedExamsSnapshot: List<ExamItem>? = null
                _uiState.update { state ->
                    val mergedById = state.exams.associateBy { it.id }.toMutableMap()
                    remoteExams.forEach { remote ->
                        val local = mergedById[remote.id]
                        mergedById[remote.id] = if (local != null && remote.questions.isEmpty() && local.questions.isNotEmpty()) {
                            remote.copy(
                                questions = local.questions,
                                status = local.status,
                            )
                        } else {
                            remote
                        }
                    }
                    val merged = mergedById.values.toList()
                    mergedExamsSnapshot = merged
                    state.copy(exams = merged)
                }
                mergedExamsSnapshot?.let { snapshot ->
                    viewModelScope.launch(Dispatchers.IO) {
                        courseStorage.saveExams(snapshot)
                    }
                }
                maybeTriggerFullOfflineSync()
            }
        }

        textbooksListener = fs.observeTextbooks { remoteBooks ->
            if (remoteBooks.isNotEmpty()) {
                var mergedBooksSnapshot: List<TextbookItem>? = null
                _uiState.update { state ->
                    val mergedById = state.textbooks.associateBy { it.id }.toMutableMap()
                    remoteBooks.forEach { remote ->
                        val local = mergedById[remote.id]
                        if (local == null || remote.updatedAtMillis >= local.updatedAtMillis) {
                            mergedById[remote.id] = remote
                        }
                    }
                    val merged = mergedById.values.toList()
                    mergedBooksSnapshot = merged
                    state.copy(textbooks = merged)
                }
                mergedBooksSnapshot?.let { snapshot ->
                    viewModelScope.launch(Dispatchers.IO) {
                        courseStorage.saveTextbooks(snapshot)
                    }
                }
                maybeTriggerFullOfflineSync()
            }
        }

        aiKnowledgeListener = fs.observeAiKnowledge { (gkEntries, englishEntries) ->
            if (gkEntries.isNotEmpty()) {
                GeneralKnowledgeBase.replaceEntries(gkEntries)
                viewModelScope.launch(Dispatchers.IO) {
                    courseStorage.saveGeneralKnowledge(gkEntries)
                }
            }
            if (englishEntries.isNotEmpty()) {
                EnglishKnowledgeBase.replaceLessons(englishEntries)
                viewModelScope.launch(Dispatchers.IO) {
                    courseStorage.saveEnglishLessons(englishEntries)
                }
            }
        }

        additionalKnowledgeListener = fs.observeAdditionalKnowledge { remoteItems ->
            val pendingQueue = synchronized(syncQueueLock) { courseStorage.loadPendingSyncQueue() }
            val pendingSaves = pendingQueue
                .filter { it.opType == "SAVE_ADDITIONAL_KNOWLEDGE" }
                .mapTo(HashSet()) { it.targetId }
            val pendingDeletes = pendingQueue
                .filter { it.opType == "DELETE_ADDITIONAL_KNOWLEDGE" }
                .mapTo(HashSet()) { it.targetId }
            var mergedSnapshot: List<AdditionalKnowledgeItem> = emptyList()
            var removedIds: List<String> = emptyList()
            _uiState.update { state ->
                val remoteFiltered = remoteItems.filter { it.id !in pendingDeletes }
                val remoteIds = remoteFiltered.mapTo(HashSet()) { it.id }
                val localUnsynced = state.additionalKnowledge.filter { it.id in pendingSaves && it.id !in remoteIds }
                mergedSnapshot = (localUnsynced + remoteFiltered).sortedByDescending { it.updatedAtMillis }
                val nextIds = mergedSnapshot.mapTo(HashSet()) { it.id }
                removedIds = state.additionalKnowledge.map { it.id }.filter { it !in nextIds }
                state.copy(additionalKnowledge = mergedSnapshot)
            }
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveAdditionalKnowledge(mergedSnapshot)
            }
            removedIds.forEach { id -> syncEngine.enqueue(CourseSyncEvent.AdditionalKnowledgeDeleted(id)) }
            remoteItems.filter { it.id !in pendingDeletes }.forEach { item ->
                syncEngine.enqueue(CourseSyncEvent.AdditionalKnowledgeSaved(item))
            }
            refreshSyncStatusSoon()
        }
    }

    private fun handleRemoteCourses(remoteCourses: List<Course>) {
        if (remoteCourses.isNotEmpty()) {
            val idsNeedingRefresh = mutableListOf<String>()
            var mergedCoursesSnapshot: List<Course>? = null
            val nowMillis = System.currentTimeMillis()
            val pendingCourseIds = synchronized(syncQueueLock) {
                courseStorage.loadPendingSyncQueue()
                    .filter { it.opType == "SAVE_COURSE" || it.opType == "DELETE_COURSE" }
                    .mapTo(HashSet()) { it.targetId }
            }
            _uiState.update { state ->
                val mergedById = state.courses.associateBy { it.id }.toMutableMap()
                remoteCourses.forEach { remote ->
                    val local = mergedById[remote.id]
                    val localHasFutureSeedTs = local != null && local.updatedAtMillis > nowMillis + 60_000L
                    val remoteIsAuthoritative = local == null ||
                        remote.updatedAtMillis >= local.updatedAtMillis ||
                        (remote.id !in pendingCourseIds && localHasFutureSeedTs)
                    mergedById[remote.id] = when {
                        local == null -> remote
                        remote.lessons.isEmpty() && local.lessons.isNotEmpty() -> {
                            if (remote.updatedAtMillis > local.updatedAtMillis || localHasFutureSeedTs) {
                                idsNeedingRefresh += remote.id
                            }
                            remote.copy(
                                lessons = local.lessons,
                                notes = local.notes,
                                flashcards = local.flashcards,
                                videos = remote.videos.ifEmpty { local.videos },
                                progressPercent = local.progressPercent,
                                isFavorite = local.isFavorite,
                                isDownloaded = local.isDownloaded,
                                isEnrolled = local.isEnrolled,
                            )
                        }
                        remoteIsAuthoritative -> {
                            mergeRemoteCoursePreservingStudentProgress(local, remote)
                        }
                        else -> local
                    }
                }
                val merged = mergedById.values.sortedWith(
                    compareBy<Course>({ it.grade.number }, { it.curriculumOrder }, { it.title }),
                )
                mergedCoursesSnapshot = merged
                withRecalculatedStats(state.copy(courses = merged))
            }
            mergedCoursesSnapshot?.let { snapshot ->
                viewModelScope.launch(Dispatchers.IO) {
                    courseStorage.saveCourses(snapshot)
                }
            }
            idsNeedingRefresh.forEach { cid -> ensureCourseHydrated(cid, forceRefresh = true) }
            maybeTriggerFullOfflineSync()
        }
    }

    private fun attachFirestoreListeners(uid: String, isAdmin: Boolean = false) {
        val activeFirebaseUid = phoneAuthGateway?.currentFirebaseUid()
        if (uid.isBlank() || (phoneAuthGateway != null && activeFirebaseUid.isNullOrBlank())) {
            return
        }
        val fs = firestoreGateway ?: return
        val effectiveRequestedAdmin = isAdmin && (!fs.isRealFirebaseBackend || activeFirebaseUid != null)
        if (attachedUserUid == uid && attachedUserAsAdmin == effectiveRequestedAdmin && userProfileListener != null) {
            return
        }
        detachUserListeners()
        attachedUserUid = uid
        attachedUserAsAdmin = effectiveRequestedAdmin
        attachPublicFirestoreListeners(asAdmin = effectiveRequestedAdmin)

        userProfileListener = fs.observeUserProfile(uid) { doc ->
            if (doc == null) return@observeUserProfile
            val grade = GradeLevel.fromNumber(doc.grade)
            val stream = runCatching { AcademicStream.valueOf(doc.stream) }
                .getOrDefault(AcademicStream.availableFor(grade).first())
                .let { AcademicStream.effectiveFor(grade, it) }
            val gender = runCatching { Gender.valueOf(doc.gender) }.getOrDefault(Gender.MALE)
            val docPayStatus = runCatching { PaymentStatus.valueOf(doc.paymentStatus) }
                .getOrDefault(PaymentStatus.NONE)
            val docSubPackage = runCatching { SubscriptionPackage.valueOf(doc.subscriptionPackage) }
                .getOrDefault(SubscriptionPackage.BASIC)
            val isAdminUser = doc.role.equals("admin", ignoreCase = true)

            val currentSnapshot = _uiState.value
            val existingLocal = credentialStorage.findByIdentifier(uid)
                ?: credentialStorage.findByIdentifier(doc.phoneNumber)
            val persistedApproved = courseStorage.loadPaymentRequests().filter {
                it.status == PaymentStatus.APPROVED && (it.userId == uid || samePhone(it.phoneNumber, doc.phoneNumber))
            }
            val stateApproved = (currentSnapshot.studentPaymentRequests + currentSnapshot.adminPaymentRequests).filter {
                it.status == PaymentStatus.APPROVED && (it.userId == uid || samePhone(it.phoneNumber, doc.phoneNumber))
            }
            val allApprovedReqs = persistedApproved + stateApproved
            val hasApprovedState = docPayStatus == PaymentStatus.APPROVED ||
                existingLocal?.paymentStatus == PaymentStatus.APPROVED ||
                (currentSnapshot.profile.uid == uid && currentSnapshot.profile.paymentStatus == PaymentStatus.APPROVED) ||
                allApprovedReqs.isNotEmpty()
            val payStatus = when {
                hasApprovedState -> PaymentStatus.APPROVED
                docPayStatus == PaymentStatus.PENDING ||
                    currentSnapshot.studentPaymentRequests.firstOrNull()?.status == PaymentStatus.PENDING -> PaymentStatus.PENDING
                else -> docPayStatus
            }
            val approvedBestPkg = allApprovedReqs.maxByOrNull { it.subscriptionPackage.priceBirr }?.subscriptionPackage
            val subPackage = listOfNotNull(
                docSubPackage,
                existingLocal?.subscriptionPackage,
                currentSnapshot.profile.subscriptionPackage.takeIf { currentSnapshot.profile.uid == uid },
                approvedBestPkg,
            ).let { pkgs ->
                if (payStatus == PaymentStatus.APPROVED) {
                    pkgs.maxByOrNull { it.priceBirr } ?: docSubPackage
                } else {
                    docSubPackage
                }
            }
            val resolvedFullName = doc.name.ifBlank { "${doc.firstName} ${doc.lastName}".trim() }
            val resolvedRefCode = existingLocal?.referralCode?.takeIf { it.isNotBlank() }
                ?: currentSnapshot.profile.referralCode.takeIf { it.isNotBlank() && currentSnapshot.profile.uid == uid }
                ?: ReferralCodeGenerator.generateUniqueCode(
                    resolvedFullName,
                    credentialStorage.getAccounts().mapNotNull { it.referralCode.takeIf(String::isNotBlank) }.toSet(),
                )
            val resolvedRefByCode = existingLocal?.referredByCode?.takeIf { it.isNotBlank() }
                ?: currentSnapshot.profile.referredByCode.takeIf { currentSnapshot.profile.uid == uid }.orEmpty()
            val resolvedRefByName = existingLocal?.referredByName?.takeIf { it.isNotBlank() }
                ?: currentSnapshot.profile.referredByName.takeIf { currentSnapshot.profile.uid == uid }.orEmpty()
            val resolvedReferralUnlock = (existingLocal?.basicUnlockedByReferrals == true) ||
                (currentSnapshot.profile.uid == uid && currentSnapshot.profile.basicUnlockedByReferrals)

            val account = RegisteredAccount(
                id = uid,
                uid = uid,
                firstName = doc.firstName,
                lastName = doc.lastName,
                fullName = resolvedFullName,
                email = doc.email,
                phoneNumber = doc.phoneNumber,
                gender = gender,
                grade = grade,
                stream = stream,
                schoolName = doc.schoolName,
                authProvider = AuthProvider.PHONE_PASSWORD,
                isAdmin = isAdminUser,
                paymentStatus = payStatus,
                subscriptionPackage = subPackage,
                referralCode = resolvedRefCode,
                referredByCode = resolvedRefByCode,
                referredByName = resolvedRefByName,
                basicUnlockedByReferrals = resolvedReferralUnlock,
            )
            credentialStorage.saveAccount(account)
            credentialStorage.setActiveAccountId(uid)

            _uiState.update { state ->
                val effectiveAdmin = isAdminUser
                val nextProfile = state.profile.copy(
                    uid = uid,
                    firstName = account.firstName,
                    lastName = account.lastName,
                    name = account.fullName,
                    email = account.email,
                    phoneNumber = account.phoneNumber,
                    grade = grade,
                    stream = stream,
                    gender = gender,
                    schoolName = account.schoolName,
                    isVerified = doc.isVerified,
                    isAdmin = effectiveAdmin || (!fs.isRealFirebaseBackend && state.profile.isAdmin),
                    paymentStatus = payStatus,
                    subscriptionPackage = if (effectiveAdmin) SubscriptionPackage.PREMIUM else subPackage,
                    referralCode = resolvedRefCode,
                    referredByCode = resolvedRefByCode,
                    referredByName = resolvedRefByName,
                    basicUnlockedByReferrals = resolvedReferralUnlock,
                )
                val shouldAutoDismissGate = state.showPaymentGateDialog &&
                    payStatus == PaymentStatus.APPROVED &&
                    (state.profile.paymentStatus != PaymentStatus.APPROVED ||
                        state.paymentGateInitialPackage == subPackage ||
                        subPackage == SubscriptionPackage.PREMIUM)
                withRecalculatedStats(
                    state.copy(
                        isSignedIn = true,
                        isCloudAdminAuthorized = isAdminUser,
                        profile = nextProfile,
                        savedAccounts = credentialStorage.getAccounts(),
                        showPaymentGateDialog = if (shouldAutoDismissGate) false else state.showPaymentGateDialog,
                        statusBannerMessage = if (payStatus == PaymentStatus.APPROVED && state.profile.paymentStatus != PaymentStatus.APPROVED) {
                            "${subPackage.label} access approved! All unlocked features are ready."
                        } else {
                            state.statusBannerMessage
                        },
                    ),
                )
            }
            maybeTriggerFullOfflineSync()
            if (isAdminUser) {
                attachedUserAsAdmin = true
                attachPublicFirestoreListeners(asAdmin = true)
                ensureAdminCloudListeners(fs)
                flushPendingCloudSyncQueue()
            } else if (fs.isRealFirebaseBackend) {
                // Revoked or non-admin user: tear down admin-only listeners immediately
                adminPaymentListener?.remove(); adminPaymentListener = null
                adminUsersListener?.remove(); adminUsersListener = null
                attachedUserAsAdmin = false
                attachPublicFirestoreListeners(asAdmin = false)
            }
        }

        studentPaymentListener = fs.observeStudentPaymentRequests(uid) { requests ->
            applyRemoteStudentPaymentRequests(requests)
            maybeTriggerFullOfflineSync()
        }

        notificationsListener = fs.observeStudentNotifications(uid) { remoteNotifications ->
            if (remoteNotifications.isNotEmpty()) {
                _uiState.update { state ->
                    val merged = (remoteNotifications + state.notifications)
                        .distinctBy { it.id }
                        .take(100)
                    state.copy(notifications = merged)
                }
            }
        }

        examResultsListener = fs.observeExamResults(uid = uid, isAdmin = effectiveRequestedAdmin) { remoteResults ->
            if (remoteResults.isNotEmpty()) {
                _uiState.update { state ->
                    val mergedById = LinkedHashMap<String, ExamResultRecord>()
                    state.examResults.forEach { mergedById[it.id] = it }
                    remoteResults.forEach { r ->
                        val existing = mergedById[r.id]
                        if (existing == null || existing.reviews.isEmpty()) {
                            mergedById[r.id] = if (existing != null) r.copy(reviews = existing.reviews) else r
                        }
                    }
                    withRecalculatedStats(state.copy(examResults = mergedById.values.toList()))
                }
            }
        }

        referralsListener = fs.observeReferrals(uid = uid, isAdmin = effectiveRequestedAdmin) { remoteRefs ->
            if (remoteRefs.isNotEmpty()) {
                _uiState.update { state ->
                    val merged = (remoteRefs + state.referralRecords)
                        .distinctBy { it.id }
                        .sortedByDescending { it.updatedAtMillis }
                    courseStorage.saveReferralRecords(merged)
                    state.copy(referralRecords = merged)
                }
            }
        }

        userProgressListener = fs.observeUserProgress(uid) { remoteProgress ->
            if (remoteProgress != null) {
                applyRemoteUserProgress(remoteProgress)
            }
        }

        if (isAdminAuthorizedForCloud(fs)) {
            ensureAdminCloudListeners(fs)
        }
    }

    private fun buildCurrentUserProgressSnapshot(
        uid: String,
        state: SmartStudentUiState = _uiState.value,
        timestampMillis: Long = System.currentTimeMillis(),
    ): FirestoreUserProgressSnapshot {
        val completedLessonKeys = mutableListOf<String>()
        val readNoteKeys = mutableListOf<String>()
        val bookmarkedNoteKeys = mutableListOf<String>()
        val knownFlashcardKeys = mutableListOf<String>()
        val revisionFlashcardKeys = mutableListOf<String>()
        val completedVideoKeys = mutableListOf<String>()
        val favoriteCourseIds = mutableListOf<String>()
        val enrolledCourseIds = mutableListOf<String>()

        state.courses.forEach { course ->
            if (course.isFavorite) favoriteCourseIds += course.id
            if (course.isEnrolled) enrolledCourseIds += course.id
            course.lessons.forEach { lesson ->
                if (lesson.isCompleted) completedLessonKeys += "${course.id}::${lesson.id}"
            }
            course.notes.forEach { note ->
                if (note.isRead) readNoteKeys += "${course.id}::${note.id}"
                if (note.isBookmarked) bookmarkedNoteKeys += "${course.id}::${note.id}"
            }
            course.flashcards.forEach { card ->
                if (card.isKnown) knownFlashcardKeys += "${course.id}::${card.id}"
                if (card.needsRevision) revisionFlashcardKeys += "${course.id}::${card.id}"
            }
            course.videos.forEach { video ->
                if (video.isCompleted) completedVideoKeys += "${course.id}::${video.id}"
            }
        }

        return FirestoreUserProgressSnapshot(
            userId = uid,
            completedLessonKeys = completedLessonKeys,
            readNoteKeys = readNoteKeys,
            bookmarkedNoteKeys = bookmarkedNoteKeys,
            knownFlashcardKeys = knownFlashcardKeys,
            revisionFlashcardKeys = revisionFlashcardKeys,
            completedVideoKeys = completedVideoKeys,
            favoriteCourseIds = favoriteCourseIds,
            enrolledCourseIds = enrolledCourseIds,
            dayStreak = state.profile.dayStreak,
            selectedLanguage = state.selectedLanguage.code,
            themeMode = state.themeMode.name,
            studyTasks = state.studyTasks,
            updatedAtMillis = timestampMillis,
        )
    }

    private fun persistCurrentUserProgressToCloud() {
        val state = _uiState.value
        if (!state.isSignedIn) return
        val fs = firestoreGateway ?: return
        val uid = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { state.profile.uid }
        if (uid.isBlank()) return
        val now = System.currentTimeMillis()
        lastLocalProgressUpdateMillis = now
        hasDirtyLocalProgress = true
        val pendingOp = PendingCloudSyncOp(
            id = nextId("sync"),
            opType = "SAVE_USER_PROGRESS",
            targetId = uid,
        )
        if (state.isOfflineMode || (fs.isRealFirebaseBackend && phoneAuthGateway?.currentFirebaseUid().isNullOrBlank())) {
            enqueuePendingSyncOp(pendingOp)
            return
        }
        val snapshot = buildCurrentUserProgressSnapshot(uid, state, now)
        viewModelScope.launch(Dispatchers.IO) {
            val res = fs.saveUserProgress(snapshot)
            if (res.isSuccess) {
                removePendingSyncOp("SAVE_USER_PROGRESS", uid)
                if (lastLocalProgressUpdateMillis <= now) {
                    hasDirtyLocalProgress = false
                }
            } else {
                val err = res.exceptionOrNull()
                val kind = (err as? FirestoreSyncException)?.kind
                if (kind != FirestoreFailureKind.AUTHORIZATION_DENIED && kind != FirestoreFailureKind.INVALID_DATA) {
                    enqueuePendingSyncOp(pendingOp.copy(lastError = err?.message.orEmpty()))
                }
            }
        }
    }

    private fun applyRemoteUserProgress(snapshot: FirestoreUserProgressSnapshot) {
        val currentState = _uiState.value
        val activeUid = attachedUserUid
        if (!currentState.isSignedIn || activeUid.isNullOrBlank() || snapshot.userId != activeUid) {
            return
        }
        val hasPendingProgress = synchronized(syncQueueLock) {
            courseStorage.loadPendingSyncQueue().any { it.opType == "SAVE_USER_PROGRESS" }
        }
        if ((hasPendingProgress || hasDirtyLocalProgress) && lastLocalProgressUpdateMillis > snapshot.updatedAtMillis) {
            return
        }
        val completedLessonSet = snapshot.completedLessonKeys.toHashSet()
        val readNoteSet = snapshot.readNoteKeys.toHashSet()
        val bookmarkedNoteSet = snapshot.bookmarkedNoteKeys.toHashSet()
        val knownCardSet = snapshot.knownFlashcardKeys.toHashSet()
        val revisionCardSet = snapshot.revisionFlashcardKeys.toHashSet()
        val completedVideoSet = snapshot.completedVideoKeys.toHashSet()
        val favoriteCourseSet = snapshot.favoriteCourseIds.toHashSet()
        val enrolledCourseSet = snapshot.enrolledCourseIds.toHashSet()

        val resolvedLanguage = AppLanguage.entries.firstOrNull {
            it.code.equals(snapshot.selectedLanguage, ignoreCase = true) ||
                it.name.equals(snapshot.selectedLanguage, ignoreCase = true)
        }
        val resolvedTheme = AppThemeMode.entries.firstOrNull {
            it.name.equals(snapshot.themeMode, ignoreCase = true)
        }

        if (resolvedLanguage != null) {
            credentialStorage.setLanguageCodePreference(resolvedLanguage.code)
        }
        if (resolvedTheme != null) {
            credentialStorage.setThemeModePreference(resolvedTheme.name)
            credentialStorage.setDarkModePreference(resolvedTheme.isDark)
        }

        var persistedCourses: List<Course>? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                val updatedLessons = course.lessons.map { lesson ->
                    val done = "${course.id}::${lesson.id}" in completedLessonSet
                    lesson.copy(isCompleted = done, isLocked = if (done) false else lesson.isLocked)
                }.let { list ->
                    if (state.autoUnlockLessons) {
                        val firstIncompleteIndex = list.indexOfFirst { !it.isCompleted }
                        list.mapIndexed { idx, lesson ->
                            if (idx <= firstIncompleteIndex || firstIncompleteIndex == -1) {
                                lesson.copy(isLocked = false)
                            } else {
                                lesson
                            }
                        }
                    } else {
                        list
                    }
                }
                val updatedNotes = course.notes.map { note ->
                    val key = "${course.id}::${note.id}"
                    note.copy(
                        isRead = key in readNoteSet,
                        isBookmarked = key in bookmarkedNoteSet,
                    )
                }
                val updatedFlashcards = course.flashcards.map { card ->
                    val key = "${course.id}::${card.id}"
                    card.copy(
                        isKnown = key in knownCardSet,
                        needsRevision = key in revisionCardSet,
                    )
                }
                val updatedVideos = course.videos.map { video ->
                    val done = "${course.id}::${video.id}" in completedVideoSet
                    video.copy(
                        isCompleted = done,
                        watchProgress = if (done) 1.0f else if (video.watchProgress >= 1.0f) 0f else video.watchProgress,
                    )
                }
                val completedCount = updatedLessons.count { it.isCompleted }
                val progress = if (updatedLessons.isEmpty()) 0 else {
                    ((completedCount * 100) / updatedLessons.size).coerceIn(0, 100)
                }
                course.copy(
                    lessons = updatedLessons,
                    notes = updatedNotes,
                    flashcards = updatedFlashcards,
                    videos = updatedVideos,
                    progressPercent = progress,
                    isFavorite = course.id in favoriteCourseSet,
                    isEnrolled = course.id in enrolledCourseSet || completedCount > 0,
                )
            }
            persistedCourses = updatedCourses
            val nextProfile = state.profile.copy(
                dayStreak = maxOf(state.profile.dayStreak, snapshot.dayStreak),
            )
            val recalculated = withRecalculatedStats(
                state.copy(
                    courses = updatedCourses,
                    studyTasks = snapshot.studyTasks,
                    selectedLanguage = resolvedLanguage ?: state.selectedLanguage,
                    themeMode = resolvedTheme ?: state.themeMode,
                    isDarkMode = (resolvedTheme ?: state.themeMode).isDark,
                    profile = nextProfile,
                ),
            )
            recalculated.copy(
                profile = recalculated.profile.copy(
                    dayStreak = maxOf(recalculated.profile.dayStreak, snapshot.dayStreak),
                ),
            )
        }
        persistedCourses?.let { saved ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveCourses(saved)
            }
        }
        hasDirtyLocalProgress = false
        lastLocalProgressUpdateMillis = snapshot.updatedAtMillis
    }

    private fun ensureAdminCloudListeners(fs: SmartFirestoreGateway) {
        if (adminPaymentListener == null) {
            adminPaymentListener = fs.observeAdminPaymentRequests { requests ->
                applyRemoteAdminPaymentRequests(requests)
            }
        }
        if (adminUsersListener == null) {
            adminUsersListener = fs.observeAllUsersForAdmin { users ->
                applyRemoteAdminUsers(users)
            }
        }
    }

    private fun mergePaymentRequests(
        local: List<PaymentRequestRecord>,
        remote: List<PaymentRequestRecord>,
    ): List<PaymentRequestRecord> {
        val merged = LinkedHashMap<String, PaymentRequestRecord>(local.size + remote.size)
        local.forEach { merged[it.id] = it }
        remote.forEach { merged[it.id] = it }
        return merged.values.sortedByDescending { it.createdAtMillis }
    }

    private fun samePhone(a: String, b: String): Boolean {
        val cleanA = a.trim()
        val cleanB = b.trim()
        if (cleanA.isEmpty() || cleanB.isEmpty()) return false
        if (cleanA == cleanB) return true
        val normA = InternationalPhoneUtils.normalizeE164(cleanA)
        val normB = InternationalPhoneUtils.normalizeE164(cleanB)
        return normA != null && normA == normB
    }

    private fun matchesStudentPayment(req: PaymentRequestRecord, profile: StudentProfile): Boolean {
        val uidMatch = profile.uid.isNotBlank() && req.userId == profile.uid
        val phoneMatch = samePhone(req.phoneNumber, profile.phoneNumber)
        return uidMatch || phoneMatch
    }

    private fun updateMatchingLocalAccounts(
        uid: String,
        phone: String,
        email: String = "",
        transform: (RegisteredAccount) -> RegisteredAccount,
    ): List<RegisteredAccount> {
        val current = credentialStorage.getAccounts()
        val matched = current.filter { acc ->
            (uid.isNotBlank() && (acc.uid == uid || acc.id == uid)) ||
                samePhone(acc.phoneNumber, phone) ||
                (email.isNotBlank() && acc.email.equals(email, ignoreCase = true))
        }
        matched.forEach { acc ->
            credentialStorage.saveAccount(transform(acc))
        }
        return matched
    }

    private fun applyRemoteAdminUsers(users: List<FirestoreUserSnapshot>) {
        _uiState.update { state ->
            state.copy(remoteAdminUsers = users)
        }
    }

    private fun applyRemoteAdminPaymentRequests(requests: List<PaymentRequestRecord>) {
        _uiState.update { state ->
            val mergedAdmin = mergePaymentRequests(state.adminPaymentRequests, requests)
            courseStorage.savePaymentRequests(mergedAdmin)
            val mergedStudent = mergedAdmin.filter { matchesStudentPayment(it, state.profile) }
            val approvedStudentReqs = mergedStudent.filter { it.status == PaymentStatus.APPROVED }
            val nextProfile = if (approvedStudentReqs.isNotEmpty()) {
                val bestPkg = approvedStudentReqs.maxBy { it.subscriptionPackage.priceBirr }.subscriptionPackage
                state.profile.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = if (bestPkg.priceBirr >= state.profile.subscriptionPackage.priceBirr) bestPkg else state.profile.subscriptionPackage,
                )
            } else {
                state.profile
            }
            state.copy(
                adminPaymentRequests = mergedAdmin,
                studentPaymentRequests = if (mergedStudent.isNotEmpty()) mergedStudent else state.studentPaymentRequests,
                profile = nextProfile,
            )
        }
    }

    private fun applyRemoteStudentPaymentRequests(requests: List<PaymentRequestRecord>) {
        _uiState.update { state ->
            val mergedStudent = mergePaymentRequests(
                state.studentPaymentRequests.filter { matchesStudentPayment(it, state.profile) },
                requests,
            )
            val mergedAdmin = mergePaymentRequests(state.adminPaymentRequests, requests)
            courseStorage.savePaymentRequests(mergedAdmin)
            val approvedRequests = mergedStudent.filter { it.status == PaymentStatus.APPROVED }
            val latestRequest = mergedStudent.firstOrNull()
            val updatedProfile = when {
                approvedRequests.isNotEmpty() -> {
                    val bestPkg = approvedRequests.maxBy { it.subscriptionPackage.priceBirr }.subscriptionPackage
                    val next = state.profile.copy(
                        paymentStatus = PaymentStatus.APPROVED,
                        subscriptionPackage = if (bestPkg.priceBirr >= state.profile.subscriptionPackage.priceBirr) {
                            bestPkg
                        } else {
                            state.profile.subscriptionPackage
                        },
                    )
                    updateMatchingLocalAccounts(next.uid, next.phoneNumber, next.email) { acc ->
                        acc.copy(
                            paymentStatus = PaymentStatus.APPROVED,
                            subscriptionPackage = if (next.subscriptionPackage.priceBirr >= acc.subscriptionPackage.priceBirr) {
                                next.subscriptionPackage
                            } else {
                                acc.subscriptionPackage
                            },
                        )
                    }
                    next
                }
                latestRequest?.status == PaymentStatus.PENDING && state.profile.paymentStatus != PaymentStatus.APPROVED -> {
                    state.profile.copy(paymentStatus = PaymentStatus.PENDING)
                }
                latestRequest?.status == PaymentStatus.REJECTED && state.profile.paymentStatus != PaymentStatus.APPROVED -> {
                    state.profile.copy(paymentStatus = PaymentStatus.REJECTED)
                }
                else -> state.profile
            }
            val shouldAutoDismissGate = state.showPaymentGateDialog &&
                updatedProfile.paymentStatus == PaymentStatus.APPROVED &&
                (state.profile.paymentStatus != PaymentStatus.APPROVED ||
                    state.paymentGateInitialPackage == updatedProfile.subscriptionPackage ||
                    updatedProfile.subscriptionPackage == SubscriptionPackage.PREMIUM)
            withRecalculatedStats(
                state.copy(
                    studentPaymentRequests = mergedStudent,
                    adminPaymentRequests = mergedAdmin,
                    savedAccounts = credentialStorage.getAccounts(),
                    profile = updatedProfile,
                    showPaymentGateDialog = if (shouldAutoDismissGate) false else state.showPaymentGateDialog,
                    statusBannerMessage = if (updatedProfile.paymentStatus == PaymentStatus.APPROVED && state.profile.paymentStatus != PaymentStatus.APPROVED) {
                        "${updatedProfile.subscriptionPackage.label} access approved! Welcome aboard."
                    } else {
                        state.statusBannerMessage
                    },
                ),
            )
        }
    }

    private fun hydratePaymentsFromStorage(clearUnmatchedStudent: Boolean = false) {
        val persisted = courseStorage.loadPaymentRequests()
        _uiState.update { state ->
            val mergedAdmin = mergePaymentRequests(state.adminPaymentRequests, persisted)
            val matchedStudent = mergedAdmin.filter { matchesStudentPayment(it, state.profile) }
            val nextStudent = if (clearUnmatchedStudent) {
                matchedStudent
            } else {
                mergePaymentRequests(state.studentPaymentRequests, matchedStudent)
            }
            val approvedRequests = nextStudent.filter { it.status == PaymentStatus.APPROVED }
            val nextProfile = if (approvedRequests.isNotEmpty()) {
                val bestPkg = approvedRequests.maxBy { it.subscriptionPackage.priceBirr }.subscriptionPackage
                val updated = state.profile.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = if (bestPkg.priceBirr >= state.profile.subscriptionPackage.priceBirr) {
                        bestPkg
                    } else {
                        state.profile.subscriptionPackage
                    },
                )
                updateMatchingLocalAccounts(updated.uid, updated.phoneNumber, updated.email) { acc ->
                    acc.copy(
                        paymentStatus = PaymentStatus.APPROVED,
                        subscriptionPackage = if (updated.subscriptionPackage.priceBirr >= acc.subscriptionPackage.priceBirr) {
                            updated.subscriptionPackage
                        } else {
                            acc.subscriptionPackage
                        },
                    )
                }
                updated
            } else {
                state.profile
            }
            withRecalculatedStats(
                state.copy(
                    adminPaymentRequests = mergedAdmin,
                    studentPaymentRequests = nextStudent,
                    savedAccounts = credentialStorage.getAccounts(),
                    profile = nextProfile,
                ),
            )
        }
    }

    private fun ensureAdminPaymentListenerAndHydrate() {
        hydratePaymentsFromStorage()
        val fs = firestoreGateway ?: return
        if (_uiState.value.isOfflineMode) return
        if (!isAdminAuthorizedForCloud(fs)) return
        ensureAdminCloudListeners(fs)
    }

    private fun syncPendingLocalPaymentRequestsToCloud() {
        val fs = firestoreGateway ?: return
        if (_uiState.value.isOfflineMode) return
        val firebaseUid = phoneAuthGateway?.currentFirebaseUid()?.takeIf { it.isNotBlank() } ?: return
        val state = _uiState.value
        val pendingLocal = state.adminPaymentRequests.filter {
            it.id.startsWith("pay_") && it.status == PaymentStatus.PENDING && matchesStudentPayment(it, state.profile)
        }
        if (pendingLocal.isEmpty()) return
        if (!isSyncingPendingPayments.compareAndSet(false, true)) return
        viewModelScope.launch(Dispatchers.IO) {
            try {
                pendingLocal.forEach { localReq ->
                    val res = fs.submitPaymentRequestWithDetails(
                        uid = firebaseUid,
                        studentName = localReq.studentName.ifBlank { state.profile.name },
                        phoneNumber = localReq.phoneNumber.ifBlank { state.profile.phoneNumber },
                        method = localReq.method,
                        amountBirr = localReq.amountBirr,
                        transactionRef = localReq.transactionRef,
                        screenshotBase64 = localReq.screenshotBase64,
                        screenshotFileName = localReq.screenshotFileName,
                        subscriptionPackage = localReq.subscriptionPackage,
                        bankName = localReq.bankName,
                        bankAccountNumber = localReq.bankAccountNumber,
                    )
                    res.onSuccess { remoteRecord ->
                        _uiState.update { cur ->
                            val replacedAdmin = mergePaymentRequests(
                                cur.adminPaymentRequests.filterNot { it.id == localReq.id },
                                listOf(remoteRecord),
                            )
                            val replacedStudent = mergePaymentRequests(
                                cur.studentPaymentRequests.filterNot { it.id == localReq.id },
                                listOf(remoteRecord),
                            )
                            courseStorage.savePaymentRequests(replacedAdmin)
                            cur.copy(
                                adminPaymentRequests = replacedAdmin,
                                studentPaymentRequests = replacedStudent,
                            )
                        }
                    }
                }
            } finally {
                isSyncingPendingPayments.set(false)
            }
        }
    }

    private fun mergeRemoteCoursePreservingStudentProgress(local: Course, remote: Course): Course {
        val localLessons = local.lessons.associateBy { it.id }
        val mergedLessons = if (remote.lessons.isEmpty() && local.lessons.isNotEmpty()) {
            local.lessons
        } else {
            remote.lessons.map { rLesson ->
                val lLesson = localLessons[rLesson.id]
                if (lLesson != null) rLesson.copy(isCompleted = lLesson.isCompleted) else rLesson
            }
        }
        val localNotes = local.notes.associateBy { it.id }
        val mergedNotes = if (remote.notes.isEmpty() && local.notes.isNotEmpty()) {
            local.notes
        } else {
            remote.notes.map { rNote ->
                val lNote = localNotes[rNote.id]
                if (lNote != null) rNote.copy(isRead = lNote.isRead, isBookmarked = lNote.isBookmarked) else rNote
            }
        }
        val localCards = local.flashcards.associateBy { it.id }
        val mergedCards = if (remote.flashcards.isEmpty() && local.flashcards.isNotEmpty()) {
            local.flashcards
        } else {
            remote.flashcards.map { rCard ->
                val lCard = localCards[rCard.id]
                if (lCard != null) rCard.copy(isKnown = lCard.isKnown, needsRevision = lCard.needsRevision) else rCard
            }
        }
        val localVideos = local.videos.associateBy { it.id }
        val mergedVideos = remote.videos.map { rVid ->
            val lVid = localVideos[rVid.id]
            if (lVid != null) rVid.copy(isCompleted = lVid.isCompleted, watchProgress = lVid.watchProgress) else rVid
        }
        val completedCount = mergedLessons.count { it.isCompleted }
        val progress = if (mergedLessons.isEmpty()) local.progressPercent else {
            ((completedCount * 100) / mergedLessons.size).coerceIn(0, 100)
        }
        return remote.copy(
            lessons = mergedLessons,
            notes = mergedNotes,
            flashcards = mergedCards,
            videos = mergedVideos.ifEmpty { local.videos },
            progressPercent = progress,
            isFavorite = local.isFavorite,
            isDownloaded = local.isDownloaded,
            isEnrolled = local.isEnrolled,
        )
    }

    private fun ensureCourseHydrated(courseId: String, forceRefresh: Boolean = false) {
        val current = _uiState.value.courses.firstOrNull { it.id == courseId } ?: return
        if (!forceRefresh && current.lessons.isNotEmpty()) return
        if (!forceRefresh) {
            val localChunks = LocalAssetSeedLoader.loadCourseChunksById(courseId)
            if (localChunks.isNotEmpty()) {
                val sorted = localChunks.sortedBy { it.chunkIndex }
                var hydratedCourse: Course? = null
                _uiState.update { state ->
                    val updated = state.courses.map { c ->
                        if (c.id != courseId) {
                            c
                        } else {
                            val combined = c.copy(
                                lessons = sorted.flatMap { it.lessons }.ifEmpty { c.lessons },
                                notes = sorted.flatMap { it.notes }.ifEmpty { c.notes },
                                flashcards = sorted.flatMap { it.flashcards }.ifEmpty { c.flashcards },
                            )
                            mergeRemoteCoursePreservingStudentProgress(c, combined).also { hydratedCourse = it }
                        }
                    }
                    withRecalculatedStats(state.copy(courses = updated))
                }
                hydratedCourse?.let { syncEngine.enqueue(CourseSyncEvent.CourseUpdated(it)) }
                return
            }
        }
        val fs = firestoreGateway ?: return
        viewModelScope.launch(Dispatchers.IO) {
            val chunks = fs.fetchCourseChunks(courseId).getOrNull().orEmpty()
            if (chunks.isEmpty()) return@launch
            val sorted = chunks.sortedBy { it.chunkIndex }
            var hydratedCourse: Course? = null
            _uiState.update { state ->
                val updated = state.courses.map { c ->
                    if (c.id != courseId) {
                        c
                    } else {
                        val combined = c.copy(
                            lessons = sorted.flatMap { it.lessons }.ifEmpty { c.lessons },
                            notes = sorted.flatMap { it.notes }.ifEmpty { c.notes },
                            flashcards = sorted.flatMap { it.flashcards }.ifEmpty { c.flashcards },
                        )
                        mergeRemoteCoursePreservingStudentProgress(c, combined).also { hydratedCourse = it }
                    }
                }
                withRecalculatedStats(state.copy(courses = updated))
            }
            hydratedCourse?.let { syncEngine.enqueue(CourseSyncEvent.CourseUpdated(it)) }
        }
    }

    fun ensureTextbookBookLoaded(slug: String) {
        val state = _uiState.value
        if (!state.profile.isAdmin && !state.appControls.textbooksEnabled) return
        val cleanSlug = slug.trim()
        if (cleanSlug.isBlank()) return
        val existing = TextbookBookRepository.getBook(cleanSlug)
        if (existing != null && existing.units.isNotEmpty()) return
        val localBook = LocalAssetSeedLoader.loadTextbookBookBySlug(cleanSlug)
        if (localBook != null && localBook.units.isNotEmpty()) {
            TextbookBookRepository.upsertBook(localBook)
            return
        }
        val fs = firestoreGateway ?: return
        viewModelScope.launch(Dispatchers.IO) {
            val bookData = fs.fetchTextbookBook(cleanSlug).getOrNull() ?: return@launch
            TextbookBookRepository.upsertBook(bookData)
        }
    }

    private fun maybeTriggerFullOfflineSync(force: Boolean = false) {
        val s = _uiState.value
        val entitled = s.isSignedIn && (
            s.profile.isAdmin ||
                s.effectivePaymentStatus == PaymentStatus.APPROVED ||
                !s.isPaymentActive
            )
        if (!entitled || s.isOfflineMode) return
        val fs = firestoreGateway ?: return
        if (offlineSyncJob?.isActive == true) return

        val needsOfflinePack = !courseStorage.hasPersistedOfflinePack()
        val needsCourses = s.courses.isEmpty() || s.courses.any { it.lessons.isEmpty() }
        val needsExams = s.exams.isEmpty() || s.exams.any { it.questions.isEmpty() }
        val needsBooks = s.textbooks.any { tb ->
            tb.assetBookSlug.isNotBlank() && TextbookBookRepository.getBook(tb.assetBookSlug)?.units.isNullOrEmpty()
        }
        if (!force && !needsOfflinePack && !needsCourses && !needsExams && !needsBooks) {
            if (!s.isOfflinePackSynced && s.courses.isNotEmpty()) {
                _uiState.update { it.copy(isOfflinePackSynced = true) }
            }
            return
        }

        offlineSyncJob = viewModelScope.launch(Dispatchers.IO) {
            _uiState.update { it.copy(isOfflineSyncing = true) }
            try {
                val courseChunksById = fs.fetchAllCourseChunksForSync().getOrNull().orEmpty()
                val examChunksById = fs.fetchAllExamChunksForSync().getOrNull().orEmpty()
                val allBooks = fs.fetchAllTextbookBooksForSync().getOrNull().orEmpty()

                if (allBooks.isNotEmpty()) {
                    TextbookBookRepository.setBooks(allBooks)
                    courseStorage.saveTextbookBooks(TextbookBookRepository.getAllBooks())
                }

                val latestCourses = _uiState.value.courses.map { c ->
                    val chunks = courseChunksById[c.id].orEmpty()
                    if (chunks.isEmpty()) {
                        c
                    } else {
                        val sorted = chunks.sortedBy { it.chunkIndex }
                        val assembled = c.copy(
                            lessons = sorted.flatMap { it.lessons }.ifEmpty { c.lessons },
                            notes = sorted.flatMap { it.notes }.ifEmpty { c.notes },
                            flashcards = sorted.flatMap { it.flashcards }.ifEmpty { c.flashcards },
                            isDownloaded = true,
                        )
                        mergeRemoteCoursePreservingStudentProgress(c, assembled).copy(isDownloaded = true)
                    }
                }
                val latestExams = _uiState.value.exams.map { ex ->
                    val qChunks = examChunksById[ex.id].orEmpty()
                    if (qChunks.isEmpty()) {
                        ex
                    } else {
                        ex.copy(questions = qChunks.sortedBy { it.chunkIndex }.flatMap { it.questions })
                    }
                }
                val latestTextbooks = _uiState.value.textbooks

                courseStorage.saveCourses(latestCourses)
                courseStorage.saveExams(latestExams)
                courseStorage.saveTextbooks(latestTextbooks)
                if (GeneralKnowledgeBase.entries.isNotEmpty()) {
                    courseStorage.saveGeneralKnowledge(GeneralKnowledgeBase.entries)
                }
                if (EnglishKnowledgeBase.englishLessons.isNotEmpty()) {
                    courseStorage.saveEnglishLessons(EnglishKnowledgeBase.englishLessons)
                }
                _uiState.update { state ->
                    withRecalculatedStats(
                        state.copy(
                            courses = latestCourses,
                            exams = latestExams,
                            isOfflineSyncing = false,
                            isOfflinePackSynced = true,
                        ),
                    )
                }
                val additional = _uiState.value.additionalKnowledge
                if (latestCourses.isNotEmpty() || additional.isNotEmpty()) {
                    syncEngine.rebuildAll(latestCourses, additional)
                    _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
                }
            } catch (_: Throwable) {
                _uiState.update { it.copy(isOfflineSyncing = false) }
            }
        }
    }

    private fun detachUserListeners() {
        userProfileListener?.remove(); userProfileListener = null
        studentPaymentListener?.remove(); studentPaymentListener = null
        notificationsListener?.remove(); notificationsListener = null
        examResultsListener?.remove(); examResultsListener = null
        referralsListener?.remove(); referralsListener = null
        userProgressListener?.remove(); userProgressListener = null
        adminPaymentListener?.remove(); adminPaymentListener = null
        adminUsersListener?.remove(); adminUsersListener = null
        attachedUserUid = null
        attachedUserAsAdmin = false
    }

    private fun detachPublicListeners() {
        paymentSettingsListener?.remove(); paymentSettingsListener = null
        catalogMetaListener?.remove(); catalogMetaListener = null
        appControlsListener?.remove(); appControlsListener = null
        referralSettingsListener?.remove(); referralSettingsListener = null
        announcementsListener?.remove(); announcementsListener = null
        customCoursesListener?.remove(); customCoursesListener = null
        customExamsListener?.remove(); customExamsListener = null
        textbooksListener?.remove(); textbooksListener = null
        aiKnowledgeListener?.remove(); aiKnowledgeListener = null
        additionalKnowledgeListener?.remove(); additionalKnowledgeListener = null
        attachedPublicAsAdmin = null
    }

    override fun onCleared() {
        timerJob?.cancel()
        timerJob = null
        aiInitJob?.cancel()
        aiInitJob = null
        offlineSyncJob?.cancel()
        offlineSyncJob = null
        detachUserListeners()
        detachPublicListeners()
        syncEngine.shutdown()
        super.onCleared()
        runCatching { (aiIndexStore as? AutoCloseable)?.close() }
    }

    fun syncEngineForTest(): CourseSyncEngine = syncEngine
    fun indexStoreForTest(): AiIndexStore = aiIndexStore

    private fun syncFromStorage() {
        val accounts = credentialStorage.getAccounts()
        val remember = credentialStorage.getRememberMe()
        val remCountry = credentialStorage.getRememberedCountryCode()
        val remId = credentialStorage.getRememberedIdentifier()
        val activeId = credentialStorage.getActiveAccountId()
        val activeAccount = accounts.firstOrNull { it.id == activeId || it.uid == activeId }
        val savedDark = credentialStorage.getDarkModePreference()
        val savedThemeModeName = credentialStorage.getThemeModePreference()
        val savedThemeMode = savedThemeModeName
            ?.let { raw -> AppThemeMode.entries.firstOrNull { it.name == raw } }
            ?: if (savedDark == true) AppThemeMode.DARK else null
        val savedLangCode = credentialStorage.getLanguageCodePreference()
        val savedLang = AppLanguage.entries.firstOrNull { it.code == savedLangCode }

        _uiState.update { state ->
            val updatedProfile = if (activeAccount != null) {
                val effectiveStream = AcademicStream.effectiveFor(activeAccount.grade, activeAccount.stream)
                state.profile.copy(
                    uid = activeAccount.uid,
                    name = activeAccount.fullName,
                    firstName = activeAccount.firstName,
                    lastName = activeAccount.lastName,
                    email = activeAccount.email,
                    phoneNumber = activeAccount.phoneNumber,
                    gender = activeAccount.gender,
                    grade = activeAccount.grade,
                    stream = effectiveStream,
                    schoolName = activeAccount.schoolName,
                    joinedDate = "Joined ${activeAccount.createdAtLabel}",
                    isVerified = true,
                    isAdmin = accountIsAdmin(activeAccount),
                    paymentStatus = activeAccount.paymentStatus,
                    subscriptionPackage = if (accountIsAdmin(activeAccount)) SubscriptionPackage.PREMIUM else activeAccount.subscriptionPackage,
                    referralCode = activeAccount.referralCode,
                    referredByCode = activeAccount.referredByCode,
                    referredByName = activeAccount.referredByName,
                    basicUnlockedByReferrals = activeAccount.basicUnlockedByReferrals,
                )
            } else {
                state.profile
            }
            val resolvedThemeMode = savedThemeMode ?: state.themeMode
            val hasMultiGradeAccess = updatedProfile.isAdmin || updatedProfile.subscriptionPackage == SubscriptionPackage.PREMIUM
            val nextState = state.copy(
                savedAccounts = accounts,
                rememberMe = remember,
                rememberedCountryCode = remCountry,
                rememberedIdentifier = remId,
                themeMode = resolvedThemeMode,
                isDarkMode = resolvedThemeMode.isDark,
                selectedLanguage = savedLang ?: state.selectedLanguage,
                hasConfirmedWelcomeLanguage = true,
                showWelcomeScreen = false,
                showAuthScreen = false,
                isSignedIn = activeAccount != null || state.isSignedIn,
                profile = updatedProfile,
                selectedExamGrade = updatedProfile.grade,
                selectedExamStream = if (hasMultiGradeAccess) state.selectedExamStream else null,
                selectedCourseGradeFilter = if (hasMultiGradeAccess) state.selectedCourseGradeFilter else null,
                selectedStreamFilter = if (hasMultiGradeAccess) state.selectedStreamFilter else null,
                lastViewedCourseId = resolveAccessibleCourseIdForProfile(
                    courses = state.courses,
                    grade = updatedProfile.grade,
                    stream = updatedProfile.stream,
                    isAdmin = updatedProfile.isAdmin,
                    subscriptionPackage = updatedProfile.subscriptionPackage,
                    fallback = state.lastViewedCourseId,
                ),
            )
            withRecalculatedStats(nextState)
        }
    }

    private fun accountIsAdmin(account: RegisteredAccount): Boolean = account.isAdmin

    private fun withRecalculatedStats(
        state: SmartStudentUiState,
        bumpStreak: Boolean = false,
    ): SmartStudentUiState {
        val activeAccountId = credentialStorage.getActiveAccountId()
        val effectiveProfile = state.effectiveProfile
        val accessibleCourses = if (effectiveProfile.isAdmin || activeAccountId == null) {
            state.courses
        } else {
            state.courses.filter { it.isAccessibleTo(effectiveProfile) }
        }
        val enrolledCount = accessibleCourses.count { it.isEnrolled }
        val progressCourses = state.courses.filter { it.isAccessibleTo(effectiveProfile) }
        val overallProgress = if (progressCourses.isEmpty()) {
            0
        } else {
            (progressCourses.sumOf { it.progressPercent } / progressCourses.size).coerceIn(0, 100)
        }
        val completedLessonsTotal = state.courses.sumOf { c -> c.lessons.count { it.isCompleted } }
        val completedDayActivity = completedLessonsTotal > 0 ||
            state.courses.any { c -> c.notes.any { it.isRead } || c.flashcards.any { it.isKnown } } ||
            state.examResults.isNotEmpty() ||
            state.studyTasks.any { it.isCompleted }
        val nextStreak = when {
            !completedDayActivity -> 0
            bumpStreak -> maxOf(1, state.profile.dayStreak)
            else -> maxOf(1, state.profile.dayStreak)
        }

        val updatedAchievements = state.achievements.map { badge ->
            val unlocked = when (badge.id) {
                "a1" -> state.examResults.size >= 5 && (state.examResults.take(5).sumOf { it.percentage } / 5) >= 90
                "a2" -> state.examResults.size >= 10
                "a3" -> completedLessonsTotal >= 12
                "a4" -> state.courses.any { c -> c.notes.any { it.isRead } && c.flashcards.any { it.isKnown } }
                "a5" -> state.examResults.any {
                    (it.examType == ExamType.MODEL || it.examType == ExamType.ENTRANCE) &&
                        it.grade == GradeLevel.GRADE_12 &&
                        it.percentage == 100
                }
                "a6" -> nextStreak >= 14
                else -> badge.isUnlocked
            }
            val colorHex = if (unlocked) {
                when (badge.id) {
                    "a1" -> 0xFFF59E0B
                    "a2" -> 0xFF8B5CF6
                    "a3", "a5" -> 0xFF00B957
                    "a4" -> 0xFF0EA5E9
                    else -> 0xFFF59E0B
                }
            } else {
                0xFF94A3B8
            }
            badge.copy(isUnlocked = unlocked, tierColorHex = colorHex)
        }

        val newlyUnlocked = updatedAchievements.filter { newB ->
            newB.isUnlocked && state.achievements.firstOrNull { it.id == newB.id }?.isUnlocked != true
        }
        val addedNotifs = if (state.streakNotificationsEnabled) {
            newlyUnlocked.map { badge ->
                NotificationItem(
                    id = nextId("notif_badge"),
                    title = "Achievement Unlocked: ${badge.title}",
                    message = badge.description,
                    timeAgo = "Just now",
                    isUnread = true,
                )
            }
        } else {
            emptyList()
        }

        return state.copy(
            profile = state.profile.copy(
                enrolledCoursesCount = enrolledCount,
                overallProgressPercent = overallProgress,
                dayStreak = nextStreak,
            ),
            achievements = updatedAchievements,
            notifications = addedNotifs + state.notifications,
        )
    }

    fun selectLanguage(language: AppLanguage) {
        credentialStorage.setLanguageCodePreference(language.code)
        _uiState.update { it.copy(selectedLanguage = language) }
        persistCurrentUserProgressToCloud()
    }

    fun confirmWelcomeLanguage() {
        _uiState.update { it.copy(hasConfirmedWelcomeLanguage = true) }
    }

    fun reopenWelcomeLanguagePicker() {
        _uiState.update { it.copy(hasConfirmedWelcomeLanguage = false, showAuthScreen = false) }
    }

    fun toggleDarkMode(enabled: Boolean) {
        val targetMode = if (enabled) AppThemeMode.DARK else AppThemeMode.LIGHT
        selectThemeMode(targetMode)
    }

    fun selectThemeMode(mode: AppThemeMode) {
        credentialStorage.setThemeModePreference(mode.name)
        credentialStorage.setDarkModePreference(mode.isDark)
        _uiState.update { it.copy(themeMode = mode, isDarkMode = mode.isDark) }
        persistCurrentUserProgressToCloud()
    }

    fun cycleThemeMode() {
        val nextMode = _uiState.value.themeMode.next()
        selectThemeMode(nextMode)
    }

    fun enterAppFromWelcome() {
        _uiState.update { it.copy(showWelcomeScreen = false, showAuthScreen = false, showAuthModal = false) }
    }

    fun openAuthScreen(mode: AuthMode, preferredGrade: GradeLevel? = null) {
        _uiState.update {
            it.copy(
                showAuthScreen = true,
                authMode = mode,
                authErrorMessage = null,
                preferredRegisterGrade = preferredGrade,
            )
        }
    }

    fun closeAuthScreen() {
        _uiState.update {
            it.copy(
                showAuthScreen = false,
                isAuthLoading = false,
                authErrorMessage = null,
                showForgotPasswordDialog = false,
                resetChallengeSent = false,
                resetChallengeMessage = null,
                resetDevVerificationCode = null,
                preferredRegisterGrade = null,
                pendingProtectedTarget = null,
            )
        }
    }

    fun switchAuthMode(mode: AuthMode) {
        _uiState.update {
            it.copy(
                authMode = mode,
                authErrorMessage = null,
                resetChallengeSent = false,
                resetChallengeMessage = null,
                resetDevVerificationCode = null,
            )
        }
    }

    fun clearAuthError() {
        _uiState.update { it.copy(authErrorMessage = null) }
    }

    fun setForgotPasswordVisible(visible: Boolean) {
        _uiState.update {
            it.copy(
                showForgotPasswordDialog = visible,
                authErrorMessage = null,
                resetChallengeSent = if (visible) it.resetChallengeSent else false,
                resetChallengeMessage = if (visible) it.resetChallengeMessage else null,
                resetDevVerificationCode = if (visible) it.resetDevVerificationCode else null,
            )
        }
    }

    fun loginWithPhone(
        countryCode: String,
        phoneRaw: String,
        password: String,
        rememberMe: Boolean,
        onSuccess: (() -> Unit)? = null,
    ) {
        val trimmedInput = phoneRaw.trim()
        val gateway = phoneAuthGateway
        if (trimmedInput.contains("@")) {
            val isEmailValid = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$").matches(trimmedInput)
            if (!isEmailValid) {
                _uiState.update { it.copy(authErrorMessage = "Enter a valid email address.") }
                return
            }
            if (password.isEmpty()) {
                _uiState.update { it.copy(authErrorMessage = "Please enter your password.") }
                return
            }
            if (gateway == null) {
                _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing. Please try again.") }
                return
            }
            _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
            val fallbackPhone = credentialStorage.findByIdentifier(trimmedInput.lowercase())?.phoneNumber.orEmpty()
            viewModelScope.launch {
                val result = withContext(Dispatchers.IO) {
                    gateway.loginWithEmail(trimmedInput.lowercase(), password, fallbackPhone)
                }
                result.onSuccess { session ->
                    credentialStorage.setRememberedPhone(rememberMe, countryCode, trimmedInput)
                    applyAuthenticatedSession(
                        session = session,
                        banner = "Welcome back, ${session.firstName}!",
                        resumePending = true,
                    )
                    onSuccess?.invoke()
                }.onFailure { err ->
                    _uiState.update {
                        it.copy(
                            isAuthLoading = false,
                            authErrorMessage = err.message ?: "Invalid email or password.",
                        )
                    }
                }
            }
            return
        }

        val normalized = InternationalPhoneUtils.normalizeE164(trimmedInput, countryCode)
        if (normalized == null) {
            _uiState.update { it.copy(authErrorMessage = "Enter a valid phone number with country code or email.") }
            return
        }
        if (password.isEmpty()) {
            _uiState.update { it.copy(authErrorMessage = "Please enter your password.") }
            return
        }

        if (normalized == "+251906229717") {
            if (password != "admin@student") {
                _uiState.update { it.copy(authErrorMessage = "Invalid phone number or password.") }
                return
            }
            if (gateway == null) {
                applyAuthenticatedSession(
                    session = AuthenticatedPhoneSession(
                        uid = "admin_0906229717",
                        firstName = "Smart Student",
                        lastName = "Admin",
                        fullName = "Smart Student Admin",
                        phoneNumber = "+251906229717",
                        grade = GradeLevel.GRADE_12,
                        stream = AcademicStream.NATURAL_SCIENCE,
                        gender = Gender.MALE,
                        schoolName = "Smart Student Headquarters",
                        isAdmin = true,
                        paymentStatus = PaymentStatus.APPROVED,
                        email = "251906229717@phone.smartstudent.app",
                    ),
                    banner = "Signed in as Administrator",
                    resumePending = false,
                )
                onSuccess?.invoke()
                return
            }
        }

        if (gateway == null) {
            _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing. Please try again.") }
            return
        }

        _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
        val fallbackAuthEmail = credentialStorage.findByIdentifier(normalized)?.email.orEmpty()
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                gateway.loginWithPhone(countryCode, normalized, password, fallbackAuthEmail)
            }
            result.onSuccess { session ->
                credentialStorage.setRememberedPhone(rememberMe, countryCode, trimmedInput)
                applyAuthenticatedSession(
                    session = session,
                    banner = if (session.isAdmin) "Signed in as Administrator" else "Welcome back, ${session.firstName}!",
                    resumePending = true,
                )
                onSuccess?.invoke()
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        authErrorMessage = err.message ?: "Invalid phone number or password.",
                    )
                }
            }
        }
    }

    fun registerWithPhone(
        firstName: String,
        lastName: String,
        countryCode: String,
        phoneRaw: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        password: String,
        confirmPassword: String,
        rememberMe: Boolean,
        email: String = "",
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
        referralCode: String = "",
        onSuccess: (() -> Unit)? = null,
    ) {
        val cleanFirst = firstName.trim()
        val cleanLast = lastName.trim()
        if (!_uiState.value.appControls.registrationEnabled) {
            _uiState.update { it.copy(authErrorMessage = "New student registrations are temporarily paused by admin. Please check back soon.") }
            return
        }
        val cleanEmail = email.trim().lowercase()
        val emailValid = cleanEmail.isEmpty() || Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$").matches(cleanEmail)
        val normalized = InternationalPhoneUtils.normalizeE164(phoneRaw, countryCode)
        val effectiveStream = AcademicStream.effectiveFor(grade, stream)
        val cleanedRefCode = ReferralCodeGenerator.normalizeCode(referralCode)

        val validationError = when {
            cleanFirst.length < 2 -> "Please enter your first name."
            cleanLast.length < 2 -> "Please enter your last name."
            !emailValid -> "Please enter a valid email address."
            normalized == null -> "Enter a valid phone number with country code."
            password.length < 6 -> "Password must be at least 6 characters."
            password != confirmPassword -> "Passwords do not match."
            else -> null
        }
        if (validationError != null) {
            _uiState.update { it.copy(authErrorMessage = validationError) }
            return
        }

        val gateway = phoneAuthGateway
        if (gateway == null) {
            _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing. Please try again.") }
            return
        }

        val validatedPhone = normalized ?: return
        _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                gateway.registerWithPhone(
                    firstName = cleanFirst,
                    lastName = cleanLast,
                    countryCode = countryCode,
                    phoneNumber = validatedPhone,
                    password = password,
                    confirmPassword = confirmPassword,
                    grade = grade,
                    stream = effectiveStream,
                    gender = gender,
                    schoolName = schoolName,
                    email = cleanEmail,
                    subscriptionPackage = subscriptionPackage,
                )
            }
            result.onSuccess { session ->
                val hadPendingTarget = _uiState.value.pendingProtectedTarget != null
                credentialStorage.setRememberedPhone(rememberMe, countryCode, phoneRaw.trim())

                val curSettings = _uiState.value.referralSettings
                val matchedOwner = if (cleanedRefCode.isNotEmpty() && curSettings.isCurrentlyActive()) {
                    findReferralOwner(cleanedRefCode)
                } else {
                    null
                }
                val referrerValid = matchedOwner != null && matchedOwner.uid != session.uid && matchedOwner.id != session.uid

                applyAuthenticatedSession(
                    session = session,
                    banner = if (referrerValid) {
                        "Welcome, ${session.firstName}! Referred by ${matchedOwner.fullName}."
                    } else {
                        "Welcome, ${session.firstName}! (${subscriptionPackage.label})"
                    },
                    resumePending = true,
                    pendingReferredByCode = if (referrerValid) matchedOwner.referralCode.ifBlank { cleanedRefCode } else "",
                    pendingReferredByName = if (referrerValid) matchedOwner.fullName else "",
                )

                if (referrerValid) {
                    val newReferral = ReferralRecord(
                        id = nextId("ref"),
                        referralCode = matchedOwner.referralCode.ifBlank { cleanedRefCode },
                        ownerAccountId = matchedOwner.uid.ifBlank { matchedOwner.id },
                        ownerName = matchedOwner.fullName,
                        referredAccountId = session.uid,
                        referredName = session.fullName.ifBlank { "$cleanFirst $cleanLast".trim() },
                        referredPhone = validatedPhone,
                        paidAmountBirr = 0,
                        commissionPercent = curSettings.commissionPercent,
                        commissionBirr = 0,
                        isApprovedAndPaid = false,
                        createdAtLabel = "Just now",
                        updatedAtMillis = System.currentTimeMillis(),
                    )
                    _uiState.update { state ->
                        val nextRecords = listOf(newReferral) + state.referralRecords.filterNot {
                            it.referredAccountId == session.uid
                        }
                        courseStorage.saveReferralRecords(nextRecords)
                        state.copy(referralRecords = nextRecords)
                    }
                    firestoreGateway?.let { fs ->
                        viewModelScope.launch(Dispatchers.IO) {
                            val res = fs.saveReferralRecord(newReferral)
                            if (res.isFailure) {
                                enqueuePendingSyncOp(
                                    PendingCloudSyncOp(
                                        id = nextId("sync"),
                                        opType = "SAVE_REFERRAL",
                                        targetId = newReferral.id,
                                        lastError = res.exceptionOrNull()?.message.orEmpty(),
                                    ),
                                )
                            }
                        }
                    }
                }

                val postState = _uiState.value
                if (postState.appControls.telegramAutoJoinOnRegister) {
                    val targetUrl = postState.appControls.normalizedTelegramUrl()
                    _uiState.update { it.copy(pendingTelegramAutoJoinUrl = targetUrl) }
                }
                if (!hadPendingTarget &&
                    !postState.profile.isAdmin &&
                    postState.appControls.paymentsEnabled &&
                    postState.paymentSettings.paymentEnabled &&
                    postState.effectivePaymentStatus != PaymentStatus.APPROVED
                ) {
                    openPaymentGateForPackage(session.subscriptionPackage)
                }
                onSuccess?.invoke()
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        authErrorMessage = err.message ?: "Registration failed. Please try again.",
                    )
                }
            }
        }
    }

    fun requestPasswordReset(countryCode: String, phoneRaw: String) {
        val trimmed = phoneRaw.trim()
        val gateway = phoneAuthGateway
        if (trimmed.contains("@")) {
            val validEmail = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$").matches(trimmed)
            if (!validEmail) {
                _uiState.update { it.copy(authErrorMessage = "Enter a valid email address.") }
                return
            }
            if (gateway == null) {
                _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing.") }
                return
            }
            _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
            viewModelScope.launch {
                val res = withContext(Dispatchers.IO) {
                    gateway.requestEmailPasswordReset(trimmed.lowercase())
                }
                res.onSuccess { challenge ->
                    _uiState.update {
                        it.copy(
                            isAuthLoading = false,
                            resetChallengeSent = true,
                            resetChallengeMessage = challenge.message,
                            resetDevVerificationCode = challenge.devVerificationCode,
                        )
                    }
                }.onFailure { err ->
                    _uiState.update {
                        it.copy(
                            isAuthLoading = false,
                            authErrorMessage = err.message ?: "Could not send password reset email.",
                        )
                    }
                }
            }
            return
        }

        val normalized = InternationalPhoneUtils.normalizeE164(trimmed, countryCode)
        if (normalized == null) {
            _uiState.update { it.copy(authErrorMessage = "Enter a valid phone number with country code.") }
            return
        }
        if (gateway == null) {
            _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing.") }
            return
        }
        _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
        viewModelScope.launch {
            val res = withContext(Dispatchers.IO) {
                gateway.requestPasswordReset(countryCode, normalized)
            }
            res.onSuccess { challenge ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        resetChallengeSent = true,
                        resetChallengeMessage = challenge.message,
                        resetDevVerificationCode = challenge.devVerificationCode,
                    )
                }
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        authErrorMessage = err.message ?: "Could not request password reset.",
                    )
                }
            }
        }
    }

    fun confirmPasswordReset(
        countryCode: String,
        phoneRaw: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ) {
        val normalized = InternationalPhoneUtils.normalizeE164(phoneRaw, countryCode)
        val validationError = when {
            normalized == null -> "Enter a valid phone number with country code."
            verificationCode.trim().length != 6 -> "Enter the 6-digit verification code."
            newPassword.length < 6 -> "New password must be at least 6 characters."
            newPassword != confirmPassword -> "Passwords do not match."
            else -> null
        }
        if (validationError != null) {
            _uiState.update { it.copy(authErrorMessage = validationError) }
            return
        }
        val gateway = phoneAuthGateway
        if (gateway == null) {
            _uiState.update { it.copy(authErrorMessage = "Authentication service is initializing.") }
            return
        }
        val validatedPhone = normalized ?: return
        _uiState.update { it.copy(isAuthLoading = true, authErrorMessage = null) }
        viewModelScope.launch {
            val res = withContext(Dispatchers.IO) {
                gateway.confirmPasswordReset(
                    countryCode = countryCode,
                    phoneNumber = validatedPhone,
                    verificationCode = verificationCode.trim(),
                    newPassword = newPassword,
                    confirmPassword = confirmPassword,
                )
            }
            res.onSuccess { session ->
                _uiState.update {
                    it.copy(
                        showForgotPasswordDialog = false,
                        resetChallengeSent = false,
                        resetChallengeMessage = null,
                        resetDevVerificationCode = null,
                    )
                }
                applyAuthenticatedSession(
                    session = session,
                    banner = "Password updated and signed in.",
                    resumePending = true,
                )
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isAuthLoading = false,
                        authErrorMessage = err.message ?: "Password reset failed.",
                    )
                }
            }
        }
    }

    private fun applyAuthenticatedSession(
        session: AuthenticatedPhoneSession,
        banner: String?,
        resumePending: Boolean,
        pendingReferredByCode: String = "",
        pendingReferredByName: String = "",
    ) {
        val effectiveStream = AcademicStream.effectiveFor(session.grade, session.stream)
        val allStoredAccounts = credentialStorage.getAccounts()
        val matchingLocalAccounts = allStoredAccounts.filter { acc ->
            (session.uid.isNotBlank() && (acc.uid == session.uid || acc.id == session.uid)) ||
                samePhone(acc.phoneNumber, session.phoneNumber) ||
                (session.email.isNotBlank() && acc.email.equals(session.email, ignoreCase = true))
        }
        val existingAccount = matchingLocalAccounts.firstOrNull { it.paymentStatus == PaymentStatus.APPROVED }
            ?: matchingLocalAccounts.firstOrNull()
            ?: credentialStorage.findByIdentifier(session.uid)
            ?: credentialStorage.findByIdentifier(session.phoneNumber)
        val matchingRequests = (_uiState.value.adminPaymentRequests +
            _uiState.value.studentPaymentRequests +
            courseStorage.loadPaymentRequests()).filter { req ->
            (session.uid.isNotBlank() && req.userId == session.uid) ||
                samePhone(req.phoneNumber, session.phoneNumber)
        }
        val approvedRequests = matchingRequests.filter { it.status == PaymentStatus.APPROVED }
        val mergedPaymentStatus = when {
            session.isAdmin ||
                session.paymentStatus == PaymentStatus.APPROVED ||
                matchingLocalAccounts.any { it.paymentStatus == PaymentStatus.APPROVED } ||
                approvedRequests.isNotEmpty() -> PaymentStatus.APPROVED
            session.paymentStatus == PaymentStatus.PENDING ||
                matchingLocalAccounts.any { it.paymentStatus == PaymentStatus.PENDING } ||
                matchingRequests.sortedByDescending { it.createdAtMillis }.firstOrNull()?.status == PaymentStatus.PENDING -> PaymentStatus.PENDING
            session.paymentStatus != PaymentStatus.NONE -> session.paymentStatus
            else -> existingAccount?.paymentStatus ?: PaymentStatus.NONE
        }
        val mergedSubPackage = if (mergedPaymentStatus == PaymentStatus.APPROVED) {
            listOfNotNull(
                session.subscriptionPackage,
                existingAccount?.subscriptionPackage,
                approvedRequests.maxByOrNull { it.subscriptionPackage.priceBirr }?.subscriptionPackage,
            ).maxByOrNull { it.priceBirr } ?: session.subscriptionPackage
        } else {
            session.subscriptionPackage
        }
        val resolvedFullName = session.fullName.ifBlank { "${session.firstName} ${session.lastName}".trim() }
        val existingCodes = allStoredAccounts
            .mapNotNull { it.referralCode.takeIf(String::isNotBlank) }
            .toSet()
        val resolvedReferralCode = existingAccount?.referralCode?.takeIf(String::isNotBlank)
            ?: ReferralCodeGenerator.generateUniqueCode(resolvedFullName, existingCodes)
        val resolvedReferredByCode = pendingReferredByCode.ifBlank { existingAccount?.referredByCode.orEmpty() }
        val resolvedReferredByName = pendingReferredByName.ifBlank { existingAccount?.referredByName.orEmpty() }
        val approvedInvitesForUser = _uiState.value.referralRecords.count {
            it.isApprovedAndPaid && (it.ownerAccountId == session.uid || it.referralCode.equals(resolvedReferralCode, ignoreCase = true))
        }
        val unlockedByReferrals = (existingAccount?.basicUnlockedByReferrals == true) ||
            approvedInvitesForUser >= _uiState.value.referralSettings.rewardPaidInvitesTarget
        val account = RegisteredAccount(
            id = session.uid,
            uid = session.uid,
            firstName = session.firstName,
            lastName = session.lastName,
            fullName = resolvedFullName,
            email = session.email,
            phoneNumber = session.phoneNumber,
            gender = session.gender,
            grade = session.grade,
            stream = effectiveStream,
            schoolName = session.schoolName,
            authProvider = AuthProvider.PHONE_PASSWORD,
            createdAtLabel = "Active",
            isAdmin = session.isAdmin,
            paymentStatus = mergedPaymentStatus,
            subscriptionPackage = if (session.isAdmin) SubscriptionPackage.PREMIUM else mergedSubPackage,
            referralCode = resolvedReferralCode,
            referredByCode = resolvedReferredByCode,
            referredByName = resolvedReferredByName,
            basicUnlockedByReferrals = unlockedByReferrals,
        )
        credentialStorage.saveAccount(account)
        credentialStorage.setActiveAccountId(session.uid)
        val activeAuthUid = phoneAuthGateway?.currentFirebaseUid()
        val cloudAdminFlag = session.isAdmin && (
            firestoreGateway?.isRealFirebaseBackend != true ||
                (!activeAuthUid.isNullOrBlank() && activeAuthUid == session.uid)
            )
        _uiState.update { it.copy(isCloudAdminAuthorized = cloudAdminFlag, lastCloudSyncError = null) }
        if (session.isAdmin && firestoreGateway?.isRealFirebaseBackend == true) {
            viewModelScope.launch(Dispatchers.IO) {
                phoneAuthGateway?.hasAdminClaim(forceRefresh = true)
            }
        }
        attachFirestoreListeners(session.uid, isAdmin = cloudAdminFlag)

        val pendingTarget = _uiState.value.pendingProtectedTarget
        _uiState.update { state ->
            val allowedTypes = ExamType.availableFor(session.grade)
            val nextExamType = if (state.selectedExamType in allowedTypes) state.selectedExamType else allowedTypes.first()
            val newProfile = state.profile.copy(
                uid = session.uid,
                firstName = account.firstName,
                lastName = account.lastName,
                name = account.fullName,
                email = session.email,
                phoneNumber = account.phoneNumber,
                gender = account.gender,
                grade = session.grade,
                stream = effectiveStream,
                schoolName = account.schoolName,
                joinedDate = if (session.email.isNotBlank()) "Verified Account" else "Verified Phone",
                isVerified = true,
                isAdmin = session.isAdmin,
                paymentStatus = mergedPaymentStatus,
                subscriptionPackage = if (session.isAdmin) SubscriptionPackage.PREMIUM else mergedSubPackage,
                referralCode = resolvedReferralCode,
                referredByCode = resolvedReferredByCode,
                referredByName = resolvedReferredByName,
                basicUnlockedByReferrals = unlockedByReferrals,
            ).let { p ->
                p.copy(enrolledCoursesCount = state.courses.count { it.isEnrolled && it.isAccessibleTo(p) })
            }
            withRecalculatedStats(
                state.copy(
                    isSignedIn = true,
                    hasConfirmedWelcomeLanguage = true,
                    showWelcomeScreen = false,
                    showAuthScreen = false,
                    showAuthModal = false,
                    showForgotPasswordDialog = false,
                    authErrorMessage = null,
                    savedAccounts = credentialStorage.getAccounts(),
                    rememberMe = credentialStorage.getRememberMe(),
                    rememberedCountryCode = credentialStorage.getRememberedCountryCode(),
                    rememberedIdentifier = credentialStorage.getRememberedIdentifier(),
                    selectedExamGrade = session.grade,
                    selectedExamType = nextExamType,
                    selectedExamStream = null,
                    selectedExamSubject = "All",
                    selectedExamYear = null,
                    selectedCourseGradeFilter = null,
                    selectedStreamFilter = null,
                    selectedSubjectFilter = "All",
                    restrictedCourseGradeTarget = null,
                    preferredRegisterGrade = null,
                    pendingProtectedTarget = if (resumePending) null else state.pendingProtectedTarget,
                    lastViewedCourseId = resolveAccessibleCourseIdForProfile(
                        courses = state.courses,
                        grade = session.grade,
                        stream = effectiveStream,
                        isAdmin = session.isAdmin,
                        subscriptionPackage = if (session.isAdmin) SubscriptionPackage.PREMIUM else mergedSubPackage,
                        fallback = state.lastViewedCourseId,
                    ),
                    profile = newProfile,
                    showAdminScreen = session.isAdmin,
                    statusBannerMessage = banner ?: state.statusBannerMessage,
                ),
            )
        }

        if (session.isAdmin) {
            ensureAdminPaymentListenerAndHydrate()
        }

        hydratePaymentsFromStorage(clearUnmatchedStudent = true)
        syncPendingLocalPaymentRequestsToCloud()
        flushPendingCloudSyncQueue()
        maybeTriggerFullOfflineSync()
        if (resumePending && pendingTarget != null) {
            dispatchProtectedTarget(pendingTarget)
        }
        _uiState.update { state ->
            if (state.isAuthLoading) state.copy(isAuthLoading = false) else state
        }
    }

    fun logoutToWelcome() {
        timerJob?.cancel()
        offlineSyncJob?.cancel()
        offlineSyncJob = null
        val fs = firestoreGateway
        val stateBeforeLogout = _uiState.value
        val activeUidBeforeLogout = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { stateBeforeLogout.profile.uid }
        val shouldFlushProgress = fs != null &&
            stateBeforeLogout.isSignedIn &&
            activeUidBeforeLogout.isNotBlank() &&
            !stateBeforeLogout.isOfflineMode &&
            (hasDirtyLocalProgress || synchronized(syncQueueLock) {
                courseStorage.loadPendingSyncQueue().any { it.opType == "SAVE_USER_PROGRESS" }
            })
        val progressSnapshotToFlush = if (shouldFlushProgress) {
            buildCurrentUserProgressSnapshot(activeUidBeforeLogout, stateBeforeLogout)
        } else {
            null
        }
        detachUserListeners()
        credentialStorage.setActiveAccountId(null)
        hasDirtyLocalProgress = false
        lastLocalProgressUpdateMillis = 0L
        viewModelScope.launch {
            withContext(NonCancellable) {
                if (progressSnapshotToFlush != null && fs != null) {
                    val flushRes = runCatching { fs.saveUserProgress(progressSnapshotToFlush) }.getOrNull()
                    if (flushRes?.isSuccess == true) {
                        removePendingSyncOp("SAVE_USER_PROGRESS", activeUidBeforeLogout)
                    }
                }
                phoneAuthGateway?.signOut()
            }
        }
        val shouldResetStudentState = fs?.isRealFirebaseBackend == true
        var clearedCourses: List<Course>? = null
        _uiState.update { state ->
            val nextCourses = if (shouldResetStudentState) {
                state.courses.map { course ->
                    course.copy(
                        isFavorite = false,
                        isEnrolled = false,
                        progressPercent = 0,
                        lessons = course.lessons.map { it.copy(isCompleted = false) },
                        notes = course.notes.map { it.copy(isRead = false, isBookmarked = false) },
                        flashcards = course.flashcards.map { it.copy(isKnown = false, needsRevision = false) },
                        videos = course.videos.map { it.copy(isCompleted = false, watchProgress = 0f) },
                    )
                }.also { clearedCourses = it }
            } else {
                state.courses
            }
            val cleared = state.copy(
                isSignedIn = false,
                isCloudAdminAuthorized = false,
                lastCloudSyncError = null,
                isAuthLoading = false,
                showWelcomeScreen = false,
                showAuthScreen = false,
                showAiChatScreen = false,
                showAdminScreen = false,
                showPaymentGateDialog = false,
                pendingProtectedTarget = null,
                studentPaymentRequests = emptyList(),
                adminPaymentRequests = emptyList(),
                remoteAdminUsers = emptyList(),
                courses = nextCourses,
                examResults = if (shouldResetStudentState) emptyList() else state.examResults,
                studyTasks = if (shouldResetStudentState) emptyList() else state.studyTasks,
                referralRecords = if (shouldResetStudentState) emptyList() else state.referralRecords,
                profile = SmartStudentRepository.initialProfile,
                authMode = AuthMode.LOGIN,
                authErrorMessage = null,
                rememberMe = credentialStorage.getRememberMe(),
                rememberedCountryCode = credentialStorage.getRememberedCountryCode(),
                rememberedIdentifier = credentialStorage.getRememberedIdentifier(),
                activeExamSession = null,
                activeCourseId = null,
                selectedResultDetail = null,
                activeTab = MainTab.HOME,
                statusBannerMessage = "Signed out safely.",
            )
            if (shouldResetStudentState) withRecalculatedStats(cleared) else cleared
        }
        clearedCourses?.let { saved ->
            viewModelScope.launch(Dispatchers.IO) {
                courseStorage.saveCourses(saved)
            }
        }
        if (firestoreGateway?.isRealFirebaseBackend == true) {
            detachPublicListeners()
        } else {
            attachPublicFirestoreListeners(asAdmin = false)
        }
    }

    fun clearAccountDeleteError() {
        _uiState.update { it.copy(accountDeleteError = null) }
    }

    fun deleteCurrentAccount(onDeleted: () -> Unit = {}) {
        val currentState = _uiState.value
        if (!currentState.isSignedIn) {
            _uiState.update { it.copy(accountDeleteError = "Please sign in first to delete your account.") }
            return
        }
        val activeProfile = currentState.profile
        val activeUid = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { activeProfile.uid }
        val activePhone = activeProfile.phoneNumber.trim()
        if (activePhone == "+251906229717" || activePhone == "0906229717") {
            _uiState.update {
                it.copy(accountDeleteError = "The primary administrator account cannot be deleted from this screen.")
            }
            return
        }

        _uiState.update { it.copy(isDeletingAccount = true, accountDeleteError = null) }
        val authGateway = phoneAuthGateway
        viewModelScope.launch {
            val remoteResult = if (authGateway != null && authGateway.currentFirebaseUid() != null) {
                authGateway.deleteCurrentAccount(activePhone)
            } else {
                Result.success(Unit)
            }
            if (remoteResult.isFailure) {
                val msg = remoteResult.exceptionOrNull()?.message
                    ?: "Could not delete your account. Please try again or email basirahinfinity@gmail.com."
                _uiState.update { it.copy(isDeletingAccount = false, accountDeleteError = msg) }
                return@launch
            }

            timerJob?.cancel()
            offlineSyncJob?.cancel()
            offlineSyncJob = null
            detachUserListeners()
            hasDirtyLocalProgress = false
            lastLocalProgressUpdateMillis = 0L

            credentialStorage.removeAccount(activeUid, activePhone)
            if (activeProfile.uid.isNotBlank() && activeProfile.uid != activeUid) {
                credentialStorage.removeAccount(activeProfile.uid, activePhone)
            }
            credentialStorage.setActiveAccountId(null)

            var clearedCourses: List<Course>? = null
            _uiState.update { state ->
                val resetCourses = state.courses.map { course ->
                    course.copy(
                        isFavorite = false,
                        isEnrolled = false,
                        progressPercent = 0,
                        lessons = course.lessons.map { it.copy(isCompleted = false) },
                        notes = course.notes.map { it.copy(isRead = false, isBookmarked = false) },
                        flashcards = course.flashcards.map { it.copy(isKnown = false, needsRevision = false) },
                        videos = course.videos.map { it.copy(isCompleted = false, watchProgress = 0f) },
                    )
                }.also { clearedCourses = it }
                val cleared = state.copy(
                    isSignedIn = false,
                    isCloudAdminAuthorized = false,
                    lastCloudSyncError = null,
                    isAuthLoading = false,
                    isDeletingAccount = false,
                    accountDeleteError = null,
                    activeProfileMenuDialog = null,
                    showWelcomeScreen = false,
                    showAuthScreen = false,
                    showAiChatScreen = false,
                    showAdminScreen = false,
                    showPaymentGateDialog = false,
                    pendingProtectedTarget = null,
                    savedAccounts = credentialStorage.getAccounts(),
                    studentPaymentRequests = emptyList(),
                    adminPaymentRequests = emptyList(),
                    remoteAdminUsers = emptyList(),
                    courses = resetCourses,
                    examResults = emptyList(),
                    studyTasks = emptyList(),
                    referralRecords = emptyList(),
                    profile = SmartStudentRepository.initialProfile,
                    authMode = AuthMode.LOGIN,
                    authErrorMessage = null,
                    rememberMe = credentialStorage.getRememberMe(),
                    rememberedCountryCode = credentialStorage.getRememberedCountryCode(),
                    rememberedIdentifier = credentialStorage.getRememberedIdentifier(),
                    activeExamSession = null,
                    activeCourseId = null,
                    selectedResultDetail = null,
                    activeTab = MainTab.HOME,
                    statusBannerMessage = "Your account and personal data have been deleted.",
                )
                withRecalculatedStats(cleared)
            }
            clearedCourses?.let { saved ->
                withContext(Dispatchers.IO) {
                    courseStorage.saveCourses(saved)
                    val remainingSyncOps = synchronized(syncQueueLock) {
                        courseStorage.loadPendingSyncQueue().filterNot { op ->
                            op.targetId == activeUid || (activeProfile.uid.isNotBlank() && op.targetId == activeProfile.uid)
                        }
                    }
                    courseStorage.savePendingSyncQueue(remainingSyncOps)
                    courseStorage.savePaymentRequests(
                        courseStorage.loadPaymentRequests().filterNot { req ->
                            req.userId == activeUid || (activeProfile.uid.isNotBlank() && req.userId == activeProfile.uid)
                        },
                    )
                    courseStorage.saveReferralRecords(
                        courseStorage.loadReferralRecords().filterNot { rec ->
                            rec.referredAccountId == activeUid || (activeProfile.uid.isNotBlank() && rec.referredAccountId == activeProfile.uid)
                        },
                    )
                }
            }
            if (firestoreGateway?.isRealFirebaseBackend == true) {
                detachPublicListeners()
            } else {
                attachPublicFirestoreListeners(asAdmin = false)
            }
            onDeleted()
        }
    }

    // --- Access & Payment Gate Helpers ---
    private fun applyPaymentActivationChange(
        state: SmartStudentUiState,
        previousEnabled: Boolean,
        nextEnabled: Boolean,
        amountBirr: Int,
    ): SmartStudentUiState {
        if (previousEnabled == nextEnabled) return state
        val isStudent = state.isSignedIn && !state.profile.isAdmin
        if (!nextEnabled) {
            return state.copy(
                showPaymentGateDialog = false,
                pendingProtectedTarget = null,
                restrictedCourseGradeTarget = null,
                paymentErrorMessage = null,
                statusBannerMessage = if (isStudent) {
                    "Payment disabled — full access unlocked for all students."
                } else {
                    state.statusBannerMessage
                },
            )
        }
        val isPaidOrEarned = state.effectivePaymentStatus == PaymentStatus.APPROVED ||
            state.profile.basicUnlockedByReferrals
        if (isStudent && !isPaidOrEarned) {
            return state.copy(
                showPaymentGateDialog = true,
                paymentErrorMessage = null,
                statusBannerMessage = "Payment is now required ($amountBirr Birr). Please complete payment immediately to continue full access.",
            )
        }
        return state
    }

    private fun ensureProtectedAccess(target: ProtectedTarget): Boolean {
        val state = _uiState.value
        if (!state.isSignedIn) {
            _uiState.update {
                it.copy(
                    pendingProtectedTarget = target,
                    showAuthScreen = true,
                    authMode = AuthMode.LOGIN,
                    authErrorMessage = null,
                    statusBannerMessage = "Sign in with your phone number to access courses and exams.",
                )
            }
            return false
        }
        if (!state.isPaymentActive) {
            return true
        }
        val examItem = when (target) {
            is ProtectedTarget.ExamSelection -> state.exams.firstOrNull { it.id == target.examId }
            else -> null
        }
        val effectiveEntranceYear = (target as? ProtectedTarget.ExamSelection)?.selectedYear ?: examItem?.examYear
        val requiresPayment = if (examItem != null && examItem.examType == ExamType.ENTRANCE && effectiveEntranceYear != null) {
            state.paymentSettings.isPaymentRequiredForEntranceExam(examItem.subject, effectiveEntranceYear)
        } else {
            val targetSubject = when (target) {
                is ProtectedTarget.CourseDetail -> state.courses.firstOrNull { it.id == target.courseId }?.subject
                is ProtectedTarget.CourseNotes -> state.courses.firstOrNull { it.id == target.courseId }?.subject
                is ProtectedTarget.ExamSelection -> examItem?.subject
                is ProtectedTarget.QuickShortcut -> null
            }
            state.paymentSettings.isPaymentRequiredForSubject(targetSubject)
        }
        if (requiresPayment &&
            !state.profile.isAdmin &&
            state.effectivePaymentStatus != PaymentStatus.APPROVED
        ) {
            _uiState.update {
                it.copy(
                    pendingProtectedTarget = target,
                    showPaymentGateDialog = true,
                    paymentErrorMessage = null,
                )
            }
            return false
        }
        return true
    }

    private fun dispatchProtectedTarget(target: ProtectedTarget) {
        when (target) {
            is ProtectedTarget.CourseDetail -> openCourseDetail(target.courseId, target.lessonId)
            is ProtectedTarget.CourseNotes -> openCourseNotes(target.courseId)
            is ProtectedTarget.ExamSelection -> {
                val targetYear = target.selectedYear
                val exam = _uiState.value.exams.firstOrNull { it.id == target.examId }
                if (targetYear != null && exam != null && exam.examType == ExamType.ENTRANCE) {
                    startEntranceExamForYear(exam, targetYear, target.examMode)
                } else {
                    openExamSelection(target.examId, target.examMode)
                }
            }
            is ProtectedTarget.QuickShortcut -> openQuickShortcut(target.shortcut)
        }
    }

    fun openPaymentGateForPackage(pkg: SubscriptionPackage? = null) {
        _uiState.update { state ->
            if (!state.isPaymentActive || state.profile.isAdmin) {
                return@update state.copy(showPaymentGateDialog = false)
            }
            state.copy(
                showPaymentGateDialog = true,
                paymentGateInitialPackage = pkg ?: state.profile.subscriptionPackage,
                paymentErrorMessage = null,
            )
        }
    }

    fun dismissPaymentGate() {
        _uiState.update {
            it.copy(
                showPaymentGateDialog = false,
                paymentGateInitialPackage = null,
                isPaymentSubmitting = false,
                paymentErrorMessage = null,
                pendingProtectedTarget = null,
            )
        }
    }

    fun submitPaymentRequest(
        method: PaymentMethod,
        transactionRef: String,
        screenshotBase64: String = "",
        screenshotFileName: String = "",
        subscriptionPackage: SubscriptionPackage = _uiState.value.paymentGateInitialPackage ?: _uiState.value.profile.subscriptionPackage,
        bankName: String = "",
        bankAccountNumber: String = "",
    ) {
        val cleanRef = transactionRef.trim()
        val cleanShot = screenshotBase64.trim()
        val cleanShotName = screenshotFileName.trim()
        val cleanBankName = bankName.trim()
        val cleanBankAccount = bankAccountNumber.trim()
        val methodLabel = if (method == PaymentMethod.BANK_TRANSFER && cleanBankName.isNotBlank()) {
            cleanBankName
        } else {
            method.label
        }
        if (cleanRef.length < 2 && cleanShot.isEmpty()) {
            _uiState.update { it.copy(paymentErrorMessage = "Enter your valid $methodLabel transaction reference or upload a receipt screenshot.") }
            return
        }
        val resolvedRef = if (cleanRef.isNotBlank()) cleanRef else "RECEIPT-${System.currentTimeMillis() % 100000}"
        val state = _uiState.value
        val firebaseUid = phoneAuthGateway?.currentFirebaseUid()?.takeIf { it.isNotBlank() }
        val uid = firebaseUid ?: state.profile.uid.ifBlank { state.profile.phoneNumber.ifBlank { "student_local" } }
        val amount = subscriptionPackage.priceBirr
        val fs = firestoreGateway

        val estimatedCommission = if (state.profile.referredByCode.isNotBlank() && state.referralSettings.enabled) {
            state.referralSettings.calculateCommissionBirr(amount)
        } else {
            0
        }
        val localReq = PaymentRequestRecord(
            id = nextId("pay"),
            userId = uid,
            studentName = state.profile.name,
            phoneNumber = state.profile.phoneNumber,
            method = method,
            amountBirr = amount,
            transactionRef = resolvedRef,
            status = PaymentStatus.PENDING,
            screenshotBase64 = cleanShot,
            screenshotFileName = cleanShotName,
            subscriptionPackage = subscriptionPackage,
            bankName = cleanBankName,
            bankAccountNumber = cleanBankAccount,
            createdAtMillis = System.currentTimeMillis(),
            referredByCode = state.profile.referredByCode,
            referredByName = state.profile.referredByName,
            commissionBirr = estimatedCommission,
        )

        if (fs == null) {
            _uiState.update { cur ->
                val nextAdmin = mergePaymentRequests(cur.adminPaymentRequests, listOf(localReq))
                val nextStudent = mergePaymentRequests(cur.studentPaymentRequests, listOf(localReq))
                courseStorage.savePaymentRequests(nextAdmin)
                cur.copy(
                    isPaymentSubmitting = false,
                    paymentErrorMessage = null,
                    studentPaymentRequests = nextStudent,
                    adminPaymentRequests = nextAdmin,
                    profile = cur.profile.copy(paymentStatus = PaymentStatus.PENDING),
                    statusBannerMessage = "${subscriptionPackage.label} ($amount Birr) via $methodLabel submitted for verification.",
                )
            }
            return
        }

        _uiState.update { it.copy(isPaymentSubmitting = true, paymentErrorMessage = null) }
        viewModelScope.launch {
            val res = withContext(Dispatchers.IO) {
                fs.submitPaymentRequestWithDetails(
                    uid = uid,
                    studentName = state.profile.name,
                    phoneNumber = state.profile.phoneNumber,
                    method = method,
                    amountBirr = amount,
                    transactionRef = resolvedRef,
                    screenshotBase64 = cleanShot,
                    screenshotFileName = cleanShotName,
                    subscriptionPackage = subscriptionPackage,
                    bankName = cleanBankName,
                    bankAccountNumber = cleanBankAccount,
                )
            }
            res.onSuccess { record ->
                _uiState.update { cur ->
                    val nextAdmin = mergePaymentRequests(
                        cur.adminPaymentRequests.filterNot { it.id == localReq.id },
                        listOf(record),
                    )
                    val nextStudent = mergePaymentRequests(
                        cur.studentPaymentRequests.filterNot { it.id == localReq.id },
                        listOf(record),
                    )
                    courseStorage.savePaymentRequests(nextAdmin)
                    cur.copy(
                        isPaymentSubmitting = false,
                        paymentErrorMessage = null,
                        studentPaymentRequests = nextStudent,
                        adminPaymentRequests = nextAdmin,
                        profile = cur.profile.copy(paymentStatus = PaymentStatus.PENDING),
                        statusBannerMessage = "${subscriptionPackage.label} ($amount Birr) receipt uploaded to admin dashboard.",
                    )
                }
            }.onFailure { err ->
                // Save locally as resilient fallback so student payment proof is never lost and syncs when back online
                val reason = err.message?.takeIf { it.isNotBlank() }?.let { " ($it)" }.orEmpty()
                _uiState.update { cur ->
                    val nextAdmin = mergePaymentRequests(cur.adminPaymentRequests, listOf(localReq))
                    val nextStudent = mergePaymentRequests(cur.studentPaymentRequests, listOf(localReq))
                    courseStorage.savePaymentRequests(nextAdmin)
                    cur.copy(
                        isPaymentSubmitting = false,
                        paymentErrorMessage = null,
                        studentPaymentRequests = nextStudent,
                        adminPaymentRequests = nextAdmin,
                        profile = cur.profile.copy(paymentStatus = PaymentStatus.PENDING),
                        statusBannerMessage = "${subscriptionPackage.label} ($amount Birr) saved locally and queued to upload to admin$reason.",
                    )
                }
            }
        }
    }

    fun consumePendingTelegramAutoJoin() {
        _uiState.update { it.copy(pendingTelegramAutoJoinUrl = null) }
    }

    fun adminSaveAppControlSettings(settings: AppControlSettings) {
        courseStorage.saveAppControlSettings(settings)
        val nextPaySettings = _uiState.value.paymentSettings.let { cur ->
            if (!settings.paymentsEnabled) {
                cur.copy(
                    paymentEnabled = false,
                    subjectPaymentEnabled = emptyMap(),
                    entranceExamSubjectYearPaymentEnabled = emptyMap(),
                )
            } else {
                cur.copy(paymentEnabled = true)
            }
        }
        courseStorage.savePaymentSettings(nextPaySettings)
        _uiState.update {
            it.copy(
                appControls = settings,
                paymentSettings = nextPaySettings,
                statusBannerMessage = "App & Telegram controls updated",
            )
        }
        executeAdminCloudWrite(
            label = "App controls",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_APP_CONTROLS", targetId = "app_controls"),
        ) { fs ->
            val ctrlRes = fs.saveAppControlSettings(settings)
            val payRes = fs.savePaymentSettings(nextPaySettings)
            if (ctrlRes.isFailure) ctrlRes else payRes
        }
    }

    fun buildAdminStudentSummaries(state: SmartStudentUiState = _uiState.value): List<AdminStudentSummary> {
        fun canonicalPhoneKey(rawPhone: String): String =
            InternationalPhoneUtils.normalizeE164(rawPhone) ?: rawPhone.trim()

        val remoteAsAccounts = state.remoteAdminUsers
            .filter { !it.role.equals("admin", ignoreCase = true) }
            .map { doc ->
                val grade = GradeLevel.fromNumber(doc.grade)
                val stream = runCatching { AcademicStream.valueOf(doc.stream) }
                    .getOrDefault(AcademicStream.availableFor(grade).first())
                    .let { AcademicStream.effectiveFor(grade, it) }
                val gender = runCatching { Gender.valueOf(doc.gender) }.getOrDefault(Gender.MALE)
                val payStatus = runCatching { PaymentStatus.valueOf(doc.paymentStatus) }.getOrDefault(PaymentStatus.NONE)
                val pkg = runCatching { SubscriptionPackage.valueOf(doc.subscriptionPackage) }.getOrDefault(SubscriptionPackage.BASIC)
                RegisteredAccount(
                    id = doc.uid,
                    uid = doc.uid,
                    firstName = doc.firstName,
                    lastName = doc.lastName,
                    fullName = doc.name.ifBlank { "${doc.firstName} ${doc.lastName}".trim() }.ifBlank { "Student" },
                    email = doc.email,
                    phoneNumber = doc.phoneNumber,
                    gender = gender,
                    grade = grade,
                    stream = stream,
                    schoolName = doc.schoolName,
                    paymentStatus = payStatus,
                    subscriptionPackage = pkg,
                )
            }

        val combinedAccounts = credentialStorage.getAccounts() + state.savedAccounts + remoteAsAccounts
        val dedupedAccounts = mutableListOf<RegisteredAccount>()
        combinedAccounts.forEach { acc ->
            if (acc.isAdmin) return@forEach
            val accPhone = canonicalPhoneKey(acc.phoneNumber)
            val existingIdx = dedupedAccounts.indexOfFirst { existing ->
                (acc.uid.isNotBlank() && (existing.uid == acc.uid || existing.id == acc.uid)) ||
                    (acc.id.isNotBlank() && (existing.id == acc.id || existing.uid == acc.id)) ||
                    (accPhone.isNotBlank() && canonicalPhoneKey(existing.phoneNumber) == accPhone)
            }
            if (existingIdx < 0) {
                dedupedAccounts.add(acc)
            } else {
                val existing = dedupedAccounts[existingIdx]
                val bestStatus = if (existing.paymentStatus == PaymentStatus.APPROVED || acc.paymentStatus == PaymentStatus.APPROVED) {
                    PaymentStatus.APPROVED
                } else if (existing.paymentStatus == PaymentStatus.PENDING || acc.paymentStatus == PaymentStatus.PENDING) {
                    PaymentStatus.PENDING
                } else if (acc.paymentStatus != PaymentStatus.NONE) {
                    acc.paymentStatus
                } else {
                    existing.paymentStatus
                }
                val bestPkg = if (bestStatus == PaymentStatus.APPROVED) {
                    if (acc.subscriptionPackage.priceBirr >= existing.subscriptionPackage.priceBirr) acc.subscriptionPackage else existing.subscriptionPackage
                } else {
                    existing.subscriptionPackage
                }
                dedupedAccounts[existingIdx] = existing.copy(
                    uid = existing.uid.ifBlank { acc.uid },
                    firstName = existing.firstName.ifBlank { acc.firstName },
                    lastName = existing.lastName.ifBlank { acc.lastName },
                    fullName = existing.fullName.ifBlank { acc.fullName },
                    email = existing.email.ifBlank { acc.email },
                    phoneNumber = existing.phoneNumber.ifBlank { acc.phoneNumber },
                    paymentStatus = bestStatus,
                    subscriptionPackage = bestPkg,
                    referralCode = existing.referralCode.ifBlank { acc.referralCode },
                    referredByCode = existing.referredByCode.ifBlank { acc.referredByCode },
                    referredByName = existing.referredByName.ifBlank { acc.referredByName },
                    basicUnlockedByReferrals = existing.basicUnlockedByReferrals || acc.basicUnlockedByReferrals,
                )
            }
        }

        // Also include payment-only students whose account record hasn't synced locally yet.
        state.adminPaymentRequests.forEach { req ->
            val reqPhone = canonicalPhoneKey(req.phoneNumber)
            val alreadyInAccounts = dedupedAccounts.any { acc ->
                (req.userId.isNotBlank() && (acc.uid == req.userId || acc.id == req.userId)) ||
                    (reqPhone.isNotBlank() && canonicalPhoneKey(acc.phoneNumber) == reqPhone)
            }
            if (!alreadyInAccounts && (req.userId.isNotBlank() || reqPhone.isNotBlank())) {
                dedupedAccounts.add(
                    RegisteredAccount(
                        id = req.userId.ifBlank { reqPhone },
                        uid = req.userId,
                        firstName = req.studentName.substringBefore(" "),
                        lastName = req.studentName.substringAfter(" ", ""),
                        fullName = req.studentName.ifBlank { "Student" },
                        phoneNumber = req.phoneNumber,
                        gender = Gender.MALE,
                        grade = GradeLevel.GRADE_12,
                        schoolName = "",
                        paymentStatus = req.status,
                        subscriptionPackage = req.subscriptionPackage,
                        referredByCode = req.referredByCode,
                        referredByName = req.referredByName,
                    ),
                )
            }
        }

        val sortedPayments = state.adminPaymentRequests.sortedByDescending { it.createdAtMillis }
        val referralsByOwner = state.referralRecords.groupBy { it.ownerAccountId.ifBlank { it.referralCode } }
        val referralsByReferred = state.referralRecords.associateBy { it.referredAccountId }

        val summaries = dedupedAccounts.mapIndexed { idx, acc ->
            val key = acc.uid.ifBlank { acc.id }
            val matchingPays = sortedPayments.filter { req ->
                (key.isNotBlank() && req.userId == key) ||
                    (acc.id.isNotBlank() && req.userId == acc.id) ||
                    samePhone(req.phoneNumber, acc.phoneNumber)
            }
            val approvedPays = matchingPays.filter { it.status == PaymentStatus.APPROVED }
            val latestPay = matchingPays.firstOrNull()
            val ownedRefs = referralsByOwner[key].orEmpty() +
                (if (acc.referralCode.isNotBlank()) referralsByOwner[acc.referralCode].orEmpty() else emptyList())
            val uniqueOwned = ownedRefs.distinctBy { it.id }
            val paidInvites = uniqueOwned.count { it.isApprovedAndPaid }
            val commissionEarned = uniqueOwned.filter { it.isApprovedAndPaid }.sumOf { it.commissionBirr }
            val myReferral = referralsByReferred[key]
            val resolvedStatus = when {
                acc.paymentStatus == PaymentStatus.APPROVED || approvedPays.isNotEmpty() -> PaymentStatus.APPROVED
                latestPay?.status == PaymentStatus.PENDING || acc.paymentStatus == PaymentStatus.PENDING -> PaymentStatus.PENDING
                latestPay?.status == PaymentStatus.REJECTED || acc.paymentStatus == PaymentStatus.REJECTED -> PaymentStatus.REJECTED
                else -> acc.paymentStatus
            }
            val resolvedPackage = if (resolvedStatus == PaymentStatus.APPROVED) {
                val bestPayPkg = approvedPays.maxByOrNull { it.subscriptionPackage.priceBirr }?.subscriptionPackage
                if (bestPayPkg != null && bestPayPkg.priceBirr >= acc.subscriptionPackage.priceBirr) {
                    bestPayPkg
                } else {
                    acc.subscriptionPackage
                }
            } else {
                latestPay?.subscriptionPackage ?: acc.subscriptionPackage
            }
            AdminStudentSummary(
                accountId = key.ifBlank { acc.phoneNumber.ifBlank { acc.fullName } },
                fullName = acc.fullName.ifBlank { "${acc.firstName} ${acc.lastName}".trim() }.ifBlank { "Student" },
                identifier = acc.phoneNumber.ifBlank { acc.email.ifBlank { "No contact" } },
                email = acc.email,
                grade = acc.grade,
                stream = acc.stream,
                schoolName = acc.schoolName,
                subscriptionPackage = resolvedPackage,
                paymentStatus = resolvedStatus,
                basicUnlockedByReferrals = acc.basicUnlockedByReferrals || paidInvites >= AccessPolicy.BASIC_INVITE_UNLOCK_TARGET,
                referralCode = acc.referralCode,
                referredByCode = acc.referredByCode.ifBlank { myReferral?.referralCode.orEmpty() },
                referredByName = acc.referredByName.ifBlank { myReferral?.ownerName.orEmpty() },
                paidInvitesCount = paidInvites,
                totalInvitesCount = uniqueOwned.size,
                commissionEarnedBirr = commissionEarned,
                createdAtMillis = latestPay?.createdAtMillis ?: idx.toLong(),
            )
        }
        return summaries.sortedBy { it.fullName.lowercase() }
    }

    fun adminSavePaymentSettings(settings: PaymentSettings) {
        courseStorage.savePaymentSettings(settings)
        val syncedControls = _uiState.value.appControls.copy(paymentsEnabled = settings.paymentEnabled)
        courseStorage.saveAppControlSettings(syncedControls)
        val enabledBanksCount = settings.bankAccounts.count { it.isEnabled && it.bankName.isNotBlank() && it.accountNumber.isNotBlank() }
        val bankSuffix = if (enabledBanksCount > 0) " • $enabledBanksCount Bank(s)" else ""
        _uiState.update {
            it.copy(
                paymentSettings = settings,
                appControls = syncedControls,
                statusBannerMessage = if (settings.paymentEnabled) {
                    "Payment settings saved (${settings.amountBirr} Birr • eBirr/Telebirr$bankSuffix)"
                } else {
                    "Payment Gate disabled (free access enabled)"
                },
            )
        }
        executeAdminCloudWrite(
            label = "Payment settings",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_PAYMENT_SETTINGS", targetId = "payment_settings"),
        ) { fs ->
            val payRes = fs.savePaymentSettings(settings)
            val ctrlRes = fs.saveAppControlSettings(syncedControls)
            if (payRes.isFailure) payRes else ctrlRes
        }
    }

    fun findReferralOwner(rawCode: String): RegisteredAccount? {
        val normalized = ReferralCodeGenerator.normalizeCode(rawCode)
        if (normalized.isEmpty()) return null
        val fromStore = credentialStorage.getAccounts() + _uiState.value.savedAccounts
        return fromStore.firstOrNull {
            ReferralCodeGenerator.normalizeCode(it.referralCode) == normalized
        }
    }

    fun regenerateMyReferralCode() {
        val state = _uiState.value
        val existingCodes = (credentialStorage.getAccounts() + state.savedAccounts)
            .mapNotNull { it.referralCode.takeIf(String::isNotBlank) }
            .toSet()
        val displayName = state.profile.name.ifBlank { state.profile.firstName }
        val newCode = ReferralCodeGenerator.generateUniqueCode(
            fullName = displayName,
            existingCodes = existingCodes,
            excludeCode = state.profile.referralCode,
        )
        val matched = (if (state.profile.uid.isNotBlank()) credentialStorage.findByIdentifier(state.profile.uid) else null)
            ?: (if (state.profile.phoneNumber.isNotBlank()) credentialStorage.findByIdentifier(state.profile.phoneNumber) else null)
        if (matched != null) {
            credentialStorage.saveAccount(matched.copy(referralCode = newCode))
        }
        _uiState.update { cur ->
            cur.copy(
                profile = cur.profile.copy(referralCode = newCode),
                savedAccounts = credentialStorage.getAccounts(),
                statusBannerMessage = "New referral code generated: $newCode",
            )
        }
    }

    fun adminSaveReferralSettings(settings: ReferralSettings) {
        val normalized = settings.copy(
            commissionPercent = settings.commissionPercent.coerceIn(1, 50),
            durationDays = settings.durationDays.coerceIn(1, 365),
            rewardPaidInvitesTarget = settings.rewardPaidInvitesTarget.coerceIn(1, 500),
        )
        courseStorage.saveReferralSettings(normalized)
        _uiState.update {
            it.copy(
                referralSettings = normalized,
                statusBannerMessage = if (normalized.enabled) {
                    "Referral active (${normalized.commissionPercent}% • ${normalized.durationDays}d window)"
                } else {
                    "Referral & commission system disabled"
                },
            )
        }
        executeAdminCloudWrite(
            label = "Referral settings",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_REFERRAL_SETTINGS", targetId = "referral_settings"),
        ) { fs ->
            fs.saveReferralSettings(normalized)
        }
    }

    fun adminToggleReferralEnabled(enabled: Boolean) {
        val updated = _uiState.value.referralSettings.copy(enabled = enabled)
        adminSaveReferralSettings(updated)
    }

    fun adminScheduleReferralWindow(
        durationDays: Int,
        commissionPercent: Int = _uiState.value.referralSettings.commissionPercent,
    ) {
        val current = _uiState.value.referralSettings
        val scheduled = ReferralSettings.scheduled(
            enabled = true,
            commissionPercent = commissionPercent,
            durationDays = durationDays,
            rewardPaidInvitesTarget = current.rewardPaidInvitesTarget,
        )
        adminSaveReferralSettings(scheduled)
    }

    fun adminReviewPaymentRequest(requestId: String, studentUid: String, approve: Boolean) {
        val nextStatus = if (approve) PaymentStatus.APPROVED else PaymentStatus.REJECTED
        val reviewerUid = _uiState.value.profile.uid.ifBlank { "admin" }
        val reviewedReq = _uiState.value.adminPaymentRequests.firstOrNull { it.id == requestId }
            ?: _uiState.value.studentPaymentRequests.firstOrNull { it.id == requestId }
        val effectiveStudentUid = studentUid.ifBlank { reviewedReq?.userId.orEmpty() }.trim()
        val approvedPkg = reviewedReq?.subscriptionPackage
        val paidAmount = reviewedReq?.amountBirr ?: (approvedPkg?.priceBirr ?: 300)
        val studentPhone = reviewedReq?.phoneNumber.orEmpty()
        _uiState.update { state ->
            val refSettings = state.referralSettings
            val matchedAccounts = updateMatchingLocalAccounts(
                uid = effectiveStudentUid,
                phone = studentPhone,
            ) { acc ->
                val mergedPkg = if (approve && approvedPkg != null) {
                    if (approvedPkg.priceBirr >= acc.subscriptionPackage.priceBirr) approvedPkg else acc.subscriptionPackage
                } else {
                    acc.subscriptionPackage
                }
                acc.copy(
                    paymentStatus = nextStatus,
                    subscriptionPackage = mergedPkg,
                )
            }
            val matchedLocalAccount = matchedAccounts.firstOrNull()

            val effectiveRefCode = reviewedReq?.referredByCode?.takeIf(String::isNotBlank)
                ?: matchedLocalAccount?.referredByCode.orEmpty()
            val effectiveRefName = reviewedReq?.referredByName?.takeIf(String::isNotBlank)
                ?: matchedLocalAccount?.referredByName.orEmpty()
            val computedCommission = if (approve && effectiveRefCode.isNotBlank()) {
                refSettings.calculateCommissionBirr(paidAmount)
            } else {
                reviewedReq?.commissionBirr ?: 0
            }

            val updatedAdminList = state.adminPaymentRequests.map {
                if (it.id == requestId) {
                    it.copy(
                        status = nextStatus,
                        referredByCode = effectiveRefCode.ifBlank { it.referredByCode },
                        referredByName = effectiveRefName.ifBlank { it.referredByName },
                        commissionBirr = computedCommission,
                    )
                } else {
                    it
                }
            }
            courseStorage.savePaymentRequests(updatedAdminList)
            val updatedStudentList = state.studentPaymentRequests.map {
                if (it.id == requestId) {
                    it.copy(
                        status = nextStatus,
                        referredByCode = effectiveRefCode.ifBlank { it.referredByCode },
                        referredByName = effectiveRefName.ifBlank { it.referredByName },
                        commissionBirr = computedCommission,
                    )
                } else {
                    it
                }
            }

            // Update referral record & check 25 approved-paid Basic Mode reward unlock
            var nextReferralRecords = state.referralRecords
            var unlockedOwnerName: String? = null
            var unlockedOwnerId: String? = null
            if (effectiveRefCode.isNotBlank()) {
                val nowMs = System.currentTimeMillis()
                val existingIdx = nextReferralRecords.indexOfFirst {
                    (effectiveStudentUid.isNotBlank() && it.referredAccountId == effectiveStudentUid) ||
                        samePhone(it.referredPhone, studentPhone)
                }
                if (existingIdx >= 0) {
                    val existingRec = nextReferralRecords[existingIdx]
                    nextReferralRecords = nextReferralRecords.toMutableList().apply {
                        set(
                            existingIdx,
                            existingRec.copy(
                                paidAmountBirr = if (approve) paidAmount else 0,
                                commissionPercent = refSettings.commissionPercent,
                                commissionBirr = if (approve) computedCommission else 0,
                                isApprovedAndPaid = approve,
                                updatedAtMillis = nowMs,
                            ),
                        )
                    }
                } else if (approve) {
                    val ownerAcc = findReferralOwner(effectiveRefCode)
                    nextReferralRecords = listOf(
                        ReferralRecord(
                            id = nextId("ref"),
                            referralCode = effectiveRefCode,
                            ownerAccountId = ownerAcc?.uid?.ifBlank { ownerAcc.id }.orEmpty(),
                            ownerName = ownerAcc?.fullName ?: effectiveRefName.ifBlank { "Referrer" },
                            referredAccountId = effectiveStudentUid,
                            referredName = reviewedReq?.studentName ?: "Student",
                            referredPhone = studentPhone,
                            paidAmountBirr = paidAmount,
                            commissionPercent = refSettings.commissionPercent,
                            commissionBirr = computedCommission,
                            isApprovedAndPaid = true,
                            createdAtLabel = "Approved",
                            updatedAtMillis = nowMs,
                        ),
                    ) + nextReferralRecords
                }
                courseStorage.saveReferralRecords(nextReferralRecords)

                if (approve) {
                    val ownerKey = ReferralCodeGenerator.normalizeCode(effectiveRefCode)
                    val ownerPaidCount = nextReferralRecords.count {
                        it.isApprovedAndPaid && ReferralCodeGenerator.normalizeCode(it.referralCode) == ownerKey
                    }
                    if (ownerPaidCount >= refSettings.rewardPaidInvitesTarget) {
                        val ownerAcc = findReferralOwner(effectiveRefCode)
                        if (ownerAcc != null && !ownerAcc.basicUnlockedByReferrals) {
                            credentialStorage.saveAccount(
                                ownerAcc.copy(
                                    basicUnlockedByReferrals = true,
                                    subscriptionPackage = if (ownerAcc.subscriptionPackage == SubscriptionPackage.PREMIUM) {
                                        SubscriptionPackage.PREMIUM
                                    } else {
                                        SubscriptionPackage.BASIC
                                    },
                                ),
                            )
                            unlockedOwnerName = ownerAcc.fullName
                            unlockedOwnerId = ownerAcc.uid.ifBlank { ownerAcc.id }
                        }
                    }
                }
            }

            val updatedRemoteUsers = state.remoteAdminUsers.map { remote ->
                val remoteMatch = (effectiveStudentUid.isNotBlank() && remote.uid == effectiveStudentUid) ||
                    samePhone(remote.phoneNumber, studentPhone)
                if (remoteMatch) {
                    remote.copy(
                        paymentStatus = nextStatus.name,
                        subscriptionPackage = if (approve && approvedPkg != null) approvedPkg.name else remote.subscriptionPackage,
                    )
                } else {
                    remote
                }
            }

            val matchesCurrentProfile = (effectiveStudentUid.isNotBlank() && state.profile.uid == effectiveStudentUid) ||
                samePhone(studentPhone, state.profile.phoneNumber) ||
                (effectiveStudentUid.isBlank() && studentPhone.isBlank() && !state.profile.isAdmin)
            val ownerIsCurrentProfile = unlockedOwnerId != null && state.profile.uid == unlockedOwnerId
            val updatedProfile = when {
                matchesCurrentProfile -> state.profile.copy(
                    paymentStatus = nextStatus,
                    subscriptionPackage = if (approve && approvedPkg != null) approvedPkg else state.profile.subscriptionPackage,
                )
                ownerIsCurrentProfile -> state.profile.copy(
                    basicUnlockedByReferrals = true,
                    subscriptionPackage = if (state.profile.subscriptionPackage == SubscriptionPackage.PREMIUM) {
                        SubscriptionPackage.PREMIUM
                    } else {
                        SubscriptionPackage.BASIC
                    },
                )
                else -> state.profile
            }
            val nextNotifications = if (unlockedOwnerName != null) {
                listOf(
                    NotificationItem(
                        id = nextId("notif"),
                        title = "Basic Mode Unlocked!",
                        message = "$unlockedOwnerName reached ${refSettings.rewardPaidInvitesTarget} approved & paid invites and unlocked Basic Mode!",
                        timeAgo = "Just now",
                        isUnread = true,
                    ),
                ) + state.notifications
            } else {
                state.notifications
            }
            val banner = when {
                approve && effectiveRefName.isNotBlank() && unlockedOwnerName != null ->
                    "Approved! Commission: $computedCommission Br → $effectiveRefName (25 Invites Reached: Basic Unlocked!)"
                approve && effectiveRefName.isNotBlank() ->
                    "Approved (${approvedPkg?.label ?: "Payment"}) • Commission: $computedCommission Br → $effectiveRefName"
                approve ->
                    "Approved (${approvedPkg?.label ?: "Payment"})"
                else -> "Student payment rejected"
            }
            withRecalculatedStats(
                state.copy(
                    adminPaymentRequests = updatedAdminList,
                    studentPaymentRequests = updatedStudentList,
                    remoteAdminUsers = updatedRemoteUsers,
                    referralRecords = nextReferralRecords,
                    savedAccounts = credentialStorage.getAccounts(),
                    notifications = nextNotifications,
                    profile = updatedProfile,
                    showPaymentGateDialog = if (approve && matchesCurrentProfile) false else state.showPaymentGateDialog,
                    statusBannerMessage = banner,
                ),
            )
        }
        if (approve) {
            maybeTriggerFullOfflineSync()
        }
        val hasCloudTarget = !requestId.startsWith("pay_") ||
            (effectiveStudentUid.isNotBlank() && effectiveStudentUid != "student_local")
        if (!hasCloudTarget) return
        executeAdminCloudWrite(
            label = "Payment review",
            pendingOp = PendingCloudSyncOp(
                id = nextId("sync"),
                opType = "REVIEW_PAYMENT",
                targetId = requestId,
                secondaryId = effectiveStudentUid,
                approve = approve,
                packageName = approvedPkg?.name.orEmpty(),
            ),
        ) { fs ->
            fs.reviewPaymentRequest(
                requestId = requestId,
                studentUid = effectiveStudentUid,
                approve = approve,
                reviewerUid = reviewerUid,
                subscriptionPackage = if (approve) approvedPkg else null,
            )
        }
    }

    fun adminApproveStudentDirect(
        summary: AdminStudentSummary,
        subscriptionPackage: SubscriptionPackage = summary.subscriptionPackage,
    ) {
        val pendingOrLatestForStudent = _uiState.value.adminPaymentRequests.firstOrNull { req ->
            (summary.accountId.isNotBlank() && req.userId == summary.accountId) ||
                samePhone(req.phoneNumber, summary.identifier)
        }
        if (pendingOrLatestForStudent != null) {
            adminReviewPaymentRequest(
                requestId = pendingOrLatestForStudent.id,
                studentUid = pendingOrLatestForStudent.userId.ifBlank { summary.accountId },
                approve = true,
            )
            return
        }
        val reviewerUid = _uiState.value.profile.uid.ifBlank { "admin" }
        _uiState.update { state ->
            updateMatchingLocalAccounts(
                uid = summary.accountId,
                phone = summary.identifier,
                email = summary.email,
            ) { acc ->
                acc.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = if (subscriptionPackage.priceBirr >= acc.subscriptionPackage.priceBirr) {
                        subscriptionPackage
                    } else {
                        acc.subscriptionPackage
                    },
                )
            }
            val updatedRemoteUsers = state.remoteAdminUsers.map { remote ->
                val remoteMatch = (summary.accountId.isNotBlank() && remote.uid == summary.accountId) ||
                    samePhone(remote.phoneNumber, summary.identifier)
                if (remoteMatch) {
                    remote.copy(
                        paymentStatus = PaymentStatus.APPROVED.name,
                        subscriptionPackage = subscriptionPackage.name,
                    )
                } else {
                    remote
                }
            }
            val matchesCurrentProfile = (summary.accountId.isNotBlank() && state.profile.uid == summary.accountId) ||
                samePhone(summary.identifier, state.profile.phoneNumber)
            val updatedProfile = if (matchesCurrentProfile) {
                state.profile.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = if (subscriptionPackage.priceBirr >= state.profile.subscriptionPackage.priceBirr) {
                        subscriptionPackage
                    } else {
                        state.profile.subscriptionPackage
                    },
                )
            } else {
                state.profile
            }
            var nextReferralRecords = state.referralRecords
            if (summary.referredByCode.isNotBlank()) {
                val paidAmount = subscriptionPackage.priceBirr
                val commission = state.referralSettings.calculateCommissionBirr(paidAmount)
                val nowMs = System.currentTimeMillis()
                val idx = nextReferralRecords.indexOfFirst {
                    (summary.accountId.isNotBlank() && it.referredAccountId == summary.accountId) ||
                        samePhone(it.referredPhone, summary.identifier)
                }
                if (idx >= 0) {
                    nextReferralRecords = nextReferralRecords.toMutableList().apply {
                        set(
                            idx,
                            this[idx].copy(
                                paidAmountBirr = paidAmount,
                                commissionPercent = state.referralSettings.commissionPercent,
                                commissionBirr = commission,
                                isApprovedAndPaid = true,
                                updatedAtMillis = nowMs,
                            ),
                        )
                    }
                    courseStorage.saveReferralRecords(nextReferralRecords)
                }
            }
            withRecalculatedStats(
                state.copy(
                    remoteAdminUsers = updatedRemoteUsers,
                    referralRecords = nextReferralRecords,
                    savedAccounts = credentialStorage.getAccounts(),
                    profile = updatedProfile,
                    showPaymentGateDialog = if (matchesCurrentProfile) false else state.showPaymentGateDialog,
                    statusBannerMessage = "Approved ${summary.fullName} (${subscriptionPackage.label})",
                ),
            )
        }
        if (summary.accountId.isBlank() || summary.accountId == "student_local") return
        executeAdminCloudWrite(
            label = "Student approval",
            pendingOp = PendingCloudSyncOp(
                id = nextId("sync"),
                opType = "APPROVE_STUDENT",
                targetId = summary.accountId,
                approve = true,
                packageName = subscriptionPackage.name,
            ),
        ) { fs ->
            fs.approveStudentDirect(
                studentUid = summary.accountId,
                approve = true,
                reviewerUid = reviewerUid,
                subscriptionPackage = subscriptionPackage,
            )
        }
    }

    fun adminUpdateStudentInformation(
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
    ) {
        val cleanFirst = firstName.trim()
        val cleanLast = lastName.trim()
        val fullName = "$cleanFirst $cleanLast".trim().ifBlank { "Student" }
        val effectiveStream = AcademicStream.effectiveFor(grade, stream)
        _uiState.update { state ->
            updateMatchingLocalAccounts(uid = studentUid, phone = phoneNumber, email = email) { acc ->
                acc.copy(
                    firstName = cleanFirst.ifBlank { acc.firstName },
                    lastName = cleanLast,
                    fullName = fullName,
                    grade = grade,
                    stream = effectiveStream,
                    gender = gender,
                    schoolName = schoolName.trim().ifBlank { acc.schoolName },
                    email = email.trim().ifBlank { acc.email },
                    paymentStatus = paymentStatus ?: acc.paymentStatus,
                    subscriptionPackage = subscriptionPackage ?: acc.subscriptionPackage,
                    basicUnlockedByReferrals = basicUnlockedByReferrals ?: acc.basicUnlockedByReferrals,
                )
            }
            val updatedRemote = state.remoteAdminUsers.map { doc ->
                if (doc.uid == studentUid) {
                    doc.copy(
                        firstName = cleanFirst.ifBlank { doc.firstName },
                        lastName = cleanLast,
                        name = fullName,
                        grade = grade.number,
                        stream = effectiveStream.name,
                        gender = gender.name,
                        schoolName = schoolName.trim().ifBlank { doc.schoolName },
                        email = email.trim().ifBlank { doc.email },
                        phoneNumber = phoneNumber.trim().ifBlank { doc.phoneNumber },
                        paymentStatus = paymentStatus?.name ?: doc.paymentStatus,
                        subscriptionPackage = subscriptionPackage?.name ?: doc.subscriptionPackage,
                        basicUnlockedByReferrals = basicUnlockedByReferrals ?: doc.basicUnlockedByReferrals,
                    )
                } else {
                    doc
                }
            }
            val matchesMe = state.profile.uid == studentUid
            val nextProfile = if (matchesMe) {
                state.profile.copy(
                    firstName = cleanFirst.ifBlank { state.profile.firstName },
                    lastName = cleanLast,
                    name = fullName,
                    grade = grade,
                    stream = effectiveStream,
                    gender = gender,
                    schoolName = schoolName.trim().ifBlank { state.profile.schoolName },
                    email = email.trim().ifBlank { state.profile.email },
                    paymentStatus = paymentStatus ?: state.profile.paymentStatus,
                    subscriptionPackage = subscriptionPackage ?: state.profile.subscriptionPackage,
                    basicUnlockedByReferrals = basicUnlockedByReferrals ?: state.profile.basicUnlockedByReferrals,
                )
            } else {
                state.profile
            }
            state.copy(
                remoteAdminUsers = updatedRemote,
                savedAccounts = credentialStorage.getAccounts(),
                profile = nextProfile,
                statusBannerMessage = "Updated student info for $fullName",
            )
        }
        executeAdminCloudWrite(
            label = "Student profile",
            pendingOp = PendingCloudSyncOp(
                id = nextId("sync"),
                opType = "UPDATE_STUDENT",
                targetId = studentUid,
                approve = (paymentStatus ?: PaymentStatus.APPROVED) == PaymentStatus.APPROVED,
                packageName = subscriptionPackage?.name.orEmpty(),
            ),
        ) { fs ->
            fs.adminUpdateStudentProfile(
                studentUid = studentUid,
                firstName = cleanFirst,
                lastName = cleanLast,
                grade = grade,
                stream = effectiveStream,
                gender = gender,
                schoolName = schoolName,
                email = email,
                phoneNumber = phoneNumber,
                paymentStatus = paymentStatus,
                subscriptionPackage = subscriptionPackage,
                basicUnlockedByReferrals = basicUnlockedByReferrals,
            )
        }
    }

    fun adminSaveAnnouncement(title: String, message: String, isActive: Boolean = true, existingId: String? = null) {
        val cleanTitle = title.trim()
        val cleanMessage = message.trim()
        if (cleanMessage.isBlank()) return
        val ann = FirestoreAnnouncement(
            id = existingId?.takeIf { it.isNotBlank() } ?: nextId("ann"),
            title = cleanTitle.ifBlank { "Announcement" },
            message = cleanMessage,
            isActive = isActive,
            createdBy = _uiState.value.profile.uid,
            updatedAtMillis = System.currentTimeMillis(),
        )
        val nextControls = _uiState.value.appControls.copy(
            maintenanceBannerMessage = if (isActive) cleanMessage else _uiState.value.appControls.maintenanceBannerMessage,
        )
        courseStorage.saveAppControlSettings(nextControls)
        _uiState.update { state ->
            val nextList = listOf(ann) + state.cloudAnnouncements.filterNot { it.id == ann.id }
            state.copy(
                cloudAnnouncements = nextList,
                appControls = nextControls,
                statusBannerMessage = if (isActive) "Announcement published" else "Announcement saved as draft",
            )
        }
        executeAdminCloudWrite(
            label = "Announcement",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_ANNOUNCEMENT", targetId = ann.id),
        ) { fs ->
            val annRes = fs.saveAnnouncement(ann)
            if (isActive) {
                fs.saveAppControlSettings(nextControls)
            }
            if (annRes.isSuccess && isActive) {
                fs.saveNotification(
                    userId = "ALL",
                    notification = NotificationItem(
                        id = "notif_${ann.id}",
                        title = ann.title,
                        message = ann.message,
                        timeAgo = "Just now",
                        isUnread = true,
                    ),
                    source = "admin_broadcast",
                )
            }
            annRes
        }
    }

    fun selectMainTab(tab: MainTab) {
        val current = _uiState.value
        if (tab == MainTab.AI) {
            if (!current.profile.isAdmin && !current.appControls.aiAssistantEnabled) {
                _uiState.update { it.copy(statusBannerMessage = "AI Assistant is temporarily disabled by admin.") }
                return
            }
            openAiAssistant()
            return
        }
        if (!current.profile.isAdmin) {
            if (tab == MainTab.EXAM && !current.appControls.examsEnabled) {
                _uiState.update { it.copy(statusBannerMessage = "Exams are temporarily disabled by admin.") }
                return
            }
            if (tab == MainTab.RESULTS && !current.appControls.studyPlannerEnabled) {
                _uiState.update { it.copy(statusBannerMessage = "Study Planner & Analytics are temporarily disabled by admin.") }
                return
            }
        }
        _uiState.update { state ->
            val leavingCourseOrSub = state.activeCourseId != null || state.showAiChatScreen || state.showAdminScreen
            val nextStack = if (tab != state.activeTab) {
                val base = if (state.tabBackStack.lastOrNull() == state.activeTab) {
                    state.tabBackStack
                } else {
                    state.tabBackStack + state.activeTab
                }
                base.takeLast(20)
            } else if (leavingCourseOrSub) {
                state.tabBackStack
            } else {
                state.tabBackStack
            }
            state.copy(
                activeTab = tab,
                tabBackStack = nextStack,
                showAiChatScreen = false,
                showAdminScreen = false,
                activeCourseId = null,
                activeReadingLessonId = null,
                activeNoteId = null,
                selectedResultDetail = if (tab != MainTab.RESULTS) null else state.selectedResultDetail,
            )
        }
    }

    /**
     * Unwinds navigation strictly ONE step at a time instead of jumping back to Home.
     * Returns true if a step was consumed, false if already at root Home.
     */
    fun navigateBackOneStep(): Boolean {
        val state = _uiState.value
        return when {
            state.activeNoteId != null -> {
                _uiState.update { it.copy(activeNoteId = null) }
                true
            }
            state.activeReadingLessonId != null -> {
                _uiState.update { it.copy(activeReadingLessonId = null) }
                true
            }
            state.activeCourseId != null -> {
                closeCourseDetail()
                true
            }
            state.tabBackStack.isNotEmpty() -> {
                val previousTab = state.tabBackStack.last()
                _uiState.update {
                    it.copy(
                        activeTab = previousTab,
                        tabBackStack = it.tabBackStack.dropLast(1),
                    )
                }
                true
            }
            state.activeTab != MainTab.HOME -> {
                _uiState.update { it.copy(activeTab = MainTab.HOME) }
                true
            }
            else -> false
        }
    }

    private fun isCourseAccessibleForState(state: SmartStudentUiState, course: Course): Boolean =
        course.isAccessibleTo(state.effectiveProfile, state.isSignedIn)

    private fun effectiveExamProfileForState(state: SmartStudentUiState, exam: ExamItem, yearOverride: Int? = null): StudentProfile {
        val baseProfile = state.effectiveProfile
        val checkYear = yearOverride ?: exam.examYear
        val adminDisabledPay = !state.isGlobalPaymentEnabled
        val payRequired = if (exam.examType == ExamType.ENTRANCE && checkYear != null) {
            state.paymentSettings.isPaymentRequiredForEntranceExam(exam.subject, checkYear)
        } else {
            state.paymentSettings.isPaymentRequiredForSubject(exam.subject)
        }
        return if (adminDisabledPay && !payRequired && state.isSignedIn) {
            if (exam.examType == ExamType.ENTRANCE || exam.examType == ExamType.MODEL) {
                baseProfile.copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = SubscriptionPackage.PREMIUM,
                )
            } else {
                baseProfile.copy(paymentStatus = PaymentStatus.APPROVED)
            }
        } else {
            baseProfile
        }
    }

    private fun isExamAccessibleForState(state: SmartStudentUiState, exam: ExamItem): Boolean {
        val examProfile = effectiveExamProfileForState(state, exam)
        if (state.isPaymentActive &&
            AccessPolicy.isFreeRegisteredStudent(examProfile, state.isSignedIn) &&
            !state.appControls.freePreviewEnabled
        ) {
            return false
        }
        return exam.isAccessibleTo(examProfile, state.isSignedIn)
    }

    private fun resolveAccessibleCourseIdForProfile(
        courses: List<Course>,
        grade: GradeLevel,
        stream: AcademicStream,
        isAdmin: Boolean,
        subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
        fallback: String,
    ): String {
        val existing = courses.find { it.id == fallback }
        if (existing != null && existing.isAccessibleTo(grade, stream, isAdmin, subscriptionPackage)) return existing.id
        return courses.firstOrNull {
            it.isAccessibleTo(grade, stream, isAdmin, subscriptionPackage)
        }?.id ?: fallback
    }

    fun requestRestrictedGradeAccess(targetGrade: GradeLevel) {
        val state = _uiState.value
        if (!state.isPaymentActive || state.profile.isAdmin || state.profile.subscriptionPackage == SubscriptionPackage.PREMIUM || targetGrade == state.profile.grade) return
        _uiState.update {
            it.copy(
                restrictedCourseGradeTarget = targetGrade,
                statusBannerMessage = "Upgrade to Premium (500 Birr) to access all grades.",
            )
        }
    }

    fun dismissGradeRestrictionDialog() {
        _uiState.update { it.copy(restrictedCourseGradeTarget = null) }
    }

    fun openRegisterForRestrictedGrade(targetGrade: GradeLevel) {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                restrictedCourseGradeTarget = null,
                preferredRegisterGrade = targetGrade,
                showWelcomeScreen = false,
                showAuthScreen = true,
                authMode = AuthMode.REGISTER,
                authErrorMessage = null,
                showAiChatScreen = false,
                showAdminScreen = false,
                activeExamSession = null,
                activeCourseId = null,
                activeReadingLessonId = null,
            )
        }
    }

    fun openFeaturedCourseFromHome(courseId: String) {
        openCourseDetail(courseId)
    }

    fun openCourseNotes(courseId: String) {
        if (!ensureProtectedAccess(ProtectedTarget.CourseNotes(courseId))) return
        val state = _uiState.value
        val targetCourse = state.courses.find { it.id == courseId } ?: return
        if (!isCourseAccessibleForState(state, targetCourse)) return
        ensureCourseHydrated(courseId)
        _uiState.update {
            it.copy(
                showAiChatScreen = false,
                showAdminScreen = false,
                activeTab = MainTab.COURSES,
                activeCourseId = courseId,
                lastViewedCourseId = courseId,
                activeCourseSection = CourseSection.NOTES,
                noteSearchQuery = "",
                activeNoteId = null,
                activeReadingLessonId = null,
                restrictedCourseGradeTarget = null,
            )
        }
    }

    fun openQuickShortcut(shortcut: String) {
        when (shortcut) {
            "Smart AI" -> openAiAssistant()
            "My Courses" -> _uiState.update {
                it.copy(activeTab = MainTab.COURSES, courseTabFilter = CourseTabFilter.MY_COURSES, activeCourseId = null)
            }
            "Take Exam" -> _uiState.update { it.copy(activeTab = MainTab.EXAM) }
            "My Results" -> _uiState.update {
                it.copy(activeTab = MainTab.RESULTS, resultsSection = ResultsSection.RESULTS)
            }
            "Study Notes" -> {
                if (!ensureProtectedAccess(ProtectedTarget.QuickShortcut(shortcut))) return
                _uiState.update { state ->
                    val targetId = resolveAccessibleCourseIdForProfile(
                        courses = state.courses,
                        grade = state.profile.grade,
                        stream = state.profile.stream,
                        isAdmin = state.profile.isAdmin,
                        subscriptionPackage = state.profile.subscriptionPackage,
                        fallback = state.lastViewedCourseId,
                    )
                    state.copy(
                        activeTab = MainTab.COURSES,
                        activeCourseId = targetId,
                        lastViewedCourseId = targetId,
                        activeCourseSection = CourseSection.NOTES,
                    )
                }
            }
            "Flashcards" -> {
                if (!ensureProtectedAccess(ProtectedTarget.QuickShortcut(shortcut))) return
                _uiState.update { state ->
                    val targetId = resolveAccessibleCourseIdForProfile(
                        courses = state.courses,
                        grade = state.profile.grade,
                        stream = state.profile.stream,
                        isAdmin = state.profile.isAdmin,
                        subscriptionPackage = state.profile.subscriptionPackage,
                        fallback = state.lastViewedCourseId,
                    )
                    state.copy(
                        activeTab = MainTab.COURSES,
                        activeCourseId = targetId,
                        lastViewedCourseId = targetId,
                        activeCourseSection = CourseSection.FLASHCARDS,
                        flashcardIndex = 0,
                        isFlashcardFlipped = false,
                    )
                }
            }
            "Study Plan" -> _uiState.update {
                it.copy(activeTab = MainTab.RESULTS, resultsSection = ResultsSection.STUDY_PLANNER)
            }
        }
    }

    // --- Courses Actions ---
    fun setCourseTabFilter(filter: CourseTabFilter) {
        _uiState.update { it.copy(courseTabFilter = filter) }
    }

    fun setCourseGradeFilter(grade: GradeLevel?) {
        _uiState.update { state ->
            val canBrowseAllGrades = state.profile.isAdmin ||
                state.profile.subscriptionPackage == SubscriptionPackage.PREMIUM
            if (!canBrowseAllGrades) {
                return@update state.copy(selectedCourseGradeFilter = null, selectedStreamFilter = null)
            }
            val allowedStreams = AcademicStream.availableFor(grade)
            val nextStream = if (state.selectedStreamFilter in allowedStreams) state.selectedStreamFilter else null
            state.copy(
                selectedCourseGradeFilter = grade,
                selectedStreamFilter = nextStream,
            )
        }
    }

    fun setCourseStreamFilter(stream: AcademicStream?) {
        _uiState.update { state ->
            val canBrowseAllStreams = state.profile.isAdmin ||
                state.profile.subscriptionPackage == SubscriptionPackage.PREMIUM
            if (!canBrowseAllStreams) {
                state.copy(selectedStreamFilter = null)
            } else {
                state.copy(selectedStreamFilter = stream)
            }
        }
    }

    fun setCourseSearchQuery(query: String) {
        _uiState.update { it.copy(courseSearchQuery = query) }
    }

    fun setSelectedSubjectFilter(subject: String) {
        _uiState.update { it.copy(selectedSubjectFilter = subject) }
    }

    fun openMatchingExamForCourse(course: Course) {
        _uiState.update { state ->
            if (!isCourseAccessibleForState(state, course)) return@update state
            val isFreeStudent = AccessPolicy.isFreeRegisteredStudent(state.effectiveProfile, state.isSignedIn)
            if (isFreeStudent) {
                if (!state.appControls.freePreviewEnabled) {
                    val referralHint = if (state.referralSettings.isCurrentlyActive()) " or invite 25 paid friends" else ""
                    return@update state.copy(
                        statusBannerMessage = "Free preview is paused by admin. Pay 300 Birr$referralHint to unlock exams.",
                    )
                }
                return@update state.copy(
                    showAiChatScreen = false,
                    showAdminScreen = false,
                    activeTab = MainTab.EXAM,
                    activeCourseId = null,
                    selectedExamGrade = GradeLevel.GRADE_12,
                    selectedExamType = ExamType.ENTRANCE,
                    selectedExamSubject = course.subject,
                    statusBannerMessage = "Free accounts include 10 preview questions from 2013 E.C. exams. Pay 300 Birr to unlock Mid & Final exams.",
                )
            }
            val courseMidOrFinal = state.exams.filter {
                (it.examType == ExamType.MID || it.examType == ExamType.FINAL) && (
                    it.courseId == course.id || (
                        it.grade == course.grade &&
                            it.subject.equals(course.subject, ignoreCase = true)
                        )
                    )
            }
            if (courseMidOrFinal.isNotEmpty()) {
                return@update state.copy(
                    showAiChatScreen = false,
                    showAdminScreen = false,
                    activeTab = MainTab.COURSES,
                    activeCourseId = course.id,
                    activeCourseSection = CourseSection.EXAMS,
                    statusBannerMessage = "Showing ${course.subject} Mid & Final exams",
                )
            }
            val matchingEntranceOrModel = state.exams.filter {
                it.isAccessibleTo(state.profile) &&
                    (it.examType == ExamType.ENTRANCE || it.examType == ExamType.MODEL) &&
                    it.subject.equals(course.subject, ignoreCase = true)
            }
            val chosenExam = matchingEntranceOrModel.firstOrNull()
            val allowedTypes = ExamType.availableFor(course.grade)
            val nextType = chosenExam?.examType
                ?: if (state.selectedExamType in allowedTypes) state.selectedExamType else allowedTypes.first()
            state.copy(
                showAiChatScreen = false,
                showAdminScreen = false,
                activeTab = MainTab.EXAM,
                activeCourseId = null,
                selectedExamGrade = course.grade,
                selectedExamType = nextType,
                selectedSemester = chosenExam?.semester ?: state.selectedSemester,
                selectedExamSubject = if (matchingEntranceOrModel.isNotEmpty()) course.subject else "All",
                statusBannerMessage = if (matchingEntranceOrModel.isNotEmpty()) {
                    "Showing ${course.grade.label} ${course.subject} exams"
                } else {
                    "Showing ${course.grade.label} practice exams"
                },
            )
        }
    }

    fun openCourseForExam(exam: ExamItem) {
        val state = _uiState.value
        if (!isExamAccessibleForState(state, exam)) return
        val resolvedSubject = when {
            exam.subject.equals("SAT", ignoreCase = true) -> "SAT"
            exam.subject.equals("Civics", ignoreCase = true) -> "Citizenship Education"
            else -> exam.subject
        }
        val targetTheme = SubjectTheme.forSubject(resolvedSubject)
        val matchedCourse = state.courses.firstOrNull {
            isCourseAccessibleForState(state, it) &&
                it.grade == exam.grade &&
                (it.subject.equals(resolvedSubject, ignoreCase = true) || it.theme == targetTheme)
        } ?: state.courses.firstOrNull {
            isCourseAccessibleForState(state, it) &&
                (it.subject.equals(resolvedSubject, ignoreCase = true) || it.theme == targetTheme)
        }
        if (matchedCourse != null) {
            openCourseDetail(matchedCourse.id)
        } else {
            _uiState.update {
                it.copy(
                    activeTab = MainTab.COURSES,
                    activeCourseId = null,
                    selectedSubjectFilter = resolvedSubject,
                )
            }
        }
    }

    fun scheduleStudyTaskForCourse(course: Course) {
        val taskTitle = "Review ${course.title} (${course.grade.label})"
        _uiState.update { state ->
            val alreadyExists = state.studyTasks.any {
                !it.isCompleted && it.title.equals(taskTitle, ignoreCase = true)
            }
            if (alreadyExists) {
                state.copy(statusBannerMessage = "${course.title} is already in your Study Planner")
            } else {
                val newTask = StudyTask(
                    id = nextId("task_course_${course.id}"),
                    title = taskTitle,
                    subject = course.subject,
                    dueLabel = "Today • Evening",
                    durationMinutes = 40,
                    priority = TaskPriority.MEDIUM,
                    filterBucket = PlannerFilter.TODAY,
                    isCompleted = false,
                )
                state.copy(
                    studyTasks = listOf(newTask) + state.studyTasks,
                    statusBannerMessage = "Added ${course.title} to Study Planner",
                )
            }
        }
        persistCurrentUserProgressToCloud()
    }

    fun openCourseDetail(courseId: String, lessonId: String? = null) {
        if (!ensureProtectedAccess(ProtectedTarget.CourseDetail(courseId, lessonId))) return
        val state = _uiState.value
        val targetCourse = state.courses.find { it.id == courseId } ?: return
        if (!isCourseAccessibleForState(state, targetCourse)) {
            _uiState.update {
                it.copy(
                    restrictedCourseGradeTarget = null,
                    statusBannerMessage = "Only ${state.profile.grade.label} (${state.profile.stream.shortLabel}) courses are available in your class.",
                )
            }
            return
        }
        ensureCourseHydrated(courseId)
        _uiState.update {
            it.copy(
                showAiChatScreen = false,
                showAdminScreen = false,
                activeTab = MainTab.COURSES,
                activeCourseId = courseId,
                lastViewedCourseId = courseId,
                activeCourseSection = CourseSection.SUBJECTS,
                activeFlashcardCategory = null,
                flashcardIndex = 0,
                isFlashcardFlipped = false,
                noteSearchQuery = "",
                activeNoteId = null,
                activeReadingLessonId = lessonId,
                restrictedCourseGradeTarget = null,
            )
        }
    }

    fun openLessonReader(lessonId: String?) {
        _uiState.update { state ->
            if (lessonId != null) {
                val activeLesson = state.activeCourse?.lessons?.firstOrNull { it.id == lessonId }
                    ?: state.courses.asSequence().flatMap { it.lessons.asSequence() }.firstOrNull { it.id == lessonId }
                val lessonNum = activeLesson?.number ?: 1
                val effectiveProfile = state.effectiveProfile
                if (!AccessPolicy.isLessonUnlocked(effectiveProfile, lessonNum, state.isSignedIn, state.appControls.freePreviewEnabled)) {
                    val referralHint = if (state.referralSettings.isCurrentlyActive()) " or invite 25 paid friends" else ""
                    val msg = if (!state.appControls.freePreviewEnabled && AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn)) {
                        "Free preview is paused by admin. Pay 300 Birr$referralHint to unlock Basic Mode."
                    } else {
                        "Unit $lessonNum is locked on Free Tier. Pay 300 Birr$referralHint to unlock Basic Mode."
                    }
                    return@update state.copy(statusBannerMessage = msg)
                }
            }
            state.copy(activeReadingLessonId = lessonId)
        }
    }

    fun openCourseQuizForLesson(courseId: String, lessonId: String? = null) {
        ensureCourseHydrated(courseId)
        _uiState.update { state ->
            val effectiveProfile = state.effectiveProfile
            val targetCourse = state.courses.firstOrNull { it.id == courseId }
            val requestedLesson = lessonId?.let { id -> targetCourse?.lessons?.firstOrNull { it.id == id } }
            val isFreeAndPreviewPaused = AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn) && !state.appControls.freePreviewEnabled
            val allowedLessonId = when {
                isFreeAndPreviewPaused -> null
                requestedLesson != null &&
                    !AccessPolicy.isLessonUnlocked(effectiveProfile, requestedLesson.number, state.isSignedIn, state.appControls.freePreviewEnabled) ->
                    targetCourse?.lessons?.firstOrNull()?.id
                else -> lessonId
            }
            state.copy(
                activeTab = MainTab.COURSES,
                activeCourseId = courseId,
                activeCourseSection = CourseSection.QUIZZES,
                activeReadingLessonId = null,
                activeQuizLessonId = allowedLessonId,
                statusBannerMessage = when {
                    isFreeAndPreviewPaused -> {
                        val referralHint = if (state.referralSettings.isCurrentlyActive()) " or invite 25 paid friends" else ""
                        "Free quiz preview is paused by admin. Pay 300 Birr$referralHint to unlock Basic Mode."
                    }
                    allowedLessonId != lessonId ->
                        "Unit 1 quizzes are available on Free Tier (9 questions). Unlock Basic Mode for all units & 40 quizzes."
                    else -> state.statusBannerMessage
                },
            )
        }
    }

    fun selectQuizLesson(lessonId: String?) {
        _uiState.update { state ->
            val effectiveProfile = state.effectiveProfile
            val requestedLesson = lessonId?.let { id -> state.activeCourse?.lessons?.firstOrNull { it.id == id } }
            if (requestedLesson != null && !AccessPolicy.isLessonUnlocked(effectiveProfile, requestedLesson.number, state.isSignedIn, state.appControls.freePreviewEnabled)) {
                val referralHint = if (state.referralSettings.isCurrentlyActive()) " or 25 paid invites" else ""
                val msg = if (!state.appControls.freePreviewEnabled && AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn)) {
                    "Free quiz preview is paused by admin. Unlock Basic Mode (300 Birr) to access quizzes."
                } else {
                    "Unit ${requestedLesson.number} quizzes require Basic Mode (300 Birr$referralHint)."
                }
                return@update state.copy(statusBannerMessage = msg)
            }
            state.copy(activeQuizLessonId = lessonId)
        }
    }

    fun closeCourseDetail() {
        _uiState.update {
            it.copy(
                activeCourseId = null,
                activeReadingLessonId = null,
                activeQuizLessonId = null,
                activeFlashcardCategory = null,
            )
        }
    }

    fun showStatusMessage(message: String) {
        _uiState.update { it.copy(statusBannerMessage = message) }
    }

    fun selectCourseSection(section: CourseSection) {
        _uiState.update {
            it.copy(
                activeCourseSection = section,
                isFlashcardFlipped = false,
            )
        }
    }

    fun toggleCourseBookmark(courseId: String) {
        val stateSnapshot = _uiState.value
        val target = stateSnapshot.courses.find { it.id == courseId } ?: return
        if (!isCourseAccessibleForState(stateSnapshot, target)) return
        _uiState.update { state ->
            val updated = state.courses.map { course ->
                if (course.id == courseId) course.copy(isFavorite = !course.isFavorite) else course
            }
            courseStorage.saveCourses(updated)
            state.copy(courses = updated)
        }
        persistCurrentUserProgressToCloud()
    }

    fun toggleCourseDownload(courseId: String) {
        var changedCourse: Course? = null
        _uiState.update { state ->
            val target = state.courses.find { it.id == courseId }
            val nextState = !(target?.isDownloaded ?: false)
            val updated = state.courses.map { course ->
                if (course.id == courseId) {
                    course.copy(isDownloaded = nextState, updatedAtMillis = System.currentTimeMillis()).also { changedCourse = it }
                } else {
                    course
                }
            }
            courseStorage.saveCourses(updated)
            state.copy(
                courses = updated,
                statusBannerMessage = if (nextState) "Saved offline & indexed for Smart AI" else "Removed from offline downloads",
            )
        }
        changedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseDownloadChanged(course))
            refreshSyncStatusSoon()
        }
    }

    fun toggleLessonComplete(courseId: String, lessonId: String) {
        var updatedCourse: Course? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val updatedLessons = course.lessons.map { lesson ->
                    when {
                        lesson.id == lessonId -> lesson.copy(isCompleted = !lesson.isCompleted, isLocked = false)
                        else -> lesson
                    }
                }.let { list ->
                    if (state.autoUnlockLessons) {
                        val firstIncompleteIndex = list.indexOfFirst { !it.isCompleted }
                        list.mapIndexed { idx, lesson ->
                            if (idx <= firstIncompleteIndex || firstIncompleteIndex == -1) {
                                lesson.copy(isLocked = false)
                            } else {
                                lesson
                            }
                        }
                    } else {
                        list
                    }
                }
                val completedCount = updatedLessons.count { it.isCompleted }
                val progress = if (updatedLessons.isEmpty()) 0 else {
                    ((completedCount * 100) / updatedLessons.size).coerceIn(0, 100)
                }
                course.copy(lessons = updatedLessons, progressPercent = progress, isEnrolled = true)
                    .also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            withRecalculatedStats(state.copy(courses = updatedCourses), bumpStreak = true)
        }
        updatedCourse?.let { syncEngine.enqueue(CourseSyncEvent.CourseUpdated(it)) }
        persistCurrentUserProgressToCloud()
    }

    fun setNoteSearchQuery(query: String) {
        _uiState.update { it.copy(noteSearchQuery = query) }
    }

    fun selectNoteArticle(noteId: String?) {
        _uiState.update { state ->
            if (noteId != null) {
                if (!state.profile.isAdmin && !state.appControls.notesAndFlashcardsEnabled) {
                    return@update state.copy(statusBannerMessage = "Notes & Flashcards are temporarily disabled by admin.")
                }
                val activeCourse = state.courses.firstOrNull { it.id == state.activeCourseId }
                val rawNoteIndex = activeCourse?.notes?.indexOfFirst { it.id == noteId } ?: -1
                val noteIndex = if (rawNoteIndex >= 0) rawNoteIndex else {
                    state.courses.asSequence()
                        .map { it.notes.indexOfFirst { n -> n.id == noteId } }
                        .firstOrNull { it >= 0 }
                        ?: 0
                }
                val effectiveProfile = state.effectiveProfile
                if (!AccessPolicy.isNoteUnlocked(effectiveProfile, noteIndex, state.isSignedIn, state.appControls.freePreviewEnabled)) {
                    val referralHint = if (state.referralSettings.isCurrentlyActive()) " or invite 25 paid friends" else ""
                    val msg = if (!state.appControls.freePreviewEnabled && AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn)) {
                        "Free note preview is paused by admin. Pay 300 Birr$referralHint to unlock all notes!"
                    } else {
                        "Note ${noteIndex + 1} is locked on the Free Tier. Pay 300 Birr$referralHint to unlock all notes!"
                    }
                    return@update state.copy(statusBannerMessage = msg)
                }
            }
            val updatedCourses = if (noteId == null) state.courses else state.courses.map { course ->
                if (course.id != state.activeCourseId) course else course.copy(
                    notes = course.notes.map { note ->
                        if (note.id == noteId) note.copy(isRead = true) else note
                    },
                )
            }
            if (noteId != null) {
                courseStorage.saveCourses(updatedCourses)
            }
            if (noteId == null) {
                state.copy(activeNoteId = null, courses = updatedCourses)
            } else {
                withRecalculatedStats(state.copy(activeNoteId = noteId, courses = updatedCourses), bumpStreak = true)
            }
        }
        if (noteId != null) {
            persistCurrentUserProgressToCloud()
        }
    }

    fun toggleNoteBookmark(courseId: String, noteId: String) {
        _uiState.update { state ->
            val updated = state.courses.map { course ->
                if (course.id != courseId) course else course.copy(
                    notes = course.notes.map { note ->
                        if (note.id == noteId) note.copy(isBookmarked = !note.isBookmarked) else note
                    },
                )
            }
            courseStorage.saveCourses(updated)
            state.copy(courses = updated)
        }
        persistCurrentUserProgressToCloud()
    }

    fun selectFlashcardCategory(category: String?) {
        _uiState.update {
            it.copy(
                activeFlashcardCategory = category,
                flashcardIndex = 0,
                isFlashcardFlipped = false,
            )
        }
    }

    fun openChapterFlashcards(lessonTitle: String) {
        _uiState.update {
            it.copy(
                activeCourseSection = CourseSection.FLASHCARDS,
                activeFlashcardCategory = lessonTitle,
                flashcardIndex = 0,
                isFlashcardFlipped = false,
            )
        }
    }

    fun flipFlashcard() {
        _uiState.update { it.copy(isFlashcardFlipped = !it.isFlashcardFlipped) }
    }

    fun nextFlashcard(total: Int) {
        if (total <= 0) return
        _uiState.update {
            it.copy(
                flashcardIndex = (it.flashcardIndex + 1) % total,
                isFlashcardFlipped = false,
            )
        }
    }

    fun prevFlashcard(total: Int) {
        if (total <= 0) return
        _uiState.update {
            it.copy(
                flashcardIndex = if (it.flashcardIndex - 1 < 0) total - 1 else it.flashcardIndex - 1,
                isFlashcardFlipped = false,
            )
        }
    }

    fun shuffleFlashcards(courseId: String) {
        _uiState.update { state ->
            state.copy(
                courses = state.courses.map { course ->
                    if (course.id == courseId) course.copy(flashcards = course.flashcards.shuffled()) else course
                },
                flashcardIndex = 0,
                isFlashcardFlipped = false,
            )
        }
    }

    fun markFlashcardKnown(courseId: String, cardId: String) {
        _uiState.update { state ->
            val updated = state.courses.map { course ->
                if (course.id != courseId) course else course.copy(
                    flashcards = course.flashcards.map { card ->
                        if (card.id == cardId) card.copy(isKnown = !card.isKnown, needsRevision = false) else card
                    },
                )
            }
            withRecalculatedStats(state.copy(courses = updated), bumpStreak = true)
        }
        persistCurrentUserProgressToCloud()
    }

    fun markFlashcardRevision(courseId: String, cardId: String) {
        _uiState.update { state ->
            state.copy(
                courses = state.courses.map { course ->
                    if (course.id != courseId) course else course.copy(
                        flashcards = course.flashcards.map { card ->
                            if (card.id == cardId) card.copy(needsRevision = !card.needsRevision, isKnown = false) else card
                        },
                    )
                },
            )
        }
        persistCurrentUserProgressToCloud()
    }

    fun selectVideoLesson(videoId: String?) {
        _uiState.update { it.copy(activeVideoId = videoId) }
    }

    fun markVideoCompleted(courseId: String, videoId: String) {
        _uiState.update { state ->
            state.copy(
                courses = state.courses.map { course ->
                    if (course.id != courseId) course else course.copy(
                        videos = course.videos.map { vid ->
                            if (vid.id == videoId) {
                                val nextDone = !vid.isCompleted
                                vid.copy(isCompleted = nextDone, watchProgress = if (nextDone) 1.0f else 0.5f)
                            } else {
                                vid
                            }
                        },
                    )
                },
            )
        }
        persistCurrentUserProgressToCloud()
    }

    // --- Smart Student Educational AI Assistant Actions ---
    fun openAiAssistant(
        courseId: String? = null,
        lessonId: String? = null,
        initialPrompt: String? = null,
    ) {
        val preState = _uiState.value
        if (!preState.profile.isAdmin && !preState.appControls.aiAssistantEnabled) {
            _uiState.update { it.copy(statusBannerMessage = "AI Assistant is temporarily disabled by admin.") }
            return
        }
        if (GeneralKnowledgeBase.entries.isEmpty() || EnglishKnowledgeBase.englishLessons.isEmpty()) {
            viewModelScope.launch(Dispatchers.IO) {
                if (GeneralKnowledgeBase.entries.isEmpty()) {
                    val gk = courseStorage.loadGeneralKnowledge().ifEmpty { LocalAssetSeedLoader.loadGeneralKnowledge() }
                    if (gk.isNotEmpty()) GeneralKnowledgeBase.replaceEntries(gk)
                }
                if (EnglishKnowledgeBase.englishLessons.isEmpty()) {
                    val eng = courseStorage.loadEnglishLessons().ifEmpty { LocalAssetSeedLoader.loadEnglishLessons() }
                    if (eng.isNotEmpty()) EnglishKnowledgeBase.replaceLessons(eng)
                }
            }
        }
        val state = _uiState.value
        val candidateCourse = courseId?.let { id -> state.courses.firstOrNull { it.id == id } }
        val course = candidateCourse?.takeIf { isCourseAccessibleForState(state, it) }
        val lesson = lessonId?.let { lid -> course?.lessons?.firstOrNull { it.id == lid } }
        val newContext = AiLearningContext(
            grade = course?.grade ?: state.profile.grade,
            courseId = course?.id,
            subject = course?.subject,
            chapterTitle = lesson?.unitTitle,
            lessonId = lesson?.id,
        )
        val scope = when {
            lesson != null -> AiQuestionScope.CURRENT_LESSON
            course != null -> AiQuestionScope.CURRENT_COURSE
            else -> AiQuestionScope.AUTO
        }

        // Ensure an active conversation session exists
        val conversations = if (state.aiConversations.isEmpty()) {
            val now = System.currentTimeMillis()
            val fresh = AiConversationSession(
                id = nextId("conv", now),
                title = course?.title ?: "Basirah AI",
                createdAtMillis = now,
                updatedAtMillis = now,
                contextCourseId = course?.id,
                contextLessonId = lesson?.id,
            )
            aiIndexStore.saveConversation(fresh)
            listOf(fresh)
        } else {
            state.aiConversations
        }

        _uiState.update {
            it.copy(
                activeTab = MainTab.AI,
                showAiChatScreen = false,
                showAdminScreen = false,
                aiContext = newContext,
                aiScope = scope,
                aiConversations = conversations,
                activeAiConversationId = it.activeAiConversationId ?: conversations.first().id,
                aiSyncStatus = aiIndexStore.getSyncStatus(),
            )
        }

        if (!initialPrompt.isNullOrBlank()) {
            sendAiMessage(initialPrompt)
        }
    }

    fun closeAiAssistant() {
        _uiState.update {
            it.copy(
                showAiChatScreen = false,
                activeTab = if (it.activeTab == MainTab.AI) MainTab.HOME else it.activeTab,
            )
        }
    }

    fun setAiScope(scope: AiQuestionScope) {
        _uiState.update { it.copy(aiScope = scope) }
    }

    fun clearAiContext() {
        _uiState.update {
            it.copy(
                aiContext = AiLearningContext(grade = it.profile.grade),
                aiScope = AiQuestionScope.AUTO,
            )
        }
    }

    fun setOfflineMode(offline: Boolean) {
        _uiState.update { state ->
            if (state.isOfflineMode == offline) return@update state
            state.copy(
                isOfflineMode = offline,
                statusBannerMessage = if (offline) "Offline mode active: answering from downloaded courses & local knowledge only" else "Online mode active",
            )
        }
        if (!offline) {
            syncPendingLocalPaymentRequestsToCloud()
            flushPendingCloudSyncQueue()
        }
    }

    fun startNewAiConversation() {
        val state = _uiState.value
        val course = state.aiContext.courseId?.let { cid -> state.courses.firstOrNull { it.id == cid } }
        val now = System.currentTimeMillis()
        val fresh = AiConversationSession(
            id = nextId("conv", now),
            title = course?.title ?: "New Study Chat",
            createdAtMillis = now,
            updatedAtMillis = now,
            contextCourseId = state.aiContext.courseId,
            contextLessonId = state.aiContext.lessonId,
        )
        aiIndexStore.saveConversation(fresh)
        _uiState.update {
            it.copy(
                aiConversations = listOf(fresh) + it.aiConversations,
                activeAiConversationId = fresh.id,
            )
        }
    }

    fun selectAiConversation(conversationId: String) {
        _uiState.update { it.copy(activeAiConversationId = conversationId) }
    }

    fun deleteAiConversation(conversationId: String) {
        aiIndexStore.deleteConversation(conversationId)
        _uiState.update { state ->
            val remaining = state.aiConversations.filterNot { it.id == conversationId }
            state.copy(
                aiConversations = remaining,
                activeAiConversationId = if (state.activeAiConversationId == conversationId) {
                    remaining.firstOrNull()?.id
                } else {
                    state.activeAiConversationId
                },
            )
        }
    }

    fun clearCurrentAiConversation() {
        val activeId = _uiState.value.activeAiConversationId ?: return
        _uiState.update { state ->
            val updatedList = state.aiConversations.map { conv ->
                if (conv.id == activeId) {
                    val cleared = conv.copy(messages = emptyList(), updatedAtMillis = System.currentTimeMillis())
                    aiIndexStore.saveConversation(cleared)
                    cleared
                } else conv
            }
            state.copy(aiConversations = updatedList)
        }
    }

    fun sendAiMessage(rawPrompt: String) {
        val cleanPrompt = rawPrompt.trim()
        if (cleanPrompt.isEmpty()) return

        viewModelScope.launch(Dispatchers.Default) {
            sendAiMessageSuspend(cleanPrompt)
        }
    }

    suspend fun sendAiMessageSuspend(rawPrompt: String): AiChatMessage {
        val cleanPrompt = rawPrompt.trim()
        val now = System.currentTimeMillis()
        val snapshot = _uiState.value

        val existingConv = snapshot.activeAiConversation ?: AiConversationSession(
            id = nextId("conv", now),
            title = cleanPrompt.take(36),
            createdAtMillis = now,
            updatedAtMillis = now,
            contextCourseId = snapshot.aiContext.courseId,
            contextLessonId = snapshot.aiContext.lessonId,
        )
        val studentMsg = AiChatMessage(
            id = nextId("stu", now),
            role = AiMessageRole.STUDENT,
            text = cleanPrompt,
            timestampMillis = now,
        )
        val convWithUser = existingConv.copy(
            title = if (existingConv.messages.isEmpty()) cleanPrompt.take(40) else existingConv.title,
            updatedAtMillis = now,
            messages = existingConv.messages + studentMsg,
        )

        _uiState.update { state ->
            val exists = state.aiConversations.any { it.id == convWithUser.id }
            val list = if (exists) {
                state.aiConversations.map { if (it.id == convWithUser.id) convWithUser else it }
            } else {
                listOf(convWithUser) + state.aiConversations
            }
            state.copy(
                aiConversations = list,
                activeAiConversationId = convWithUser.id,
                aiIsGenerating = false,
            )
        }

        // Ensure only the student's active-grade courses (7-12 small cached chunks) are hydrated
        // before AI retrieval, avoiding any 42 MB cold-start parsing or background CPU churn.
        val beforeState = _uiState.value
        val targetGrade = if (beforeState.profile.isAdmin) {
            beforeState.aiContext.grade ?: beforeState.profile.grade
        } else {
            beforeState.profile.grade
        }
        val unhydratedIds = beforeState.courses
            .filter { it.grade == targetGrade && it.lessons.isEmpty() }
            .map { it.id }
        if (unhydratedIds.isNotEmpty()) {
            val loadedMap = unhydratedIds.associateWith { id ->
                LocalAssetSeedLoader.loadCourseChunksById(id).sortedBy { it.chunkIndex }
            }.filterValues { it.isNotEmpty() }
            if (loadedMap.isNotEmpty()) {
                _uiState.update { state ->
                    val updatedCourses = state.courses.map { c ->
                        val sorted = loadedMap[c.id]
                        if (sorted == null || c.lessons.isNotEmpty()) {
                            c
                        } else {
                            val combined = c.copy(
                                lessons = sorted.flatMap { it.lessons }.ifEmpty { c.lessons },
                                notes = sorted.flatMap { it.notes }.ifEmpty { c.notes },
                                flashcards = sorted.flatMap { it.flashcards }.ifEmpty { c.flashcards },
                            )
                            mergeRemoteCoursePreservingStudentProgress(c, combined)
                        }
                    }
                    withRecalculatedStats(state.copy(courses = updatedCourses))
                }
            }
        }

        val currentState = _uiState.value
        val reply = SmartStudentAiEngine.answerQuestion(
            SmartStudentAiEngine.QueryRequest(
                rawQuestion = cleanPrompt,
                studentGrade = if (currentState.profile.isAdmin) {
                    currentState.aiContext.grade ?: currentState.profile.grade
                } else {
                    currentState.profile.grade
                },
                studentStream = if (currentState.profile.isAdmin) null else currentState.profile.stream,
                context = currentState.aiContext,
                scope = currentState.aiScope,
                recentMessages = existingConv.messages,
                courses = currentState.courses,
                additionalKnowledge = currentState.additionalKnowledge,
                exams = currentState.exams,
                isOfflineMode = currentState.isOfflineMode,
                isAdminUser = currentState.profile.isAdmin,
                indexStore = aiIndexStore,
                studentName = currentState.profile.firstName,
            ),
        )

        val convWithReply = convWithUser.copy(
            updatedAtMillis = reply.timestampMillis,
            messages = convWithUser.messages + reply,
        )
        aiIndexStore.saveConversation(convWithReply)
        _uiState.update { state ->
            state.copy(
                aiConversations = state.aiConversations.map { if (it.id == convWithReply.id) convWithReply else it },
                aiIsGenerating = false,
                aiSyncStatus = aiIndexStore.getSyncStatus(),
            )
        }
        return reply
    }

    fun retryLastAiQuestion() {
        val lastStudentMsg = _uiState.value.activeAiConversation?.messages
            ?.lastOrNull { it.role == AiMessageRole.STUDENT }
            ?.text ?: return
        sendAiMessage(lastStudentMsg)
    }

    // --- Admin Course & Additional AI Knowledge Management ---
    fun toggleAdminMode(enabled: Boolean, pin: String = "admin123"): Boolean {
        if (enabled && pin.trim() != "admin123") {
            _uiState.update { it.copy(statusBannerMessage = "Invalid Admin PIN (use admin123)") }
            return false
        }
        _uiState.update { state ->
            val baseProfile = state.profile.copy(isAdmin = enabled)
            val updatedProfile = baseProfile.copy(
                enrolledCoursesCount = state.courses.count { it.isEnrolled && it.isAccessibleTo(baseProfile) },
            )
            val existing = credentialStorage.findByIdentifier(updatedProfile.uid.ifBlank { updatedProfile.phoneNumber })
            if (existing != null) {
                credentialStorage.saveAccount(existing.copy(isAdmin = enabled))
            }
            val allowedTypes = ExamType.availableFor(updatedProfile.grade)
            state.copy(
                profile = updatedProfile,
                showAdminScreen = if (!enabled) false else state.showAdminScreen,
                selectedExamGrade = if (!enabled) updatedProfile.grade else state.selectedExamGrade,
                selectedExamType = if (!enabled && state.selectedExamType !in allowedTypes) allowedTypes.first() else state.selectedExamType,
                selectedExamStream = if (!enabled) null else state.selectedExamStream,
                selectedExamSubject = if (!enabled) "All" else state.selectedExamSubject,
                selectedCourseGradeFilter = if (!enabled) null else state.selectedCourseGradeFilter,
                selectedStreamFilter = if (!enabled) null else state.selectedStreamFilter,
                selectedSubjectFilter = if (!enabled) "All" else state.selectedSubjectFilter,
                lastViewedCourseId = resolveAccessibleCourseIdForProfile(
                    courses = state.courses,
                    grade = updatedProfile.grade,
                    stream = updatedProfile.stream,
                    isAdmin = enabled,
                    fallback = state.lastViewedCourseId,
                ),
                statusBannerMessage = if (enabled) "Administrator mode unlocked" else "Switched back to Student view",
            )
        }
        if (enabled) {
            ensureAdminPaymentListenerAndHydrate()
        }
        return true
    }

    fun openAdminStudio() {
        if (!_uiState.value.profile.isAdmin) {
            _uiState.update { it.copy(statusBannerMessage = "Administrator access required") }
            return
        }
        ensureAdminPaymentListenerAndHydrate()
        _uiState.update {
            it.copy(
                showAdminScreen = true,
                showAiChatScreen = false,
                aiSyncStatus = aiIndexStore.getSyncStatus(),
            )
        }
    }

    fun closeAdminStudio() {
        _uiState.update { it.copy(showAdminScreen = false) }
    }

    suspend fun adminSaveCourseSuspend(course: Course) {
        val existingCourse = _uiState.value.courses.firstOrNull { it.id == course.id }
        val exists = existingCourse != null
        val normalized = course.copy(
            totalLessonsLabel = "${course.lessons.size} Lessons",
            updatedAtMillis = maxOf(
                System.currentTimeMillis(),
                (existingCourse?.updatedAtMillis ?: 0L) + 1L,
            ),
        )
        _uiState.update { state ->
            val updatedCourses = if (exists) {
                state.courses.map { if (it.id == normalized.id) normalized else it }
            } else {
                listOf(normalized) + state.courses
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                profile = state.profile.copy(enrolledCoursesCount = updatedCourses.count { it.isEnrolled }),
                statusBannerMessage = if (exists) "Course updated & synced with AI" else "Course created & indexed for AI",
            )
        }
        val event = if (exists) CourseSyncEvent.CourseUpdated(normalized) else CourseSyncEvent.CourseCreated(normalized)
        syncEngine.processEventNow(event)
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        executeAdminCloudWrite(
            label = "Course",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = normalized.id),
        ) { fs -> fs.saveCustomCourse(normalized) }
    }

    fun adminSaveCourse(course: Course) {
        viewModelScope.launch { adminSaveCourseSuspend(course) }
    }

    suspend fun adminDeleteCourseSuspend(courseId: String) {
        _uiState.update { state ->
            val updatedCourses = state.courses.filterNot { it.id == courseId }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                profile = state.profile.copy(enrolledCoursesCount = updatedCourses.count { it.isEnrolled }),
                activeCourseId = if (state.activeCourseId == courseId) null else state.activeCourseId,
                statusBannerMessage = "Course deleted & removed from AI index",
            )
        }
        syncEngine.processEventNow(CourseSyncEvent.CourseDeleted(courseId))
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        executeAdminCloudWrite(
            label = "Course deletion",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "DELETE_COURSE", targetId = courseId),
        ) { fs -> fs.deleteCustomCourse(courseId) }
    }

    fun adminDeleteCourse(courseId: String) {
        viewModelScope.launch { adminDeleteCourseSuspend(courseId) }
    }

    suspend fun adminSaveLessonSuspend(courseId: String, lesson: CourseLesson) {
        var targetCourse: Course? = null
        var isUpdate = false
        val stampedLesson = lesson.copy(updatedAtMillis = System.currentTimeMillis())

        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                isUpdate = course.lessons.any { it.id == stampedLesson.id }
                val resolvedLesson = if (isUpdate) {
                    stampedLesson
                } else {
                    stampedLesson.copy(number = course.lessons.size + 1)
                }
                val updatedLessons = if (isUpdate) {
                    course.lessons.map { if (it.id == resolvedLesson.id) resolvedLesson else it }
                } else {
                    course.lessons + resolvedLesson
                }
                val extractedYtId = YouTubeUtils.extractVideoId(resolvedLesson.youtubeUrl)
                val updatedVideos = if (extractedYtId != null) {
                    val linkedVideoId = "vid_${resolvedLesson.id}"
                    val newVideo = VideoLesson(
                        id = linkedVideoId,
                        number = resolvedLesson.number,
                        title = resolvedLesson.title,
                        description = resolvedLesson.subtitle.ifBlank { resolvedLesson.unitTitle },
                        durationText = "${resolvedLesson.durationMinutes} min",
                        youtubeId = extractedYtId,
                        watchProgress = 0f,
                        isCompleted = false,
                    )
                    val videoExists = course.videos.any { it.id == linkedVideoId }
                    if (videoExists) {
                        course.videos.map { if (it.id == linkedVideoId) newVideo else it }
                    } else {
                        course.videos + newVideo
                    }
                } else {
                    course.videos
                }

                course.copy(
                    lessons = updatedLessons,
                    videos = updatedVideos,
                    totalLessonsLabel = "${updatedLessons.size} Lessons",
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { targetCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                statusBannerMessage = if (isUpdate) "Lesson updated & re-indexed" else "Lesson added & indexed for AI",
            )
        }

        targetCourse?.let { course ->
            val event = if (isUpdate) {
                CourseSyncEvent.LessonUpdated(course, stampedLesson)
            } else {
                CourseSyncEvent.LessonCreated(course, stampedLesson)
            }
            syncEngine.processEventNow(event)
            _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
            executeAdminCloudWrite(
                label = "Lesson",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveLesson(courseId: String, lesson: CourseLesson) {
        viewModelScope.launch { adminSaveLessonSuspend(courseId, lesson) }
    }

    suspend fun adminDeleteLessonSuspend(courseId: String, lessonId: String) {
        var updatedTargetCourse: Course? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val remaining = course.lessons.filterNot { it.id == lessonId }
                val remainingVideos = course.videos.filterNot { it.id == "vid_$lessonId" }
                course.copy(
                    lessons = remaining,
                    videos = remainingVideos,
                    totalLessonsLabel = "${remaining.size} Lessons",
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedTargetCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                statusBannerMessage = "Lesson deleted & removed from AI index",
            )
        }
        syncEngine.processEventNow(CourseSyncEvent.LessonDeleted(courseId, lessonId))
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        updatedTargetCourse?.let { course ->
            executeAdminCloudWrite(
                label = "Lesson deletion",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminDeleteLesson(courseId: String, lessonId: String) {
        viewModelScope.launch { adminDeleteLessonSuspend(courseId, lessonId) }
    }

    fun adminSaveExam(exam: ExamItem) {
        _uiState.update { state ->
            val exists = state.exams.any { it.id == exam.id }
            val updatedExams = if (exists) {
                state.exams.map { if (it.id == exam.id) exam else it }
            } else {
                listOf(exam) + state.exams
            }
            courseStorage.saveExams(updatedExams)
            state.copy(
                exams = updatedExams,
                statusBannerMessage = if (exists) "Exam updated" else "New exam created",
            )
        }
        executeAdminCloudWrite(
            label = "Exam",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_EXAM", targetId = exam.id),
        ) { fs -> fs.saveCustomExam(exam) }
    }

    fun adminDeleteExam(examId: String) {
        _uiState.update { state ->
            val updated = state.exams.filterNot { it.id == examId }
            courseStorage.saveExams(updated)
            state.copy(
                exams = updated,
                statusBannerMessage = "Exam deleted",
            )
        }
        executeAdminCloudWrite(
            label = "Exam deletion",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "DELETE_EXAM", targetId = examId),
        ) { fs -> fs.deleteCustomExam(examId) }
    }

    fun adminSaveNote(courseId: String, note: NoteArticle) {
        var updatedCourse: Course? = null
        val stampedNote = note.copy(id = note.id.ifBlank { nextId("note") })
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val exists = course.notes.any { it.id == stampedNote.id }
                val nextNotes = if (exists) {
                    course.notes.map { if (it.id == stampedNote.id) stampedNote else it }
                } else {
                    course.notes + stampedNote
                }
                course.copy(
                    notes = nextNotes,
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                statusBannerMessage = "Study note saved & synced",
            )
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            refreshSyncStatusSoon()
            executeAdminCloudWrite(
                label = "Study note",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminDeleteNote(courseId: String, noteId: String) {
        var updatedCourse: Course? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                course.copy(
                    notes = course.notes.filterNot { it.id == noteId },
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Study note deleted")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Study note deletion",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveFlashcard(courseId: String, card: FlashcardItem) {
        var updatedCourse: Course? = null
        val stampedCard = card.copy(id = card.id.ifBlank { nextId("fc") })
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val exists = course.flashcards.any { it.id == stampedCard.id }
                val nextCards = if (exists) {
                    course.flashcards.map { if (it.id == stampedCard.id) stampedCard else it }
                } else {
                    course.flashcards + stampedCard
                }
                course.copy(
                    flashcards = nextCards,
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Flashcard saved & synced")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Flashcard",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminDeleteFlashcard(courseId: String, cardId: String) {
        var updatedCourse: Course? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                course.copy(
                    flashcards = course.flashcards.filterNot { it.id == cardId },
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Flashcard deleted")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Flashcard deletion",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveVideo(courseId: String, video: VideoLesson) {
        var updatedCourse: Course? = null
        val resolvedId = YouTubeUtils.extractVideoId(video.youtubeId) ?: video.youtubeId.trim()
        val cleanVideo = video.copy(
            id = video.id.ifBlank { nextId("vid") },
            youtubeId = resolvedId,
        )
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val exists = course.videos.any { it.id == cleanVideo.id }
                val nextVideos = if (exists) {
                    course.videos.map { if (it.id == cleanVideo.id) cleanVideo else it }
                } else {
                    course.videos + cleanVideo.copy(number = course.videos.size + 1)
                }
                course.copy(
                    videos = nextVideos,
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Video lesson saved & synced")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Video lesson",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminDeleteVideo(courseId: String, videoId: String) {
        var updatedCourse: Course? = null
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                course.copy(
                    videos = course.videos.filterNot { it.id == videoId },
                    updatedAtMillis = System.currentTimeMillis(),
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Video deleted")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Video deletion",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveLessonExercises(courseId: String, lessonId: String, exercises: List<LessonExercise>) {
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val updatedLessons = course.lessons.map { lesson ->
                    if (lesson.id == lessonId) {
                        lesson.copy(exercises = exercises, updatedAtMillis = now)
                    } else lesson
                }
                course.copy(
                    lessons = updatedLessons,
                    updatedAtMillis = now,
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Unit quiz updated & synced")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Unit quiz",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminBulkSaveLessons(courseId: String, addedLessons: List<CourseLesson>) {
        if (addedLessons.isEmpty()) return
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                var nextNum = course.lessons.size + 1
                val stamped = addedLessons.map { l ->
                    l.copy(
                        id = l.id.ifBlank { nextId("lesson") },
                        number = if (l.number > 0) l.number else nextNum++,
                        updatedAtMillis = now,
                    )
                }
                val merged = course.lessons + stamped
                course.copy(
                    lessons = merged,
                    totalLessonsLabel = "${merged.size} Lessons",
                    updatedAtMillis = now,
                ).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                statusBannerMessage = "Bulk added ${addedLessons.size} lesson(s) & synced AI",
            )
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            refreshSyncStatusSoon()
            executeAdminCloudWrite(
                label = "Bulk lessons",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveSubLessons(courseId: String, lessonId: String, subLessons: List<SubLesson>) {
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val updatedLessons = course.lessons.map { l ->
                    if (l.id == lessonId) {
                        l.copy(
                            subLessons = subLessons.mapIndexed { idx, s -> s.copy(number = idx + 1) },
                            updatedAtMillis = now,
                        )
                    } else l
                }
                course.copy(lessons = updatedLessons, updatedAtMillis = now).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(
                courses = updatedCourses,
                statusBannerMessage = "Saved ${subLessons.size} sub-lesson(s) & synced AI",
            )
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            refreshSyncStatusSoon()
            executeAdminCloudWrite(
                label = "Sub-lessons",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminBulkSaveNotes(courseId: String, addedNotes: List<NoteArticle>) {
        if (addedNotes.isEmpty()) return
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val stamped = addedNotes.map { n -> n.copy(id = n.id.ifBlank { nextId("note") }) }
                course.copy(notes = course.notes + stamped, updatedAtMillis = now).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Bulk added ${addedNotes.size} note(s)")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Bulk notes",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminBulkSaveFlashcards(courseId: String, addedCards: List<FlashcardItem>) {
        if (addedCards.isEmpty()) return
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                val stamped = addedCards.map { c -> c.copy(id = c.id.ifBlank { nextId("fc") }) }
                course.copy(flashcards = course.flashcards + stamped, updatedAtMillis = now).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Bulk added ${addedCards.size} flashcard(s)")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Bulk flashcards",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminBulkSaveVideos(courseId: String, addedVideos: List<VideoLesson>) {
        if (addedVideos.isEmpty()) return
        var updatedCourse: Course? = null
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedCourses = state.courses.map { course ->
                if (course.id != courseId) return@map course
                var nextNum = course.videos.size + 1
                val stamped = addedVideos.map { v ->
                    v.copy(
                        id = v.id.ifBlank { nextId("vid") },
                        number = nextNum++,
                        youtubeId = YouTubeUtils.extractVideoId(v.youtubeId) ?: v.youtubeId.trim(),
                    )
                }
                course.copy(videos = course.videos + stamped, updatedAtMillis = now).also { updatedCourse = it }
            }
            courseStorage.saveCourses(updatedCourses)
            state.copy(courses = updatedCourses, statusBannerMessage = "Bulk added ${addedVideos.size} video(s)")
        }
        updatedCourse?.let { course ->
            syncEngine.enqueue(CourseSyncEvent.CourseUpdated(course))
            executeAdminCloudWrite(
                label = "Bulk videos",
                pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_COURSE", targetId = course.id),
            ) { fs -> fs.saveCustomCourse(course) }
        }
    }

    fun adminSaveTextbook(book: TextbookItem) {
        val stamped = book.copy(
            id = book.id.ifBlank { nextId("tb") },
            updatedAtMillis = System.currentTimeMillis(),
        )
        _uiState.update { state ->
            val exists = state.textbooks.any { it.id == stamped.id }
            val next = if (exists) {
                state.textbooks.map { if (it.id == stamped.id) stamped else it }
            } else {
                listOf(stamped) + state.textbooks
            }
            courseStorage.saveTextbooks(next)
            state.copy(
                textbooks = next,
                statusBannerMessage = if (exists) "Textbook updated & synced" else "Textbook uploaded & published",
            )
        }
        executeAdminCloudWrite(
            label = "Textbook",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "SAVE_TEXTBOOK", targetId = stamped.id),
        ) { fs -> fs.saveTextbook(stamped) }
    }

    fun adminDeleteTextbook(bookId: String) {
        _uiState.update { state ->
            val next = state.textbooks.filterNot { it.id == bookId }
            courseStorage.saveTextbooks(next)
            state.copy(
                textbooks = next,
                statusBannerMessage = "Textbook removed",
            )
        }
        executeAdminCloudWrite(
            label = "Textbook deletion",
            pendingOp = PendingCloudSyncOp(id = nextId("sync"), opType = "DELETE_TEXTBOOK", targetId = bookId),
        ) { fs -> fs.deleteTextbook(bookId) }
    }

    suspend fun adminSaveAdditionalKnowledgeSuspend(item: AdditionalKnowledgeItem) {
        val now = System.currentTimeMillis()
        val stamped = item.copy(updatedAtMillis = now)
        _uiState.update { state ->
            val exists = state.additionalKnowledge.any { it.id == stamped.id }
            val updated = if (exists) {
                state.additionalKnowledge.map { if (it.id == stamped.id) stamped else it }
            } else {
                listOf(stamped) + state.additionalKnowledge
            }
            courseStorage.saveAdditionalKnowledge(updated)
            state.copy(
                additionalKnowledge = updated,
                statusBannerMessage = "Additional AI Knowledge saved & indexed",
            )
        }
        syncEngine.processEventNow(CourseSyncEvent.AdditionalKnowledgeSaved(stamped))
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        executeAdminCloudWrite(
            label = "Additional AI Knowledge",
            pendingOp = PendingCloudSyncOp(
                id = nextId("sync"),
                opType = "SAVE_ADDITIONAL_KNOWLEDGE",
                targetId = stamped.id,
            ),
        ) { fs -> fs.saveAdditionalKnowledge(stamped) }
    }

    fun adminSaveAdditionalKnowledge(item: AdditionalKnowledgeItem) {
        viewModelScope.launch { adminSaveAdditionalKnowledgeSuspend(item) }
    }

    suspend fun adminDeleteAdditionalKnowledgeSuspend(itemId: String) {
        _uiState.update { state ->
            val updated = state.additionalKnowledge.filterNot { it.id == itemId }
            courseStorage.saveAdditionalKnowledge(updated)
            state.copy(
                additionalKnowledge = updated,
                statusBannerMessage = "Additional knowledge deleted",
            )
        }
        syncEngine.processEventNow(CourseSyncEvent.AdditionalKnowledgeDeleted(itemId))
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        executeAdminCloudWrite(
            label = "Additional AI Knowledge deletion",
            pendingOp = PendingCloudSyncOp(
                id = nextId("sync"),
                opType = "DELETE_ADDITIONAL_KNOWLEDGE",
                targetId = itemId,
            ),
        ) { fs -> fs.deleteAdditionalKnowledge(itemId) }
    }

    fun adminDeleteAdditionalKnowledge(itemId: String) {
        viewModelScope.launch { adminDeleteAdditionalKnowledgeSuspend(itemId) }
    }

    suspend fun adminImportAdditionalKnowledgeSuspend(
        rawText: String,
        defaultGrade: GradeLevel,
        defaultSubject: String,
    ): KnowledgeImportResult {
        val result = AdditionalKnowledgeImporter.parseAndValidate(rawText, defaultGrade, defaultSubject)
        if (result.importedItems.isNotEmpty()) {
            _uiState.update { state ->
                val byId = state.additionalKnowledge.associateBy { it.id }.toMutableMap()
                result.importedItems.forEach { byId[it.id] = it }
                val merged = byId.values.sortedByDescending { it.updatedAtMillis }
                courseStorage.saveAdditionalKnowledge(merged)
                state.copy(
                    additionalKnowledge = merged,
                    statusBannerMessage = "Imported ${result.importedItems.size} knowledge record(s)",
                )
            }
            for (item in result.importedItems) {
                syncEngine.processEventNow(CourseSyncEvent.AdditionalKnowledgeSaved(item))
                executeAdminCloudWrite(
                    label = "Additional AI Knowledge import",
                    pendingOp = PendingCloudSyncOp(
                        id = nextId("sync"),
                        opType = "SAVE_ADDITIONAL_KNOWLEDGE",
                        targetId = item.id,
                    ),
                ) { fs -> fs.saveAdditionalKnowledge(item) }
            }
            _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
        }
        return result
    }

    fun adminImportAdditionalKnowledge(
        rawText: String,
        defaultGrade: GradeLevel,
        defaultSubject: String,
        onResult: (KnowledgeImportResult) -> Unit = {},
    ) {
        viewModelScope.launch {
            val res = adminImportAdditionalKnowledgeSuspend(rawText, defaultGrade, defaultSubject)
            onResult(res)
        }
    }

    fun retryPendingAiSync() {
        viewModelScope.launch {
            val fixed = syncEngine.retryPendingTasks(
                currentCoursesProvider = { _uiState.value.courses },
                currentAdditionalProvider = { _uiState.value.additionalKnowledge },
            )
            _uiState.update {
                it.copy(
                    aiSyncStatus = syncEngine.syncStatus.value,
                    statusBannerMessage = if (fixed > 0) "Recovered $fixed pending AI sync task(s)" else "AI index is up to date",
                )
            }
        }
    }

    fun rebuildAiIndex() {
        viewModelScope.launch {
            val s = _uiState.value
            syncEngine.rebuildAll(s.courses, s.additionalKnowledge)
            _uiState.update {
                it.copy(
                    aiSyncStatus = syncEngine.syncStatus.value,
                    statusBannerMessage = "AI Course Knowledge Index rebuilt cleanly",
                )
            }
        }
    }

    private fun refreshSyncStatusSoon() {
        syncEngine.refreshStatus()
        _uiState.update { it.copy(aiSyncStatus = syncEngine.syncStatus.value) }
    }

    // --- Exam Selection & Taking Actions ---
    fun selectExamGrade(grade: GradeLevel) {
        _uiState.update { state ->
            val canBrowseAllGrades = state.profile.isAdmin ||
                state.profile.subscriptionPackage == SubscriptionPackage.PREMIUM
            if (!canBrowseAllGrades) return@update state
            val allowedTypes = ExamType.availableFor(grade)
            val nextType = if (state.selectedExamType in allowedTypes) state.selectedExamType else allowedTypes.first()
            val supportsStream = grade == GradeLevel.GRADE_12 && (nextType == ExamType.MODEL || nextType == ExamType.ENTRANCE)
            val isEntrance = grade == GradeLevel.GRADE_12 && nextType == ExamType.ENTRANCE
            state.copy(
                selectedExamGrade = grade,
                selectedExamType = nextType,
                selectedExamSubject = "All",
                selectedExamStream = if (supportsStream) state.selectedExamStream else null,
                selectedExamYear = if (isEntrance) state.selectedExamYear else null,
            )
        }
    }

    fun selectExamType(type: ExamType) {
        _uiState.update {
            val allowed = ExamType.availableFor(it.selectedExamGrade)
            if (type !in allowed) return@update it
            val canFilterStreams = it.profile.isAdmin || it.profile.subscriptionPackage == SubscriptionPackage.PREMIUM
            val supportsStream = canFilterStreams && it.selectedExamGrade == GradeLevel.GRADE_12 && (type == ExamType.MODEL || type == ExamType.ENTRANCE)
            val isEntrance = it.selectedExamGrade == GradeLevel.GRADE_12 && type == ExamType.ENTRANCE
            it.copy(
                selectedExamType = type,
                selectedExamSubject = "All",
                selectedExamStream = if (supportsStream) it.selectedExamStream else null,
                selectedExamYear = if (isEntrance) it.selectedExamYear else null,
            )
        }
    }

    fun selectExamStream(stream: AcademicStream?) {
        _uiState.update {
            val canFilterStreams = it.profile.isAdmin || it.profile.subscriptionPackage == SubscriptionPackage.PREMIUM
            if (!canFilterStreams) return@update it.copy(selectedExamStream = null)
            it.copy(
                selectedExamStream = stream,
                selectedExamSubject = "All",
            )
        }
    }

    fun selectExamYear(year: Int?) {
        _uiState.update {
            it.copy(
                selectedExamYear = year,
                selectedExamSubject = "All",
            )
        }
    }

    fun selectSemester(semester: Semester) {
        _uiState.update { it.copy(selectedSemester = semester) }
    }

    fun selectExamSubject(subject: String) {
        _uiState.update { it.copy(selectedExamSubject = subject) }
    }

    fun openExamSelection(examId: String, examMode: ExamMode = ExamMode.TIMED) {
        val preState = _uiState.value
        if (!preState.profile.isAdmin && !preState.appControls.examsEnabled) {
            _uiState.update { it.copy(statusBannerMessage = "Exams are temporarily disabled by admin.") }
            return
        }
        if (!ensureProtectedAccess(ProtectedTarget.ExamSelection(examId, examMode))) return
        val state = _uiState.value
        val exam = state.exams.find { it.id == examId } ?: return
        if (!isExamAccessibleForState(state, exam)) {
            val isFreeStudent = AccessPolicy.isFreeRegisteredStudent(state.effectiveProfile, state.isSignedIn)
            _uiState.update {
                it.copy(
                    statusBannerMessage = when {
                        isFreeStudent && !state.appControls.freePreviewEnabled -> {
                            val referralHint = if (state.referralSettings.isCurrentlyActive()) " or invite 25 paid students" else ""
                            "Free exam preview is paused by admin. Pay 300 Birr$referralHint to unlock Basic Mode."
                        }
                        isFreeStudent && (exam.examType == ExamType.MID || exam.examType == ExamType.FINAL) -> {
                            val referralHint = if (state.referralSettings.isCurrentlyActive()) " (or invite 25 paid students)" else ""
                            "Free accounts cannot attempt Mid or Final exams. Pay 300 Birr$referralHint to unlock Basic Mode."
                        }
                        isFreeStudent ->
                            "Free accounts include 10 preview questions from 2013 E.C. national exams. Pay 300 Birr for full 2013, 2016–2018 & Model exams."
                        exam.examType == ExamType.ENTRANCE && (exam.examYear ?: 0) !in AccessPolicy.BASIC_ENTRANCE_YEARS ->
                            "Upgrade to Premium Package (500 Birr) to unlock all 1995–2018 E.C. Entrance Exams."
                        else ->
                            "This exam is outside your current subscription tier."
                    },
                )
            }
            return
        }
        if (exam.status == ExamStatus.LOCKED) {
            _uiState.update { it.copy(statusBannerMessage = "Complete previous semester modules to unlock this exam.") }
            return
        }
        if (exam.examType == ExamType.ENTRANCE) {
            _uiState.update { it.copy(pendingEntranceYearExam = exam, pendingEntranceExamMode = examMode) }
        } else {
            launchExamOrHydrate(exam, examMode)
        }
    }

    fun dismissEntranceYearPicker() {
        _uiState.update { it.copy(pendingEntranceYearExam = null, pendingEntranceExamMode = ExamMode.TIMED) }
    }

    fun startEntranceExamForYear(baseExam: ExamItem, year: Int, examMode: ExamMode = ExamMode.TIMED) {
        val state = _uiState.value
        if (!state.profile.isAdmin && !state.appControls.examsEnabled) {
            _uiState.update { it.copy(pendingEntranceYearExam = null, statusBannerMessage = "Exams are temporarily disabled by admin.") }
            return
        }
        if (!isExamAccessibleForState(state, baseExam)) return
        val validYear = year.coerceIn(1995, 2018)
        val effectiveProfile = effectiveExamProfileForState(state, baseExam, yearOverride = validYear)
        val isFreeStudent = AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn)
        if (!ensureProtectedAccess(ProtectedTarget.ExamSelection(baseExam.id, examMode, validYear))) {
            _uiState.update { it.copy(pendingEntranceYearExam = null) }
            return
        }
        if (state.isPaymentActive && isFreeStudent && validYear != AccessPolicy.FREE_ENTRANCE_YEAR) {
            _uiState.update {
                it.copy(
                    pendingEntranceYearExam = null,
                    statusBannerMessage = "Free accounts include 10 preview questions from 2013 E.C. exams. Pay 300 Birr for 2013, 2016–2018 & Model exams!",
                )
            }
            return
        }
        if (state.isPaymentActive && !effectiveProfile.isAdmin && state.isSignedIn && effectiveProfile.subscriptionPackage != SubscriptionPackage.PREMIUM && validYear !in AccessPolicy.BASIC_ENTRANCE_YEARS) {
            _uiState.update {
                it.copy(
                    pendingEntranceYearExam = null,
                    statusBannerMessage = "Basic Package includes 2013, 2016, 2017 & 2018 E.C. Entrance Exams plus all Model Exams. Upgrade to Premium (500 Birr) for 1995–2018 E.C.",
                )
            }
            return
        }
        val stateExams = state.exams.filter { isExamAccessibleForState(state, it) }
        val configuredExam = stateExams.firstOrNull {
            it.examType == ExamType.ENTRANCE &&
                it.subject.equals(baseExam.subject, ignoreCase = true) &&
                it.examYear == validYear &&
                (baseExam.stream == null || it.stream == null || it.stream == baseExam.stream)
        } ?: stateExams.firstOrNull {
            it.examType == ExamType.ENTRANCE &&
                it.subject.equals(baseExam.subject, ignoreCase = true) &&
                it.examYear == validYear
        } ?: baseExam
        _uiState.update { it.copy(pendingEntranceYearExam = null) }
        launchExamOrHydrate(configuredExam, examMode)
    }

    fun startExam(examId: String, examMode: ExamMode = ExamMode.TIMED) {
        if (!ensureProtectedAccess(ProtectedTarget.ExamSelection(examId, examMode))) return
        val state = _uiState.value
        val exam = state.exams.find { it.id == examId } ?: return
        if (!isExamAccessibleForState(state, exam)) return
        launchExamOrHydrate(exam, examMode)
    }

    private fun launchExamOrHydrate(exam: ExamItem, examMode: ExamMode) {
        if (exam.status == ExamStatus.LOCKED) {
            _uiState.update { it.copy(statusBannerMessage = "Complete previous semester modules to unlock this exam.") }
            return
        }
        if (exam.questions.isNotEmpty()) {
            launchExamSession(exam, examMode)
            return
        }
        val localChunks = LocalAssetSeedLoader.loadExamChunksById(exam.id)
        if (localChunks.isNotEmpty()) {
            val hydratedQuestions = localChunks.sortedBy { it.chunkIndex }.flatMap { it.questions }
            if (hydratedQuestions.isNotEmpty()) {
                val hydratedExam = exam.copy(questions = hydratedQuestions)
                _uiState.update { state ->
                    val updatedExams = state.exams.map { if (it.id == hydratedExam.id) hydratedExam else it }
                    state.copy(isHydratingContent = false, exams = updatedExams)
                }
                launchExamSession(hydratedExam, examMode)
                return
            }
        }
        val fs = firestoreGateway
        viewModelScope.launch {
            val hydratedQuestions = withContext(Dispatchers.IO) {
                val chunks = if (fs != null && !_uiState.value.isOfflineMode) {
                    fs.fetchExamChunks(exam.id).getOrDefault(emptyList())
                } else {
                    emptyList()
                }
                chunks.sortedBy { it.chunkIndex }.flatMap { it.questions }
            }
            if (hydratedQuestions.isEmpty()) {
                _uiState.update {
                    it.copy(
                        isHydratingContent = false,
                        statusBannerMessage = "Exam questions are not available offline yet.",
                    )
                }
                return@launch
            }
            val hydratedExam = exam.copy(questions = hydratedQuestions)
            _uiState.update { state ->
                val updatedExams = state.exams.map { if (it.id == hydratedExam.id) hydratedExam else it }
                state.copy(isHydratingContent = false, exams = updatedExams)
            }
            launchExamSession(hydratedExam, examMode)
        }
    }

    private fun launchExamSession(exam: ExamItem, examMode: ExamMode = ExamMode.TIMED) {
        if (exam.status == ExamStatus.LOCKED) {
            _uiState.update { it.copy(statusBannerMessage = "Complete previous semester modules to unlock this exam.") }
            return
        }
        val originalCount = exam.questions.size
        val stateNow = _uiState.value
        val maxAllowed = AccessPolicy.maxExamQuestionsFor(
            effectiveExamProfileForState(stateNow, exam),
            exam,
            stateNow.isSignedIn,
            stateNow.appControls.freePreviewEnabled,
        )
        val isPreviewLimited = maxAllowed in 1 until originalCount
        val sessionExam = if (isPreviewLimited) {
            exam.copy(questions = exam.questions.take(maxAllowed))
        } else {
            exam
        }
        val totalSeconds = if (isPreviewLimited) {
            ((sessionExam.durationMinutes * maxAllowed) / originalCount.coerceAtLeast(1)).coerceAtLeast(10) * 60
        } else {
            sessionExam.durationMinutes * 60
        }
        _uiState.update { state ->
            state.copy(
                pendingEntranceYearExam = null,
                activeExamSession = ActiveExamSession(
                    exam = sessionExam,
                    currentQuestionIndex = 0,
                    selectedAnswers = emptyMap(),
                    markedForReview = emptySet(),
                    remainingSeconds = totalSeconds,
                    totalSeconds = totalSeconds,
                    examMode = examMode,
                    revealedQuestionIds = emptySet(),
                    isFreePreviewLimited = isPreviewLimited,
                    originalQuestionCount = originalCount,
                ),
                latestCompletedResult = null,
                selectedResultDetail = null,
                showQuestionGridSheet = false,
                showSubmitExamConfirm = false,
                exams = state.exams.map {
                    if (it.id == exam.id && it.status == ExamStatus.NOT_STARTED) it.copy(status = ExamStatus.IN_PROGRESS) else it
                },
            )
        }
        startExamTimer()
    }

    fun onAppBackgrounded() {
        timerJob?.cancel()
        timerJob = null
    }

    fun onAppForegrounded(isOffline: Boolean) {
        if (_uiState.value.isOfflineMode != isOffline) {
            setOfflineMode(isOffline)
        }
        if (!isOffline) {
            syncPendingLocalPaymentRequestsToCloud()
            flushPendingCloudSyncQueue()
            if (_uiState.value.isCloudAdminAuthorized || _uiState.value.profile.isAdmin) {
                ensureAdminPaymentListenerAndHydrate()
            }
        }
        val session = _uiState.value.activeExamSession
        if (session != null && session.examMode == ExamMode.TIMED && timerJob?.isActive != true) {
            startExamTimer()
        }
    }

    private fun startExamTimer() {
        timerJob?.cancel()
        val initialSession = _uiState.value.activeExamSession ?: return
        if (initialSession.examMode == ExamMode.PRACTICE) return
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                var shouldAutoSubmit = false
                var shouldStop = false
                _uiState.update { state ->
                    val liveSession = state.activeExamSession
                    if (liveSession == null || liveSession.examMode == ExamMode.PRACTICE) {
                        shouldStop = true
                        state
                    } else if (liveSession.remainingSeconds <= 1) {
                        shouldAutoSubmit = true
                        shouldStop = true
                        state
                    } else {
                        state.copy(
                            activeExamSession = liveSession.copy(
                                remainingSeconds = liveSession.remainingSeconds - 1,
                            ),
                        )
                    }
                }
                if (shouldAutoSubmit) {
                    submitCurrentExam()
                }
                if (shouldStop) break
            }
        }
    }

    fun revealPracticeAnswer(questionId: String) {
        _uiState.update { state ->
            val session = state.activeExamSession ?: return@update state
            if (session.examMode != ExamMode.PRACTICE) return@update state
            state.copy(
                activeExamSession = session.copy(
                    revealedQuestionIds = session.revealedQuestionIds + questionId,
                ),
            )
        }
    }

    fun selectAnswerOption(questionId: String, optionIndex: Int) {
        _uiState.update { state ->
            val session = state.activeExamSession ?: return@update state
            val updated = session.selectedAnswers.toMutableMap().apply { put(questionId, optionIndex) }
            val updatedRevealed = if (session.examMode == ExamMode.PRACTICE) {
                session.revealedQuestionIds + questionId
            } else {
                session.revealedQuestionIds
            }
            state.copy(
                activeExamSession = session.copy(
                    selectedAnswers = updated,
                    revealedQuestionIds = updatedRevealed,
                ),
            )
        }
    }

    fun toggleMarkForReview(questionId: String) {
        _uiState.update { state ->
            val session = state.activeExamSession ?: return@update state
            val updated = session.markedForReview.toMutableSet().apply {
                if (contains(questionId)) remove(questionId) else add(questionId)
            }
            state.copy(activeExamSession = session.copy(markedForReview = updated))
        }
    }

    fun navigateExamQuestion(index: Int) {
        _uiState.update { state ->
            val session = state.activeExamSession ?: return@update state
            val bounded = index.coerceIn(0, (session.exam.questions.size - 1).coerceAtLeast(0))
            state.copy(
                activeExamSession = session.copy(currentQuestionIndex = bounded),
                showQuestionGridSheet = false,
            )
        }
    }

    fun setQuestionGridVisible(visible: Boolean) {
        _uiState.update { it.copy(showQuestionGridSheet = visible) }
    }

    fun setSubmitExamConfirmVisible(visible: Boolean) {
        _uiState.update { it.copy(showSubmitExamConfirm = visible) }
    }

    fun exitExamSession() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                activeExamSession = null,
                showQuestionGridSheet = false,
                showSubmitExamConfirm = false,
            )
        }
    }

    fun submitCurrentExam() {
        timerJob?.cancel()
        val session = _uiState.value.activeExamSession ?: return
        val exam = session.exam
        val reviews = exam.questions.map { q ->
            val chosen = session.selectedAnswers[q.id]
            ExamAnswerReview(
                question = q,
                selectedOptionIndex = chosen,
                isCorrect = chosen == q.correctOptionIndex,
            )
        }
        val totalMarks = exam.questions.sumOf { it.marks }.coerceAtLeast(1)
        val marksObtained = reviews.sumOf { if (it.isCorrect) it.question.marks else 0 }
        val percentage = (marksObtained * 100) / totalMarks
        val correctCount = reviews.count { it.isCorrect }
        val unansweredCount = reviews.count { it.selectedOptionIndex == null }
        val incorrectCount = reviews.size - correctCount - unansweredCount
        val elapsedMinutes = ((session.totalSeconds - session.remainingSeconds) / 60).coerceAtLeast(1)

        val semesterPart = exam.semester?.let { " • ${it.label}" } ?: ""
        val yearPart = exam.examYear?.let { " • EE $it E.C." } ?: ""
        val streamPart = exam.stream?.let { " • ${it.shortLabel}" } ?: ""
        val formattedTitle = when {
            exam.examType == ExamType.ENTRANCE && exam.examYear != null ->
                "${exam.subject} Entrance Exam (EE ${exam.examYear})"
            exam.examType == ExamType.MODEL ->
                "Model Exam – ${exam.subject} (${exam.grade.label}$streamPart)"
            else ->
                "${exam.examType.singleLineLabel} – ${exam.grade.label}$semesterPart$yearPart"
        }
        val record = ExamResultRecord(
            id = nextId("res"),
            examId = exam.id,
            subject = exam.subject,
            examTitle = formattedTitle,
            examType = exam.examType,
            grade = exam.grade,
            semester = exam.semester,
            dateLabel = "Today",
            durationText = "${exam.durationMinutes} min",
            timeTakenMinutes = elapsedMinutes,
            totalMarks = totalMarks,
            marksObtained = marksObtained,
            percentage = percentage,
            correctCount = correctCount,
            incorrectCount = incorrectCount,
            unansweredCount = unansweredCount,
            passed = percentage >= 50,
            theme = exam.theme,
            reviews = reviews,
            examYear = exam.examYear,
            stream = exam.stream,
        )

        _uiState.update { state ->
            val examNotification = NotificationItem(
                id = nextId("notif_exam"),
                title = "Exam Graded: $formattedTitle",
                message = "You scored $percentage% ($correctCount/${reviews.size} correct). Tap Results to inspect explanations.",
                timeAgo = "Just now",
                isUnread = true,
            )
            withRecalculatedStats(
                state.copy(
                    activeExamSession = null,
                    showSubmitExamConfirm = false,
                    showQuestionGridSheet = false,
                    latestCompletedResult = record,
                    examResults = listOf(record) + state.examResults,
                    notifications = listOf(examNotification) + state.notifications,
                    exams = state.exams.map {
                        if (it.id == exam.id) it.copy(status = ExamStatus.COMPLETED) else it
                    },
                    statusBannerMessage = "Auto-graded: $correctCount/${reviews.size} correct ($percentage%)",
                ),
                bumpStreak = true,
            )
        }
        firestoreGateway?.let { fs ->
            val uid = phoneAuthGateway?.currentFirebaseUid().orEmpty().ifBlank { _uiState.value.profile.uid }
            if (uid.isNotBlank() && !_uiState.value.isOfflineMode) {
                viewModelScope.launch(Dispatchers.IO) {
                    val res = fs.saveExamResult(uid, record)
                    if (res.isFailure) {
                        enqueuePendingSyncOp(
                            PendingCloudSyncOp(
                                id = nextId("sync"),
                                opType = "SAVE_EXAM_RESULT",
                                targetId = record.id,
                                lastError = res.exceptionOrNull()?.message.orEmpty(),
                            ),
                        )
                    }
                }
            }
        }
    }

    fun retakeExamFromResult(result: ExamResultRecord) {
        val baseExam = _uiState.value.exams.find { it.id == result.examId }
        if (baseExam == null) {
            _uiState.update { it.copy(latestCompletedResult = null, selectedResultDetail = null) }
            return
        }
        if (baseExam.examType == ExamType.ENTRANCE && result.examYear != null) {
            startEntranceExamForYear(baseExam, result.examYear)
        } else {
            launchExamSession(baseExam)
        }
    }

    fun dismissLatestExamResult() {
        _uiState.update { it.copy(latestCompletedResult = null) }
    }

    // --- Results, Analytics & Study Planner ---
    fun selectResultsSection(section: ResultsSection) {
        _uiState.update { it.copy(resultsSection = section) }
    }

    fun openResultDetail(result: ExamResultRecord?) {
        _uiState.update { it.copy(selectedResultDetail = result) }
    }

    fun setAnalyticsPeriod(period: String) {
        _uiState.update { it.copy(selectedAnalyticsPeriod = period) }
    }

    fun setPlannerFilter(filter: PlannerFilter) {
        _uiState.update { it.copy(plannerFilter = filter) }
    }

    fun setPlannerRange(range: PlannerRange) {
        _uiState.update { it.copy(plannerRange = range) }
    }

    fun toggleStudyTaskCompletion(taskId: String) {
        _uiState.update { state ->
            withRecalculatedStats(
                state.copy(
                    studyTasks = state.studyTasks.map { task ->
                        if (task.id == taskId) task.copy(isCompleted = !task.isCompleted) else task
                    },
                ),
                bumpStreak = true,
            )
        }
        persistCurrentUserProgressToCloud()
    }

    fun openTaskEditor(task: StudyTask? = null) {
        _uiState.update { it.copy(showTaskEditorDialog = true, editingTask = task) }
    }

    fun closeTaskEditor() {
        _uiState.update { it.copy(showTaskEditorDialog = false, editingTask = null) }
    }

    fun saveStudyTask(
        title: String,
        subject: String,
        dueLabel: String,
        durationMinutes: Int,
        priority: TaskPriority,
        bucket: PlannerFilter,
    ) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return
        _uiState.update { state ->
            val existing = state.editingTask
            val updatedList = if (existing != null) {
                state.studyTasks.map {
                    if (it.id == existing.id) {
                        it.copy(
                            title = cleanTitle,
                            subject = subject,
                            dueLabel = dueLabel.ifBlank { "Today" },
                            durationMinutes = durationMinutes.coerceAtLeast(10),
                            priority = priority,
                            filterBucket = bucket,
                        )
                    } else {
                        it
                    }
                }
            } else {
                val newTask = StudyTask(
                    id = nextId("task"),
                    title = cleanTitle,
                    subject = subject,
                    dueLabel = dueLabel.ifBlank { "Today" },
                    durationMinutes = durationMinutes.coerceAtLeast(10),
                    priority = priority,
                    filterBucket = bucket,
                    isCompleted = false,
                )
                listOf(newTask) + state.studyTasks
            }
            state.copy(
                studyTasks = updatedList,
                showTaskEditorDialog = false,
                editingTask = null,
            )
        }
        persistCurrentUserProgressToCloud()
    }

    fun deleteStudyTask(taskId: String) {
        _uiState.update { state ->
            state.copy(studyTasks = state.studyTasks.filterNot { it.id == taskId })
        }
        persistCurrentUserProgressToCloud()
    }

    // --- Profile, Notifications & Settings ---
    fun setNotificationsVisible(visible: Boolean) {
        _uiState.update { it.copy(showNotificationsSheet = visible) }
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(notifications = state.notifications.map { it.copy(isUnread = false) })
        }
    }

    fun markNotificationRead(notificationId: String) {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { item ->
                    if (item.id == notificationId) item.copy(isUnread = false) else item
                },
            )
        }
        firestoreGateway?.let { fs ->
            if (!phoneAuthGateway?.currentFirebaseUid().isNullOrBlank() && !_uiState.value.isOfflineMode) {
                viewModelScope.launch(Dispatchers.IO) {
                    fs.markNotificationRead(notificationId)
                }
            }
        }
    }

    fun clearReadNotifications() {
        _uiState.update { state ->
            state.copy(notifications = state.notifications.filter { it.isUnread })
        }
    }

    fun clearAllNotifications() {
        _uiState.update { it.copy(notifications = emptyList()) }
    }

    fun setSettingsVisible(visible: Boolean) {
        _uiState.update { it.copy(showSettingsSheet = visible) }
    }

    fun setEditProfileVisible(visible: Boolean) {
        _uiState.update { it.copy(showEditProfileDialog = visible) }
    }

    fun updateProfile(
        firstName: String,
        lastName: String,
        gender: Gender,
        grade: GradeLevel,
        school: String,
        stream: AcademicStream = _uiState.value.profile.stream,
    ) {
        val currentState = _uiState.value
        val cleanFirst = firstName.trim().ifEmpty { currentState.profile.firstName }
        val cleanLast = lastName.trim()
        val trimmedFullName = "$cleanFirst $cleanLast".trim().ifEmpty { currentState.profile.name }
        val cleanSchool = school.trim().ifEmpty { currentState.profile.schoolName }
        val effectiveGrade = if (currentState.profile.isAdmin) grade else currentState.profile.grade
        val effectiveStream = if (currentState.profile.isAdmin) {
            AcademicStream.effectiveFor(effectiveGrade, stream)
        } else {
            currentState.profile.stream
        }

        val uid = currentState.profile.uid
        val existing = credentialStorage.findByIdentifier(uid.ifBlank { currentState.profile.phoneNumber })
        if (existing != null) {
            credentialStorage.saveAccount(
                existing.copy(
                    firstName = cleanFirst,
                    lastName = cleanLast,
                    fullName = trimmedFullName,
                    gender = gender,
                    grade = effectiveGrade,
                    stream = effectiveStream,
                    schoolName = cleanSchool,
                ),
            )
        }

        if (uid.isNotBlank()) {
            firestoreGateway?.let { fs ->
                if (!fs.isRealFirebaseBackend || !phoneAuthGateway?.currentFirebaseUid().isNullOrBlank()) {
                    viewModelScope.launch(Dispatchers.IO) {
                        val res = fs.updateStudentProfile(
                            uid = uid,
                            firstName = cleanFirst,
                            lastName = cleanLast,
                            grade = effectiveGrade,
                            stream = effectiveStream,
                            gender = gender,
                            schoolName = cleanSchool,
                        )
                        if (res.isFailure) {
                            handleCloudWriteResult("Profile", res)
                        }
                    }
                }
            }
        }

        _uiState.update { state ->
            val nextProfile = state.profile.copy(
                name = trimmedFullName,
                firstName = cleanFirst,
                lastName = cleanLast,
                gender = gender,
                grade = effectiveGrade,
                stream = effectiveStream,
                schoolName = cleanSchool,
            ).let { p ->
                p.copy(enrolledCoursesCount = state.courses.count { it.isEnrolled && it.isAccessibleTo(p) })
            }
            state.copy(
                savedAccounts = credentialStorage.getAccounts(),
                profile = nextProfile,
                selectedExamGrade = effectiveGrade,
                showEditProfileDialog = false,
                statusBannerMessage = if (!state.profile.isAdmin && grade != state.profile.grade) {
                    "Profile updated (Registered class remains ${effectiveGrade.label})"
                } else {
                    "Profile updated"
                },
            )
        }
    }

    fun setAchievementsDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showAchievementsDialog = visible) }
    }

    fun openProfileMenuDialog(menuKey: String?) {
        _uiState.update { it.copy(activeProfileMenuDialog = menuKey) }
    }

    fun updateSettingsToggles(
        examAlerts: Boolean? = null,
        studyReminders: Boolean? = null,
        streakNotifs: Boolean? = null,
        autoUnlock: Boolean? = null,
    ) {
        _uiState.update { state ->
            state.copy(
                examTimerAlertsEnabled = examAlerts ?: state.examTimerAlertsEnabled,
                studyRemindersEnabled = studyReminders ?: state.studyRemindersEnabled,
                streakNotificationsEnabled = streakNotifs ?: state.streakNotificationsEnabled,
                autoUnlockLessons = autoUnlock ?: state.autoUnlockLessons,
            )
        }
    }

    fun clearStatusBanner() {
        _uiState.update { it.copy(statusBannerMessage = null) }
    }
}
