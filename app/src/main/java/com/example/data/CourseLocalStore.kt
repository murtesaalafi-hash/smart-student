package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.ai.EnglishLessonEntry
import com.example.ai.GeneralKnowledgeEntry
import com.example.model.*
import java.io.BufferedInputStream
import java.io.BufferedWriter
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.OutputStreamWriter
import java.io.PushbackInputStream
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream

interface SmartCourseStorage {
    fun loadCourses(defaultSeed: () -> List<Course> = { emptyList() }): List<Course>
    fun saveCourses(courses: List<Course>)

    fun loadExams(): List<ExamItem> = emptyList()
    fun saveExams(exams: List<ExamItem>) {}

    fun loadAdditionalKnowledge(): List<AdditionalKnowledgeItem>
    fun saveAdditionalKnowledge(items: List<AdditionalKnowledgeItem>)

    fun loadTextbooks(defaultSeed: () -> List<TextbookItem> = { emptyList() }): List<TextbookItem> = defaultSeed()
    fun saveTextbooks(books: List<TextbookItem>) {}

    fun loadTextbookBooks(): List<TextbookBookData> = emptyList()
    fun saveTextbookBooks(books: List<TextbookBookData>) {}

    fun loadGeneralKnowledge(): List<GeneralKnowledgeEntry> = emptyList()
    fun saveGeneralKnowledge(entries: List<GeneralKnowledgeEntry>) {}

    fun loadEnglishLessons(): List<EnglishLessonEntry> = emptyList()
    fun saveEnglishLessons(lessons: List<EnglishLessonEntry>) {}

    fun loadCatalogMeta(): CatalogMeta? = null
    fun saveCatalogMeta(meta: CatalogMeta) {}

    fun loadPaymentRequests(): List<PaymentRequestRecord> = emptyList()
    fun savePaymentRequests(requests: List<PaymentRequestRecord>) {}

    fun loadPaymentSettings(): PaymentSettings? = null
    fun savePaymentSettings(settings: PaymentSettings) {}

    fun loadReferralSettings(): ReferralSettings? = null
    fun saveReferralSettings(settings: ReferralSettings) {}

    fun loadReferralRecords(): List<ReferralRecord> = emptyList()
    fun saveReferralRecords(records: List<ReferralRecord>) {}

    fun loadAppControlSettings(): AppControlSettings? = null
    fun saveAppControlSettings(settings: AppControlSettings) {}

    fun loadPendingSyncQueue(): List<PendingCloudSyncOp> = emptyList()
    fun savePendingSyncQueue(queue: List<PendingCloudSyncOp>) {}

    fun hasPersistedOfflinePack(): Boolean = false

    fun isSeedUpToDate(fingerprint: String): Boolean = false
    fun markSeedUpToDate(fingerprint: String) {}
}

data class PendingCloudSyncOp(
    val id: String,
    val opType: String,
    val targetId: String,
    val secondaryId: String = "",
    val approve: Boolean = false,
    val packageName: String = "",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val attempts: Int = 0,
    val lastError: String = "",
)

class InMemoryCourseStorage(
    seedCourses: List<Course> = emptyList(),
    seedTextbooks: List<TextbookItem> = emptyList(),
    seedExams: List<ExamItem> = emptyList(),
    seedTextbookBooks: List<TextbookBookData> = emptyList(),
    seedGeneralKnowledge: List<GeneralKnowledgeEntry> = emptyList(),
    seedEnglishLessons: List<EnglishLessonEntry> = emptyList(),
    seedCatalogMeta: CatalogMeta? = null,
) : SmartCourseStorage {
    private var courses: List<Course> = seedCourses
    private var exams: List<ExamItem> = seedExams
    private var additionalKnowledge: List<AdditionalKnowledgeItem> = emptyList()
    private var textbooks: List<TextbookItem> = seedTextbooks
    private var textbookBooks: List<TextbookBookData> = seedTextbookBooks
    private var generalKnowledge: List<GeneralKnowledgeEntry> = seedGeneralKnowledge
    private var englishLessons: List<EnglishLessonEntry> = seedEnglishLessons
    private var catalogMeta: CatalogMeta? = seedCatalogMeta
    private var paymentRequests: List<PaymentRequestRecord> = emptyList()
    private var paymentSettings: PaymentSettings? = null
    private var referralSettings: ReferralSettings? = null
    private var referralRecords: List<ReferralRecord> = emptyList()
    private var appControlSettings: AppControlSettings? = null
    private var pendingSyncQueue: List<PendingCloudSyncOp> = emptyList()

    override fun loadCourses(defaultSeed: () -> List<Course>): List<Course> =
        if (courses.isNotEmpty()) courses else defaultSeed()

    override fun saveCourses(courses: List<Course>) {
        this.courses = courses
    }

    override fun loadExams(): List<ExamItem> = exams
    override fun saveExams(exams: List<ExamItem>) {
        this.exams = exams
    }

    override fun loadAdditionalKnowledge(): List<AdditionalKnowledgeItem> = additionalKnowledge
    override fun saveAdditionalKnowledge(items: List<AdditionalKnowledgeItem>) {
        this.additionalKnowledge = items
    }

    override fun loadTextbooks(defaultSeed: () -> List<TextbookItem>): List<TextbookItem> =
        if (textbooks.isNotEmpty()) textbooks else defaultSeed()

    override fun saveTextbooks(books: List<TextbookItem>) {
        this.textbooks = books
    }

    override fun loadTextbookBooks(): List<TextbookBookData> = textbookBooks
    override fun saveTextbookBooks(books: List<TextbookBookData>) {
        this.textbookBooks = books
    }

    override fun loadGeneralKnowledge(): List<GeneralKnowledgeEntry> = generalKnowledge
    override fun saveGeneralKnowledge(entries: List<GeneralKnowledgeEntry>) {
        this.generalKnowledge = entries
    }

    override fun loadEnglishLessons(): List<EnglishLessonEntry> = englishLessons
    override fun saveEnglishLessons(lessons: List<EnglishLessonEntry>) {
        this.englishLessons = lessons
    }

    override fun loadCatalogMeta(): CatalogMeta? = catalogMeta
    override fun saveCatalogMeta(meta: CatalogMeta) {
        this.catalogMeta = meta
    }

    override fun loadPaymentRequests(): List<PaymentRequestRecord> = paymentRequests
    override fun savePaymentRequests(requests: List<PaymentRequestRecord>) {
        this.paymentRequests = requests
    }

    override fun loadPaymentSettings(): PaymentSettings? = paymentSettings
    override fun savePaymentSettings(settings: PaymentSettings) {
        this.paymentSettings = settings
    }

    override fun loadReferralSettings(): ReferralSettings? = referralSettings
    override fun saveReferralSettings(settings: ReferralSettings) {
        this.referralSettings = settings
    }

    override fun loadAppControlSettings(): AppControlSettings? = appControlSettings
    override fun saveAppControlSettings(settings: AppControlSettings) {
        this.appControlSettings = settings
    }

    override fun loadReferralRecords(): List<ReferralRecord> = referralRecords
    override fun saveReferralRecords(records: List<ReferralRecord>) {
        this.referralRecords = records
    }

    override fun loadPendingSyncQueue(): List<PendingCloudSyncOp> = pendingSyncQueue
    override fun savePendingSyncQueue(queue: List<PendingCloudSyncOp>) {
        this.pendingSyncQueue = queue
    }

    override fun hasPersistedOfflinePack(): Boolean =
        courses.isNotEmpty() && exams.isNotEmpty() && courses.all { it.lessons.isNotEmpty() }
}

class SharedPreferencesCourseStorage(context: Context) : SmartCourseStorage {
    private val appContext: Context = context.applicationContext ?: context
    private val storageLock = Any()
    internal val storeContext: Context
        get() = appContext

    init {
        LocalAssetSeedLoader.init(appContext)
    }

    private val prefs: SharedPreferences = appContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE,
    )
    private val storeDir: File by lazy {
        File(appContext.filesDir, "smart_student_store").apply { mkdirs() }
    }

    private val fileLocks = java.util.concurrent.ConcurrentHashMap<String, Any>()

    private fun lockFor(fileName: String): Any = fileLocks.computeIfAbsent(fileName) { Any() }

    override fun hasPersistedOfflinePack(): Boolean {
        val coursesFile = File(storeDir, FILE_COURSES_JSON)
        val examsFile = File(storeDir, FILE_EXAMS_JSON)
        val booksFile = File(storeDir, FILE_TEXTBOOK_BOOKS_JSON)
        return coursesFile.isFile && coursesFile.length() > 10L &&
            examsFile.isFile && examsFile.length() > 10L &&
            booksFile.isFile && booksFile.length() > 10L
    }

    override fun isSeedUpToDate(fingerprint: String): Boolean {
        if (fingerprint.isBlank()) return false
        return prefs.getString(KEY_SEED_FINGERPRINT, null) == fingerprint && hasPersistedOfflinePack()
    }

    override fun markSeedUpToDate(fingerprint: String) {
        if (fingerprint.isBlank()) return
        prefs.edit().putString(KEY_SEED_FINGERPRINT, fingerprint).apply()
    }

    private fun readBlobOrMigrate(fileName: String, legacyKey: String? = null): String? = synchronized(lockFor(fileName)) {
        val targetFile = File(storeDir, fileName)
        if (targetFile.exists() && targetFile.length() > 0L) {
            var wasPlain = false
            val decoded = runCatching {
                PushbackInputStream(BufferedInputStream(FileInputStream(targetFile), 65536), 2).use { pis ->
                    val b0 = pis.read()
                    val b1 = pis.read()
                    if (b0 != -1 && b1 != -1) {
                        pis.unread(b1)
                        pis.unread(b0)
                    } else if (b0 != -1) {
                        pis.unread(b0)
                    }
                    val isGzip = (b0 == 0x1F && b1 == 0x8B)
                    wasPlain = !isGzip
                    val stream = if (isGzip) GZIPInputStream(pis, 65536) else pis
                    stream.bufferedReader(Charsets.UTF_8).use { reader ->
                        val est = (targetFile.length().toInt() * if (isGzip) 4 else 1).coerceIn(4096, 16 * 1024 * 1024)
                        val sb = StringBuilder(est)
                        val buf = CharArray(65536)
                        while (true) {
                            val n = reader.read(buf)
                            if (n <= 0) break
                            sb.append(buf, 0, n)
                        }
                        sb.toString()
                    }
                }
            }.getOrNull()
            if (!decoded.isNullOrBlank()) {
                if (wasPlain) {
                    writeBlobAtomically(fileName, decoded)
                }
                return@synchronized decoded
            }
        }
        if (legacyKey != null) {
            val legacy = runCatching { prefs.getString(legacyKey, null) }.getOrNull()
            if (!legacy.isNullOrBlank()) {
                writeBlobAtomically(fileName, legacy)
                runCatching { prefs.edit().remove(legacyKey).apply() }
                return@synchronized legacy
            }
        }
        null
    }

    private fun writeBlobAtomically(fileName: String, content: String) {
        writeBlobStreaming(fileName) { writer -> writer.write(content) }
    }

    private fun writeBlobStreaming(fileName: String, writerBlock: (BufferedWriter) -> Unit) {
        synchronized(lockFor(fileName)) {
            runCatching {
                val targetFile = File(storeDir, fileName)
                val tmpFile = File(storeDir, "$fileName.${Thread.currentThread().id}.tmp")
                BufferedWriter(
                    OutputStreamWriter(GZIPOutputStream(FileOutputStream(tmpFile), 32768), Charsets.UTF_8),
                    32768,
                ).use { writer ->
                    writerBlock(writer)
                    writer.flush()
                }
                if (!tmpFile.renameTo(targetFile)) {
                    tmpFile.copyTo(targetFile, overwrite = true)
                    tmpFile.delete()
                }
            }
        }
    }

    override fun loadCourses(defaultSeed: () -> List<Course>): List<Course> {
        val raw = readBlobOrMigrate(FILE_COURSES_JSON, KEY_COURSES_JSON)
        if (raw.isNullOrBlank()) return defaultSeed()
        val parsed = runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { item ->
                CurriculumMapper.asMap(item)?.let { m ->
                    val course = CurriculumMapper.assembleCourse(m)
                    val lessons = CurriculumMapper.asList(m["lessons"]).mapIndexedNotNull { idx, lr ->
                        CurriculumMapper.asMap(lr)?.let { CurriculumMapper.lessonFromMap(it, idx) }
                    }
                    val notes = CurriculumMapper.asList(m["notes"]).mapIndexedNotNull { idx, nr ->
                        CurriculumMapper.asMap(nr)?.let { CurriculumMapper.noteFromMap(it, idx) }
                    }
                    val flashcards = CurriculumMapper.asList(m["flashcards"]).mapIndexedNotNull { idx, fr ->
                        CurriculumMapper.asMap(fr)?.let { CurriculumMapper.flashcardFromMap(it, idx) }
                    }
                    course.copy(
                        lessons = lessons.ifEmpty { course.lessons },
                        notes = notes.ifEmpty { course.notes },
                        flashcards = flashcards.ifEmpty { course.flashcards },
                    )
                }
            }.filterNot { it.id == "course_g12_ai" || it.id.isBlank() }
        }.getOrDefault(emptyList())
        return parsed.ifEmpty { defaultSeed() }
    }

    override fun saveCourses(courses: List<Course>) {
        writeBlobStreaming(FILE_COURSES_JSON) { writer ->
            writer.write("[")
            courses.forEachIndexed { idx, c ->
                if (idx > 0) writer.write(",")
                val map = CurriculumMapper.courseToMetadataMap(c, chunkCount = 0).toMutableMap()
                map["progressPercent"] = c.progressPercent
                map["isEnrolled"] = c.isEnrolled
                map["isFavorite"] = c.isFavorite
                map["isDownloaded"] = c.isDownloaded
                map["lessons"] = c.lessons.map { l ->
                    CurriculumMapper.lessonToMap(l).toMutableMap().apply {
                        put("isCompleted", l.isCompleted)
                        put("isLocked", l.isLocked)
                    }
                }
                map["notes"] = c.notes.map { n ->
                    CurriculumMapper.noteToMap(n).toMutableMap().apply {
                        put("isBookmarked", n.isBookmarked)
                        put("isRead", n.isRead)
                    }
                }
                map["flashcards"] = c.flashcards.map { fc ->
                    CurriculumMapper.flashcardToMap(fc).toMutableMap().apply {
                        put("isKnown", fc.isKnown)
                        put("needsRevision", fc.needsRevision)
                    }
                }
                map["videos"] = c.videos.map { v ->
                    CurriculumMapper.videoToMap(v).toMutableMap().apply {
                        put("watchProgress", v.watchProgress.toDouble())
                        put("isCompleted", v.isCompleted)
                    }
                }
                CurriculumMapper.writeJsonTo(map, writer)
            }
            writer.write("]")
        }
    }

    override fun loadExams(): List<ExamItem> {
        val raw = readBlobOrMigrate(FILE_EXAMS_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { entry ->
                CurriculumMapper.asMap(entry)?.let { CurriculumMapper.assembleExam(it) }
            }.filter { it.id.isNotBlank() }
        }.getOrDefault(emptyList())
    }

    override fun saveExams(exams: List<ExamItem>) {
        writeBlobStreaming(FILE_EXAMS_JSON) { writer ->
            writer.write("[")
            exams.forEachIndexed { idx, ex ->
                if (idx > 0) writer.write(",")
                val map = CurriculumMapper.examToMetadataMap(ex, chunkCount = 0).toMutableMap().apply {
                    put("status", ex.status.name)
                    put("questions", ex.questions.map { CurriculumMapper.questionToMap(it) })
                }
                CurriculumMapper.writeJsonTo(map, writer)
            }
            writer.write("]")
        }
    }

    override fun loadAdditionalKnowledge(): List<AdditionalKnowledgeItem> {
        val raw = readBlobOrMigrate(FILE_ADDITIONAL_JSON, KEY_ADDITIONAL_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { entry ->
                val m = CurriculumMapper.asMap(entry) ?: return@mapNotNull null
                val id = m["id"] as? String ?: return@mapNotNull null
                val title = m["title"] as? String ?: ""
                val grade = runCatching {
                    GradeLevel.valueOf(m["grade"] as? String ?: GradeLevel.GRADE_12.name)
                }.getOrDefault(GradeLevel.GRADE_12)
                AdditionalKnowledgeItem(
                    id = id,
                    title = title,
                    grade = grade,
                    subject = m["subject"] as? String ?: "General",
                    topic = m["topic"] as? String ?: title,
                    content = m["content"] as? String ?: "",
                    keyPoints = m["keyPoints"] as? String ?: "",
                    exampleOrFormula = m["exampleOrFormula"] as? String ?: "",
                    keywords = CurriculumMapper.asStringList(m["keywords"]),
                    sourceTypeLabel = m["sourceTypeLabel"] as? String ?: "Additional Reference",
                    languageCode = m["languageCode"] as? String ?: "en",
                    createdAtMillis = CurriculumMapper.asLong(m["createdAtMillis"], System.currentTimeMillis()),
                    updatedAtMillis = CurriculumMapper.asLong(m["updatedAtMillis"], System.currentTimeMillis()),
                )
            }
        }.getOrDefault(emptyList())
    }

    override fun saveAdditionalKnowledge(items: List<AdditionalKnowledgeItem>) {
        val serialized = items.map { item ->
            linkedMapOf(
                "id" to item.id,
                "title" to item.title,
                "grade" to item.grade.name,
                "subject" to item.subject,
                "topic" to item.topic,
                "content" to item.content,
                "keyPoints" to item.keyPoints,
                "exampleOrFormula" to item.exampleOrFormula,
                "keywords" to item.keywords,
                "sourceTypeLabel" to item.sourceTypeLabel,
                "languageCode" to item.languageCode,
                "createdAtMillis" to item.createdAtMillis,
                "updatedAtMillis" to item.updatedAtMillis,
            )
        }
        writeBlobAtomically(FILE_ADDITIONAL_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadTextbooks(defaultSeed: () -> List<TextbookItem>): List<TextbookItem> {
        val raw = readBlobOrMigrate(FILE_TEXTBOOKS_JSON, KEY_TEXTBOOKS_JSON)
        if (raw.isNullOrBlank()) return defaultSeed()
        val parsed = runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { entry ->
                CurriculumMapper.asMap(entry)?.let { CurriculumMapper.textbookFromMap(it) }
            }.filter { it.id.isNotBlank() }
        }.getOrDefault(emptyList())
        return parsed.ifEmpty { defaultSeed() }
    }

    override fun saveTextbooks(books: List<TextbookItem>) {
        writeBlobAtomically(FILE_TEXTBOOKS_JSON, CurriculumMapper.toJson(books.map { CurriculumMapper.textbookToMap(it) }))
    }

    override fun loadTextbookBooks(): List<TextbookBookData> {
        val raw = readBlobOrMigrate(FILE_TEXTBOOK_BOOKS_JSON) ?: return emptyList()
        return runCatching {
            val unitMaps = CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull {
                CurriculumMapper.asMap(it)
            }
            CurriculumMapper.textbookBooksFromUnitMaps(unitMaps)
        }.getOrDefault(emptyList())
    }

    override fun saveTextbookBooks(books: List<TextbookBookData>) {
        writeBlobStreaming(FILE_TEXTBOOK_BOOKS_JSON) { writer ->
            writer.write("[")
            var first = true
            books.forEach { book ->
                CurriculumMapper.textbookBookToUnitMaps(book).forEach { unitMap ->
                    if (!first) writer.write(",")
                    first = false
                    CurriculumMapper.writeJsonTo(unitMap, writer)
                }
            }
            writer.write("]")
        }
    }

    override fun loadGeneralKnowledge(): List<GeneralKnowledgeEntry> {
        val raw = readBlobOrMigrate(FILE_AI_KNOWLEDGE_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { item ->
                CurriculumMapper.asMap(item)?.let { CurriculumMapper.generalKnowledgeFromMap(it) }
            }
        }.getOrDefault(emptyList())
    }

    override fun saveGeneralKnowledge(entries: List<GeneralKnowledgeEntry>) {
        synchronized(storageLock) {
            val existingEng = loadEnglishLessons()
            val combined = entries.map { CurriculumMapper.generalKnowledgeToMap(it) } +
                existingEng.map { CurriculumMapper.englishLessonToMap(it) }
            writeBlobAtomically(FILE_AI_KNOWLEDGE_JSON, CurriculumMapper.toJson(combined))
        }
    }

    override fun loadEnglishLessons(): List<EnglishLessonEntry> {
        val raw = readBlobOrMigrate(FILE_AI_KNOWLEDGE_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { item ->
                CurriculumMapper.asMap(item)?.let { CurriculumMapper.englishLessonFromMap(it) }
            }
        }.getOrDefault(emptyList())
    }

    override fun saveEnglishLessons(lessons: List<EnglishLessonEntry>) {
        synchronized(storageLock) {
            val existingGk = loadGeneralKnowledge()
            val combined = existingGk.map { CurriculumMapper.generalKnowledgeToMap(it) } +
                lessons.map { CurriculumMapper.englishLessonToMap(it) }
            writeBlobAtomically(FILE_AI_KNOWLEDGE_JSON, CurriculumMapper.toJson(combined))
        }
    }

    override fun loadCatalogMeta(): CatalogMeta? {
        val raw = readBlobOrMigrate(FILE_CATALOG_META_JSON) ?: return null
        return runCatching {
            CurriculumMapper.asMap(CurriculumMapper.parseJson(raw))?.let { CurriculumMapper.catalogMetaFromMap(it) }
        }.getOrNull()
    }

    override fun saveCatalogMeta(meta: CatalogMeta) {
        writeBlobAtomically(FILE_CATALOG_META_JSON, CurriculumMapper.toJson(CurriculumMapper.catalogMetaToMap(meta)))
    }

    override fun loadPaymentRequests(): List<PaymentRequestRecord> {
        val raw = readBlobOrMigrate(FILE_PAYMENT_REQUESTS_JSON, KEY_PAYMENT_REQUESTS_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { entry ->
                val m = CurriculumMapper.asMap(entry) ?: return@mapNotNull null
                val id = m["id"] as? String ?: return@mapNotNull null
                val method = runCatching {
                    PaymentMethod.valueOf(m["method"] as? String ?: PaymentMethod.TELEBIRR.name)
                }.getOrDefault(PaymentMethod.TELEBIRR)
                val status = runCatching {
                    PaymentStatus.valueOf(m["status"] as? String ?: PaymentStatus.PENDING.name)
                }.getOrDefault(PaymentStatus.PENDING)
                val pkg = runCatching {
                    val rawPkg = m["subscriptionPackage"] as? String
                    if (!rawPkg.isNullOrBlank()) SubscriptionPackage.valueOf(rawPkg)
                    else if (CurriculumMapper.asInt(m["amountBirr"], 300) >= SubscriptionPackage.PREMIUM.priceBirr) SubscriptionPackage.PREMIUM
                    else SubscriptionPackage.BASIC
                }.getOrDefault(SubscriptionPackage.BASIC)
                PaymentRequestRecord(
                    id = id,
                    userId = m["userId"] as? String ?: "",
                    studentName = m["studentName"] as? String ?: "Student",
                    phoneNumber = m["phoneNumber"] as? String ?: "",
                    method = method,
                    amountBirr = CurriculumMapper.asInt(m["amountBirr"], 300),
                    transactionRef = m["transactionRef"] as? String ?: "",
                    status = status,
                    createdAtMillis = CurriculumMapper.asLong(m["createdAtMillis"], 0L),
                    screenshotBase64 = m["screenshotBase64"] as? String ?: "",
                    screenshotFileName = m["screenshotFileName"] as? String ?: "",
                    subscriptionPackage = pkg,
                    bankName = m["bankName"] as? String ?: "",
                    bankAccountNumber = m["bankAccountNumber"] as? String ?: "",
                    referredByCode = m["referredByCode"] as? String ?: "",
                    referredByName = m["referredByName"] as? String ?: "",
                    commissionBirr = CurriculumMapper.asInt(m["commissionBirr"], 0),
                )
            }
        }.getOrDefault(emptyList())
    }

    override fun savePaymentRequests(requests: List<PaymentRequestRecord>) {
        val serialized = requests.map { req ->
            linkedMapOf(
                "id" to req.id,
                "userId" to req.userId,
                "studentName" to req.studentName,
                "phoneNumber" to req.phoneNumber,
                "method" to req.method.name,
                "amountBirr" to req.amountBirr,
                "transactionRef" to req.transactionRef,
                "status" to req.status.name,
                "createdAtMillis" to req.createdAtMillis,
                "screenshotBase64" to req.screenshotBase64,
                "screenshotFileName" to req.screenshotFileName,
                "subscriptionPackage" to req.subscriptionPackage.name,
                "bankName" to req.bankName,
                "bankAccountNumber" to req.bankAccountNumber,
                "referredByCode" to req.referredByCode,
                "referredByName" to req.referredByName,
                "commissionBirr" to req.commissionBirr,
            )
        }
        writeBlobAtomically(FILE_PAYMENT_REQUESTS_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadPaymentSettings(): PaymentSettings? {
        val raw = readBlobOrMigrate(FILE_PAYMENT_SETTINGS_JSON) ?: return null
        return runCatching {
            val m = CurriculumMapper.asMap(CurriculumMapper.parseJson(raw)) ?: return@runCatching null
            val subjMap = CurriculumMapper.asMap(m["subjectPaymentEnabled"])?.entries
                ?.mapNotNull { (k, v) -> (k as? String)?.let { sk -> (v as? Boolean)?.let { b -> sk to b } } }
                ?.toMap().orEmpty()
            val entMap = CurriculumMapper.asMap(m["entranceExamSubjectYearPaymentEnabled"])?.entries
                ?.mapNotNull { (k, v) -> (k as? String)?.let { sk -> (v as? Boolean)?.let { b -> sk to b } } }
                ?.toMap().orEmpty()
            val bankAccountsList = CurriculumMapper.asList(m["bankAccounts"]).mapNotNull { entry ->
                val bm = CurriculumMapper.asMap(entry) ?: return@mapNotNull null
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
            }
            PaymentSettings(
                paymentEnabled = m["paymentEnabled"] as? Boolean ?: false,
                amountBirr = CurriculumMapper.asInt(m["amountBirr"], 300),
                ebirrEnabled = m["ebirrEnabled"] as? Boolean ?: true,
                ebirrAccount = m["ebirrAccount"] as? String ?: "+251 91 000 0001",
                telebirrEnabled = m["telebirrEnabled"] as? Boolean ?: true,
                telebirrAccount = m["telebirrAccount"] as? String ?: "+251 91 000 0002",
                bankAccounts = bankAccountsList,
                subjectPaymentEnabled = subjMap,
                entranceExamSubjectYearPaymentEnabled = entMap,
            )
        }.getOrNull()
    }

    override fun savePaymentSettings(settings: PaymentSettings) {
        val serializedBanks = settings.bankAccounts.map { bank ->
            linkedMapOf(
                "id" to bank.id,
                "bankName" to bank.bankName,
                "accountNumber" to bank.accountNumber,
                "accountHolderName" to bank.accountHolderName,
                "isEnabled" to bank.isEnabled,
            )
        }
        val serialized = linkedMapOf(
            "paymentEnabled" to settings.paymentEnabled,
            "amountBirr" to settings.amountBirr,
            "ebirrEnabled" to settings.ebirrEnabled,
            "ebirrAccount" to settings.ebirrAccount,
            "telebirrEnabled" to settings.telebirrEnabled,
            "telebirrAccount" to settings.telebirrAccount,
            "bankAccounts" to serializedBanks,
            "subjectPaymentEnabled" to settings.subjectPaymentEnabled,
            "entranceExamSubjectYearPaymentEnabled" to settings.entranceExamSubjectYearPaymentEnabled,
        )
        writeBlobAtomically(FILE_PAYMENT_SETTINGS_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadReferralSettings(): ReferralSettings? {
        val raw = readBlobOrMigrate(FILE_REFERRAL_SETTINGS_JSON) ?: return null
        return runCatching {
            val m = CurriculumMapper.asMap(CurriculumMapper.parseJson(raw)) ?: return@runCatching null
            val defaultNow = System.currentTimeMillis()
            val duration = CurriculumMapper.asInt(m["durationDays"], 30).coerceIn(1, 365)
            val start = CurriculumMapper.asLong(m["startsAtMillis"], defaultNow)
            val expires = CurriculumMapper.asLong(m["expiresAtMillis"], start + duration * ReferralSettings.MILLIS_PER_DAY)
            ReferralSettings(
                enabled = m["enabled"] as? Boolean ?: true,
                commissionPercent = CurriculumMapper.asInt(m["commissionPercent"], ReferralSettings.DEFAULT_COMMISSION_PERCENT).coerceIn(1, 50),
                durationDays = duration,
                startsAtMillis = start,
                expiresAtMillis = expires,
                rewardPaidInvitesTarget = CurriculumMapper.asInt(m["rewardPaidInvitesTarget"], ReferralSettings.DEFAULT_REWARD_TARGET).coerceIn(1, 500),
            )
        }.getOrNull()
    }

    override fun saveReferralSettings(settings: ReferralSettings) {
        val serialized = linkedMapOf(
            "enabled" to settings.enabled,
            "commissionPercent" to settings.commissionPercent,
            "durationDays" to settings.durationDays,
            "startsAtMillis" to settings.startsAtMillis,
            "expiresAtMillis" to settings.expiresAtMillis,
            "rewardPaidInvitesTarget" to settings.rewardPaidInvitesTarget,
        )
        writeBlobAtomically(FILE_REFERRAL_SETTINGS_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadReferralRecords(): List<ReferralRecord> {
        val raw = readBlobOrMigrate(FILE_REFERRAL_RECORDS_JSON) ?: return emptyList()
        return runCatching {
            CurriculumMapper.asList(CurriculumMapper.parseJson(raw)).mapNotNull { entry ->
                val m = CurriculumMapper.asMap(entry) ?: return@mapNotNull null
                val id = (m["id"] as? String)?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
                ReferralRecord(
                    id = id,
                    referralCode = m["referralCode"] as? String ?: "",
                    ownerAccountId = m["ownerAccountId"] as? String ?: "",
                    ownerName = m["ownerName"] as? String ?: "Student",
                    referredAccountId = m["referredAccountId"] as? String ?: "",
                    referredName = m["referredName"] as? String ?: "Student",
                    referredPhone = m["referredPhone"] as? String ?: "",
                    paidAmountBirr = CurriculumMapper.asInt(m["paidAmountBirr"], 0),
                    commissionPercent = CurriculumMapper.asInt(m["commissionPercent"], ReferralSettings.DEFAULT_COMMISSION_PERCENT),
                    commissionBirr = CurriculumMapper.asInt(m["commissionBirr"], 0),
                    isApprovedAndPaid = m["isApprovedAndPaid"] as? Boolean ?: false,
                    createdAtLabel = m["createdAtLabel"] as? String ?: "Just now",
                    updatedAtMillis = CurriculumMapper.asLong(m["updatedAtMillis"], 0L),
                )
            }
        }.getOrDefault(emptyList())
    }

    override fun saveReferralRecords(records: List<ReferralRecord>) {
        val serialized = records.map { rec ->
            linkedMapOf(
                "id" to rec.id,
                "referralCode" to rec.referralCode,
                "ownerAccountId" to rec.ownerAccountId,
                "ownerName" to rec.ownerName,
                "referredAccountId" to rec.referredAccountId,
                "referredName" to rec.referredName,
                "referredPhone" to rec.referredPhone,
                "paidAmountBirr" to rec.paidAmountBirr,
                "commissionPercent" to rec.commissionPercent,
                "commissionBirr" to rec.commissionBirr,
                "isApprovedAndPaid" to rec.isApprovedAndPaid,
                "createdAtLabel" to rec.createdAtLabel,
                "updatedAtMillis" to rec.updatedAtMillis,
            )
        }
        writeBlobAtomically(FILE_REFERRAL_RECORDS_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadAppControlSettings(): AppControlSettings? {
        val raw = readBlobOrMigrate(FILE_APP_CONTROLS_JSON) ?: return null
        return runCatching {
            val m = CurriculumMapper.asMap(CurriculumMapper.parseJson(raw)) ?: return null
            val defaults = AppControlSettings()
            AppControlSettings(
                paymentsEnabled = m["paymentsEnabled"] as? Boolean ?: defaults.paymentsEnabled,
                registrationEnabled = m["registrationEnabled"] as? Boolean ?: defaults.registrationEnabled,
                freePreviewEnabled = m["freePreviewEnabled"] as? Boolean ?: defaults.freePreviewEnabled,
                quizzesEnabled = m["quizzesEnabled"] as? Boolean ?: defaults.quizzesEnabled,
                examsEnabled = m["examsEnabled"] as? Boolean ?: defaults.examsEnabled,
                textbooksEnabled = m["textbooksEnabled"] as? Boolean ?: defaults.textbooksEnabled,
                notesAndFlashcardsEnabled = m["notesAndFlashcardsEnabled"] as? Boolean ?: defaults.notesAndFlashcardsEnabled,
                aiAssistantEnabled = m["aiAssistantEnabled"] as? Boolean ?: defaults.aiAssistantEnabled,
                studyPlannerEnabled = m["studyPlannerEnabled"] as? Boolean ?: defaults.studyPlannerEnabled,
                telegramAutoJoinOnRegister = m["telegramAutoJoinOnRegister"] as? Boolean ?: defaults.telegramAutoJoinOnRegister,
                showTelegramBannerOnAuth = m["showTelegramBannerOnAuth"] as? Boolean ?: defaults.showTelegramBannerOnAuth,
                telegramChannelHandle = m["telegramChannelHandle"] as? String ?: defaults.telegramChannelHandle,
                telegramChannelUrl = m["telegramChannelUrl"] as? String ?: defaults.telegramChannelUrl,
                maintenanceBannerMessage = m["maintenanceBannerMessage"] as? String ?: defaults.maintenanceBannerMessage,
            )
        }.getOrNull()
    }

    override fun saveAppControlSettings(settings: AppControlSettings) {
        val serialized = linkedMapOf(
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
            "telegramChannelHandle" to settings.normalizedTelegramHandle(),
            "telegramChannelUrl" to settings.normalizedTelegramUrl(),
            "maintenanceBannerMessage" to settings.maintenanceBannerMessage.trim(),
        )
        writeBlobAtomically(FILE_APP_CONTROLS_JSON, CurriculumMapper.toJson(serialized))
    }

    override fun loadPendingSyncQueue(): List<PendingCloudSyncOp> {
        val raw = readBlobOrMigrate(FILE_PENDING_SYNC_QUEUE_JSON) ?: return emptyList()
        return runCatching {
            val list = CurriculumMapper.asList(CurriculumMapper.parseJson(raw))
            list.mapNotNull { entry ->
                val m = CurriculumMapper.asMap(entry) ?: return@mapNotNull null
                val id = m["id"] as? String ?: return@mapNotNull null
                val opType = m["opType"] as? String ?: return@mapNotNull null
                val targetId = m["targetId"] as? String ?: ""
                PendingCloudSyncOp(
                    id = id,
                    opType = opType,
                    targetId = targetId,
                    secondaryId = m["secondaryId"] as? String ?: "",
                    approve = m["approve"] as? Boolean ?: false,
                    packageName = m["packageName"] as? String ?: "",
                    createdAtMillis = CurriculumMapper.asLong(m["createdAtMillis"], System.currentTimeMillis()),
                    attempts = CurriculumMapper.asInt(m["attempts"], 0),
                    lastError = m["lastError"] as? String ?: "",
                )
            }
        }.getOrDefault(emptyList())
    }

    override fun savePendingSyncQueue(queue: List<PendingCloudSyncOp>) {
        val serialized = queue.map { op ->
            linkedMapOf<String, Any?>(
                "id" to op.id,
                "opType" to op.opType,
                "targetId" to op.targetId,
                "secondaryId" to op.secondaryId,
                "approve" to op.approve,
                "packageName" to op.packageName,
                "createdAtMillis" to op.createdAtMillis,
                "attempts" to op.attempts,
                "lastError" to op.lastError,
            )
        }
        writeBlobAtomically(FILE_PENDING_SYNC_QUEUE_JSON, CurriculumMapper.toJson(serialized))
    }

    companion object {
        private const val PREFS_NAME = "smart_student_course_store"
        private const val KEY_COURSES_JSON = "courses_json_v1"
        private const val KEY_ADDITIONAL_JSON = "additional_knowledge_json_v1"
        private const val KEY_TEXTBOOKS_JSON = "textbooks_json_v1"
        private const val KEY_PAYMENT_REQUESTS_JSON = "payment_requests_json_v1"
        private const val KEY_SEED_FINGERPRINT = "seed_fingerprint_v1"
        private const val FILE_COURSES_JSON = "courses_v1.json"
        private const val FILE_EXAMS_JSON = "exams_v1.json"
        private const val FILE_ADDITIONAL_JSON = "additional_knowledge_v1.json"
        private const val FILE_TEXTBOOKS_JSON = "textbooks_v1.json"
        private const val FILE_TEXTBOOK_BOOKS_JSON = "textbook_books_v1.json"
        private const val FILE_AI_KNOWLEDGE_JSON = "ai_knowledge_v1.json"
        private const val FILE_CATALOG_META_JSON = "catalog_meta_v1.json"
        private const val FILE_PAYMENT_REQUESTS_JSON = "payment_requests_v1.json"
        private const val FILE_PAYMENT_SETTINGS_JSON = "payment_settings_v1.json"
        private const val FILE_REFERRAL_SETTINGS_JSON = "referral_settings_v1.json"
        private const val FILE_REFERRAL_RECORDS_JSON = "referral_records_v1.json"
        private const val FILE_APP_CONTROLS_JSON = "app_controls_v1.json"
        private const val FILE_PENDING_SYNC_QUEUE_JSON = "pending_sync_queue_v1.json"
    }
}
