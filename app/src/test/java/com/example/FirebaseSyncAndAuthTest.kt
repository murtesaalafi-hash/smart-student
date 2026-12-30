package com.example

import com.example.ai.InMemoryAiIndexStore
import com.example.data.AppControlSettings
import com.example.data.AuthenticatedPhoneSession
import com.example.data.FirestoreAnnouncement
import com.example.data.FirestoreFailureKind
import com.example.data.FirestoreOpType
import com.example.data.FirestoreSyncException
import com.example.data.FirestoreUserProgressSnapshot
import com.example.data.FirestoreUserSnapshot
import com.example.data.InMemoryCourseStorage
import com.example.data.InMemoryCredentialStore
import com.example.data.PasswordResetChallengeResult
import com.example.data.PhoneAuthGateway
import com.example.data.ReferralRecord
import com.example.data.ReferralSettings
import com.example.data.SmartFirestoreGateway
import com.example.model.*
import com.example.ui.SmartStudentViewModel
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class FirebaseSyncAndAuthTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private class FakePhoneAuthGateway(
        var currentUid: String? = null,
        var currentEmail: String? = null,
        var adminClaim: Boolean = false,
        var nextLoginResult: Result<AuthenticatedPhoneSession>? = null,
    ) : PhoneAuthGateway {
        override fun currentFirebaseUid(): String? = currentUid
        override fun currentAuthEmail(): String? = currentEmail
        override suspend fun hasAdminClaim(forceRefresh: Boolean): Boolean = adminClaim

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
        ): Result<AuthenticatedPhoneSession> = Result.failure(UnsupportedOperationException())

        override suspend fun loginWithPhone(
            countryCode: String,
            phoneNumber: String,
            password: String,
        ): Result<AuthenticatedPhoneSession> {
            val res = nextLoginResult ?: Result.failure(IllegalStateException("No login result configured"))
            res.getOrNull()?.let { session ->
                currentUid = session.uid
                currentEmail = session.email.ifBlank { null }
                adminClaim = session.isAdmin
            }
            return res
        }

        override suspend fun requestPasswordReset(
            countryCode: String,
            phoneNumber: String,
        ): Result<PasswordResetChallengeResult> = Result.failure(UnsupportedOperationException())

        override suspend fun confirmPasswordReset(
            countryCode: String,
            phoneNumber: String,
            verificationCode: String,
            newPassword: String,
            confirmPassword: String,
        ): Result<AuthenticatedPhoneSession> = Result.failure(UnsupportedOperationException())

        override suspend fun signOut() {
            currentUid = null
            currentEmail = null
            adminClaim = false
        }
    }

    /**
     * In-memory Firebase-like gateway that keeps Admin and Student listener callbacks live,
     * simulates real-time propagation, tracks listener counts & removals, and supports fault injection.
     */
    private class FakeCloudFirestore(
        override val isRealFirebaseBackend: Boolean = true,
    ) : SmartFirestoreGateway {
        var nextWriteError: Throwable? = null
        var courseSaveCalls = 0
        var examSaveCalls = 0
        var paymentReviewCalls = 0
        var announcementSaveCalls = 0
        var studentUpdateCalls = 0
        var userProgressSaveCalls = 0
        var additionalKnowledgeSaveCalls = 0
        var additionalKnowledgeDeleteCalls = 0
        var adminUserListenerAttachCount = 0
        var adminUserListenerRemoveCount = 0
        var publicCourseListenerAttachCount = 0
        var publicCourseListenerRemoveCount = 0

        val coursesById = linkedMapOf<String, Course>()
        val examsById = linkedMapOf<String, ExamItem>()
        val announcementsById = linkedMapOf<String, FirestoreAnnouncement>()
        val usersById = linkedMapOf<String, FirestoreUserSnapshot>()
        val paymentRequestsById = linkedMapOf<String, PaymentRequestRecord>()
        val userProgressById = linkedMapOf<String, FirestoreUserProgressSnapshot>()
        val additionalKnowledgeById = linkedMapOf<String, AdditionalKnowledgeItem>()
        val examResultsById = linkedMapOf<String, ExamResultRecord>()

        private val userProfileListeners = mutableMapOf<String, MutableList<(FirestoreUserSnapshot?) -> Unit>>()
        private val adminUserListeners = mutableListOf<(List<FirestoreUserSnapshot>) -> Unit>()
        private val coursePublicListeners = mutableListOf<(List<Course>) -> Unit>()
        private val courseAdminListeners = mutableListOf<(List<Course>) -> Unit>()
        private val examListeners = mutableListOf<(List<ExamItem>) -> Unit>()
        private val announcementPublicListeners = mutableListOf<(List<FirestoreAnnouncement>) -> Unit>()
        private val announcementAdminListeners = mutableListOf<(List<FirestoreAnnouncement>) -> Unit>()
        private val studentPayListeners = mutableMapOf<String, MutableList<(List<PaymentRequestRecord>) -> Unit>>()
        private val adminPayListeners = mutableListOf<(List<PaymentRequestRecord>) -> Unit>()
        private val appControlsListeners = mutableListOf<(AppControlSettings) -> Unit>()
        private val paymentSettingsListeners = mutableListOf<(PaymentSettings) -> Unit>()
        private val referralSettingsListeners = mutableListOf<(ReferralSettings) -> Unit>()
        private val userProgressListeners = mutableMapOf<String, MutableList<(FirestoreUserProgressSnapshot?) -> Unit>>()
        private val additionalKnowledgeListeners = mutableListOf<(List<AdditionalKnowledgeItem>) -> Unit>()
        private val examResultListeners = mutableMapOf<String, MutableList<(List<ExamResultRecord>) -> Unit>>()

        private fun consumeWriteError(): Throwable? = nextWriteError?.also { nextWriteError = null }

        fun pushAdditionalKnowledge() {
            val all = synchronized(this) { additionalKnowledgeById.values.sortedByDescending { it.updatedAtMillis } }
            val listeners = synchronized(this) { additionalKnowledgeListeners.toList() }
            listeners.forEach { it(all) }
        }

        fun pushUserProgress(uid: String) {
            val snap = synchronized(this) { userProgressById[uid] }
            val listeners = synchronized(this) { userProgressListeners[uid]?.toList().orEmpty() }
            listeners.forEach { it(snap) }
        }

        fun pushCourses() {
            val all = coursesById.values.toList()
            val published = all.filter { it.isPublished && !it.isAdminPrivate }
            courseAdminListeners.forEach { it(all) }
            coursePublicListeners.forEach { it(published) }
        }

        fun pushExams() {
            val all = examsById.values.toList()
            examListeners.forEach { it(all) }
        }

        fun pushAnnouncements() {
            val all = announcementsById.values.sortedByDescending { it.updatedAtMillis }
            val active = all.filter { it.isActive }
            announcementAdminListeners.forEach { it(all) }
            announcementPublicListeners.forEach { it(active) }
        }

        fun pushUser(uid: String) {
            val doc = usersById[uid]
            userProfileListeners[uid]?.forEach { it(doc) }
            val all = usersById.values.toList()
            adminUserListeners.forEach { it(all) }
        }

        fun pushPaymentsFor(studentUid: String) {
            val all = paymentRequestsById.values.toList()
            val own = all.filter { it.userId == studentUid }
            studentPayListeners[studentUid]?.forEach { it(own) }
            adminPayListeners.forEach { it(all) }
        }

        override fun observeUserProfile(uid: String, onUpdate: (FirestoreUserSnapshot?) -> Unit): ListenerRegistration {
            val bucket = userProfileListeners.getOrPut(uid) { mutableListOf() }
            bucket += onUpdate
            if (usersById.containsKey(uid)) onUpdate(usersById[uid])
            return ListenerRegistration { bucket.remove(onUpdate) }
        }

        override fun observeAllUsersForAdmin(onUpdate: (List<FirestoreUserSnapshot>) -> Unit): ListenerRegistration {
            adminUserListenerAttachCount++
            adminUserListeners += onUpdate
            onUpdate(usersById.values.toList())
            return ListenerRegistration {
                adminUserListenerRemoveCount++
                adminUserListeners.remove(onUpdate)
            }
        }

        override fun observePaymentSettings(onUpdate: (PaymentSettings) -> Unit): ListenerRegistration {
            synchronized(this) { paymentSettingsListeners += onUpdate }
            return ListenerRegistration { synchronized(this) { paymentSettingsListeners.remove(onUpdate) } }
        }

        override fun observeAppControls(onUpdate: (AppControlSettings) -> Unit): ListenerRegistration {
            synchronized(this) { appControlsListeners += onUpdate }
            return ListenerRegistration { synchronized(this) { appControlsListeners.remove(onUpdate) } }
        }

        override fun observeReferralSettings(onUpdate: (ReferralSettings) -> Unit): ListenerRegistration {
            synchronized(this) { referralSettingsListeners += onUpdate }
            return ListenerRegistration { synchronized(this) { referralSettingsListeners.remove(onUpdate) } }
        }

        override fun observeAnnouncements(
            isAdmin: Boolean,
            onUpdate: (List<FirestoreAnnouncement>) -> Unit,
        ): ListenerRegistration {
            val list = if (isAdmin) announcementAdminListeners else announcementPublicListeners
            list += onUpdate
            val items = announcementsById.values.let { all ->
                if (isAdmin) all.toList() else all.filter { it.isActive }
            }
            onUpdate(items)
            return ListenerRegistration { list.remove(onUpdate) }
        }

        override fun observeStudentPaymentRequests(
            uid: String,
            onUpdate: (List<PaymentRequestRecord>) -> Unit,
        ): ListenerRegistration {
            val bucket = studentPayListeners.getOrPut(uid) { mutableListOf() }
            bucket += onUpdate
            onUpdate(paymentRequestsById.values.filter { it.userId == uid })
            return ListenerRegistration { bucket.remove(onUpdate) }
        }

        override fun observeAdminPaymentRequests(onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration {
            adminPayListeners += onUpdate
            onUpdate(paymentRequestsById.values.toList())
            return ListenerRegistration { adminPayListeners.remove(onUpdate) }
        }

        override fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration {
            publicCourseListenerAttachCount++
            coursePublicListeners += onUpdate
            onUpdate(coursesById.values.filter { it.isPublished && !it.isAdminPrivate })
            return ListenerRegistration {
                publicCourseListenerRemoveCount++
                coursePublicListeners.remove(onUpdate)
            }
        }

        override fun observeCustomCoursesForAdmin(onUpdate: (List<Course>) -> Unit): ListenerRegistration {
            courseAdminListeners += onUpdate
            onUpdate(coursesById.values.toList())
            return ListenerRegistration { courseAdminListeners.remove(onUpdate) }
        }

        override fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration {
            examListeners += onUpdate
            onUpdate(examsById.values.toList())
            return ListenerRegistration { examListeners.remove(onUpdate) }
        }

        override fun observeAdditionalKnowledge(
            onUpdate: (List<AdditionalKnowledgeItem>) -> Unit,
        ): ListenerRegistration {
            val initial = synchronized(this) {
                additionalKnowledgeListeners += onUpdate
                additionalKnowledgeById.values.sortedByDescending { it.updatedAtMillis }
            }
            onUpdate(initial)
            return ListenerRegistration {
                synchronized(this) { additionalKnowledgeListeners.remove(onUpdate) }
            }
        }

        override fun observeUserProgress(
            uid: String,
            onUpdate: (FirestoreUserProgressSnapshot?) -> Unit,
        ): ListenerRegistration {
            val initial = synchronized(this) {
                val bucket = userProgressListeners.getOrPut(uid) { mutableListOf() }
                bucket += onUpdate
                userProgressById[uid]
            }
            if (initial != null) onUpdate(initial)
            return ListenerRegistration {
                synchronized(this) { userProgressListeners[uid]?.remove(onUpdate) }
            }
        }

        override fun observeExamResults(
            uid: String,
            isAdmin: Boolean,
            onUpdate: (List<ExamResultRecord>) -> Unit,
        ): ListenerRegistration {
            val key = if (isAdmin) "__admin__" else uid
            val bucket = examResultListeners.getOrPut(key) { mutableListOf() }
            bucket += onUpdate
            onUpdate(examResultsById.values.toList())
            return ListenerRegistration { bucket.remove(onUpdate) }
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
            consumeWriteError()?.let { return Result.failure(it) }
            val existing = usersById[uid] ?: FirestoreUserSnapshot(uid = uid)
            usersById[uid] = existing.copy(
                firstName = firstName,
                lastName = lastName,
                name = "$firstName $lastName".trim(),
                grade = grade.number,
                stream = stream.name,
                gender = gender.name,
                schoolName = schoolName,
                email = email ?: existing.email,
            )
            pushUser(uid)
            return Result.success(Unit)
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
            studentUpdateCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            val existing = usersById[studentUid] ?: FirestoreUserSnapshot(uid = studentUid)
            usersById[studentUid] = existing.copy(
                firstName = firstName,
                lastName = lastName,
                name = "$firstName $lastName".trim(),
                grade = grade.number,
                stream = stream.name,
                gender = gender.name,
                schoolName = schoolName,
                email = email.ifBlank { existing.email },
                phoneNumber = phoneNumber.ifBlank { existing.phoneNumber },
                paymentStatus = paymentStatus?.name ?: existing.paymentStatus,
                subscriptionPackage = subscriptionPackage?.name ?: existing.subscriptionPackage,
                basicUnlockedByReferrals = basicUnlockedByReferrals ?: existing.basicUnlockedByReferrals,
            )
            pushUser(studentUid)
            return Result.success(Unit)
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
        ): Result<PaymentRequestRecord> {
            val rec = PaymentRequestRecord(
                id = "req_cloud_1",
                userId = uid,
                studentName = studentName,
                phoneNumber = phoneNumber,
                method = method,
                amountBirr = amountBirr,
                transactionRef = transactionRef,
                status = PaymentStatus.PENDING,
                createdAtMillis = System.currentTimeMillis(),
                subscriptionPackage = subscriptionPackage,
            )
            paymentRequestsById[rec.id] = rec
            pushPaymentsFor(uid)
            return Result.success(rec)
        }

        override suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            val listeners = synchronized(this) { paymentSettingsListeners.toList() }
            listeners.forEach { it(settings) }
            return Result.success(Unit)
        }

        override suspend fun saveAppControlSettings(settings: AppControlSettings): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            val listeners = synchronized(this) { appControlsListeners.toList() }
            listeners.forEach { it(settings) }
            return Result.success(Unit)
        }

        override suspend fun saveReferralSettings(settings: ReferralSettings): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            val listeners = synchronized(this) { referralSettingsListeners.toList() }
            listeners.forEach { it(settings) }
            return Result.success(Unit)
        }

        override suspend fun saveAnnouncement(announcement: FirestoreAnnouncement): Result<Unit> {
            announcementSaveCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            announcementsById[announcement.id] = announcement
            pushAnnouncements()
            return Result.success(Unit)
        }

        override suspend fun reviewPaymentRequest(
            requestId: String,
            studentUid: String,
            approve: Boolean,
            reviewerUid: String,
            subscriptionPackage: SubscriptionPackage?,
        ): Result<Unit> {
            paymentReviewCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            val newStatus = if (approve) PaymentStatus.APPROVED else PaymentStatus.REJECTED
            paymentRequestsById[requestId]?.let { old ->
                paymentRequestsById[requestId] = old.copy(status = newStatus)
            }
            val existingUser = usersById[studentUid] ?: FirestoreUserSnapshot(uid = studentUid)
            usersById[studentUid] = existingUser.copy(
                paymentStatus = newStatus.name,
                subscriptionPackage = subscriptionPackage?.name ?: existingUser.subscriptionPackage,
            )
            pushPaymentsFor(studentUid)
            pushUser(studentUid)
            return Result.success(Unit)
        }

        override suspend fun saveCustomCourse(course: Course): Result<Unit> {
            courseSaveCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            coursesById[course.id] = course.copy(updatedAtMillis = System.currentTimeMillis() + 1000L)
            pushCourses()
            return Result.success(Unit)
        }

        override suspend fun deleteCustomCourse(courseId: String): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            coursesById.remove(courseId)
            pushCourses()
            return Result.success(Unit)
        }

        override suspend fun saveCustomExam(exam: ExamItem): Result<Unit> {
            examSaveCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            examsById[exam.id] = exam
            pushExams()
            return Result.success(Unit)
        }

        override suspend fun deleteCustomExam(examId: String): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            examsById.remove(examId)
            pushExams()
            return Result.success(Unit)
        }

        override suspend fun saveUserProgress(snapshot: FirestoreUserProgressSnapshot): Result<Unit> {
            synchronized(this) {
                userProgressSaveCalls++
                consumeWriteError()?.let { return Result.failure(it) }
                userProgressById[snapshot.userId] = snapshot
            }
            pushUserProgress(snapshot.userId)
            return Result.success(Unit)
        }

        override suspend fun saveAdditionalKnowledge(item: AdditionalKnowledgeItem): Result<Unit> {
            additionalKnowledgeSaveCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            additionalKnowledgeById[item.id] = item
            pushAdditionalKnowledge()
            return Result.success(Unit)
        }

        override suspend fun deleteAdditionalKnowledge(itemId: String): Result<Unit> {
            additionalKnowledgeDeleteCalls++
            consumeWriteError()?.let { return Result.failure(it) }
            additionalKnowledgeById.remove(itemId)
            pushAdditionalKnowledge()
            return Result.success(Unit)
        }

        override suspend fun saveExamResult(userId: String, record: ExamResultRecord): Result<Unit> {
            consumeWriteError()?.let { return Result.failure(it) }
            examResultsById[record.id] = record
            examResultListeners[userId]?.forEach { it(examResultsById.values.toList()) }
            return Result.success(Unit)
        }
    }

    private fun adminSession() = AuthenticatedPhoneSession(
        uid = "adm_real_1",
        firstName = "Smart",
        lastName = "Admin",
        fullName = "Smart Admin",
        phoneNumber = "+251906229717",
        grade = GradeLevel.GRADE_12,
        stream = AcademicStream.NATURAL_SCIENCE,
        gender = Gender.MALE,
        schoolName = "Smart Student HQ",
        isAdmin = true,
        paymentStatus = PaymentStatus.APPROVED,
        subscriptionPackage = SubscriptionPackage.PREMIUM,
    )

    private fun studentSession(uid: String = "stu_real_1") = AuthenticatedPhoneSession(
        uid = uid,
        firstName = "Abebe",
        lastName = "Kebede",
        fullName = "Abebe Kebede",
        phoneNumber = "+251911223344",
        grade = GradeLevel.GRADE_12,
        stream = AcademicStream.NATURAL_SCIENCE,
        gender = Gender.MALE,
        schoolName = "Adama High",
        isAdmin = false,
        paymentStatus = PaymentStatus.NONE,
        subscriptionPackage = SubscriptionPackage.BASIC,
    )

    private suspend fun waitForAsync() {
        repeat(15) { delay(20) }
    }

    private fun createViewModel(
        storage: InMemoryCourseStorage = InMemoryCourseStorage(),
    ): SmartStudentViewModel = SmartStudentViewModel(
        initialCredentialStorage = InMemoryCredentialStore(),
    ).also { vm ->
        vm.attachAiInfrastructure(
            courseStorage = storage,
            indexStore = InMemoryAiIndexStore(),
        )
    }

    @Test
    fun workflow1to6_adminChangesSynchronizeToStudentDashboardAndProfile() = runBlocking {
        val cloud = FakeCloudFirestore()
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(
            uid = "adm_real_1",
            firstName = "Smart",
            lastName = "Admin",
            name = "Smart Admin",
            phoneNumber = "+251906229717",
            role = "admin",
            paymentStatus = "APPROVED",
            subscriptionPackage = "PREMIUM",
        )
        cloud.usersById["stu_real_1"] = FirestoreUserSnapshot(
            uid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Kebede",
            name = "Abebe Kebede",
            phoneNumber = "+251911223344",
            role = "student",
            paymentStatus = "PENDING",
            subscriptionPackage = "BASIC",
        )
        cloud.paymentRequestsById["req_cloud_1"] = PaymentRequestRecord(
            id = "req_cloud_1",
            userId = "stu_real_1",
            studentName = "Abebe Kebede",
            phoneNumber = "+251911223344",
            method = PaymentMethod.TELEBIRR,
            amountBirr = 500,
            transactionRef = "TXN-500",
            status = PaymentStatus.PENDING,
            createdAtMillis = 1000L,
            subscriptionPackage = SubscriptionPackage.PREMIUM,
        )

        val adminAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession()))
        val adminVm = createViewModel()
        adminVm.attachBackendInfrastructure(adminAuth, cloud)
        adminVm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()
        assertTrue(adminVm.uiState.value.isCloudAdminAuthorized)

        val studentAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(studentSession()))
        val studentVm = createViewModel()
        studentVm.attachBackendInfrastructure(studentAuth, cloud)
        studentVm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()
        assertFalse(studentVm.uiState.value.isCloudAdminAuthorized)

        // 1. Admin Login -> Edit Course -> Save -> Student Dashboard
        val targetCourse = adminVm.uiState.value.courses.first()
        val updatedCourse = targetCourse.copy(
            title = "Synced Math Masterclass",
            isPublished = true,
            isAdminPrivate = false,
            updatedAtMillis = System.currentTimeMillis() + 500L,
        )
        adminVm.adminSaveCourse(updatedCourse)
        waitForAsync()
        assertEquals(1, cloud.courseSaveCalls)
        assertNull(adminVm.uiState.value.lastCloudSyncError)
        val cloudCourse = cloud.coursesById[targetCourse.id]
        val studentCourse = studentVm.uiState.value.courses.first { it.id == targetCourse.id }
        assertEquals(
            "cloudTitle=${cloudCourse?.title}, cloudPub=${cloudCourse?.isPublished}, cloudPriv=${cloudCourse?.isAdminPrivate}, cloudTs=${cloudCourse?.updatedAtMillis}, studentTs=${studentCourse.updatedAtMillis}, pubAttach=${cloud.publicCourseListenerAttachCount}, pubRemove=${cloud.publicCourseListenerRemoveCount}",
            "Synced Math Masterclass",
            studentCourse.title,
        )

        // 2. Admin -> Publish Lesson -> Student Dashboard
        val newLesson = CourseLesson(
            id = "lesson_synced_1",
            number = 9,
            unitTitle = "Unit 9",
            title = "Synced Vector Lesson",
            subtitle = "Fresh cloud lesson",
            objectives = listOf("Point A"),
            durationMinutes = 15,
            isCompleted = false,
            isLocked = false,
            equationBadge = "v = (x, y)",
        )
        adminVm.adminSaveLesson(targetCourse.id, newLesson)
        waitForAsync()
        assertTrue(
            studentVm.uiState.value.courses.first { it.id == targetCourse.id }
                .lessons.any { it.id == "lesson_synced_1" },
        )

        // 3. Admin -> Create Exam -> Student Dashboard
        val newExam = ExamItem(
            id = "exam_synced_2017",
            title = "Synced Mock Exam 2017",
            grade = GradeLevel.GRADE_12,
            examType = ExamType.MODEL,
            semester = Semester.SEMESTER_1,
            setLabel = "Set A",
            subject = "Mathematics",
            theme = SubjectTheme.MATH,
            durationMinutes = 45,
            difficulty = ExamDifficulty.MEDIUM,
            status = ExamStatus.NOT_STARTED,
            questions = listOf(
                ExamQuestion(
                    id = "q_1",
                    prompt = "2 + 2 = ?",
                    format = QuestionFormat.MULTIPLE_CHOICE,
                    options = listOf("3", "4", "5", "6"),
                    correctOptionIndex = 1,
                    marks = 1,
                    explanation = "Basic addition.",
                ),
            ),
        )
        adminVm.adminSaveExam(newExam)
        waitForAsync()
        assertEquals(1, cloud.examSaveCalls)
        assertTrue(studentVm.uiState.value.exams.any { it.id == "exam_synced_2017" })

        // 4. Admin -> Approve Payment -> Student Payment Status
        adminVm.adminReviewPaymentRequest(
            requestId = "req_cloud_1",
            studentUid = "stu_real_1",
            approve = true,
        )
        waitForAsync()
        assertEquals(1, cloud.paymentReviewCalls)
        assertEquals(PaymentStatus.APPROVED, studentVm.uiState.value.profile.paymentStatus)
        assertEquals(SubscriptionPackage.PREMIUM, studentVm.uiState.value.profile.subscriptionPackage)

        // 5. Admin -> Update Announcement -> Student Dashboard
        adminVm.adminSaveAnnouncement(
            title = "Exam Schedule",
            message = "Mock exams open Friday 8:00 AM.",
            isActive = true,
            existingId = "ann_exam_1",
        )
        waitForAsync()
        assertEquals(1, cloud.announcementSaveCalls)
        assertEquals(
            "Mock exams open Friday 8:00 AM.",
            studentVm.uiState.value.appControls.maintenanceBannerMessage,
        )
        assertTrue(studentVm.uiState.value.cloudAnnouncements.any { it.id == "ann_exam_1" })

        // 6. Admin -> Update Student Information -> Student Profile
        adminVm.adminUpdateStudentInformation(
            studentUid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Tadesse",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "Hawassa STEM Academy",
        )
        waitForAsync()
        assertEquals(1, cloud.studentUpdateCalls)
        assertEquals("Abebe Tadesse", studentVm.uiState.value.profile.name)
        assertEquals("Hawassa STEM Academy", studentVm.uiState.value.profile.schoolName)
    }

    @Test
    fun localAdminPinOnRealFirebaseStudentDoesNotFireUnauthorizedCloudWrites() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["stu_real_1"] = FirestoreUserSnapshot(
            uid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Kebede",
            name = "Abebe Kebede",
            role = "student",
            paymentStatus = "NONE",
        )
        val studentAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(studentSession()))
        val vm = createViewModel()
        vm.attachBackendInfrastructure(studentAuth, cloud)
        vm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        assertFalse(vm.uiState.value.isCloudAdminAuthorized)

        val course = vm.uiState.value.courses.first()
        vm.adminSaveCourse(course.copy(title = "Local Preview Only"))
        waitForAsync()

        // Must NOT fire cloud admin write on a student Firebase session
        assertEquals(0, cloud.courseSaveCalls)
        val banner = vm.uiState.value.statusBannerMessage.orEmpty()
        assertTrue(banner.contains("Saved locally only", ignoreCase = true))
        assertTrue(banner.contains("admin privileges", ignoreCase = true))
    }

    @Test
    fun authorizationErrorIsDistinctFromUnauthenticatedError() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(
            uid = "adm_real_1",
            name = "Smart Admin",
            role = "admin",
        )
        val adminAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession()))
        val vm = createViewModel()
        vm.attachBackendInfrastructure(adminAuth, cloud)
        vm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()

        cloud.nextWriteError = FirestoreSyncException(
            kind = FirestoreFailureKind.AUTHORIZATION_DENIED,
            path = "courses/c1",
            operation = FirestoreOpType.WRITE,
            message = "Firestore permission denied for courses/c1. Your signed-in account does not have permission for this action.",
        )
        vm.adminSaveCourse(vm.uiState.value.courses.first().copy(title = "Denied Test"))
        waitForAsync()

        val authzMsg = vm.uiState.value.lastCloudSyncError.orEmpty()
        assertTrue(authzMsg.contains("permission denied", ignoreCase = true))
        assertFalse(
            "AUTHORIZATION_DENIED must never mislead user with 'Please sign in again'",
            authzMsg.contains("Please sign in again", ignoreCase = true),
        )
    }

    @Test
    fun failedOfflineWriteQueuesLocallyAndRetriesWhenBackOnline() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(
            uid = "adm_real_1",
            name = "Smart Admin",
            role = "admin",
        )
        cloud.usersById["stu_real_1"] = FirestoreUserSnapshot(
            uid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Kebede",
            name = "Abebe Kebede",
            grade = 12,
            stream = "NATURAL_SCIENCE",
            gender = "MALE",
            schoolName = "Old School",
            role = "student",
        )
        val storage = InMemoryCourseStorage()
        val adminAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession()))
        val vm = createViewModel(storage = storage)
        vm.attachBackendInfrastructure(adminAuth, cloud)
        vm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()

        cloud.nextWriteError = FirestoreSyncException(
            kind = FirestoreFailureKind.OFFLINE,
            path = "users/stu_real_1",
            operation = FirestoreOpType.WRITE,
            message = "Cloud sync unavailable offline.",
        )
        vm.adminUpdateStudentInformation(
            studentUid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Kebede",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "Retried School",
        )
        waitForAsync()
        assertEquals(1, storage.loadPendingSyncQueue().size)
        assertEquals("UPDATE_STUDENT", storage.loadPendingSyncQueue().first().opType)

        // Going back online flushes queued UPDATE_STUDENT op
        vm.setOfflineMode(false)
        waitForAsync()
        assertEquals(0, storage.loadPendingSyncQueue().size)
        assertEquals("Retried School", cloud.usersById["stu_real_1"]?.schoolName)
    }

    @Test
    fun logoutClearsAdminStateAndDetachesAdminListeners() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(
            uid = "adm_real_1",
            name = "Smart Admin",
            role = "admin",
        )
        val adminAuth = FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession()))
        val vm = createViewModel()
        vm.attachBackendInfrastructure(adminAuth, cloud)
        vm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()
        assertTrue(vm.uiState.value.isCloudAdminAuthorized)
        assertTrue(vm.uiState.value.remoteAdminUsers.isNotEmpty())
        val removedBeforeLogout = cloud.adminUserListenerRemoveCount

        vm.logoutToWelcome()
        waitForAsync()

        assertFalse(vm.uiState.value.isCloudAdminAuthorized)
        assertTrue(vm.uiState.value.remoteAdminUsers.isEmpty())
        assertTrue(cloud.adminUserListenerRemoveCount > removedBeforeLogout)
    }

    @Test
    fun unauthenticatedStartupAndLogoutDoNotAttachRealFirebaseListeners() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        val auth = FakePhoneAuthGateway(
            currentUid = null,
            nextLoginResult = Result.success(studentSession()),
        )
        val vm = createViewModel()
        vm.attachBackendInfrastructure(auth, cloud)
        waitForAsync()

        // Signed-out startup on real Firebase backend must NOT open unauthenticated listeners
        assertEquals(0, cloud.publicCourseListenerAttachCount)

        // Signing in immediately attaches authenticated catalog listeners
        vm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()
        assertEquals(1, cloud.publicCourseListenerAttachCount)

        // Logging out detaches public listeners cleanly on real Firebase backend
        val removedBeforeLogout = cloud.publicCourseListenerRemoveCount
        vm.logoutToWelcome()
        waitForAsync()
        assertEquals(removedBeforeLogout + 1, cloud.publicCourseListenerRemoveCount)
        assertEquals(1, cloud.publicCourseListenerAttachCount)
    }

    @Test
    fun studentSignOutAndSignInOnFreshDeviceRestoresAllOnlineProgress() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["stu_real_1"] = FirestoreUserSnapshot(
            uid = "stu_real_1",
            firstName = "Abebe",
            lastName = "Kebede",
            name = "Abebe Kebede",
            phoneNumber = "+251911223344",
            grade = 12,
            stream = "NATURAL_SCIENCE",
            role = "student",
            paymentStatus = "APPROVED",
            subscriptionPackage = "PREMIUM",
        )

        val device1Auth = FakePhoneAuthGateway(
            nextLoginResult = Result.success(
                studentSession().copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = SubscriptionPackage.PREMIUM,
                ),
            ),
        )
        val device1Vm = createViewModel()
        device1Vm.attachBackendInfrastructure(device1Auth, cloud)
        device1Vm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        val course = device1Vm.uiState.value.courses.first()
        val lessonId = course.lessons.first().id
        val noteId = course.notes.firstOrNull()?.id
        val cardId = course.flashcards.firstOrNull()?.id
        val videoId = course.videos.firstOrNull()?.id

        // Student performs learning actions across every module
        device1Vm.toggleLessonComplete(course.id, lessonId)
        device1Vm.toggleCourseBookmark(course.id)
        if (noteId != null) {
            device1Vm.openCourseDetail(course.id)
            device1Vm.selectNoteArticle(noteId)
            device1Vm.toggleNoteBookmark(course.id, noteId)
        }
        if (cardId != null) {
            device1Vm.markFlashcardKnown(course.id, cardId)
        }
        if (videoId != null) {
            device1Vm.markVideoCompleted(course.id, videoId)
        }
        device1Vm.saveStudyTask(
            title = "Revise Calculus Limits",
            subject = "Mathematics",
            dueLabel = "Tomorrow",
            durationMinutes = 45,
            priority = TaskPriority.HIGH,
            bucket = PlannerFilter.TODAY,
        )
        device1Vm.selectLanguage(AppLanguage.AFAAN_OROMOO)
        device1Vm.selectThemeMode(AppThemeMode.DARK)
        waitForAsync()

        val streakBeforeLogout = device1Vm.uiState.value.profile.dayStreak
        assertTrue(cloud.userProgressSaveCalls > 0)
        assertTrue(cloud.userProgressById.containsKey("stu_real_1"))

        // Sign out on device 1 clears active session data for shared-device privacy
        device1Vm.logoutToWelcome()
        waitForAsync()
        assertFalse(device1Vm.uiState.value.isSignedIn)
        assertTrue(device1Vm.uiState.value.studyTasks.isEmpty())
        assertFalse(
            device1Vm.uiState.value.courses.first { it.id == course.id }
                .lessons.first { it.id == lessonId }.isCompleted,
        )

        // Sign back in on a brand-new ViewModel + empty local storage (device 2 simulation)
        val device2Auth = FakePhoneAuthGateway(
            nextLoginResult = Result.success(
                studentSession().copy(
                    paymentStatus = PaymentStatus.APPROVED,
                    subscriptionPackage = SubscriptionPackage.PREMIUM,
                ),
            ),
        )
        val device2Vm = createViewModel(storage = InMemoryCourseStorage())
        device2Vm.attachBackendInfrastructure(device2Auth, cloud)
        device2Vm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        val restoredCourse = device2Vm.uiState.value.courses.first { it.id == course.id }
        assertTrue(restoredCourse.isFavorite)
        assertTrue(restoredCourse.lessons.first { it.id == lessonId }.isCompleted)
        if (noteId != null) {
            val restoredNote = restoredCourse.notes.first { it.id == noteId }
            assertTrue(restoredNote.isRead)
            assertTrue(restoredNote.isBookmarked)
        }
        if (cardId != null) {
            assertTrue(restoredCourse.flashcards.first { it.id == cardId }.isKnown)
        }
        if (videoId != null) {
            assertTrue(restoredCourse.videos.first { it.id == videoId }.isCompleted)
        }
        assertTrue(device2Vm.uiState.value.studyTasks.any { it.title == "Revise Calculus Limits" })
        assertEquals(AppLanguage.AFAAN_OROMOO, device2Vm.uiState.value.selectedLanguage)
        assertEquals(AppThemeMode.DARK, device2Vm.uiState.value.themeMode)
        assertTrue(device2Vm.uiState.value.profile.dayStreak >= streakBeforeLogout)
    }

    @Test
    fun adminAdditionalAiKnowledgeSyncsOnlineToStudentAndQueuesOfflineProgress() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(
            uid = "adm_real_1",
            name = "Smart Admin",
            role = "admin",
        )
        cloud.usersById["stu_real_1"] = FirestoreUserSnapshot(
            uid = "stu_real_1",
            name = "Abebe Kebede",
            role = "student",
            paymentStatus = "APPROVED",
            subscriptionPackage = "PREMIUM",
        )

        val adminVm = createViewModel()
        adminVm.attachBackendInfrastructure(
            FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession())),
            cloud,
        )
        adminVm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()

        val studentStorage = InMemoryCourseStorage()
        val studentVm = createViewModel(storage = studentStorage)
        studentVm.attachBackendInfrastructure(
            FakePhoneAuthGateway(nextLoginResult = Result.success(studentSession())),
            cloud,
        )
        studentVm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        // Admin saves additional AI knowledge -> syncs live to student
        val extra = AdditionalKnowledgeItem(
            id = "ak_sync_1",
            title = "Vectors Extra Sheet",
            grade = GradeLevel.GRADE_12,
            subject = "Physics",
            topic = "Vectors",
            content = "Dot product A·B = |A||B|cos(θ).",
        )
        adminVm.adminSaveAdditionalKnowledgeSuspend(extra)
        waitForAsync()
        assertEquals(1, cloud.additionalKnowledgeSaveCalls)
        assertTrue(studentVm.uiState.value.additionalKnowledge.any { it.id == "ak_sync_1" })

        // Admin deletes additional AI knowledge -> removed live on student
        adminVm.adminDeleteAdditionalKnowledgeSuspend("ak_sync_1")
        waitForAsync()
        assertEquals(1, cloud.additionalKnowledgeDeleteCalls)
        assertFalse(studentVm.uiState.value.additionalKnowledge.any { it.id == "ak_sync_1" })

        // Student goes offline, updates study task -> queued & flushed when back online
        studentVm.setOfflineMode(true)
        studentVm.saveStudyTask(
            title = "Offline Task Synced Later",
            subject = "Physics",
            dueLabel = "Today",
            durationMinutes = 30,
            priority = TaskPriority.MEDIUM,
            bucket = PlannerFilter.TODAY,
        )
        waitForAsync()
        assertTrue(studentStorage.loadPendingSyncQueue().any { it.opType == "SAVE_USER_PROGRESS" })

        studentVm.setOfflineMode(false)
        waitForAsync()
        assertFalse(studentStorage.loadPendingSyncQueue().any { it.opType == "SAVE_USER_PROGRESS" })
        assertTrue(
            cloud.userProgressById["stu_real_1"]?.studyTasks?.any { it.title == "Offline Task Synced Later" } == true,
        )
    }

    @Test
    fun adminDisablesPaymentUnlocksStudentAndReEnablingPromptsUnpaidUrgentlyOnly() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(uid = "adm_real_1", name = "Smart Admin", role = "admin")
        cloud.usersById["stu_unpaid"] = FirestoreUserSnapshot(
            uid = "stu_unpaid",
            name = "Unpaid Student",
            role = "student",
            paymentStatus = "NONE",
            subscriptionPackage = "BASIC",
        )
        cloud.usersById["stu_paid"] = FirestoreUserSnapshot(
            uid = "stu_paid",
            name = "Paid Student",
            role = "student",
            paymentStatus = "APPROVED",
            subscriptionPackage = "PREMIUM",
        )

        val adminVm = createViewModel()
        adminVm.attachBackendInfrastructure(FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession())), cloud)
        adminVm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()

        val unpaidVm = createViewModel()
        unpaidVm.attachBackendInfrastructure(
            FakePhoneAuthGateway(
                nextLoginResult = Result.success(
                    studentSession().copy(
                        uid = "stu_unpaid",
                        paymentStatus = PaymentStatus.NONE,
                        subscriptionPackage = SubscriptionPackage.BASIC,
                    ),
                ),
            ),
            cloud,
        )
        unpaidVm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        val paidVm = createViewModel()
        paidVm.attachBackendInfrastructure(
            FakePhoneAuthGateway(
                nextLoginResult = Result.success(
                    studentSession().copy(
                        uid = "stu_paid",
                        phoneNumber = "+251922334455",
                        paymentStatus = PaymentStatus.APPROVED,
                        subscriptionPackage = SubscriptionPackage.PREMIUM,
                    ),
                ),
            ),
            cloud,
        )
        paidVm.loginWithPhone("+251", "922334455", "pass1234", rememberMe = true)
        waitForAsync()

        // Admin enables payment first, opens dialog for unpaid student, then disables payment -> full unlock & dialog dismissed
        adminVm.adminSavePaymentSettings(adminVm.uiState.value.paymentSettings.copy(paymentEnabled = true, amountBirr = 300))
        waitForAsync()
        unpaidVm.openPaymentGateForPackage(SubscriptionPackage.BASIC)
        assertTrue(unpaidVm.uiState.value.showPaymentGateDialog)

        adminVm.adminSavePaymentSettings(adminVm.uiState.value.paymentSettings.copy(paymentEnabled = false, amountBirr = 300))
        waitForAsync()
        assertFalse(unpaidVm.uiState.value.isPaymentActive)
        assertFalse(unpaidVm.uiState.value.showPaymentGateDialog)
        assertEquals(PaymentStatus.APPROVED, unpaidVm.uiState.value.effectiveProfile.paymentStatus)
        assertEquals(SubscriptionPackage.BASIC, unpaidVm.uiState.value.effectiveProfile.subscriptionPackage)
        // Raw payment status remains NONE in storage/profile
        assertEquals(PaymentStatus.NONE, unpaidVm.uiState.value.effectivePaymentStatus)

        // Admin re-enables payment -> unpaid student URGENTLY sees payment gate dialog; paid student stays uninterrupted
        adminVm.adminSavePaymentSettings(adminVm.uiState.value.paymentSettings.copy(paymentEnabled = true, amountBirr = 300))
        waitForAsync()
        assertTrue(unpaidVm.uiState.value.isPaymentActive)
        assertTrue(unpaidVm.uiState.value.showPaymentGateDialog)
        assertEquals(PaymentStatus.NONE, unpaidVm.uiState.value.effectiveProfile.paymentStatus)
        assertTrue(unpaidVm.uiState.value.statusBannerMessage.orEmpty().contains("Payment is now required", ignoreCase = true))

        assertFalse(paidVm.uiState.value.showPaymentGateDialog)
        assertEquals(PaymentStatus.APPROVED, paidVm.uiState.value.effectiveProfile.paymentStatus)
    }

    @Test
    fun adminDisablesReferralHidesReferralStateAndOmitsInviteHintsFromBanners() = runBlocking {
        val cloud = FakeCloudFirestore(isRealFirebaseBackend = true)
        cloud.usersById["adm_real_1"] = FirestoreUserSnapshot(uid = "adm_real_1", name = "Smart Admin", role = "admin")
        cloud.usersById["stu_free"] = FirestoreUserSnapshot(
            uid = "stu_free",
            name = "Free Student",
            role = "student",
            paymentStatus = "NONE",
            subscriptionPackage = "BASIC",
        )

        val adminVm = createViewModel()
        adminVm.attachBackendInfrastructure(FakePhoneAuthGateway(nextLoginResult = Result.success(adminSession())), cloud)
        adminVm.loginWithPhone("+251", "906229717", "admin@student", rememberMe = true)
        waitForAsync()

        val studentVm = createViewModel()
        studentVm.attachBackendInfrastructure(
            FakePhoneAuthGateway(
                nextLoginResult = Result.success(
                    studentSession().copy(
                        uid = "stu_free",
                        paymentStatus = PaymentStatus.NONE,
                        subscriptionPackage = SubscriptionPackage.BASIC,
                    ),
                ),
            ),
            cloud,
        )
        studentVm.loginWithPhone("+251", "911223344", "pass1234", rememberMe = true)
        waitForAsync()

        adminVm.adminSaveAppControlSettings(adminVm.uiState.value.appControls.copy(paymentsEnabled = true, freePreviewEnabled = false))
        adminVm.adminSaveReferralSettings(
            adminVm.uiState.value.referralSettings.copy(
                enabled = false,
                commissionPercent = 10,
                durationDays = 30,
            ),
        )
        waitForAsync()

        assertFalse(studentVm.uiState.value.referralSettings.isCurrentlyActive())

        val course = studentVm.uiState.value.courses.first()
        studentVm.openMatchingExamForCourse(course)
        val banner = studentVm.uiState.value.statusBannerMessage.orEmpty()
        assertFalse("Banner should omit invite 25 text when referral disabled, was: $banner", banner.contains("invite 25", ignoreCase = true))
        assertFalse("Banner should omit 25 paid text when referral disabled, was: $banner", banner.contains("25 paid", ignoreCase = true))
    }
}
