package com.example

import androidx.test.core.app.ApplicationProvider
import com.example.ai.AiKnowledgeIndexDb
import com.example.ai.IndexedKnowledgeEntry
import com.example.data.CatalogMeta
import com.example.data.FirestoreUserSnapshot
import com.example.data.LocalAssetSeedLoader
import com.example.data.SharedPreferencesCourseStorage
import com.example.data.SharedPreferencesCredentialStore
import com.example.data.SmartFirestoreGateway
import com.example.data.TextbookBookRepository
import com.example.model.Course
import com.example.model.ExamItem
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentMethod
import com.example.model.PaymentRequestRecord
import com.example.model.PaymentSettings
import com.example.model.PaymentStatus
import com.example.model.TextbookItem
import com.example.ui.SmartStudentViewModel
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RuntimeErrorFixesTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private class SpyFirestoreGateway : SmartFirestoreGateway {
        var profileCalls = 0
        var paymentSettingsCalls = 0
        var catalogMetaCalls = 0
        var studentPaymentCalls = 0
        var adminPaymentCalls = 0
        var customCoursesCalls = 0
        var customExamsCalls = 0
        var textbooksCalls = 0
        var aiKnowledgeCalls = 0
        var activeListeners = 0
        var removedListeners = 0

        private fun track(): ListenerRegistration {
            activeListeners++
            return ListenerRegistration {
                activeListeners--
                removedListeners++
            }
        }

        override fun observeUserProfile(
            uid: String,
            onUpdate: (FirestoreUserSnapshot?) -> Unit,
        ): ListenerRegistration {
            profileCalls++
            return track()
        }

        override fun observePaymentSettings(onUpdate: (PaymentSettings) -> Unit): ListenerRegistration {
            paymentSettingsCalls++
            return track()
        }

        override fun observeCatalogMeta(onUpdate: (CatalogMeta) -> Unit): ListenerRegistration {
            catalogMetaCalls++
            return track()
        }

        override fun observeStudentPaymentRequests(
            uid: String,
            onUpdate: (List<PaymentRequestRecord>) -> Unit,
        ): ListenerRegistration {
            studentPaymentCalls++
            return track()
        }

        override fun observeAdminPaymentRequests(onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration {
            adminPaymentCalls++
            return track()
        }

        override fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration {
            customCoursesCalls++
            return track()
        }

        override fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration {
            customExamsCalls++
            return track()
        }

        override fun observeTextbooks(onUpdate: (List<TextbookItem>) -> Unit): ListenerRegistration {
            textbooksCalls++
            return track()
        }

        override fun observeAiKnowledge(
            onUpdate: (Pair<List<com.example.ai.GeneralKnowledgeEntry>, List<com.example.ai.EnglishLessonEntry>>) -> Unit,
        ): ListenerRegistration {
            aiKnowledgeCalls++
            return track()
        }

        override suspend fun updateStudentProfile(
            uid: String,
            firstName: String,
            lastName: String,
            grade: GradeLevel,
            stream: com.example.model.AcademicStream,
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
            subscriptionPackage: com.example.model.SubscriptionPackage,
        ): Result<PaymentRequestRecord> = Result.failure(UnsupportedOperationException())

        override suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> = Result.success(Unit)

        override suspend fun reviewPaymentRequest(
            requestId: String,
            studentUid: String,
            approve: Boolean,
            reviewerUid: String,
            subscriptionPackage: com.example.model.SubscriptionPackage?,
        ): Result<Unit> = Result.success(Unit)

        override suspend fun saveCustomCourse(course: Course): Result<Unit> = Result.success(Unit)
        override suspend fun deleteCustomCourse(courseId: String): Result<Unit> = Result.success(Unit)
        override suspend fun saveCustomExam(exam: ExamItem): Result<Unit> = Result.success(Unit)
        override suspend fun deleteCustomExam(examId: String): Result<Unit> = Result.success(Unit)
    }

    @Test
    fun sqliteAiIndexDbProbesCompileOptionsAndIndexesWithoutFts5Error() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        context.deleteDatabase("smart_student_ai_index.db")
        val db = AiKnowledgeIndexDb(context)
        try {
            val mode = db.ftsModeName
            assertTrue(
                "Unexpected FTS mode: $mode",
                mode in setOf("FTS5", "FTS4", "LIKE_FALLBACK"),
            )
            db.upsertEntriesTransactional(
                listOf(
                    IndexedKnowledgeEntry(
                        docKey = "doc_probe_1",
                        sourceKind = "COURSE",
                        courseId = "course_g12_math",
                        lessonId = "math12_l1",
                        gradeNumber = 12,
                        subject = "Mathematics",
                        courseTitle = "Grade 12 Mathematics",
                        chapterTitle = "Limits & Derivatives",
                        lessonTitle = "Continuity and Limits",
                        formulaText = "lim(x->0) sin(x)/x = 1",
                        bodyText = "A function is continuous when limit equals value.",
                        keywordsText = "limit continuity derivative",
                    ),
                ),
            )
            val hits = db.searchEntries("Continuity limits")
            assertTrue("Expected search hit from initialized AI index DB", hits.isNotEmpty())
            assertEquals("doc_probe_1", hits.first().entry.docKey)
        } finally {
            db.close()
            context.deleteDatabase("smart_student_ai_index.db")
        }
    }

    @Test
    fun publicCatalogListenersStartAtLaunchWhileUserListenersRequireAuthAndDetachCleanly() {
        val authGateway = FakePhoneAuthGateway()
        val spyFirestore = SpyFirestoreGateway()
        val vm = SmartStudentViewModel()

        // Launch signed out: public catalog/config listeners start immediately, zero user PII listeners start
        vm.attachBackendInfrastructure(authGateway, spyFirestore)
        assertTrue(spyFirestore.paymentSettingsCalls >= 1)
        assertTrue(spyFirestore.catalogMetaCalls >= 1)
        assertTrue(spyFirestore.customCoursesCalls >= 1)
        assertTrue(spyFirestore.customExamsCalls >= 1)
        assertTrue(spyFirestore.textbooksCalls >= 1)
        assertTrue(spyFirestore.aiKnowledgeCalls >= 1)
        assertEquals(0, spyFirestore.profileCalls)
        assertEquals(0, spyFirestore.studentPaymentCalls)
        assertEquals(0, spyFirestore.adminPaymentCalls)
        val publicListenerCount = spyFirestore.activeListeners
        assertTrue(publicListenerCount >= 6)

        // Sign in through gateway: user PII listeners attach only once authenticated
        vm.registerStudentForTest(
            gateway = authGateway,
            firestore = spyFirestore,
            firstName = "Abebe",
            lastName = "Kebede",
            phoneRaw = "0911223344",
            gender = Gender.MALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Adama Secondary",
        )
        assertTrue(spyFirestore.profileCalls >= 1)
        assertTrue(spyFirestore.studentPaymentCalls >= 1)
        assertTrue(spyFirestore.activeListeners >= publicListenerCount + 2)

        // Sign out: user PII listeners detach while public catalog listeners remain live
        vm.logoutToWelcome()
        assertEquals(publicListenerCount, spyFirestore.activeListeners)
        assertTrue(spyFirestore.removedListeners >= 2)

        // ViewModel cleared: every listener detaches cleanly
        val clearMethod = SmartStudentViewModel::class.java.getDeclaredMethod("onCleared")
        clearMethod.isAccessible = true
        clearMethod.invoke(vm)
        assertEquals(0, spyFirestore.activeListeners)
    }

    @Test
    fun guestOpensPublicCatalogThenPostPaymentFullSyncPersistsAllResourcesOffline() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        context.deleteDatabase("smart_student_ai_index.db")
        TextbookBookRepository.clearCacheForTest()

        val credStore = SharedPreferencesCredentialStore(context)
        val courseStorage = SharedPreferencesCourseStorage(context)
        val indexDb = AiKnowledgeIndexDb(context)
        val authGateway = FakePhoneAuthGateway()
        val fakeFirestore = SeededFakeFirestoreGateway(
            initialPaymentSettings = PaymentSettings(paymentEnabled = true, amountBirr = 300),
        )

        val vm = SmartStudentViewModel()
        vm.attachLocalStorage(credStore)
        vm.attachAiInfrastructure(courseStorage, indexDb, initialOfflineMode = false)
        vm.attachBackendInfrastructure(authGateway, fakeFirestore)

        // 1. Immediately after launch (even signed out), public Firestore catalog metadata is available
        assertEquals(50, vm.uiState.value.courses.size)
        assertEquals(288, vm.uiState.value.exams.size)
        assertEquals(44, vm.uiState.value.textbooks.size)
        assertFalse(vm.uiState.value.isOfflinePackSynced)

        // 2. Register student, submit payment, and approve payment
        vm.registerStudentForTest(
            gateway = authGateway,
            firestore = fakeFirestore,
            firstName = "Selam",
            lastName = "Tadesse",
            phoneRaw = "0911778899",
            grade = GradeLevel.GRADE_12,
        )
        vm.submitPaymentRequest(PaymentMethod.TELEBIRR, "TXN-OFFLINE-SYNC-1")
        val pendingDeadline = System.currentTimeMillis() + 2000L
        while (vm.uiState.value.studentPaymentRequests.isEmpty() && System.currentTimeMillis() < pendingDeadline) {
            ShadowLooper.idleMainLooper()
            Thread.sleep(10L)
        }
        val req = vm.uiState.value.studentPaymentRequests.first()
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(req.id, req.userId, approve = true)
        vm.toggleAdminMode(false)

        // Wait for full offline pack sync coroutine to download all course/exam/textbook chunks
        val syncDeadline = System.currentTimeMillis() + 8000L
        while (!vm.uiState.value.isOfflinePackSynced && System.currentTimeMillis() < syncDeadline) {
            ShadowLooper.idleMainLooper()
            Thread.sleep(20L)
        }
        assertTrue("Expected full offline pack sync to complete after payment approval", vm.uiState.value.isOfflinePackSynced)
        assertTrue(fakeFirestore.fullSyncCalls >= 1)
        assertEquals(50, vm.uiState.value.courses.size)
        assertTrue(vm.uiState.value.courses.all { it.lessons.isNotEmpty() })
        assertTrue(vm.uiState.value.exams.all { it.questions.isNotEmpty() })
        assertTrue(TextbookBookRepository.getBook("physics_g12")?.units?.size == 8)

        // 3. Cold restart completely offline (no Firestore gateway) still serves 100% of courses, exams & textbooks
        indexDb.close()
        TextbookBookRepository.clearCacheForTest()
        val offlineVm = SmartStudentViewModel()
        val offlineDb = AiKnowledgeIndexDb(context)
        try {
            offlineVm.attachLocalStorage(SharedPreferencesCredentialStore(context))
            offlineVm.attachAiInfrastructure(SharedPreferencesCourseStorage(context), offlineDb, initialOfflineMode = true)
            offlineVm.attachBackendInfrastructure(authGateway, null)

            assertTrue(offlineVm.uiState.value.isOfflinePackSynced)
            assertEquals(50, offlineVm.uiState.value.courses.size)
            assertEquals(288, offlineVm.uiState.value.exams.size)
            assertEquals(44, offlineVm.uiState.value.textbooks.size)
            assertEquals(8, TextbookBookRepository.getBook("physics_g12")?.units?.size)
            assertEquals(6, TextbookBookRepository.getBook("chemistry_g11")?.units?.size)
            assertEquals(8, TextbookBookRepository.getBook("geography_g11")?.units?.size)
            assertEquals(9, TextbookBookRepository.getBook("history_g11")?.units?.size)
            assertEquals(21493, offlineVm.uiState.value.exams.sumOf { it.questions.size })
        } finally {
            offlineDb.close()
            context.deleteDatabase("smart_student_ai_index.db")
        }
    }

    @Test
    fun paymentSettingsWithEntranceExamSubjectYearTogglesPersistAcrossRestart() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val storage = SharedPreferencesCourseStorage(context)
        val settings = PaymentSettings(
            paymentEnabled = false,
            amountBirr = 450,
            ebirrEnabled = true,
            ebirrAccount = "+251911001122",
            telebirrEnabled = true,
            telebirrAccount = "+251922334455",
            subjectPaymentEnabled = mapOf("Physics" to false, "Biology" to true),
            entranceExamSubjectYearPaymentEnabled = mapOf("physics_2017" to true, "physics_2015" to false),
        )
        storage.savePaymentSettings(settings)

        val reloaded = SharedPreferencesCourseStorage(context).loadPaymentSettings()
        assertEquals(settings, reloaded)
    }

    @Test
    fun bankPaymentAccountsAndBankTransferSubmissionPersistCleanly() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val credStore = SharedPreferencesCredentialStore(context)
        val courseStorage = SharedPreferencesCourseStorage(context)
        val indexDb = AiKnowledgeIndexDb(context)
        val authGateway = FakePhoneAuthGateway()
        val bankAccounts = listOf(
            com.example.model.BankPaymentAccount(
                id = "bank_cbe",
                bankName = "Commercial Bank of Ethiopia",
                accountNumber = "1000123456789",
                accountHolderName = "Smart Student Academy",
                isEnabled = true,
            ),
            com.example.model.BankPaymentAccount(
                id = "bank_awash",
                bankName = "Awash Bank",
                accountNumber = "01320987654321",
                accountHolderName = "Smart Student Academy",
                isEnabled = true,
            ),
        )
        val fakeFirestore = SeededFakeFirestoreGateway(
            initialPaymentSettings = PaymentSettings(
                paymentEnabled = true,
                amountBirr = 350,
                bankAccounts = bankAccounts,
            ),
        )
        val vm = SmartStudentViewModel()
        try {
            vm.attachLocalStorage(credStore)
            vm.attachAiInfrastructure(courseStorage, indexDb, initialOfflineMode = false)
            vm.attachBackendInfrastructure(authGateway, fakeFirestore)

            // Verify bank accounts survive settings persistence
            assertTrue(vm.toggleAdminMode(true, "admin123"))
            vm.adminSavePaymentSettings(
                vm.uiState.value.paymentSettings.copy(bankAccounts = bankAccounts),
            )
            vm.toggleAdminMode(false)
            val savedSettings = requireNotNull(courseStorage.loadPaymentSettings())
            assertEquals(2, savedSettings.bankAccounts.size)
            assertEquals("Commercial Bank of Ethiopia", savedSettings.bankAccounts.first().bankName)
            assertEquals("1000123456789", savedSettings.bankAccounts.first().accountNumber)

            // Verify student bank transfer submission records selected bankName and bankAccountNumber
            vm.registerStudentForTest(
                gateway = authGateway,
                firestore = fakeFirestore,
                firstName = "Hanna",
                lastName = "Bekele",
                phoneRaw = "0911665544",
                grade = GradeLevel.GRADE_11,
            )
            vm.submitPaymentRequest(
                method = PaymentMethod.BANK_TRANSFER,
                transactionRef = "CBE-REF-901",
                bankName = "Commercial Bank of Ethiopia",
                bankAccountNumber = "1000123456789",
            )
            val deadline = System.currentTimeMillis() + 2000L
            while ((vm.uiState.value.studentPaymentRequests.isEmpty() || vm.uiState.value.isPaymentSubmitting) && System.currentTimeMillis() < deadline) {
                ShadowLooper.idleMainLooper()
                Thread.sleep(10L)
            }
            val latest = vm.uiState.value.studentPaymentRequests.first()
            assertEquals(PaymentMethod.BANK_TRANSFER, latest.method)
            assertEquals("Commercial Bank of Ethiopia", latest.bankName)
            assertEquals("1000123456789", latest.bankAccountNumber)
            val storedRequests = courseStorage.loadPaymentRequests()
            assertTrue(
                storedRequests.any {
                    it.transactionRef == "CBE-REF-901" &&
                        it.method == PaymentMethod.BANK_TRANSFER &&
                        it.bankName == "Commercial Bank of Ethiopia" &&
                        it.bankAccountNumber == "1000123456789"
                },
            )
        } finally {
            indexDb.close()
            context.deleteDatabase("smart_student_ai_index.db")
        }
    }

    @Test
    fun apkUpgradeRefreshesStaleGrade11CoursesAndTextbooksWhilePreservingProgress() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val courseStorage = SharedPreferencesCourseStorage(context)
        val indexDb = AiKnowledgeIndexDb(context)
        TextbookBookRepository.clearCacheForTest()

        // Simulate older persisted offline pack from v3.1 APK (8 textbooks + stale Grade 11 courses with user progress)
        val seedCourses = LocalAssetSeedLoader.loadCourses(context)
        val staleCourses = seedCourses.map { c ->
            when (c.id) {
                "course_g11_nat_chem" -> c.copy(
                    updatedAtMillis = 1700000000000L,
                    isFavorite = true,
                    lessons = c.lessons.take(2),
                )
                "course_g11_soc_geo" -> c.copy(
                    updatedAtMillis = 1700000000000L,
                    lessons = c.lessons.take(2),
                )
                "course_g11_hist" -> c.copy(
                    updatedAtMillis = 1700000000000L,
                    lessons = c.lessons.mapIndexed { idx, l -> if (idx == 0) l.copy(isCompleted = true) else l },
                )
                else -> c
            }
        }
        val oldTextbooks = LocalAssetSeedLoader.loadTextbooks(context)
            .filterNot { it.assetBookSlug in setOf("chemistry_g11", "geography_g11", "history_g11") }
            .map { if (it.assetBookSlug == "physics_g11") it.copy(updatedAtMillis = 1700000000000L) else it }
        val oldBooks = LocalAssetSeedLoader.loadTextbookBooks(context)
            .filterNot { it.slug in setOf("chemistry_g11", "geography_g11", "history_g11") }

        courseStorage.saveCourses(staleCourses)
        courseStorage.saveExams(LocalAssetSeedLoader.loadExams(context))
        courseStorage.saveTextbooks(oldTextbooks)
        courseStorage.saveTextbookBooks(oldBooks)
        assertTrue(courseStorage.hasPersistedOfflinePack())

        val vm = SmartStudentViewModel()
        try {
            vm.attachLocalStorage(SharedPreferencesCredentialStore(context))
            vm.attachAiInfrastructure(courseStorage, indexDb, initialOfflineMode = true)

            assertEquals(44, vm.uiState.value.textbooks.size)
            assertNotNull(TextbookBookRepository.getBook("chemistry_g11"))
            assertNotNull(TextbookBookRepository.getBook("geography_g11"))
            assertNotNull(TextbookBookRepository.getBook("history_g11"))

            val upgradedChem = vm.uiState.value.courses.first { it.id == "course_g11_nat_chem" }
            val upgradedGeo = vm.uiState.value.courses.first { it.id == "course_g11_soc_geo" }
            val upgradedHist = vm.uiState.value.courses.first { it.id == "course_g11_hist" }

            assertEquals(6, upgradedChem.lessons.size)
            assertTrue(upgradedChem.isFavorite)
            assertEquals(8, upgradedGeo.lessons.size)
            assertEquals(9, upgradedHist.lessons.size)
            assertTrue(upgradedHist.lessons.first().isCompleted)
        } finally {
            indexDb.close()
            context.deleteDatabase("smart_student_ai_index.db")
        }
    }
}
