package com.example

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.AiKnowledgeIndexDb
import com.example.data.FirebaseAuthBackendRepository
import com.example.data.FirestoreSmartRepository
import com.example.data.LocalAssetSeedLoader
import com.example.data.SharedPreferencesCourseStorage
import com.example.data.SharedPreferencesCredentialStore
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import com.example.model.AuthMode
import com.example.model.ExamType
import com.example.model.GradeLevel
import com.example.model.MainTab
import com.example.model.ResultsSection
import com.example.model.SubscriptionPackage
import com.example.model.isAccessibleTo
import com.example.ui.SmartStudentViewModel
import com.example.ui.components.PrimaryGreenButton
import com.example.ui.components.ScreenBorderMargin
import com.example.ui.components.SecondaryGreenButton
import com.example.ui.components.SmartNavigationRail
import com.example.ui.components.SmartStudentBottomBar
import com.example.ui.components.SmartStudentHeader
import com.example.ui.components.SmartStudentWaveBackground
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.localizedGradeLabel
import com.example.ui.screens.*
import com.example.ui.theme.CoralRed
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalSmartPalette
import com.example.ui.theme.SmartBorderWidthBold
import com.example.ui.theme.SmartCardCorner
import com.example.ui.theme.SmartStudentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LocalAssetSeedLoader.preloadEssentialAssets(applicationContext)
        enableEdgeToEdge()
        setContent {
            SmartStudentApp()
        }
    }
}

@Composable
fun SmartStudentApp(
    externalViewModel: SmartStudentViewModel? = null,
) {
    val context = LocalContext.current
    val appContext = remember(context) { context.applicationContext ?: context }
    val viewModel: SmartStudentViewModel = externalViewModel ?: viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                SmartStudentViewModel(
                    deferInitialHydration = true,
                    preloadFromCache = true,
                    initialCredentialStorage = SharedPreferencesCredentialStore(appContext),
                ) as T
        },
    )
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(appContext) {
        // Hydrate persisted store and Firebase silently in parallel without blocking Frame 1
        launch(Dispatchers.IO) {
            val courseStorage = SharedPreferencesCourseStorage(appContext)
            val indexDb = AiKnowledgeIndexDb(appContext)
            val offline = isDeviceOffline(appContext)
            viewModel.attachAiInfrastructure(
                courseStorage = courseStorage,
                indexStore = indexDb,
                initialOfflineMode = offline,
                asyncHydration = true,
            )
        }
        launch(Dispatchers.IO) {
            runCatching { FirebaseApp.initializeApp(appContext) }
            val authRepo = runCatching { FirebaseAuthBackendRepository(appContext) }.getOrNull()
            val firestoreRepo = runCatching { FirestoreSmartRepository(appContext) }.getOrNull()
            viewModel.attachBackendInfrastructure(
                authGateway = authRepo,
                firestoreGateway = firestoreRepo,
            )
        }
    }

    DisposableEffect(lifecycleOwner, appContext) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> viewModel.onAppBackgrounded()
                Lifecycle.Event.ON_RESUME -> viewModel.onAppForegrounded(isDeviceOffline(appContext))
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        val cm = appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        val networkCallback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                viewModel.setOfflineMode(false)
            }

            override fun onLost(network: Network) {
                viewModel.setOfflineMode(isDeviceOffline(appContext))
            }

            override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) {
                val hasInternet = networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                viewModel.setOfflineMode(!hasInternet)
            }
        }
        val callbackRegistered = runCatching {
            cm?.registerDefaultNetworkCallback(networkCallback)
            true
        }.getOrDefault(false)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            if (callbackRegistered) {
                runCatching { cm?.unregisterNetworkCallback(networkCallback) }
            }
        }
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var showOnboardingWelcome by remember { mutableStateOf(false) }
    var showLanguagePickerDialog by remember { mutableStateOf(false) }

    LaunchedEffect(state.isSignedIn) {
        if (state.isSignedIn) {
            showOnboardingWelcome = false
        }
    }

    LaunchedEffect(state.activeTab) {
        snackbarHostState.currentSnackbarData?.dismiss()
    }

    LaunchedEffect(state.statusBannerMessage) {
        val message = state.statusBannerMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearStatusBanner()
        }
    }

    LaunchedEffect(state.pendingTelegramAutoJoinUrl) {
        val url = state.pendingTelegramAutoJoinUrl
        if (!url.isNullOrBlank()) {
            viewModel.consumePendingTelegramAutoJoin()
            com.example.util.ContactLinks.openUrl(context, url)
        }
    }

    SmartStudentTheme(
        darkTheme = state.isDarkMode,
        themeMode = state.themeMode,
        language = state.selectedLanguage,
    ) {
        val effectiveProfile = state.effectiveProfile
        when {
            state.showPaymentGateDialog && state.isPaymentActive -> {
                PaymentGateDialog(
                    settings = state.paymentSettings,
                    currentStatus = state.effectivePaymentStatus,
                    latestRequest = state.studentPaymentRequests.firstOrNull(),
                    isSubmitting = state.isPaymentSubmitting,
                    errorMessage = state.paymentErrorMessage,
                    initialPackage = state.paymentGateInitialPackage ?: effectiveProfile.subscriptionPackage,
                    onSubmitPayment = viewModel::submitPaymentRequest,
                    onDismiss = viewModel::dismissPaymentGate,
                )
            }

            state.restrictedCourseGradeTarget != null && state.isGlobalPaymentEnabled -> {
                val targetGrade = state.restrictedCourseGradeTarget!!
                GradeAccessRestrictedScreen(
                    registeredGrade = effectiveProfile.grade,
                    targetGrade = targetGrade,
                    onUpgradeToPremium = {
                        viewModel.dismissGradeRestrictionDialog()
                        viewModel.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
                    },
                    onRegisterForGrade = { viewModel.openRegisterForRestrictedGrade(targetGrade) },
                    onBack = viewModel::dismissGradeRestrictionDialog,
                )
            }

            state.pendingEntranceYearExam != null -> {
                val entranceExam = state.pendingEntranceYearExam!!
                val matchingOfficialExams = remember(
                    state.exams,
                    entranceExam.subject,
                    state.isPaymentActive,
                    effectiveProfile.grade,
                    effectiveProfile.stream,
                    effectiveProfile.isAdmin,
                    effectiveProfile.subscriptionPackage,
                    effectiveProfile.paymentStatus,
                    effectiveProfile.basicUnlockedByReferrals,
                ) {
                    state.exams.filter {
                        (!state.isPaymentActive || it.isAccessibleTo(effectiveProfile)) &&
                            it.examType == ExamType.ENTRANCE &&
                            it.subject.equals(entranceExam.subject, ignoreCase = true)
                    }
                }
                EntranceExamYearPickerDialog(
                    exam = entranceExam,
                    availableOfficialExams = matchingOfficialExams,
                    initialMode = state.pendingEntranceExamMode,
                    subscriptionPackage = effectiveProfile.subscriptionPackage,
                    isAdmin = effectiveProfile.isAdmin,
                    hasPaidOrEarnedBasic = com.example.data.AccessPolicy.hasPaidOrEarnedBasicAccess(effectiveProfile),
                    paymentEnabled = state.isPaymentActive,
                    onUpgradeToPremium = {
                        viewModel.dismissEntranceYearPicker()
                        viewModel.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
                    },
                    onSelectYearAndStart = { year, mode ->
                        viewModel.startEntranceExamForYear(entranceExam, year, mode)
                    },
                    onDismiss = viewModel::dismissEntranceYearPicker,
                )
            }

            showLanguagePickerDialog -> {
                LanguagePickerScreen(
                    selectedLanguage = state.selectedLanguage,
                    onSelectLanguage = viewModel::selectLanguage,
                    onBack = { showLanguagePickerDialog = false },
                )
            }

            state.showAchievementsDialog -> {
                AchievementsScreen(
                    achievements = state.achievements,
                    onBack = { viewModel.setAchievementsDialogVisible(false) },
                )
            }

            state.activeProfileMenuDialog != null -> {
                when (state.activeProfileMenuDialog) {
                    "Help & Support" -> HelpSupportScreen(
                        onBack = { viewModel.openProfileMenuDialog(null) },
                        referralEnabled = state.referralSettings.isCurrentlyActive(),
                        paymentEnabled = state.isGlobalPaymentEnabled,
                    )
                    "About Smart Student" -> AboutSmartStudentScreen(
                        onBack = { viewModel.openProfileMenuDialog(null) },
                        referralEnabled = state.referralSettings.isCurrentlyActive(),
                    )
                    "Privacy & Security", "Privacy Policy", "Account Deletion" -> PrivacySecurityScreen(
                        onBack = {
                            viewModel.clearAccountDeleteError()
                            viewModel.openProfileMenuDialog(null)
                        },
                        isSignedIn = state.isSignedIn,
                        isDeletingAccount = state.isDeletingAccount,
                        accountDeleteError = state.accountDeleteError,
                        onClearDeleteError = viewModel::clearAccountDeleteError,
                        onDeleteAccount = { viewModel.deleteCurrentAccount() },
                        onOpenTerms = { viewModel.openProfileMenuDialog("Terms & Conditions") },
                    )
                    "Terms & Conditions" -> TermsAndConditionsScreen(
                        onBack = { viewModel.openProfileMenuDialog(null) },
                        onOpenPrivacyPolicy = { viewModel.openProfileMenuDialog("Privacy & Security") },
                    )
                    else -> HelpSupportScreen(
                        onBack = { viewModel.openProfileMenuDialog(null) },
                        referralEnabled = state.referralSettings.isCurrentlyActive(),
                        paymentEnabled = state.isGlobalPaymentEnabled,
                    )
                }
            }

            state.showNotificationsSheet -> {
                NotificationsScreen(
                    notifications = state.notifications,
                    onMarkAllRead = viewModel::markAllNotificationsRead,
                    onMarkRead = viewModel::markNotificationRead,
                    onClearRead = viewModel::clearReadNotifications,
                    onClearAll = viewModel::clearAllNotifications,
                    onBack = { viewModel.setNotificationsVisible(false) },
                    referralEnabled = state.referralSettings.isCurrentlyActive(),
                    paymentEnabled = state.isGlobalPaymentEnabled,
                )
            }

            state.showSettingsSheet -> {
                AppSettingsScreen(
                    isDarkMode = state.isDarkMode,
                    themeMode = state.themeMode,
                    selectedLanguage = state.selectedLanguage,
                    examTimerAlerts = state.examTimerAlertsEnabled,
                    studyReminders = state.studyRemindersEnabled,
                    streakNotifs = state.streakNotificationsEnabled,
                    autoUnlockLessons = state.autoUnlockLessons,
                    achievements = state.achievements,
                    unreadNotifications = state.unreadNotificationCount,
                    onOpenAchievements = { viewModel.setAchievementsDialogVisible(true) },
                    onOpenNotifications = { viewModel.setNotificationsVisible(true) },
                    onOpenHelpSupport = { viewModel.openProfileMenuDialog("Help & Support") },
                    onOpenPrivacySecurity = { viewModel.openProfileMenuDialog("Privacy & Security") },
                    onOpenPrivacyPolicy = {
                        com.example.util.ContactLinks.openWebUrl(context, com.example.util.ContactLinks.PRIVACY_POLICY_URL) {
                            viewModel.openProfileMenuDialog("Privacy & Security")
                        }
                    },
                    onOpenTerms = {
                        com.example.util.ContactLinks.openWebUrl(context, com.example.util.ContactLinks.TERMS_URL) {
                            viewModel.openProfileMenuDialog("Terms & Conditions")
                        }
                    },
                    onOpenAccountDeletion = {
                        com.example.util.ContactLinks.openWebUrl(context, com.example.util.ContactLinks.DELETE_ACCOUNT_URL) {
                            viewModel.openProfileMenuDialog("Privacy & Security")
                        }
                    },
                    onOpenAbout = { viewModel.openProfileMenuDialog("About Smart Student") },
                    onSelectThemeMode = viewModel::selectThemeMode,
                    onSelectLanguage = viewModel::selectLanguage,
                    onToggle = viewModel::updateSettingsToggles,
                    onBack = { viewModel.setSettingsVisible(false) },
                )
            }

            state.showEditProfileDialog -> {
                EditProfileDialog(
                    profile = state.profile,
                    onSave = viewModel::updateProfile,
                    onDismiss = { viewModel.setEditProfileVisible(false) },
                )
            }

            state.showTaskEditorDialog -> {
                StudyTaskEditorDialog(
                    editingTask = state.editingTask,
                    onSave = viewModel::saveStudyTask,
                    onDismiss = viewModel::closeTaskEditor,
                )
            }

            (state.showWelcomeScreen || showOnboardingWelcome) && !state.showAuthScreen -> {
                WelcomeScreen(
                    selectedLanguage = state.selectedLanguage,
                    hasConfirmedLanguage = state.hasConfirmedWelcomeLanguage,
                    isDarkMode = state.isDarkMode,
                    themeMode = state.themeMode,
                    onSelectLanguage = viewModel::selectLanguage,
                    onConfirmLanguage = viewModel::confirmWelcomeLanguage,
                    onReopenLanguagePicker = viewModel::reopenWelcomeLanguagePicker,
                    onToggleDarkMode = viewModel::toggleDarkMode,
                    onCycleThemeMode = viewModel::cycleThemeMode,
                    onOpenRegister = {
                        showOnboardingWelcome = false
                        viewModel.openAuthScreen(AuthMode.REGISTER)
                    },
                    onOpenLogin = {
                        showOnboardingWelcome = false
                        viewModel.openAuthScreen(AuthMode.LOGIN)
                    },
                    onSkip = {
                        showOnboardingWelcome = false
                        viewModel.enterAppFromWelcome()
                    },
                )
            }
            state.showAuthScreen -> {
                AuthScreen(
                    authMode = state.authMode,
                    rememberMe = state.rememberMe,
                    rememberedCountryCode = state.rememberedCountryCode,
                    rememberedPhone = state.rememberedIdentifier,
                    savedAccounts = state.savedAccounts,
                    authErrorMessage = state.authErrorMessage,
                    isAuthLoading = state.isAuthLoading,
                    selectedLanguage = state.selectedLanguage,
                    isDarkMode = state.isDarkMode,
                    themeMode = state.themeMode,
                    showForgotPasswordDialog = state.showForgotPasswordDialog,
                    resetChallengeSent = state.resetChallengeSent,
                    resetChallengeMessage = state.resetChallengeMessage,
                    resetDevVerificationCode = state.resetDevVerificationCode,
                    preferredRegisterGrade = state.preferredRegisterGrade,
                    referralEnabled = state.referralSettings.isCurrentlyActive(),
                    referralRemainingLabel = if (state.referralSettings.isCurrentlyActive()) state.referralSettings.remainingLabel() else "",
                    paymentEnabled = state.isGlobalPaymentEnabled,
                    registrationEnabled = state.appControls.registrationEnabled,
                    showTelegramBanner = state.appControls.showTelegramBannerOnAuth,
                    telegramChannelHandle = state.appControls.normalizedTelegramHandle(),
                    telegramChannelUrl = state.appControls.normalizedTelegramUrl(),
                    onLookupReferralOwner = { code -> viewModel.findReferralOwner(code)?.fullName },
                    onSwitchMode = viewModel::switchAuthMode,
                    onBack = viewModel::closeAuthScreen,
                    onSelectLanguage = viewModel::selectLanguage,
                    onCycleThemeMode = viewModel::cycleThemeMode,
                    onLogin = { cc, raw, pw, rem -> viewModel.loginWithPhone(cc, raw, pw, rem) },
                    onRegister = { first, last, email, cc, raw, grade, stream, gender, school, pw, confirm, rem, pkg, refCode ->
                        viewModel.registerWithPhone(
                            firstName = first,
                            lastName = last,
                            email = email,
                            countryCode = cc,
                            phoneRaw = raw,
                            grade = grade,
                            stream = stream,
                            gender = gender,
                            schoolName = school,
                            password = pw,
                            confirmPassword = confirm,
                            rememberMe = rem,
                            subscriptionPackage = pkg,
                            referralCode = refCode,
                        )
                    },
                    onOpenForgotPassword = viewModel::setForgotPasswordVisible,
                    onRequestPasswordReset = viewModel::requestPasswordReset,
                    onConfirmPasswordReset = viewModel::confirmPasswordReset,
                    onClearError = viewModel::clearAuthError,
                    onOpenPrivacyPolicy = {
                        com.example.util.ContactLinks.openWebUrl(context, com.example.util.ContactLinks.PRIVACY_POLICY_URL) {
                            viewModel.openProfileMenuDialog("Privacy & Security")
                        }
                    },
                    onOpenTerms = {
                        com.example.util.ContactLinks.openWebUrl(context, com.example.util.ContactLinks.TERMS_URL) {
                            viewModel.openProfileMenuDialog("Terms & Conditions")
                        }
                    },
                )
            }

            state.activeExamSession != null -> {
                val activeSession = state.activeExamSession
                if (activeSession != null) {
                    ExamTakingScreen(
                        session = activeSession,
                        showQuestionGrid = state.showQuestionGridSheet,
                        showSubmitConfirm = state.showSubmitExamConfirm,
                        onSelectOption = viewModel::selectAnswerOption,
                        onToggleMarkReview = viewModel::toggleMarkForReview,
                        onNavigateQuestion = viewModel::navigateExamQuestion,
                        onSetGridVisible = viewModel::setQuestionGridVisible,
                        onSetSubmitConfirmVisible = viewModel::setSubmitExamConfirmVisible,
                        onSubmitExam = viewModel::submitCurrentExam,
                        onExitExam = viewModel::exitExamSession,
                        onRevealPracticeAnswer = viewModel::revealPracticeAnswer,
                    )
                }
            }

            state.latestCompletedResult != null -> {
                val completedResult = state.latestCompletedResult
                if (completedResult != null) {
                    ExamResultDetailScreen(
                        result = completedResult,
                        onDone = viewModel::dismissLatestExamResult,
                        onRetake = { viewModel.retakeExamFromResult(completedResult) },
                        onViewAnalytics = {
                            viewModel.dismissLatestExamResult()
                            viewModel.selectResultsSection(ResultsSection.ANALYTICS)
                            viewModel.selectMainTab(MainTab.RESULTS)
                        },
                        onOpenStudyPlanner = {
                            viewModel.dismissLatestExamResult()
                            viewModel.selectResultsSection(ResultsSection.STUDY_PLANNER)
                            viewModel.selectMainTab(MainTab.RESULTS)
                        },
                    )
                }
            }

            state.selectedResultDetail != null -> {
                val selectedResult = state.selectedResultDetail
                if (selectedResult != null) {
                    ExamResultDetailScreen(
                        result = selectedResult,
                        onDone = { viewModel.openResultDetail(null) },
                        onRetake = { viewModel.retakeExamFromResult(selectedResult) },
                        onViewAnalytics = {
                            viewModel.openResultDetail(null)
                            viewModel.selectResultsSection(ResultsSection.ANALYTICS)
                            viewModel.selectMainTab(MainTab.RESULTS)
                        },
                        onOpenStudyPlanner = {
                            viewModel.openResultDetail(null)
                            viewModel.selectResultsSection(ResultsSection.STUDY_PLANNER)
                            viewModel.selectMainTab(MainTab.RESULTS)
                        },
                    )
                }
            }

            state.showAiChatScreen -> {
                val aiAccessibleCourses = remember(
                    state.courses,
                    effectiveProfile.grade,
                    effectiveProfile.stream,
                    effectiveProfile.isAdmin,
                    effectiveProfile.subscriptionPackage,
                    effectiveProfile.paymentStatus,
                ) {
                    state.courses.filter { it.isAccessibleTo(effectiveProfile) }
                }
                AiChatScreen(
                    profile = effectiveProfile,
                    courses = aiAccessibleCourses,
                    activeConversation = state.activeAiConversation,
                    allConversations = state.aiConversations,
                    context = state.aiContext,
                    scope = state.aiScope,
                    isGenerating = state.aiIsGenerating,
                    isOfflineMode = state.isOfflineMode,
                    syncStatus = state.aiSyncStatus,
                    onBack = viewModel::closeAiAssistant,
                    onSendMessage = viewModel::sendAiMessage,
                    onRetryLast = viewModel::retryLastAiQuestion,
                    onSelectScope = viewModel::setAiScope,
                    onClearContext = viewModel::clearAiContext,
                    onToggleOfflineMode = viewModel::setOfflineMode,
                    onNewConversation = viewModel::startNewAiConversation,
                    onSelectConversation = viewModel::selectAiConversation,
                    onDeleteConversation = viewModel::deleteAiConversation,
                    onClearConversation = viewModel::clearCurrentAiConversation,
                    onOpenCitationCourse = { courseId, lessonId ->
                        viewModel.openCourseDetail(courseId, lessonId)
                    },
                )
            }

            effectiveProfile.isAdmin -> {
                AdminManagementScreen(
                    courses = state.courses,
                    additionalKnowledge = state.additionalKnowledge,
                    syncStatus = state.aiSyncStatus,
                    onBack = viewModel::logoutToWelcome,
                    onSaveCourse = viewModel::adminSaveCourse,
                    onDeleteCourse = viewModel::adminDeleteCourse,
                    onSaveLesson = viewModel::adminSaveLesson,
                    onDeleteLesson = viewModel::adminDeleteLesson,
                    onSaveAdditional = viewModel::adminSaveAdditionalKnowledge,
                    onDeleteAdditional = viewModel::adminDeleteAdditionalKnowledge,
                    onImportAdditional = { raw, grade, subj, onDone ->
                        viewModel.adminImportAdditionalKnowledge(raw, grade, subj, onDone)
                    },
                    onRetryPendingSync = viewModel::retryPendingAiSync,
                    onRebuildIndex = viewModel::rebuildAiIndex,
                    exams = state.exams,
                    paymentSettings = state.paymentSettings,
                    paymentRequests = state.adminPaymentRequests,
                    onSaveExam = viewModel::adminSaveExam,
                    onDeleteExam = viewModel::adminDeleteExam,
                    onSavePaymentSettings = viewModel::adminSavePaymentSettings,
                    onReviewPaymentRequest = viewModel::adminReviewPaymentRequest,
                    textbooks = state.textbooks,
                    onSaveNote = viewModel::adminSaveNote,
                    onDeleteNote = viewModel::adminDeleteNote,
                    onSaveFlashcard = viewModel::adminSaveFlashcard,
                    onDeleteFlashcard = viewModel::adminDeleteFlashcard,
                    onSaveVideo = viewModel::adminSaveVideo,
                    onDeleteVideo = viewModel::adminDeleteVideo,
                    onSaveLessonExercises = viewModel::adminSaveLessonExercises,
                    onSaveTextbook = viewModel::adminSaveTextbook,
                    onDeleteTextbook = viewModel::adminDeleteTextbook,
                    onBulkSaveLessons = viewModel::adminBulkSaveLessons,
                    onSaveSubLessons = viewModel::adminSaveSubLessons,
                    onBulkSaveNotes = viewModel::adminBulkSaveNotes,
                    onBulkSaveFlashcards = viewModel::adminBulkSaveFlashcards,
                    onBulkSaveVideos = viewModel::adminBulkSaveVideos,
                    referralSettings = state.referralSettings,
                    referralRecords = state.referralRecords,
                    onSaveReferralSettings = viewModel::adminSaveReferralSettings,
                    onToggleReferralEnabled = viewModel::adminToggleReferralEnabled,
                    onScheduleReferralWindow = viewModel::adminScheduleReferralWindow,
                    appControls = state.appControls,
                    students = remember(
                        state.savedAccounts,
                        state.remoteAdminUsers,
                        state.adminPaymentRequests,
                        state.referralRecords,
                    ) {
                        viewModel.buildAdminStudentSummaries(state)
                    },
                    onSaveAppControls = viewModel::adminSaveAppControlSettings,
                    onApproveStudent = { student -> viewModel.adminApproveStudentDirect(student) },
                )
            }

            else -> {
                val accessibleCourses = remember(
                    state.courses,
                    effectiveProfile.grade,
                    effectiveProfile.stream,
                    effectiveProfile.isAdmin,
                    effectiveProfile.subscriptionPackage,
                    effectiveProfile.paymentStatus,
                    effectiveProfile.basicUnlockedByReferrals,
                ) {
                    state.courses.filter { it.isAccessibleTo(effectiveProfile) }
                }
                val completedLessonsCount = remember(accessibleCourses) {
                    accessibleCourses.sumOf { course -> course.lessons.count { it.isCompleted } }
                }
                val featuredHomeCourse = remember(accessibleCourses) {
                    accessibleCourses.firstOrNull { it.subject.equals("Mathematics", ignoreCase = true) }
                        ?: accessibleCourses.firstOrNull()
                }
                val upcomingHomeActivity = remember(
                    state.upcomingActivities,
                    effectiveProfile.grade,
                    effectiveProfile.stream,
                    effectiveProfile.isAdmin,
                    effectiveProfile.subscriptionPackage,
                    effectiveProfile.paymentStatus,
                ) {
                    state.upcomingActivities.firstOrNull { it.isAccessibleTo(effectiveProfile) }
                }

                val showMainShellBars = state.activeCourse == null && (
                    state.activeTab == MainTab.HOME ||
                        state.activeTab == MainTab.COURSES ||
                        state.activeTab == MainTab.EXAM ||
                        state.activeTab == MainTab.PROFILE
                    )

                BackHandler(
                    enabled = state.activeCourse != null ||
                        state.activeTab != MainTab.HOME ||
                        state.tabBackStack.isNotEmpty(),
                ) {
                    viewModel.navigateBackOneStep()
                }

                SmartStudentWaveBackground(applyStatusBarPadding = false) {
                    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                        val useNavigationRail = maxWidth >= 600.dp
                        Row(modifier = Modifier.fillMaxSize()) {
                            if (showMainShellBars && useNavigationRail) {
                                SmartNavigationRail(
                                    activeTab = state.activeTab,
                                    onSelectTab = viewModel::selectMainTab,
                                )
                            }

                            Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                                if (showMainShellBars) {
                                    SmartStudentHeader(
                                        unreadCount = state.unreadNotificationCount,
                                        onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                        onSettingsClick = if (state.activeTab == MainTab.PROFILE) {
                                            { viewModel.setSettingsVisible(true) }
                                        } else {
                                            null
                                        },
                                        onProfileClick = if (state.activeTab != MainTab.PROFILE) {
                                            { viewModel.selectMainTab(MainTab.PROFILE) }
                                        } else {
                                            null
                                        },
                                        selectedLanguage = state.selectedLanguage,
                                        onLanguageClick = { showLanguagePickerDialog = true },
                                    )
                                }

                                val adminBanner = state.appControls.maintenanceBannerMessage
                                if (showMainShellBars && adminBanner.isNotBlank()) {
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = ScreenBorderMargin, vertical = 6.dp)
                                            .testTag("global_admin_announcement_banner"),
                                        shape = RoundedCornerShape(8.dp),
                                        color = com.example.ui.theme.GoldAccent.copy(alpha = 0.16f),
                                        border = androidx.compose.foundation.BorderStroke(1.2.dp, com.example.ui.theme.GoldAccent),
                                    ) {
                                        Text(
                                            text = adminBanner,
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = LocalSmartPalette.current.textPrimary,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth(),
                                    contentAlignment = Alignment.TopCenter,
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxHeight()
                                            .fillMaxWidth()
                                            .widthIn(max = if (useNavigationRail) 960.dp else 640.dp),
                                    ) {
                                        run {
                                val tab = state.activeTab
                                val activeCourse = state.activeCourse
                                when {
                                    tab == MainTab.COURSES && activeCourse != null -> {
                                        val activeCourseExams = remember(state.exams, activeCourse.id, activeCourse.grade, activeCourse.subject, activeCourse.stream) {
                                            state.exams.filter { exam ->
                                                (exam.examType == ExamType.MID || exam.examType == ExamType.FINAL) && (
                                                    exam.courseId == activeCourse.id || (
                                                        exam.grade == activeCourse.grade &&
                                                            exam.subject.equals(activeCourse.subject, ignoreCase = true) &&
                                                            (exam.stream == activeCourse.stream || exam.stream == com.example.model.AcademicStream.GENERAL || activeCourse.stream == com.example.model.AcademicStream.GENERAL)
                                                        )
                                                    )
                                            }
                                        }
                                        CourseDetailScreen(
                                            course = activeCourse,
                                            activeSection = state.activeCourseSection,
                                            noteSearchQuery = state.noteSearchQuery,
                                            activeNoteId = state.activeNoteId,
                                            flashcardIndex = state.flashcardIndex,
                                            isFlashcardFlipped = state.isFlashcardFlipped,
                                            activeFlashcardCategory = state.activeFlashcardCategory,
                                            activeVideoId = state.activeVideoId,
                                            onBack = viewModel::closeCourseDetail,
                                            onSelectSection = viewModel::selectCourseSection,
                                            onToggleBookmarkCourse = { viewModel.toggleCourseBookmark(activeCourse.id) },
                                            onToggleDownloadCourse = { viewModel.toggleCourseDownload(activeCourse.id) },
                                            onToggleLessonComplete = { lessonId ->
                                                viewModel.toggleLessonComplete(activeCourse.id, lessonId)
                                            },
                                            onNoteSearchChange = viewModel::setNoteSearchQuery,
                                            onSelectNote = viewModel::selectNoteArticle,
                                            onToggleNoteBookmark = { noteId ->
                                                viewModel.toggleNoteBookmark(activeCourse.id, noteId)
                                            },
                                            onSelectFlashcardCategory = viewModel::selectFlashcardCategory,
                                            onOpenChapterFlashcards = viewModel::openChapterFlashcards,
                                            onFlipFlashcard = viewModel::flipFlashcard,
                                            onNextFlashcard = viewModel::nextFlashcard,
                                            onPrevFlashcard = viewModel::prevFlashcard,
                                            onShuffleFlashcards = { viewModel.shuffleFlashcards(activeCourse.id) },
                                            onMarkFlashcardKnown = { cardId ->
                                                viewModel.markFlashcardKnown(activeCourse.id, cardId)
                                            },
                                            onMarkFlashcardRevision = { cardId ->
                                                viewModel.markFlashcardRevision(activeCourse.id, cardId)
                                            },
                                            onSelectVideo = viewModel::selectVideoLesson,
                                            onMarkVideoCompleted = { videoId ->
                                                viewModel.markVideoCompleted(activeCourse.id, videoId)
                                            },
                                            activeReadingLessonId = state.activeReadingLessonId,
                                            onOpenLessonReader = viewModel::openLessonReader,
                                            allCourses = accessibleCourses,
                                            onPracticeExam = { viewModel.openMatchingExamForCourse(activeCourse) },
                                            onAddToPlanner = { viewModel.scheduleStudyTaskForCourse(activeCourse) },
                                            onOpenRelatedCourse = { relatedId -> viewModel.openCourseDetail(relatedId) },
                                            activeQuizLessonId = state.activeQuizLessonId,
                                            onSelectQuizLesson = viewModel::selectQuizLesson,
                                            onOpenQuizForLesson = { lessonId ->
                                                viewModel.openCourseQuizForLesson(activeCourse.id, lessonId)
                                            },
                                            textbooks = state.textbooks,
                                            onEnsureTextbookLoaded = viewModel::ensureTextbookBookLoaded,
                                            courseExams = activeCourseExams,
                                            onStartCourseExam = { examId, mode ->
                                                viewModel.openExamSelection(examId, mode)
                                            },
                                            isFreeTier = com.example.data.AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn),
                                            onUpgradeToBasic = {
                                                viewModel.openPaymentGateForPackage(SubscriptionPackage.BASIC)
                                            },
                                            appControls = state.appControls,
                                            isAdmin = effectiveProfile.isAdmin,
                                            referralEnabled = state.referralSettings.isCurrentlyActive(),
                                        )
                                    }

                                    tab == MainTab.HOME -> {
                                        val dailyGoalTitle = remember(state.todayTasks) {
                                            state.todayTasks.firstOrNull { !it.isCompleted }?.title
                                                ?: "Study for 1 hour today"
                                        }
                                        HomeScreen(
                                            profile = effectiveProfile,
                                            motivationalQuote = state.motivationalQuote,
                                            featuredCourse = featuredHomeCourse,
                                            upcomingActivity = upcomingHomeActivity,
                                            completedLessonsCount = completedLessonsCount,
                                            unreadNotifications = state.unreadNotificationCount,
                                            onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                            onProfileClick = { viewModel.selectMainTab(MainTab.PROFILE) },
                                            onContinueLearning = viewModel::openFeaturedCourseFromHome,
                                            onQuickShortcut = viewModel::openQuickShortcut,
                                            onNavigateTab = viewModel::selectMainTab,
                                            onViewUpcomingExam = { examId ->
                                                viewModel.selectMainTab(MainTab.EXAM)
                                                if (examId != null) viewModel.openExamSelection(examId)
                                            },
                                            onOpenAiAssistant = { viewModel.openAiAssistant() },
                                            popularCourses = accessibleCourses,
                                            isSignedIn = state.isSignedIn,
                                            onOpenSignIn = { viewModel.openAuthScreen(AuthMode.LOGIN) },
                                            examsTakenCount = state.examResults.size,
                                            todayCompletionPercent = state.todayCompletionPercent,
                                            dailyGoalText = dailyGoalTitle,
                                            onOpenStudyPlanner = {
                                                viewModel.selectResultsSection(ResultsSection.STUDY_PLANNER)
                                                viewModel.selectMainTab(MainTab.RESULTS)
                                            },
                                            showHeader = false,
                                        )
                                    }

                                    tab == MainTab.COURSES -> {
                                        CoursesScreen(
                                            profileGrade = effectiveProfile.grade,
                                            courses = state.courses,
                                            activeFilter = state.courseTabFilter,
                                            selectedGradeFilter = state.selectedCourseGradeFilter,
                                            selectedStreamFilter = state.selectedStreamFilter,
                                            searchQuery = state.courseSearchQuery,
                                            selectedSubjectFilter = state.selectedSubjectFilter,
                                            unreadNotifications = state.unreadNotificationCount,
                                            isAdmin = effectiveProfile.isAdmin,
                                            profileStream = effectiveProfile.stream,
                                            onFilterChange = viewModel::setCourseTabFilter,
                                            onGradeFilterChange = viewModel::setCourseGradeFilter,
                                            onStreamFilterChange = viewModel::setCourseStreamFilter,
                                            onSearchQueryChange = viewModel::setCourseSearchQuery,
                                            onSubjectFilterChange = viewModel::setSelectedSubjectFilter,
                                            onOpenCourse = viewModel::openCourseDetail,
                                            onToggleFavorite = viewModel::toggleCourseBookmark,
                                            onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                            onProfileClick = { viewModel.selectMainTab(MainTab.PROFILE) },
                                            onBack = { viewModel.navigateBackOneStep() },
                                            onRestrictedCourseAttempt = viewModel::requestRestrictedGradeAccess,
                                            onOpenCourseNotes = viewModel::openCourseNotes,
                                            textbooks = state.textbooks,
                                            onEnsureTextbookLoaded = viewModel::ensureTextbookBookLoaded,
                                            isSignedIn = state.isSignedIn,
                                            showHeader = false,
                                            subscriptionPackage = effectiveProfile.subscriptionPackage,
                                            isFreeTier = com.example.data.AccessPolicy.isFreeRegisteredStudent(effectiveProfile, state.isSignedIn),
                                            paymentEnabled = state.isGlobalPaymentEnabled,
                                            textbooksEnabled = state.appControls.textbooksEnabled,
                                            freePreviewEnabled = state.appControls.freePreviewEnabled,
                                            referralEnabled = state.referralSettings.isCurrentlyActive(),
                                            onUpgradeToBasic = {
                                                viewModel.openPaymentGateForPackage(SubscriptionPackage.BASIC)
                                            },
                                            onUpgradeToPremium = {
                                                viewModel.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
                                            },
                                        )
                                    }

                                    tab == MainTab.EXAM -> {
                                        ExamScreen(
                                            exams = state.exams,
                                            selectedGrade = state.selectedExamGrade,
                                            selectedExamType = state.selectedExamType,
                                            selectedSemester = state.selectedSemester,
                                            selectedSubject = state.selectedExamSubject,
                                            selectedExamStream = state.selectedExamStream,
                                            selectedExamYear = state.selectedExamYear,
                                            averageScore = state.overallAverageScore,
                                            examsTakenCount = state.examResults.size,
                                            bestScore = state.bestExamScore,
                                            unreadNotifications = state.unreadNotificationCount,
                                            onSelectGrade = viewModel::selectExamGrade,
                                            onSelectExamType = viewModel::selectExamType,
                                            onSelectSemester = viewModel::selectSemester,
                                            onSelectSubject = viewModel::selectExamSubject,
                                            onSelectExamStream = viewModel::selectExamStream,
                                            onSelectExamYear = viewModel::selectExamYear,
                                            onStartExam = viewModel::openExamSelection,
                                            onStartExamWithMode = { examId, mode ->
                                                viewModel.openExamSelection(examId, mode)
                                            },
                                            onOpenCourseForExam = viewModel::openCourseForExam,
                                            onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                            onBack = { viewModel.navigateBackOneStep() },
                                            isAdmin = effectiveProfile.isAdmin,
                                            profileStream = effectiveProfile.stream,
                                            onProfileClick = { viewModel.selectMainTab(MainTab.PROFILE) },
                                            isSignedIn = state.isSignedIn,
                                            showHeader = false,
                                            subscriptionPackage = effectiveProfile.subscriptionPackage,
                                            onUpgradeToPremium = {
                                                viewModel.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
                                            },
                                            hasPaidOrEarnedBasic = com.example.data.AccessPolicy.hasPaidOrEarnedBasicAccess(effectiveProfile),
                                            freePreviewEnabled = state.appControls.freePreviewEnabled,
                                            referralEnabled = state.referralSettings.isCurrentlyActive(),
                                            paymentEnabled = state.isPaymentActive,
                                            onUpgradeToBasic = {
                                                viewModel.openPaymentGateForPackage(SubscriptionPackage.BASIC)
                                            },
                                        )
                                    }

                                tab == MainTab.RESULTS -> {
                                    ResultsScreen(
                                        activeSection = state.resultsSection,
                                        results = state.examResults,
                                        selectedPeriod = state.selectedAnalyticsPeriod,
                                        studyTasks = state.studyTasks,
                                        plannerFilter = state.plannerFilter,
                                        plannerRange = state.plannerRange,
                                        todayCompletionPercent = state.todayCompletionPercent,
                                        achievements = state.achievements,
                                        unreadNotifications = state.unreadNotificationCount,
                                        onSelectSection = viewModel::selectResultsSection,
                                        onSelectPeriod = viewModel::setAnalyticsPeriod,
                                        onOpenResultDetail = viewModel::openResultDetail,
                                        onToggleTask = viewModel::toggleStudyTaskCompletion,
                                        onSelectPlannerFilter = viewModel::setPlannerFilter,
                                        onSelectPlannerRange = viewModel::setPlannerRange,
                                        onAddTask = { viewModel.openTaskEditor(null) },
                                        onEditTask = { viewModel.openTaskEditor(it) },
                                        onDeleteTask = viewModel::deleteStudyTask,
                                        onOpenAchievements = { viewModel.setAchievementsDialogVisible(true) },
                                        onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                        onBack = { viewModel.navigateBackOneStep() },
                                    )
                                }

                                tab == MainTab.AI -> {
                                    AiChatScreen(
                                        profile = effectiveProfile,
                                        courses = accessibleCourses,
                                        activeConversation = state.activeAiConversation,
                                        allConversations = state.aiConversations,
                                        context = state.aiContext,
                                        scope = state.aiScope,
                                        isGenerating = state.aiIsGenerating,
                                        isOfflineMode = state.isOfflineMode,
                                        syncStatus = state.aiSyncStatus,
                                        onBack = viewModel::closeAiAssistant,
                                        onSendMessage = viewModel::sendAiMessage,
                                        onRetryLast = viewModel::retryLastAiQuestion,
                                        onSelectScope = viewModel::setAiScope,
                                        onClearContext = viewModel::clearAiContext,
                                        onToggleOfflineMode = viewModel::setOfflineMode,
                                        onNewConversation = viewModel::startNewAiConversation,
                                        onSelectConversation = viewModel::selectAiConversation,
                                        onDeleteConversation = viewModel::deleteAiConversation,
                                        onClearConversation = viewModel::clearCurrentAiConversation,
                                        onOpenCitationCourse = { courseId, lessonId ->
                                            viewModel.openCourseDetail(courseId, lessonId)
                                        },
                                        showOuterFrame = false,
                                        bottomInsetPadding = 96.dp,
                                    )
                                }

                                tab == MainTab.PROFILE -> {
                                    val dynamicLearningProgress = remember(accessibleCourses) {
                                        if (accessibleCourses.isEmpty()) 0
                                        else accessibleCourses.sumOf { it.progressPercent } / accessibleCourses.size
                                    }
                                    val completedCoursesCount = remember(accessibleCourses) {
                                        accessibleCourses.count { it.progressPercent >= 100 }
                                    }
                                    val accessibleExamsCount = remember(
                                        state.exams,
                                        effectiveProfile.grade,
                                        effectiveProfile.stream,
                                        effectiveProfile.isAdmin,
                                        effectiveProfile.subscriptionPackage,
                                        effectiveProfile.paymentStatus,
                                        effectiveProfile.basicUnlockedByReferrals,
                                    ) {
                                        state.exams.count { it.isAccessibleTo(effectiveProfile) }
                                    }
                                    val examsPassedCount = remember(state.examResults) {
                                        state.examResults.count { it.passed }
                                    }
                                    val studyTimeLabel = remember(accessibleCourses, state.examResults) {
                                        val mins = accessibleCourses.sumOf { c ->
                                            c.lessons.filter { it.isCompleted }.sumOf { it.durationMinutes }
                                        } + state.examResults.sumOf { it.timeTakenMinutes }
                                        "${mins / 60}h ${mins % 60}m"
                                    }
                                    ProfileScreen(
                                        profile = effectiveProfile,
                                        overallScore = state.overallAverageScore,
                                        examsTakenCount = state.examResults.size,
                                        learningProgressPercent = dynamicLearningProgress,
                                        achievements = state.achievements,
                                        unreadNotifications = state.unreadNotificationCount,
                                        isDarkMode = state.isDarkMode,
                                        themeMode = state.themeMode,
                                        selectedLanguage = state.selectedLanguage,
                                        onToggleDarkMode = viewModel::toggleDarkMode,
                                        onCycleThemeMode = viewModel::cycleThemeMode,
                                        onSelectThemeMode = viewModel::selectThemeMode,
                                        onSelectLanguage = viewModel::selectLanguage,
                                        onEditProfile = { viewModel.setEditProfileVisible(true) },
                                        onViewProgressDetails = {
                                            viewModel.selectMainTab(MainTab.RESULTS)
                                            viewModel.selectResultsSection(ResultsSection.ANALYTICS)
                                        },
                                        onOpenResultsSection = { section ->
                                            viewModel.selectResultsSection(section)
                                            viewModel.selectMainTab(MainTab.RESULTS)
                                        },
                                        onOpenMenu = { menu ->
                                            when (menu) {
                                                "Account Information" -> viewModel.setEditProfileVisible(true)
                                                "Notifications" -> viewModel.setNotificationsVisible(true)
                                                "App Settings" -> viewModel.setSettingsVisible(true)
                                                "Privacy Policy" -> {
                                                    com.example.util.ContactLinks.openWebUrl(
                                                        context,
                                                        com.example.util.ContactLinks.PRIVACY_POLICY_URL,
                                                    ) {
                                                        viewModel.openProfileMenuDialog("Privacy & Security")
                                                    }
                                                }
                                                "Terms & Conditions" -> {
                                                    com.example.util.ContactLinks.openWebUrl(
                                                        context,
                                                        com.example.util.ContactLinks.TERMS_URL,
                                                    ) {
                                                        viewModel.openProfileMenuDialog("Terms & Conditions")
                                                    }
                                                }
                                                "Account Deletion" -> {
                                                    com.example.util.ContactLinks.openWebUrl(
                                                        context,
                                                        com.example.util.ContactLinks.DELETE_ACCOUNT_URL,
                                                    ) {
                                                        viewModel.openProfileMenuDialog("Privacy & Security")
                                                    }
                                                }
                                                else -> viewModel.openProfileMenuDialog(menu)
                                            }
                                        },
                                        onOpenAchievements = { viewModel.setAchievementsDialogVisible(true) },
                                        onLogout = viewModel::logoutToWelcome,
                                        onNotificationsClick = { viewModel.setNotificationsVisible(true) },
                                        onSettingsClick = { viewModel.setSettingsVisible(true) },
                                        onBack = { viewModel.navigateBackOneStep() },
                                        onToggleAdminMode = viewModel::toggleAdminMode,
                                        onOpenAdminStudio = viewModel::openAdminStudio,
                                        isSignedIn = state.isSignedIn,
                                        effectivePaymentStatus = state.effectivePaymentStatus,
                                        paymentEnabled = state.isGlobalPaymentEnabled,
                                        onOpenSignIn = { viewModel.openAuthScreen(AuthMode.LOGIN) },
                                        onOpenPaymentGate = {
                                            viewModel.openPaymentGateForPackage(effectiveProfile.subscriptionPackage)
                                        },
                                        onUpgradeToPremium = {
                                            viewModel.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
                                        },
                                        coursesCount = accessibleCourses.size,
                                        completedCoursesCount = completedCoursesCount,
                                        completedLessonsCount = completedLessonsCount,
                                        examsPassedCount = examsPassedCount,
                                        totalExamsCount = accessibleExamsCount.coerceAtLeast(state.examResults.size).coerceAtLeast(1),
                                        studyTimeLabel = studyTimeLabel,
                                        showHeader = false,
                                        referralSettings = state.referralSettings,
                                        referralRecords = state.referralRecords,
                                        onRegenerateReferralCode = viewModel::regenerateMyReferralCode,
                                    )
                                }
                            }
                                    }
                                    }

                                    SnackbarHost(
                                        hostState = snackbarHostState,
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .padding(
                                                bottom = 14.dp,
                                                start = ScreenBorderMargin,
                                                end = ScreenBorderMargin,
                                            ),
                                    )
                                }

                                if (showMainShellBars && !useNavigationRail) {
                                    SmartStudentBottomBar(
                                        activeTab = state.activeTab,
                                        onSelectTab = viewModel::selectMainTab,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

private fun isDeviceOffline(context: Context): Boolean {
    return try {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager ?: return false
        val network = cm.activeNetwork ?: return true
        val caps = cm.getNetworkCapabilities(network) ?: return true
        !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    } catch (_: Throwable) {
        false
    }
}
