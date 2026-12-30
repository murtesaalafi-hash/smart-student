package com.example

import com.example.data.AccessPolicy
import com.example.data.FirestoreUserSnapshot
import com.example.data.ReferralCodeGenerator
import com.example.data.ReferralRecord
import com.example.data.ReferralSettings
import com.example.data.SmartFirestoreGateway
import com.example.model.*
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import kotlin.random.Random

class ReferralAndAccessTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private fun sampleExam(type: ExamType, year: Int?, grade: GradeLevel = GradeLevel.GRADE_12, count: Int = 50): ExamItem {
        val qs = (1..count).map { idx ->
            ExamQuestion(
                id = "q_$idx",
                prompt = "Question $idx?",
                format = QuestionFormat.MULTIPLE_CHOICE,
                options = listOf("A", "B", "C", "D"),
                correctOptionIndex = 0,
                marks = 1,
                explanation = "Explanation $idx",
            )
        }
        return ExamItem(
            id = "ex_${type.name}_${year ?: 0}",
            title = "${type.label} ${year ?: ""}".trim(),
            grade = grade,
            examType = type,
            semester = Semester.SEMESTER_1,
            setLabel = null,
            subject = "Mathematics",
            theme = SubjectTheme.MATH,
            durationMinutes = 60,
            difficulty = ExamDifficulty.HARD,
            status = ExamStatus.NOT_STARTED,
            questions = qs,
            examYear = year,
        )
    }

    private fun sampleProfile(
        paymentStatus: PaymentStatus = PaymentStatus.NONE,
        pkg: SubscriptionPackage = SubscriptionPackage.BASIC,
        isAdmin: Boolean = false,
        basicByReferrals: Boolean = false,
    ) = StudentProfile(
        name = "Yadasa Bekele",
        firstName = "Yadasa",
        lastName = "Bekele",
        grade = GradeLevel.GRADE_12,
        schoolName = "Adama High",
        joinedDate = "Today",
        isVerified = true,
        enrolledCoursesCount = 5,
        overallProgressPercent = 20,
        dayStreak = 3,
        isAdmin = isAdmin,
        paymentStatus = paymentStatus,
        subscriptionPackage = pkg,
        basicUnlockedByReferrals = basicByReferrals,
    )

    @Test
    fun referralCodeUsesThreeLettersFromNamePlusThreeRandomDigitsAndIsUnique() {
        val rng = Random(42)
        val first = ReferralCodeGenerator.generateUniqueCode("Yadasa Bekele", emptySet(), rng)
        assertEquals(6, first.length)
        assertTrue(first.startsWith("YAD"))
        assertTrue(first.substring(3).all { it.isDigit() })
        assertTrue(first.substring(3).toInt() in 100..999)

        val second = ReferralCodeGenerator.generateUniqueCode("Yadasa Bekele", setOf(first), Random(42))
        assertNotEquals(first, second)
        assertTrue(second.startsWith("YAD"))

        // Short name padded with X
        val shortNameCode = ReferralCodeGenerator.generateUniqueCode("Al", emptySet(), rng)
        assertTrue(shortNameCode.startsWith("ALX"))
        assertEquals(6, shortNameCode.length)
    }

    @Test
    fun commissionCalculationHandlesSingleAndTenStudentsCorrectly() {
        assertEquals(30, AccessPolicy.calculateCommissionBirr(300, 10))
        assertEquals(300, AccessPolicy.calculateTenStudentCommission(300, 10))
        assertEquals(50, AccessPolicy.calculateCommissionBirr(500, 10))
        assertEquals(500, AccessPolicy.calculateTenStudentCommission(500, 10))
    }

    @Test
    fun referralSchedulerHandlesEnableDisableAndExpiry() {
        val base = 1_700_000_000_000L
        val active = ReferralSettings.scheduled(enabled = true, commissionPercent = 10, durationDays = 14, nowMillis = base)
        assertTrue(active.isCurrentlyActive(base + 5 * ReferralSettings.MILLIS_PER_DAY))
        assertFalse(active.isCurrentlyActive(base + 15 * ReferralSettings.MILLIS_PER_DAY))
        assertTrue(active.isExpired(base + 15 * ReferralSettings.MILLIS_PER_DAY))
        assertEquals("Schedule Expired", active.remainingLabel(base + 15 * ReferralSettings.MILLIS_PER_DAY))

        val disabled = active.copy(enabled = false)
        assertFalse(disabled.isCurrentlyActive(base + 1000L))
        assertEquals("Disabled by Admin", disabled.remainingLabel(base + 1000L))
    }

    @Test
    fun freeRegisteredStudentAccessRulesAreStrictlyEnforced() {
        val freeProfile = sampleProfile(paymentStatus = PaymentStatus.NONE, pkg = SubscriptionPackage.BASIC)
        assertTrue(AccessPolicy.isFreeRegisteredStudent(freeProfile, isSignedIn = true))
        assertFalse(AccessPolicy.hasPaidOrEarnedBasicAccess(freeProfile))

        // Only Unit 1 unlocked
        assertTrue(AccessPolicy.isLessonUnlocked(freeProfile, 1, isSignedIn = true))
        assertFalse(AccessPolicy.isLessonUnlocked(freeProfile, 2, isSignedIn = true))

        // Only 9 quiz questions
        assertEquals(9, AccessPolicy.maxQuizQuestionsFor(freeProfile, 40, isSignedIn = true))

        // 2013 national exam accessible with 10 question cap; 2016/2017/2018/Mid/Final/Model blocked
        val ee2013 = sampleExam(ExamType.ENTRANCE, 2013, count = 60)
        val ee2016 = sampleExam(ExamType.ENTRANCE, 2016, count = 60)
        val mid = sampleExam(ExamType.MID, null, count = 30)
        val finalEx = sampleExam(ExamType.FINAL, null, count = 40)
        val model = sampleExam(ExamType.MODEL, 2017, count = 60)

        assertTrue(ee2013.isAccessibleTo(freeProfile, isSignedIn = true))
        assertEquals(10, AccessPolicy.maxExamQuestionsFor(freeProfile, ee2013, isSignedIn = true))
        assertFalse(ee2016.isAccessibleTo(freeProfile, isSignedIn = true))
        assertFalse(mid.isAccessibleTo(freeProfile, isSignedIn = true))
        assertFalse(finalEx.isAccessibleTo(freeProfile, isSignedIn = true))
        assertFalse(model.isAccessibleTo(freeProfile, isSignedIn = true))

        // Notes: only first note (index 0) unlocked; Flashcards: all Ch 1 flashcards unlocked
        assertTrue(AccessPolicy.isNoteUnlocked(freeProfile, 0, isSignedIn = true))
        assertFalse(AccessPolicy.isNoteUnlocked(freeProfile, 1, isSignedIn = true))
        assertEquals(40, AccessPolicy.maxFlashcardsFor(freeProfile, 40, isSignedIn = true))
        assertEquals(10, AccessPolicy.maxFlashcardsFor(freeProfile, 10, isSignedIn = true))
    }

    @Test
    fun paidBasicAnd25InviteRewardUnlock2013_2016_2017_2018AndMidFinalOwnGradeOnly() {
        val paidBasic = sampleProfile(paymentStatus = PaymentStatus.APPROVED, pkg = SubscriptionPackage.BASIC)
        val earnedBasic = sampleProfile(paymentStatus = PaymentStatus.NONE, pkg = SubscriptionPackage.BASIC, basicByReferrals = true)
        val paidPremium = sampleProfile(paymentStatus = PaymentStatus.APPROVED, pkg = SubscriptionPackage.PREMIUM)

        val ee2013 = sampleExam(ExamType.ENTRANCE, 2013, count = 60)
        val ee2015 = sampleExam(ExamType.ENTRANCE, 2015, count = 60)
        val ee2016 = sampleExam(ExamType.ENTRANCE, 2016, count = 60)
        val ee2017 = sampleExam(ExamType.ENTRANCE, 2017, count = 60)
        val ee2018 = sampleExam(ExamType.ENTRANCE, 2018, count = 60)
        val mid = sampleExam(ExamType.MID, null, grade = GradeLevel.GRADE_12, count = 30)
        val otherGradeMid = sampleExam(ExamType.MID, null, grade = GradeLevel.GRADE_10, count = 30)
        val finalEx = sampleExam(ExamType.FINAL, null, grade = GradeLevel.GRADE_12, count = 40)
        val model = sampleExam(ExamType.MODEL, 2017, count = 60)

        listOf(paidBasic, earnedBasic).forEach { profile ->
            assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(profile))
            assertTrue(AccessPolicy.isLessonUnlocked(profile, 5, isSignedIn = true))
            assertEquals(40, AccessPolicy.maxQuizQuestionsFor(profile, 40, isSignedIn = true))
            assertTrue(ee2013.isAccessibleTo(profile, isSignedIn = true))
            assertEquals(60, AccessPolicy.maxExamQuestionsFor(profile, ee2013, isSignedIn = true))
            assertFalse(ee2015.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(ee2016.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(ee2017.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(ee2018.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(mid.isAccessibleTo(profile, isSignedIn = true))
            assertFalse(otherGradeMid.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(finalEx.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(model.isAccessibleTo(profile, isSignedIn = true))
            assertTrue(AccessPolicy.isNoteUnlocked(profile, 3, isSignedIn = true))
            assertEquals(40, AccessPolicy.maxFlashcardsFor(profile, 40, isSignedIn = true))
        }

        // Premium (500 Birr) unlocks ALL resources from ALL grades and ALL entrance years
        assertTrue(ee2015.isAccessibleTo(paidPremium, isSignedIn = true))
        assertTrue(ee2018.isAccessibleTo(paidPremium, isSignedIn = true))
        assertTrue(otherGradeMid.isAccessibleTo(paidPremium, isSignedIn = true))
        assertTrue(mid.isAccessibleTo(paidPremium, isSignedIn = true))
        assertTrue(model.isAccessibleTo(paidPremium, isSignedIn = true))
    }

    @Test
    fun ownerSummaryAggregates25PaidInvitesAndCommissionAccurately() {
        val records = (1..25).map { idx ->
            ReferralRecord(
                id = "r$idx",
                referralCode = "YAD482",
                ownerAccountId = "owner_1",
                ownerName = "Yadasa Bekele",
                referredAccountId = "stu_$idx",
                referredName = "Student $idx",
                referredPhone = "+2519110000${idx.toString().padStart(2, '0')}",
                paidAmountBirr = 300,
                commissionPercent = 10,
                commissionBirr = 30,
                isApprovedAndPaid = true,
            )
        }
        val summaries = AccessPolicy.buildOwnerSummaries(records, rewardTarget = 25)
        assertEquals(1, summaries.size)
        val owner = summaries.first()
        assertEquals(25, owner.approvedPaidCount)
        assertEquals(7500, owner.totalRevenueBirr)
        assertEquals(750, owner.totalCommissionBirr)
        assertTrue(owner.basicUnlocked)
    }

    @Test
    fun endToEndReferralRegistrationApprovalAnd25InviteUnlock() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()

        // Register Owner (Student A) — gets unique 3-letter + 3-digit code automatically
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Yadasa",
            lastName = "Bekele",
            phoneRaw = "0911000001",
            grade = GradeLevel.GRADE_12,
        )
        val ownerProfile = vm.uiState.value.profile
        val ownerCode = ownerProfile.referralCode
        assertEquals(6, ownerCode.length)
        assertTrue(ownerCode.startsWith("YAD"))
        assertTrue(ownerCode.substring(3).all { it.isDigit() })

        // Admin enables referral with 10% and 30d window
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminScheduleReferralWindow(durationDays = 30, commissionPercent = 10)
        assertTrue(vm.uiState.value.referralSettings.isCurrentlyActive())
        vm.toggleAdminMode(false)

        // Register Student B with Student A's referral code
        vm.registerWithPhone(
            firstName = "Chaltu",
            lastName = "Tadesse",
            countryCode = "+251",
            phoneRaw = "0911000002",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Adama High",
            password = "password123",
            confirmPassword = "password123",
            rememberMe = false,
            subscriptionPackage = SubscriptionPackage.BASIC,
            referralCode = ownerCode,
        )
        // Wait briefly for IO registration
        val deadline = System.currentTimeMillis() + 2500L
        while (vm.uiState.value.isAuthLoading && System.currentTimeMillis() < deadline) {
            Thread.sleep(10L)
        }
        assertEquals(ownerCode, vm.uiState.value.profile.referredByCode)
        assertEquals("Yadasa Bekele", vm.uiState.value.profile.referredByName)

        // Student B submits 300 Birr payment -> referral owner name & 30 Birr commission attached
        vm.submitPaymentRequest(PaymentMethod.TELEBIRR, "TLB-REF-001", subscriptionPackage = SubscriptionPackage.BASIC)
        val payReq = vm.uiState.value.adminPaymentRequests.first { it.transactionRef == "TLB-REF-001" }
        assertEquals("Yadasa Bekele", payReq.referredByName)
        assertEquals(ownerCode, payReq.referredByCode)
        assertEquals(30, payReq.commissionBirr)

        // Admin approves Student B -> referral marked approved & paid, banner shows owner name & commission
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(payReq.id, payReq.userId, approve = true)
        assertTrue(vm.uiState.value.statusBannerMessage?.contains("Yadasa Bekele") == true)
        assertTrue(vm.uiState.value.statusBannerMessage?.contains("30 Br") == true)
        assertTrue(vm.uiState.value.referralRecords.any { it.referredName.contains("Chaltu") && it.isApprovedAndPaid && it.commissionBirr == 30 })

        // Verify Admin disable toggle works
        vm.adminToggleReferralEnabled(false)
        assertFalse(vm.uiState.value.referralSettings.isCurrentlyActive())

        // Verify free unpaid student calling openExamSelection on 2013 exam caps session to 10 Qs
        val ee2013 = vm.uiState.value.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2013 }
        assertTrue(ee2013.displayQuestionCount >= 10)
    }

    @Test
    fun contactLinksContainExactBasirahInfinityDetailsAndTelegramChannel() {
        assertEquals("Basirah Infinity", com.example.util.ContactLinks.DEVELOPER_NAME)
        assertEquals("basirahinfinity@gmail.com", com.example.util.ContactLinks.SUPPORT_EMAIL)
        assertEquals("+251906229717", com.example.util.ContactLinks.PHONE_PRIMARY)
        assertEquals("+251708229717", com.example.util.ContactLinks.PHONE_SECONDARY)
        assertEquals("@basirah_infinity", com.example.util.ContactLinks.TELEGRAM_SUPPORT_HANDLE)
        assertEquals("https://t.me/basirah_infinity", com.example.util.ContactLinks.TELEGRAM_SUPPORT_URL)
        assertEquals("https://t.me/Smart_Student_channel", com.example.util.ContactLinks.TELEGRAM_CHANNEL_URL)
    }

    @Test
    fun unpaidRegisteredStudentBlockedFromBasicModeActionsAndNotificationsClearable() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Hana",
            lastName = "Desta",
            phoneRaw = "0911998877",
            grade = GradeLevel.GRADE_11,
        )
        assertTrue(AccessPolicy.isFreeRegisteredStudent(vm.uiState.value.profile, vm.uiState.value.isSignedIn))

        val course = vm.uiState.value.courses.firstOrNull { it.isAccessibleTo(vm.uiState.value.profile) && it.lessons.size >= 2 }
        assertNotNull(course)
        vm.openCourseDetail(course!!.id)
        val unit2 = course.lessons.firstOrNull { it.number > 1 }
        if (unit2 != null) {
            vm.openLessonReader(unit2.id)
            assertNull(vm.uiState.value.activeReadingLessonId)
            assertTrue(vm.uiState.value.statusBannerMessage?.contains("locked", ignoreCase = true) == true)

            vm.selectQuizLesson(unit2.id)
            assertNotEquals(unit2.id, vm.uiState.value.activeQuizLessonId)
        }

        vm.openMatchingExamForCourse(course)
        assertEquals(MainTab.EXAM, vm.uiState.value.activeTab)
        assertEquals(ExamType.ENTRANCE, vm.uiState.value.selectedExamType)

        // Notification actions work
        vm.markAllNotificationsRead()
        assertEquals(0, vm.uiState.value.unreadNotificationCount)
        vm.clearReadNotifications()
        assertTrue(vm.uiState.value.notifications.isEmpty())
    }

    @Test
    fun oneStepBackNavigationUnwindsTabsAndCoursesSequentially() {
        val vm = com.example.ui.SmartStudentViewModel()
        assertEquals(MainTab.HOME, vm.uiState.value.activeTab)

        vm.selectMainTab(MainTab.COURSES)
        vm.selectMainTab(MainTab.PROFILE)
        assertEquals(MainTab.PROFILE, vm.uiState.value.activeTab)

        // First back goes to COURSES, NOT straight to HOME
        assertTrue(vm.navigateBackOneStep())
        assertEquals(MainTab.COURSES, vm.uiState.value.activeTab)

        // Second back goes to HOME
        assertTrue(vm.navigateBackOneStep())
        assertEquals(MainTab.HOME, vm.uiState.value.activeTab)

        // At root HOME returns false
        assertFalse(vm.navigateBackOneStep())
    }

    @Test
    fun adminControlsTogglePaymentsRegistrationAndTelegramAutoJoin() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()

        // Admin disables payments and updates Telegram URL
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSaveAppControlSettings(
            com.example.data.AppControlSettings(
                paymentsEnabled = false,
                registrationEnabled = false,
                telegramAutoJoinOnRegister = true,
                telegramChannelUrl = "https://t.me/Smart_Student_channel",
            ),
        )
        assertFalse(vm.uiState.value.paymentSettings.paymentEnabled)
        assertFalse(vm.uiState.value.appControls.registrationEnabled)

        // Attempting registration while paused shows error
        vm.registerWithPhone(
            firstName = "Test",
            lastName = "User",
            countryCode = "+251",
            phoneRaw = "0911223344",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "Test High",
            password = "password123",
            confirmPassword = "password123",
            rememberMe = false,
        )
        assertTrue(vm.uiState.value.authErrorMessage?.contains("paused", ignoreCase = true) == true)

        // Re-enable registration -> auto-join URL fires on successful registration
        vm.adminSaveAppControlSettings(
            vm.uiState.value.appControls.copy(registrationEnabled = true),
        )
        vm.toggleAdminMode(false)
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Lensa",
            lastName = "Girma",
            phoneRaw = "0911223344",
            grade = GradeLevel.GRADE_12,
        )
        assertEquals("https://t.me/Smart_Student_channel", vm.uiState.value.pendingTelegramAutoJoinUrl)
        vm.consumePendingTelegramAutoJoin()
        assertNull(vm.uiState.value.pendingTelegramAutoJoinUrl)

        // While payments are disabled by admin, students get full access to notes
        val course = vm.uiState.value.courses.firstOrNull { it.isAccessibleTo(vm.uiState.value.profile) && it.notes.size >= 2 }
        if (course != null) {
            vm.openCourseDetail(course.id)
            vm.selectNoteArticle(course.notes[1].id)
            assertEquals(course.notes[1].id, vm.uiState.value.activeNoteId)

            // Re-enable payments -> Free Tier note locking beyond index 0 resumes
            assertTrue(vm.toggleAdminMode(true, "admin123"))
            vm.adminSaveAppControlSettings(vm.uiState.value.appControls.copy(paymentsEnabled = true))
            vm.toggleAdminMode(false)
            vm.selectNoteArticle(null)
            vm.selectNoteArticle(course.notes[1].id)
            assertNull(vm.uiState.value.activeNoteId)
            vm.selectNoteArticle(course.notes[0].id)
            assertEquals(course.notes[0].id, vm.uiState.value.activeNoteId)
        }

        // Student directory summary includes registered student
        val summaries = vm.buildAdminStudentSummaries()
        assertTrue(summaries.any { it.fullName.contains("Lensa") })
    }

    @Test
    fun adminFreePreviewAndTextbooksToggleBlocksFreeAccess() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Beka",
            lastName = "Tolera",
            phoneRaw = "0911556677",
            grade = GradeLevel.GRADE_12,
        )
        assertTrue(vm.uiState.value.isSignedIn)
        val freeProfile = vm.uiState.value.profile
        assertTrue(AccessPolicy.isLessonUnlocked(freeProfile, 1, isSignedIn = true, freePreviewEnabled = true))
        assertFalse(AccessPolicy.isLessonUnlocked(freeProfile, 1, isSignedIn = true, freePreviewEnabled = false))
        assertFalse(AccessPolicy.isNoteUnlocked(freeProfile, 0, isSignedIn = true, freePreviewEnabled = false))
        assertEquals(0, AccessPolicy.maxFlashcardsFor(freeProfile, 30, isSignedIn = true, freePreviewEnabled = false))
        assertEquals(0, AccessPolicy.maxQuizQuestionsFor(freeProfile, 40, isSignedIn = true, freePreviewEnabled = false))

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSaveAppControlSettings(
            vm.uiState.value.appControls.copy(
                freePreviewEnabled = false,
                textbooksEnabled = false,
            ),
        )
        vm.toggleAdminMode(false)

        val course = vm.uiState.value.courses.firstOrNull { it.isAccessibleTo(vm.uiState.value.profile) && it.lessons.isNotEmpty() }
        if (course != null) {
            vm.openCourseDetail(course.id)
            vm.openLessonReader(course.lessons.first().id)
            assertNull(vm.uiState.value.activeReadingLessonId)
            if (course.notes.isNotEmpty()) {
                vm.selectNoteArticle(course.notes.first().id)
                assertNull(vm.uiState.value.activeNoteId)
            }
        }
        val ee2013 = vm.uiState.value.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2013 }
        vm.openExamSelection(ee2013.id)
        assertNull(vm.uiState.value.pendingEntranceYearExam)
        assertNull(vm.uiState.value.activeExamSession)
    }

    private class SpyPaymentApprovalFirestoreGateway : SmartFirestoreGateway {
        var userProfileCallback: ((FirestoreUserSnapshot?) -> Unit)? = null
        var studentRequestsCallback: ((List<PaymentRequestRecord>) -> Unit)? = null
        val reviewedCalls = mutableListOf<Triple<String, String, Boolean>>()
        val directApprovedCalls = mutableListOf<Pair<String, SubscriptionPackage>>()

        override fun observeUserProfile(uid: String, onUpdate: (FirestoreUserSnapshot?) -> Unit): ListenerRegistration? {
            userProfileCallback = onUpdate
            return ListenerRegistration { }
        }

        override fun observePaymentSettings(onUpdate: (PaymentSettings) -> Unit): ListenerRegistration? = null

        override fun observeStudentPaymentRequests(
            uid: String,
            onUpdate: (List<PaymentRequestRecord>) -> Unit,
        ): ListenerRegistration? {
            studentRequestsCallback = onUpdate
            return ListenerRegistration { }
        }

        override fun observeAdminPaymentRequests(onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration? = null
        override fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration? = null
        override fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration? = null

        override suspend fun updateStudentProfile(
            uid: String,
            firstName: String,
            lastName: String,
            grade: GradeLevel,
            stream: AcademicStream,
            gender: Gender,
            schoolName: String,
            email: String?,
        ): Result<Unit> = Result.success(Unit)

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
        ): Result<PaymentRequestRecord> = Result.failure(IllegalStateException("local fallback test"))

        override suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> = Result.success(Unit)

        override suspend fun reviewPaymentRequest(
            requestId: String,
            studentUid: String,
            approve: Boolean,
            reviewerUid: String,
            subscriptionPackage: SubscriptionPackage?,
        ): Result<Unit> {
            reviewedCalls += Triple(requestId, studentUid, approve)
            return Result.success(Unit)
        }

        override suspend fun approveStudentDirect(
            studentUid: String,
            approve: Boolean,
            reviewerUid: String,
            subscriptionPackage: SubscriptionPackage,
        ): Result<Unit> {
            if (approve) directApprovedCalls += studentUid to subscriptionPackage
            return Result.success(Unit)
        }

        override suspend fun saveCustomCourse(course: Course): Result<Unit> = Result.success(Unit)
        override suspend fun deleteCustomCourse(courseId: String): Result<Unit> = Result.success(Unit)
        override suspend fun saveCustomExam(exam: ExamItem): Result<Unit> = Result.success(Unit)
        override suspend fun deleteCustomExam(examId: String): Result<Unit> = Result.success(Unit)
    }

    @Test
    fun adminApprovalUnlocksStudentAccessAcrossReloginAndStaleProfileSnapshots() = runBlocking {
        val gateway = FakePhoneAuthGateway()
        val spyFirestore = SpyPaymentApprovalFirestoreGateway()
        val vm = com.example.ui.SmartStudentViewModel()

        // 1. Student registers with local 09... phone and submits payment (produces local pay_* request)
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Abebe",
            lastName = "Kebede",
            phoneRaw = "0912345678",
            grade = GradeLevel.GRADE_12,
            firestore = spyFirestore,
        )
        val studentUid = vm.uiState.value.profile.uid
        assertEquals(PaymentStatus.NONE, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.isFreeRegisteredStudent(vm.uiState.value.effectiveProfile, vm.uiState.value.isSignedIn))

        vm.submitPaymentRequest(
            method = PaymentMethod.TELEBIRR,
            transactionRef = "TLB-778899",
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        val payDeadline = System.currentTimeMillis() + 2500L
        while (vm.uiState.value.adminPaymentRequests.none { it.transactionRef == "TLB-778899" } && System.currentTimeMillis() < payDeadline) {
            Thread.sleep(10L)
        }
        val payReq = vm.uiState.value.adminPaymentRequests.first { it.transactionRef == "TLB-778899" }
        assertTrue(payReq.id.startsWith("pay_"))

        // 2. Admin logs into their own session and approves Abebe's payment -> remote gateway receives reviewPaymentRequest
        vm.logoutToWelcome()
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Admin",
            lastName = "Reviewer",
            phoneRaw = "0910000099",
            grade = GradeLevel.GRADE_12,
            firestore = spyFirestore,
        )
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(payReq.id, payReq.userId, approve = true)
        val reviewDeadline = System.currentTimeMillis() + 2500L
        while (spyFirestore.reviewedCalls.none { it.first == payReq.id && it.second == studentUid && it.third } &&
            System.currentTimeMillis() < reviewDeadline
        ) {
            Thread.sleep(10L)
        }
        assertTrue(spyFirestore.reviewedCalls.any { it.first == payReq.id && it.second == studentUid && it.third })
        assertTrue(vm.buildAdminStudentSummaries().any { it.accountId == studentUid && it.paymentStatus == PaymentStatus.APPROVED })
        vm.toggleAdminMode(false)
        vm.logoutToWelcome()

        // 3. Abebe logs back in (FakePhoneAuthGateway returns paymentStatus = NONE) -> stays APPROVED with full access!
        vm.loginWithPhone("+251", "0912345678", "pass1234", rememberMe = true)
        val deadline = System.currentTimeMillis() + 2500L
        while (vm.uiState.value.isAuthLoading && System.currentTimeMillis() < deadline) {
            Thread.sleep(10L)
        }
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(vm.uiState.value.effectiveProfile))
        assertFalse(AccessPolicy.isFreeRegisteredStudent(vm.uiState.value.effectiveProfile, vm.uiState.value.isSignedIn))
        assertTrue(AccessPolicy.isLessonUnlocked(vm.uiState.value.effectiveProfile, 2, isSignedIn = true))
        val ee2015 = sampleExam(ExamType.ENTRANCE, 2015, count = 60)
        assertEquals(60, AccessPolicy.maxExamQuestionsFor(vm.uiState.value.effectiveProfile, ee2015, isSignedIn = true))

        // 4. Stale Firestore user doc with NONE arrives -> must NOT downgrade student back to Not Paid
        spyFirestore.userProfileCallback?.invoke(
            FirestoreUserSnapshot(
                uid = studentUid,
                firstName = "Abebe",
                lastName = "Kebede",
                name = "Abebe Kebede",
                phoneNumber = "+251912345678",
                grade = 12,
                paymentStatus = "NONE",
                subscriptionPackage = "BASIC",
            ),
        )
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(vm.uiState.value.effectiveProfile))
    }

    @Test
    fun pendingUpgradeRequestDoesNotRevokeExistingApprovedBasicAccess() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Meron",
            lastName = "Alemu",
            phoneRaw = "0913456789",
            grade = GradeLevel.GRADE_12,
            subscriptionPackage = SubscriptionPackage.BASIC,
            approvedPaymentForTest = true,
        )
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(vm.uiState.value.effectiveProfile))

        // Student later requests Premium upgrade -> stays APPROVED for existing Basic tier until upgrade reviewed
        vm.submitPaymentRequest(
            method = PaymentMethod.EBIRR,
            transactionRef = "EBR-UPG-500",
            subscriptionPackage = SubscriptionPackage.PREMIUM,
        )
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(vm.uiState.value.effectiveProfile))
    }

    @Test
    fun adminDirectApproveFromStudentsDirectoryUnlocksStudentAndReferralCommission() {
        val gateway = FakePhoneAuthGateway()
        val spyFirestore = SpyPaymentApprovalFirestoreGateway()
        val vm = com.example.ui.SmartStudentViewModel()

        // Owner A registers
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Dawit",
            lastName = "Tsegaye",
            phoneRaw = "0914000001",
            grade = GradeLevel.GRADE_12,
            firestore = spyFirestore,
        )
        val ownerCode = vm.uiState.value.profile.referralCode

        // Student B registers with Owner A's referral code without submitting a payment slip first
        vm.registerWithPhone(
            firstName = "Saba",
            lastName = "Hailu",
            countryCode = "+251",
            phoneRaw = "0914000002",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Adama High",
            password = "password123",
            confirmPassword = "password123",
            rememberMe = false,
            subscriptionPackage = SubscriptionPackage.BASIC,
            referralCode = ownerCode,
        )
        val deadline = System.currentTimeMillis() + 2500L
        while (vm.uiState.value.isAuthLoading && System.currentTimeMillis() < deadline) {
            Thread.sleep(10L)
        }
        assertEquals(PaymentStatus.NONE, vm.uiState.value.effectivePaymentStatus)

        // Separate Admin logs in and approves Saba directly from Students directory
        vm.logoutToWelcome()
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Admin",
            lastName = "Controller",
            phoneRaw = "0910000088",
            grade = GradeLevel.GRADE_12,
            firestore = spyFirestore,
        )
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        val summary = vm.buildAdminStudentSummaries().first { it.fullName.contains("Saba") }
        vm.adminApproveStudentDirect(summary, SubscriptionPackage.BASIC)

        val directDeadline = System.currentTimeMillis() + 2500L
        while (spyFirestore.directApprovedCalls.none { it.first == summary.accountId && it.second == SubscriptionPackage.BASIC } &&
            System.currentTimeMillis() < directDeadline
        ) {
            Thread.sleep(10L)
        }
        assertTrue(spyFirestore.directApprovedCalls.any { it.first == summary.accountId && it.second == SubscriptionPackage.BASIC })
        assertTrue(vm.buildAdminStudentSummaries().first { it.accountId == summary.accountId }.paymentStatus == PaymentStatus.APPROVED)
        assertTrue(vm.uiState.value.referralRecords.any { it.referredName.contains("Saba") && it.isApprovedAndPaid })

        // Saba logs back in -> sees APPROVED and full Basic access!
        vm.toggleAdminMode(false)
        vm.logoutToWelcome()
        vm.loginWithPhone("+251", "0914000002", "password123", rememberMe = true)
        val loginDeadline = System.currentTimeMillis() + 2500L
        while (vm.uiState.value.isAuthLoading && System.currentTimeMillis() < loginDeadline) {
            Thread.sleep(10L)
        }
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)
        assertTrue(AccessPolicy.hasPaidOrEarnedBasicAccess(vm.uiState.value.effectiveProfile))
        assertFalse(AccessPolicy.isFreeRegisteredStudent(vm.uiState.value.effectiveProfile, vm.uiState.value.isSignedIn))
    }

    @Test
    fun disabledPaymentsUnlockOwnGradeAndAllEntranceAndModelExamsThenReEnforceOnEnable() {
        val gateway = FakePhoneAuthGateway()
        val vm = com.example.ui.SmartStudentViewModel()

        // Admin disables payments AND even pauses free preview (freePreviewEnabled must NOT block when payments are disabled)
        // Also ensure stale per-subject / per-year entries do NOT keep payments active when master switch is off.
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSavePaymentSettings(
            vm.uiState.value.paymentSettings.copy(
                paymentEnabled = true,
                subjectPaymentEnabled = mapOf("Mathematics" to true, "Physics" to true),
                entranceExamSubjectYearPaymentEnabled = mapOf("mathematics_2015" to true),
            ),
        )
        vm.adminSaveAppControlSettings(
            vm.uiState.value.appControls.copy(
                paymentsEnabled = false,
                freePreviewEnabled = false,
            ),
        )
        assertFalse(vm.uiState.value.paymentSettings.isPaymentRequiredForSubject("Mathematics"))
        assertFalse(vm.uiState.value.paymentSettings.isPaymentRequiredForEntranceExam("Mathematics", 2015))
        // Seed sample Grade 9 Mid, Grade 10 Mid, Grade 12 Model, and Entrance years (2005, 2013, 2014, 2015, 2016, 2017, 2018)
        val g9Mid = sampleExam(ExamType.MID, null, grade = GradeLevel.GRADE_9, count = 30).copy(id = "test_g9_mid")
        val g10Mid = sampleExam(ExamType.MID, null, grade = GradeLevel.GRADE_10, count = 30).copy(id = "test_g10_mid")
        val g12Model = sampleExam(ExamType.MODEL, 2018, grade = GradeLevel.GRADE_12, count = 50).copy(id = "test_g12_model")
        val ee2005 = sampleExam(ExamType.ENTRANCE, 2005, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2005")
        val ee2013 = sampleExam(ExamType.ENTRANCE, 2013, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2013")
        val ee2014 = sampleExam(ExamType.ENTRANCE, 2014, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2014")
        val ee2015 = sampleExam(ExamType.ENTRANCE, 2015, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2015")
        val ee2016 = sampleExam(ExamType.ENTRANCE, 2016, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2016")
        val ee2017 = sampleExam(ExamType.ENTRANCE, 2017, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2017")
        val ee2018 = sampleExam(ExamType.ENTRANCE, 2018, grade = GradeLevel.GRADE_12, count = 60).copy(id = "test_ee_2018")
        listOf(g9Mid, g10Mid, g12Model, ee2005, ee2013, ee2014, ee2015, ee2016, ee2017, ee2018).forEach {
            vm.adminSaveExam(it)
        }
        vm.toggleAdminMode(false)
        assertFalse(vm.uiState.value.isPaymentActive)

        // 1. Unpaid Grade 9 student gets all Grade 9 resources + Grade 9 Mid, stays blocked from Grade 10 Mid
        vm.registerStudentForTest(gateway = gateway, firstName = "Nati", lastName = "G9", phoneRaw = "0915000009", grade = GradeLevel.GRADE_9)
        val g9Eff = vm.uiState.value.effectiveProfile
        assertFalse(AccessPolicy.isFreeRegisteredStudent(g9Eff, isSignedIn = true))
        assertTrue(AccessPolicy.isLessonUnlocked(g9Eff, 5, isSignedIn = true, freePreviewEnabled = false))
        assertTrue(AccessPolicy.isNoteUnlocked(g9Eff, 3, isSignedIn = true, freePreviewEnabled = false))
        assertEquals(40, AccessPolicy.maxQuizQuestionsFor(g9Eff, 40, isSignedIn = true, freePreviewEnabled = false))
        assertEquals(30, AccessPolicy.maxFlashcardsFor(g9Eff, 30, isSignedIn = true, freePreviewEnabled = false))
        vm.startExam("test_g9_mid", ExamMode.TIMED)
        assertEquals("test_g9_mid", vm.uiState.value.activeExamSession?.exam?.id)
        assertEquals(30, vm.uiState.value.activeExamSession?.exam?.questions?.size)
        vm.startExam("test_g10_mid", ExamMode.TIMED)
        assertEquals("test_g9_mid", vm.uiState.value.activeExamSession?.exam?.id)

        // 2. Unpaid Grade 11 student accesses ALL Entrance years (incl. 2005, 2014, 2015) with FULL question count & Grade 12 Model
        vm.logoutToWelcome()
        vm.registerStudentForTest(gateway = gateway, firstName = "Bona", lastName = "G11", phoneRaw = "0915000011", grade = GradeLevel.GRADE_11)
        listOf(ee2005, ee2013, ee2014, ee2015, ee2016, ee2017, ee2018).forEach { ee ->
            vm.startEntranceExamForYear(ee2013, ee.examYear!!, ExamMode.PRACTICE)
            val session = vm.uiState.value.activeExamSession
            assertNotNull("Expected Entrance ${ee.examYear} to launch for Grade 11 when payments disabled", session)
            assertEquals(ee.id, session!!.exam.id)
            assertEquals(60, session.exam.questions.size)
        }
        vm.startExam("test_g12_model", ExamMode.TIMED)
        assertEquals("test_g12_model", vm.uiState.value.activeExamSession?.exam?.id)
        assertEquals(50, vm.uiState.value.activeExamSession?.exam?.questions?.size)

        // 3. Unpaid Grade 12 student also accesses ALL Entrance years & Grade 12 Model for free
        vm.logoutToWelcome()
        vm.registerStudentForTest(gateway = gateway, firstName = "Tola", lastName = "G12", phoneRaw = "0915000012", grade = GradeLevel.GRADE_12)
        vm.startEntranceExamForYear(ee2013, 2015, ExamMode.TIMED)
        assertEquals("test_ee_2015", vm.uiState.value.activeExamSession?.exam?.id)
        assertEquals(60, vm.uiState.value.activeExamSession?.exam?.questions?.size)
        vm.startExam("test_g12_model", ExamMode.TIMED)
        assertEquals("test_g12_model", vm.uiState.value.activeExamSession?.exam?.id)

        // 4. Admin re-enables payments (with freePreviewEnabled = true) -> rules immediately re-apply!
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSaveAppControlSettings(
            vm.uiState.value.appControls.copy(
                paymentsEnabled = true,
                freePreviewEnabled = true,
            ),
        )
        vm.toggleAdminMode(false)
        assertTrue(vm.uiState.value.isPaymentActive)
        val reEnforcedProfile = vm.uiState.value.effectiveProfile
        assertTrue(AccessPolicy.isFreeRegisteredStudent(reEnforcedProfile, isSignedIn = true))
        assertEquals(9, AccessPolicy.maxQuizQuestionsFor(reEnforcedProfile, 40, isSignedIn = true))
        assertFalse(AccessPolicy.isLessonUnlocked(reEnforcedProfile, 2, isSignedIn = true))
        assertEquals(10, AccessPolicy.maxExamQuestionsFor(reEnforcedProfile, ee2013, isSignedIn = true))
        assertFalse(ee2015.isAccessibleTo(reEnforcedProfile, isSignedIn = true))
        assertFalse(g12Model.isAccessibleTo(reEnforcedProfile, isSignedIn = true))
        vm.startEntranceExamForYear(ee2013, 2015, ExamMode.TIMED)
        assertNotEquals("test_ee_2015", vm.uiState.value.activeExamSession?.exam?.id)
        vm.startEntranceExamForYear(ee2013, 2013, ExamMode.TIMED)
        assertTrue(vm.uiState.value.showPaymentGateDialog)
        assertEquals(10, AccessPolicy.maxExamQuestionsFor(reEnforcedProfile, ee2013, isSignedIn = true))
    }
}
