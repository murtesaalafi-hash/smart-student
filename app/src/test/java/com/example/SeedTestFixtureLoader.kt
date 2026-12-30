package com.example

import com.example.ai.EnglishKnowledgeBase
import com.example.ai.EnglishLessonEntry
import com.example.ai.GeneralKnowledgeBase
import com.example.ai.GeneralKnowledgeEntry
import com.example.ai.InMemoryAiIndexStore
import com.example.data.CatalogMeta
import com.example.data.CourseContentChunk
import com.example.data.CurriculumMapper
import com.example.data.ExamQuestionChunk
import com.example.data.InMemoryCourseStorage
import com.example.data.LocalAssetSeedLoader
import com.example.data.SmartCourseStorage
import com.example.data.SmartFirestoreGateway
import com.example.data.TextbookBookData
import com.example.data.TextbookBookRepository
import com.example.model.AcademicStream
import com.example.model.Course
import com.example.model.ExamItem
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentMethod
import com.example.model.PaymentRequestRecord
import com.example.model.PaymentSettings
import com.example.model.PaymentStatus
import com.example.model.SubscriptionPackage
import com.example.model.TextbookItem
import com.example.ui.SmartStudentViewModel
import com.google.firebase.firestore.ListenerRegistration

/**
 * Loads the lossless Firestore seed fixtures for JVM & Robolectric tests via LocalAssetSeedLoader.
 */
object SeedTestFixtureLoader {

    val fullExams: List<ExamItem> by lazy { LocalAssetSeedLoader.loadExams(null) }
    val metadataOnlyExams: List<ExamItem> by lazy {
        fullExams.map { it.copy(questions = emptyList()) }
    }

    val textbooks: List<TextbookItem> by lazy { LocalAssetSeedLoader.loadTextbooks(null) }
    val textbookBooks: List<TextbookBookData> by lazy {
        val b = LocalAssetSeedLoader.loadTextbookBooks(null)
        TextbookBookRepository.setBooks(b)
        b
    }
    val generalKnowledge: List<GeneralKnowledgeEntry> by lazy { LocalAssetSeedLoader.loadGeneralKnowledge(null) }
    val englishLessons: List<EnglishLessonEntry> by lazy { LocalAssetSeedLoader.loadEnglishLessons(null) }
    val catalogMeta: CatalogMeta by lazy { LocalAssetSeedLoader.loadCatalogMeta(null) }

    val fullCourses: List<Course> by lazy {
        seedKnowledgeBases()
        LocalAssetSeedLoader.loadCourses(null)
    }
    val metadataOnlyCourses: List<Course> by lazy {
        fullCourses.map { it.copy(lessons = emptyList(), notes = emptyList(), flashcards = emptyList()) }
    }

    val defaultPaymentSettings: PaymentSettings = PaymentSettings(
        paymentEnabled = false,
        amountBirr = 300,
        ebirrEnabled = true,
        ebirrAccount = "+251 91 000 0001",
        telebirrEnabled = true,
        telebirrAccount = "+251 91 000 0002",
    )

    fun seedKnowledgeBases() {
        if (TextbookBookRepository.getAllBooks().isEmpty()) {
            TextbookBookRepository.setBooks(textbookBooks)
        }
        GeneralKnowledgeBase.replaceEntries(generalKnowledge)
        EnglishKnowledgeBase.replaceLessons(englishLessons)
    }

    fun createSeededInMemoryStorage(): InMemoryCourseStorage =
        InMemoryCourseStorage(
            seedCourses = fullCourses,
            seedTextbooks = textbooks,
            seedExams = fullExams,
            seedTextbookBooks = textbookBooks,
            seedGeneralKnowledge = generalKnowledge,
            seedEnglishLessons = englishLessons,
            seedCatalogMeta = catalogMeta,
        )

    fun populateStorage(storage: SmartCourseStorage) {
        storage.saveCourses(fullCourses)
        storage.saveExams(fullExams)
        storage.saveTextbooks(textbooks)
        storage.saveTextbookBooks(textbookBooks)
        storage.saveGeneralKnowledge(generalKnowledge)
        storage.saveEnglishLessons(englishLessons)
        storage.saveCatalogMeta(catalogMeta)
        seedKnowledgeBases()
    }

    fun createSeededViewModel(offline: Boolean = false): SmartStudentViewModel {
        seedKnowledgeBases()
        return SmartStudentViewModel().apply {
            attachAiInfrastructure(
                courseStorage = createSeededInMemoryStorage(),
                indexStore = InMemoryAiIndexStore(),
                initialOfflineMode = offline,
            )
        }
    }
}

class SeededFakeFirestoreGateway(
    initialPaymentSettings: PaymentSettings = SeedTestFixtureLoader.defaultPaymentSettings,
) : SmartFirestoreGateway {
    var paymentSettings: PaymentSettings = initialPaymentSettings
    private val userProfiles = mutableMapOf<String, com.example.data.FirestoreUserSnapshot>()
    private val paymentRequests = mutableListOf<PaymentRequestRecord>()
    private val studentPaymentListeners = mutableMapOf<String, MutableList<(List<PaymentRequestRecord>) -> Unit>>()
    private val profileListeners = mutableMapOf<String, MutableList<(com.example.data.FirestoreUserSnapshot?) -> Unit>>()
    private val adminPaymentListeners = mutableListOf<(List<PaymentRequestRecord>) -> Unit>()

    private var customCourses: List<Course> = SeedTestFixtureLoader.metadataOnlyCourses
    private var customExams: List<ExamItem> = SeedTestFixtureLoader.metadataOnlyExams
    private var textbookItems: List<TextbookItem> = SeedTestFixtureLoader.textbooks
    private var courseChunkMap: MutableMap<String, List<CourseContentChunk>> =
        SeedTestFixtureLoader.fullCourses.associate { c -> c.id to CurriculumMapper.courseToContentChunks(c) }.toMutableMap()
    private var examChunkMap: MutableMap<String, List<ExamQuestionChunk>> =
        SeedTestFixtureLoader.fullExams.associate { e -> e.id to CurriculumMapper.examToQuestionChunks(e) }.toMutableMap()
    private var textbookBookMap: Map<String, TextbookBookData> =
        SeedTestFixtureLoader.textbookBooks.associateBy { it.slug }

    var fullSyncCalls = 0
        private set

    fun setUserSnapshot(snapshot: com.example.data.FirestoreUserSnapshot) {
        userProfiles[snapshot.uid] = snapshot
        profileListeners[snapshot.uid]?.forEach { it(snapshot) }
    }

    override fun observeUserProfile(
        uid: String,
        onUpdate: (com.example.data.FirestoreUserSnapshot?) -> Unit,
    ): ListenerRegistration {
        profileListeners.getOrPut(uid) { mutableListOf() }.add(onUpdate)
        onUpdate(userProfiles[uid])
        return ListenerRegistration { profileListeners[uid]?.remove(onUpdate) }
    }

    override fun observePaymentSettings(onUpdate: (PaymentSettings) -> Unit): ListenerRegistration {
        onUpdate(paymentSettings)
        return ListenerRegistration {}
    }

    override fun observeCatalogMeta(onUpdate: (CatalogMeta) -> Unit): ListenerRegistration {
        onUpdate(SeedTestFixtureLoader.catalogMeta)
        return ListenerRegistration {}
    }

    override fun observeStudentPaymentRequests(
        uid: String,
        onUpdate: (List<PaymentRequestRecord>) -> Unit,
    ): ListenerRegistration {
        studentPaymentListeners.getOrPut(uid) { mutableListOf() }.add(onUpdate)
        onUpdate(paymentRequests.filter { it.userId == uid })
        return ListenerRegistration { studentPaymentListeners[uid]?.remove(onUpdate) }
    }

    override fun observeAdminPaymentRequests(onUpdate: (List<PaymentRequestRecord>) -> Unit): ListenerRegistration {
        adminPaymentListeners.add(onUpdate)
        onUpdate(paymentRequests.toList())
        return ListenerRegistration { adminPaymentListeners.remove(onUpdate) }
    }

    override fun observeCustomCourses(onUpdate: (List<Course>) -> Unit): ListenerRegistration {
        onUpdate(customCourses)
        return ListenerRegistration {}
    }

    override fun observeCustomExams(onUpdate: (List<ExamItem>) -> Unit): ListenerRegistration {
        onUpdate(customExams)
        return ListenerRegistration {}
    }

    override fun observeTextbooks(onUpdate: (List<TextbookItem>) -> Unit): ListenerRegistration {
        onUpdate(textbookItems)
        return ListenerRegistration {}
    }

    override fun observeAiKnowledge(
        onUpdate: (Pair<List<GeneralKnowledgeEntry>, List<EnglishLessonEntry>>) -> Unit,
    ): ListenerRegistration {
        onUpdate(SeedTestFixtureLoader.generalKnowledge to SeedTestFixtureLoader.englishLessons)
        return ListenerRegistration {}
    }

    override suspend fun fetchCourseChunks(courseId: String): Result<List<CourseContentChunk>> =
        Result.success(courseChunkMap[courseId].orEmpty())

    override suspend fun fetchExamChunks(examId: String): Result<List<ExamQuestionChunk>> =
        Result.success(examChunkMap[examId].orEmpty())

    override suspend fun fetchTextbookBook(bookSlug: String): Result<TextbookBookData?> =
        Result.success(textbookBookMap[bookSlug])

    override suspend fun fetchAllCourseChunksForSync(): Result<Map<String, List<CourseContentChunk>>> {
        fullSyncCalls++
        return Result.success(courseChunkMap.toMap())
    }

    override suspend fun fetchAllExamChunksForSync(): Result<Map<String, List<ExamQuestionChunk>>> =
        Result.success(examChunkMap.toMap())

    override suspend fun fetchAllTextbookBooksForSync(): Result<List<TextbookBookData>> =
        Result.success(textbookBookMap.values.toList())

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
        val record = PaymentRequestRecord(
            id = "pay_fake_${paymentRequests.size + 1}",
            userId = uid,
            studentName = studentName,
            phoneNumber = phoneNumber,
            method = method,
            amountBirr = amountBirr,
            transactionRef = transactionRef,
            status = PaymentStatus.PENDING,
            screenshotBase64 = screenshotBase64,
            screenshotFileName = screenshotFileName,
            subscriptionPackage = subscriptionPackage,
            bankName = bankName,
            bankAccountNumber = bankAccountNumber,
        )
        paymentRequests.add(0, record)
        studentPaymentListeners[uid]?.forEach { it(paymentRequests.filter { r -> r.userId == uid }) }
        adminPaymentListeners.forEach { it(paymentRequests.toList()) }
        return Result.success(record)
    }

    override suspend fun savePaymentSettings(settings: PaymentSettings): Result<Unit> {
        paymentSettings = settings
        return Result.success(Unit)
    }

    override suspend fun reviewPaymentRequest(
        requestId: String,
        studentUid: String,
        approve: Boolean,
        reviewerUid: String,
        subscriptionPackage: SubscriptionPackage?,
    ): Result<Unit> {
        val nextStatus = if (approve) PaymentStatus.APPROVED else PaymentStatus.REJECTED
        for (i in paymentRequests.indices) {
            if (paymentRequests[i].id == requestId) {
                paymentRequests[i] = paymentRequests[i].copy(status = nextStatus)
            }
        }
        val existing = userProfiles[studentUid]
        if (existing != null) {
            setUserSnapshot(
                existing.copy(
                    paymentStatus = nextStatus.name,
                    subscriptionPackage = if (approve && subscriptionPackage != null) subscriptionPackage.name else existing.subscriptionPackage,
                ),
            )
        }
        studentPaymentListeners[studentUid]?.forEach { it(paymentRequests.filter { r -> r.userId == studentUid }) }
        adminPaymentListeners.forEach { it(paymentRequests.toList()) }
        return Result.success(Unit)
    }

    override suspend fun saveCustomCourse(course: Course): Result<Unit> {
        customCourses = customCourses.filterNot { it.id == course.id } + course.copy(lessons = emptyList(), notes = emptyList(), flashcards = emptyList())
        courseChunkMap[course.id] = CurriculumMapper.courseToContentChunks(course)
        return Result.success(Unit)
    }

    override suspend fun deleteCustomCourse(courseId: String): Result<Unit> {
        customCourses = customCourses.filterNot { it.id == courseId }
        courseChunkMap.remove(courseId)
        return Result.success(Unit)
    }

    override suspend fun saveCustomExam(exam: ExamItem): Result<Unit> {
        customExams = customExams.filterNot { it.id == exam.id } + exam.copy(questions = emptyList())
        examChunkMap[exam.id] = CurriculumMapper.examToQuestionChunks(exam)
        return Result.success(Unit)
    }

    override suspend fun deleteCustomExam(examId: String): Result<Unit> {
        customExams = customExams.filterNot { it.id == examId }
        examChunkMap.remove(examId)
        return Result.success(Unit)
    }
}
