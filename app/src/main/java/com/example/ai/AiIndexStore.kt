package com.example.ai

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.model.*
import org.json.JSONArray
import org.json.JSONObject

data class IndexedKnowledgeEntry(
    val docKey: String,
    val sourceKind: String, // "COURSE" or "ADDITIONAL"
    val courseId: String = "",
    val lessonId: String = "",
    val noteId: String = "",
    val additionalId: String = "",
    val gradeNumber: Int = 12,
    val subject: String = "",
    val courseTitle: String = "",
    val chapterTitle: String = "",
    val lessonTitle: String = "",
    val formulaText: String = "",
    val exampleText: String = "",
    val bodyText: String = "",
    val keywordsText: String = "",
    val isPublished: Boolean = true,
    val isAdminPrivate: Boolean = false,
    val isDownloaded: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis(),
)

data class IndexedSearchHit(
    val entry: IndexedKnowledgeEntry,
    val score: Double,
)

data class PendingSyncTaskRecord(
    val taskId: String,
    val eventType: String,
    val payloadId: String,
    val attempts: Int,
    val lastError: String,
    val createdAtMillis: Long,
)

interface AiIndexStore {
    val ftsModeName: String

    fun upsertEntriesTransactional(entries: List<IndexedKnowledgeEntry>)
    fun deleteByDocKey(docKey: String)
    fun deleteByCourseId(courseId: String)
    fun deleteByLessonId(courseId: String, lessonId: String)
    fun deleteByAdditionalId(additionalId: String)
    fun replaceCourseEntries(courseId: String, entries: List<IndexedKnowledgeEntry>)
    fun replaceAllEntries(entries: List<IndexedKnowledgeEntry>)

    fun searchEntries(
        query: String,
        gradeFilter: GradeLevel? = null,
        subjectFilter: String? = null,
        includeUnpublishedOrPrivate: Boolean = false,
        offlineOnly: Boolean = false,
        limit: Int = 18,
    ): List<IndexedSearchHit>

    fun getAllEntries(): List<IndexedKnowledgeEntry>
    fun getSyncStatus(): AiSyncStatus

    fun recordPendingSyncTask(task: PendingSyncTaskRecord)
    fun getPendingSyncTasks(): List<PendingSyncTaskRecord>
    fun removePendingSyncTask(taskId: String)

    fun saveConversation(session: AiConversationSession)
    fun loadConversations(): List<AiConversationSession>
    fun deleteConversation(conversationId: String)

    fun measureStorageBytes(): Long
}

class InMemoryAiIndexStore : AiIndexStore {
    override val ftsModeName: String = "IN_MEMORY_FTS"
    private val lock = Any()
    private val entries = linkedMapOf<String, IndexedKnowledgeEntry>()
    private val pendingTasks = linkedMapOf<String, PendingSyncTaskRecord>()
    private val conversations = linkedMapOf<String, AiConversationSession>()
    @Volatile
    private var lastSyncMillis: Long = 0L

    override fun upsertEntriesTransactional(entries: List<IndexedKnowledgeEntry>) = synchronized(lock) {
        entries.forEach { this.entries[it.docKey] = it }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun deleteByDocKey(docKey: String) = synchronized(lock) {
        entries.remove(docKey)
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun deleteByCourseId(courseId: String) = synchronized(lock) {
        entries.entries.removeAll { it.value.courseId == courseId }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun deleteByLessonId(courseId: String, lessonId: String) = synchronized(lock) {
        entries.entries.removeAll { it.value.courseId == courseId && it.value.lessonId == lessonId }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun deleteByAdditionalId(additionalId: String) = synchronized(lock) {
        entries.entries.removeAll { it.value.additionalId == additionalId }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun replaceCourseEntries(courseId: String, entries: List<IndexedKnowledgeEntry>) = synchronized(lock) {
        this.entries.entries.removeAll { it.value.courseId == courseId }
        entries.forEach { this.entries[it.docKey] = it }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun replaceAllEntries(entries: List<IndexedKnowledgeEntry>) = synchronized(lock) {
        this.entries.clear()
        entries.forEach { this.entries[it.docKey] = it }
        lastSyncMillis = System.currentTimeMillis()
    }

    override fun searchEntries(
        query: String,
        gradeFilter: GradeLevel?,
        subjectFilter: String?,
        includeUnpublishedOrPrivate: Boolean,
        offlineOnly: Boolean,
        limit: Int,
    ): List<IndexedSearchHit> = synchronized(lock) {
        val tokens = tokenizeSearchTerms(query)
        entries.values
            .asSequence()
            .filter { entry ->
                val visible = includeUnpublishedOrPrivate || (entry.isPublished && !entry.isAdminPrivate)
                val offlineAllowed = !offlineOnly || entry.sourceKind == "ADDITIONAL" || entry.isDownloaded
                val gradeOk = gradeFilter == null || entry.gradeNumber == gradeFilter.number
                val subjectOk = subjectFilter.isNullOrBlank() || entry.subject.equals(subjectFilter, ignoreCase = true)
                visible && offlineAllowed && gradeOk && subjectOk
            }
            .mapNotNull { entry ->
                val score = scoreEntryMatch(entry, query, tokens)
                if (score > 0.0 || tokens.isEmpty()) IndexedSearchHit(entry, score) else null
            }
            .sortedByDescending { it.score }
            .take(limit)
            .toList()
    }

    override fun getAllEntries(): List<IndexedKnowledgeEntry> = synchronized(lock) {
        entries.values.toList()
    }

    override fun getSyncStatus(): AiSyncStatus = synchronized(lock) {
        val all = entries.values
        val courses = all.map { it.courseId }.filter { it.isNotBlank() }.distinct().size
        val lessons = all.count { it.sourceKind == "COURSE" && it.lessonId.isNotBlank() }
        val additional = all.count { it.sourceKind == "ADDITIONAL" }
        val textBytes = all.sumOf {
            (it.courseTitle.length + it.lessonTitle.length + it.bodyText.length + it.formulaText.length) * 2L
        }
        AiSyncStatus(
            indexedCourseCount = courses,
            indexedLessonCount = lessons,
            indexedAdditionalCount = additional,
            pendingRetryCount = pendingTasks.size,
            lastSyncMillis = lastSyncMillis,
            storageSizeBytes = textBytes,
            ftsMode = ftsModeName,
            lastError = pendingTasks.values.firstOrNull()?.lastError,
        )
    }

    override fun recordPendingSyncTask(task: PendingSyncTaskRecord) = synchronized(lock) {
        pendingTasks[task.taskId] = task
    }

    override fun getPendingSyncTasks(): List<PendingSyncTaskRecord> = synchronized(lock) {
        pendingTasks.values.toList()
    }

    override fun removePendingSyncTask(taskId: String) = synchronized(lock) {
        pendingTasks.remove(taskId)
        Unit
    }

    override fun saveConversation(session: AiConversationSession) = synchronized(lock) {
        conversations[session.id] = session
    }

    override fun loadConversations(): List<AiConversationSession> = synchronized(lock) {
        conversations.values.sortedByDescending { it.updatedAtMillis }
    }

    override fun deleteConversation(conversationId: String) = synchronized(lock) {
        conversations.remove(conversationId)
        Unit
    }

    override fun measureStorageBytes(): Long = synchronized(lock) {
        entries.values.sumOf {
            (it.courseTitle.length + it.lessonTitle.length + it.bodyText.length + it.formulaText.length) * 2L
        }
    }
}

class AiKnowledgeIndexDb(context: Context) :
    SQLiteOpenHelper(context.applicationContext, DB_NAME, null, DB_VERSION),
    AiIndexStore {

    private val appContext: Context = context.applicationContext
    private val dbLock = Any()
    @Volatile
    private var closeRequested: Boolean = false
    @Volatile
    private var isClosed: Boolean = false
    @Volatile
    private var detectedFtsMode: String = "LIKE_FALLBACK"
    private var lastSyncMillis: Long = 0L

    init {
        runCatching { setWriteAheadLoggingEnabled(true) }
    }

    override fun close() {
        closeRequested = true
        synchronized(dbLock) {
            if (isClosed) return
            isClosed = true
            runCatching { super.close() }
        }
    }

    private inline fun <T> withDbRead(defaultValue: T, block: (SQLiteDatabase) -> T): T {
        synchronized(dbLock) {
            if (isClosed) return defaultValue
            return runCatching {
                val db = readableDatabase
                if (isClosed || !db.isOpen) defaultValue else block(db)
            }.getOrDefault(defaultValue)
        }
    }

    private inline fun withDbWrite(block: (SQLiteDatabase) -> Unit) {
        synchronized(dbLock) {
            if (isClosed || closeRequested) return
            runCatching {
                val db = writableDatabase
                if (!isClosed && !closeRequested && db.isOpen) {
                    block(db)
                }
            }
        }
    }

    private inline fun withDbTransaction(
        abortOnCloseRequested: Boolean = true,
        block: (SQLiteDatabase) -> Boolean,
    ) {
        synchronized(dbLock) {
            if (isClosed || (abortOnCloseRequested && closeRequested)) return
            runCatching {
                val db = writableDatabase
                if (isClosed || !db.isOpen) return
                db.beginTransaction()
                try {
                    val shouldCommit = block(db)
                    if (shouldCommit && !isClosed && !(abortOnCloseRequested && closeRequested) && db.isOpen) {
                        db.setTransactionSuccessful()
                    }
                } finally {
                    if (db.isOpen && db.inTransaction()) {
                        runCatching { db.endTransaction() }
                    }
                }
            }
        }
    }

    override val ftsModeName: String
        get() {
            // Ensure DB is initialized so FTS probe has run
            withDbRead(detectedFtsMode) { detectedFtsMode }
            return detectedFtsMode
        }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TBL_INDEX (
                doc_key TEXT PRIMARY KEY,
                source_kind TEXT NOT NULL,
                course_id TEXT NOT NULL,
                lesson_id TEXT NOT NULL,
                note_id TEXT NOT NULL,
                additional_id TEXT NOT NULL,
                grade_number INTEGER NOT NULL,
                subject TEXT NOT NULL,
                course_title TEXT NOT NULL,
                chapter_title TEXT NOT NULL,
                lesson_title TEXT NOT NULL,
                formula_text TEXT NOT NULL,
                example_text TEXT NOT NULL,
                body_text TEXT NOT NULL,
                keywords_text TEXT NOT NULL,
                is_published INTEGER NOT NULL,
                is_admin_private INTEGER NOT NULL,
                is_downloaded INTEGER NOT NULL,
                updated_at INTEGER NOT NULL
            )
            """.trimIndent(),
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_knowledge_course ON $TBL_INDEX(course_id)")
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_knowledge_lesson ON $TBL_INDEX(course_id, lesson_id)")

        createFtsTable(db)

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TBL_RETRY (
                task_id TEXT PRIMARY KEY,
                event_type TEXT NOT NULL,
                payload_id TEXT NOT NULL,
                attempts INTEGER NOT NULL,
                last_error TEXT NOT NULL,
                created_at INTEGER NOT NULL
            )
            """.trimIndent(),
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TBL_CONV (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                created_at INTEGER NOT NULL,
                updated_at INTEGER NOT NULL,
                context_course_id TEXT,
                context_lesson_id TEXT
            )
            """.trimIndent(),
        )

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TBL_MSG (
                id TEXT PRIMARY KEY,
                conversation_id TEXT NOT NULL,
                role TEXT NOT NULL,
                text TEXT NOT NULL,
                timestamp_millis INTEGER NOT NULL,
                intent TEXT,
                source_type TEXT NOT NULL,
                confidence_label TEXT NOT NULL,
                citations_json TEXT NOT NULL,
                follow_ups_json TEXT NOT NULL,
                continue_course_id TEXT,
                continue_lesson_id TEXT,
                is_offline_answer INTEGER NOT NULL,
                active_topic_hint TEXT
            )
            """.trimIndent(),
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_msg_conv ON $TBL_MSG(conversation_id, timestamp_millis)")
    }

    private fun probeSqliteCompileOptions(db: SQLiteDatabase): Set<String> {
        val options = hashSetOf<String>()
        runCatching {
            db.rawQuery("PRAGMA compile_options", null).use { cursor ->
                while (cursor.moveToNext()) {
                    cursor.getString(0)?.trim()?.uppercase()?.let { options.add(it) }
                }
            }
        }
        return options
    }

    private fun createFtsTable(db: SQLiteDatabase) {
        val compileOptions = probeSqliteCompileOptions(db)
        val supportsFts5 = compileOptions.any { it.contains("FTS5") }

        if (supportsFts5) {
            val fts5Ok = runCatching {
                db.execSQL(
                    """
                    CREATE VIRTUAL TABLE IF NOT EXISTS $TBL_FTS USING fts5(
                        doc_key UNINDEXED,
                        title,
                        subject,
                        chapter,
                        body,
                        formulas,
                        keywords
                    )
                    """.trimIndent(),
                )
            }.isSuccess
            if (fts5Ok) {
                detectedFtsMode = "FTS5"
                return
            }
        }

        val fts4Ok = runCatching {
            db.execSQL(
                """
                CREATE VIRTUAL TABLE IF NOT EXISTS $TBL_FTS USING fts4(
                    doc_key,
                    title,
                    subject,
                    chapter,
                    body,
                    formulas,
                    keywords
                )
                """.trimIndent(),
            )
        }.isSuccess
        if (fts4Ok) {
            detectedFtsMode = "FTS4"
            return
        }

        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS $TBL_FTS (
                doc_key TEXT PRIMARY KEY,
                title TEXT,
                subject TEXT,
                chapter TEXT,
                body TEXT,
                formulas TEXT,
                keywords TEXT
            )
            """.trimIndent(),
        )
        detectedFtsMode = "LIKE_FALLBACK"
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TBL_INDEX")
        db.execSQL("DROP TABLE IF EXISTS $TBL_FTS")
        db.execSQL("DROP TABLE IF EXISTS $TBL_RETRY")
        db.execSQL("DROP TABLE IF EXISTS $TBL_MSG")
        db.execSQL("DROP TABLE IF EXISTS $TBL_CONV")
        onCreate(db)
    }

    override fun onOpen(db: SQLiteDatabase) {
        super.onOpen(db)
        runCatching {
            db.rawQuery("SELECT sql FROM sqlite_master WHERE name = ?", arrayOf(TBL_FTS)).use { cursor ->
                if (cursor.moveToFirst()) {
                    val sql = cursor.getString(0) ?: ""
                    detectedFtsMode = when {
                        sql.contains("fts5", ignoreCase = true) -> "FTS5"
                        sql.contains("fts4", ignoreCase = true) -> "FTS4"
                        else -> "LIKE_FALLBACK"
                    }
                }
            }
        }
    }

    override fun upsertEntriesTransactional(entries: List<IndexedKnowledgeEntry>) {
        if (entries.isEmpty()) return
        withDbTransaction { db ->
            for (entry in entries) {
                if (closeRequested || isClosed) return@withDbTransaction false
                deleteSingleLocked(db, entry.docKey)
                insertSingleLocked(db, entry)
            }
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun deleteByDocKey(docKey: String) {
        withDbTransaction { db ->
            deleteSingleLocked(db, docKey)
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun deleteByCourseId(courseId: String) {
        withDbTransaction { db ->
            deleteCourseLocked(db, courseId)
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun deleteByLessonId(courseId: String, lessonId: String) {
        withDbTransaction { db ->
            val keys = mutableListOf<String>()
            db.rawQuery(
                "SELECT doc_key FROM $TBL_INDEX WHERE course_id = ? AND lesson_id = ?",
                arrayOf(courseId, lessonId),
            ).use { cursor ->
                while (cursor.moveToNext()) keys.add(cursor.getString(0))
            }
            keys.forEach { deleteSingleLocked(db, it) }
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun deleteByAdditionalId(additionalId: String) {
        withDbTransaction { db ->
            val keys = mutableListOf<String>()
            db.rawQuery(
                "SELECT doc_key FROM $TBL_INDEX WHERE additional_id = ?",
                arrayOf(additionalId),
            ).use { cursor ->
                while (cursor.moveToNext()) keys.add(cursor.getString(0))
            }
            keys.forEach { deleteSingleLocked(db, it) }
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun replaceCourseEntries(courseId: String, entries: List<IndexedKnowledgeEntry>) {
        withDbTransaction { db ->
            deleteCourseLocked(db, courseId)
            for (entry in entries) {
                if (closeRequested || isClosed) return@withDbTransaction false
                deleteSingleLocked(db, entry.docKey)
                insertSingleLocked(db, entry)
            }
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    override fun replaceAllEntries(entries: List<IndexedKnowledgeEntry>) {
        withDbTransaction { db ->
            db.delete(TBL_INDEX, null, null)
            db.delete(TBL_FTS, null, null)
            for (entry in entries) {
                if (closeRequested || isClosed) return@withDbTransaction false
                insertSingleLocked(db, entry)
            }
            lastSyncMillis = System.currentTimeMillis()
            true
        }
    }

    private fun deleteCourseLocked(db: SQLiteDatabase, courseId: String) {
        val keys = mutableListOf<String>()
        db.rawQuery("SELECT doc_key FROM $TBL_INDEX WHERE course_id = ?", arrayOf(courseId)).use { cursor ->
            while (cursor.moveToNext()) keys.add(cursor.getString(0))
        }
        keys.forEach { deleteSingleLocked(db, it) }
    }

    private fun deleteSingleLocked(db: SQLiteDatabase, docKey: String) {
        db.delete(TBL_INDEX, "doc_key = ?", arrayOf(docKey))
        db.delete(TBL_FTS, "doc_key = ?", arrayOf(docKey))
    }

    private fun insertSingleLocked(db: SQLiteDatabase, e: IndexedKnowledgeEntry) {
        val safeFormula = e.formulaText.take(MAX_SQLITE_FIELD_CHARS)
        val safeExample = e.exampleText.take(MAX_SQLITE_FIELD_CHARS)
        val safeBody = e.bodyText.take(MAX_SQLITE_FIELD_CHARS)
        val safeKeywords = e.keywordsText.take(MAX_SQLITE_FIELD_CHARS)

        val cv = ContentValues().apply {
            put("doc_key", e.docKey)
            put("source_kind", e.sourceKind)
            put("course_id", e.courseId)
            put("lesson_id", e.lessonId)
            put("note_id", e.noteId)
            put("additional_id", e.additionalId)
            put("grade_number", e.gradeNumber)
            put("subject", e.subject)
            put("course_title", e.courseTitle)
            put("chapter_title", e.chapterTitle)
            put("lesson_title", e.lessonTitle)
            put("formula_text", safeFormula)
            put("example_text", safeExample)
            put("body_text", safeBody)
            put("keywords_text", safeKeywords)
            put("is_published", if (e.isPublished) 1 else 0)
            put("is_admin_private", if (e.isAdminPrivate) 1 else 0)
            put("is_downloaded", if (e.isDownloaded) 1 else 0)
            put("updated_at", e.updatedAtMillis)
        }
        db.insertWithOnConflict(TBL_INDEX, null, cv, SQLiteDatabase.CONFLICT_REPLACE)

        val ftsCv = ContentValues().apply {
            put("doc_key", e.docKey)
            put("title", "${e.courseTitle} ${e.lessonTitle}".trim())
            put("subject", e.subject)
            put("chapter", e.chapterTitle)
            put("body", "$safeBody $safeExample".trim())
            put("formulas", safeFormula)
            put("keywords", safeKeywords)
        }
        db.insert(TBL_FTS, null, ftsCv)
    }

    override fun searchEntries(
        query: String,
        gradeFilter: GradeLevel?,
        subjectFilter: String?,
        includeUnpublishedOrPrivate: Boolean,
        offlineOnly: Boolean,
        limit: Int,
    ): List<IndexedSearchHit> = withDbRead(emptyList()) { db ->
        val tokens = tokenizeSearchTerms(query)
        val safeFtsTokens = tokens
            .map { it.replace(Regex("[^a-z0-9]"), "") }
            .filter { it.length >= 2 }
            .distinct()
        val ftsMatchedKeys = linkedSetOf<String>()

        if (safeFtsTokens.isNotEmpty() && detectedFtsMode != "LIKE_FALLBACK") {
            val matchExpr = safeFtsTokens.take(6).joinToString(" OR ") { "${it}*" }
            runCatching {
                db.rawQuery(
                    "SELECT doc_key FROM $TBL_FTS WHERE $TBL_FTS MATCH ? LIMIT ?",
                    arrayOf(matchExpr, (limit * 4).toString()),
                ).use { cursor ->
                    while (cursor.moveToNext()) {
                        cursor.getString(0)?.let { ftsMatchedKeys.add(it) }
                    }
                }
            }
        }

        val candidates = mutableListOf<IndexedKnowledgeEntry>()
        val whereClauses = mutableListOf<String>()
        val args = mutableListOf<String>()

        if (!includeUnpublishedOrPrivate) {
            whereClauses.add("is_published = 1 AND is_admin_private = 0")
        }
        if (offlineOnly) {
            whereClauses.add("(source_kind = 'ADDITIONAL' OR is_downloaded = 1)")
        }
        if (gradeFilter != null) {
            whereClauses.add("grade_number = ?")
            args.add(gradeFilter.number.toString())
        }
        if (!subjectFilter.isNullOrBlank()) {
            whereClauses.add("LOWER(subject) = LOWER(?)")
            args.add(subjectFilter)
        }

        val whereSql = if (whereClauses.isEmpty()) "" else "WHERE " + whereClauses.joinToString(" AND ")
        runCatching {
            db.rawQuery("SELECT * FROM $TBL_INDEX $whereSql", args.toTypedArray()).use { cursor ->
                while (cursor.moveToNext()) {
                    runCatching { cursorToEntry(cursor) }.getOrNull()?.let { candidates.add(it) }
                }
            }
        }

        candidates
            .mapNotNull { entry ->
                val baseScore = scoreEntryMatch(entry, query, tokens)
                val ftsBoost = if (baseScore >= 12.0 && entry.docKey in ftsMatchedKeys) 12.0 else 0.0
                val score = baseScore + ftsBoost
                if (score > 0.0 || tokens.isEmpty()) IndexedSearchHit(entry, score) else null
            }
            .sortedByDescending { it.score }
            .take(limit)
    }

    override fun getAllEntries(): List<IndexedKnowledgeEntry> = withDbRead(emptyList()) { db ->
        val list = mutableListOf<IndexedKnowledgeEntry>()
        runCatching {
            db.rawQuery("SELECT * FROM $TBL_INDEX", null).use { cursor ->
                while (cursor.moveToNext()) {
                    runCatching { cursorToEntry(cursor) }.getOrNull()?.let { list.add(it) }
                }
            }
        }
        list
    }

    override fun getSyncStatus(): AiSyncStatus = withDbRead(
        AiSyncStatus(
            indexedCourseCount = 0,
            indexedLessonCount = 0,
            indexedAdditionalCount = 0,
            pendingRetryCount = 0,
            lastSyncMillis = lastSyncMillis,
            storageSizeBytes = measureStorageBytes(),
            ftsMode = detectedFtsMode,
            lastError = null,
        ),
    ) { db ->
        var courseCount = 0
        var lessonCount = 0
        var additionalCount = 0
        var retryCount = 0
        var lastError: String? = null

        db.rawQuery(
            "SELECT COUNT(DISTINCT course_id) FROM $TBL_INDEX WHERE course_id != ''",
            null,
        ).use { c -> if (c.moveToFirst()) courseCount = c.getInt(0) }

        db.rawQuery(
            "SELECT COUNT(*) FROM $TBL_INDEX WHERE source_kind = 'COURSE' AND lesson_id != ''",
            null,
        ).use { c -> if (c.moveToFirst()) lessonCount = c.getInt(0) }

        db.rawQuery(
            "SELECT COUNT(*) FROM $TBL_INDEX WHERE source_kind = 'ADDITIONAL'",
            null,
        ).use { c -> if (c.moveToFirst()) additionalCount = c.getInt(0) }

        db.rawQuery("SELECT COUNT(*), MAX(last_error) FROM $TBL_RETRY", null).use { c ->
            if (c.moveToFirst()) {
                retryCount = c.getInt(0)
                lastError = c.getString(1)
            }
        }

        AiSyncStatus(
            indexedCourseCount = courseCount,
            indexedLessonCount = lessonCount,
            indexedAdditionalCount = additionalCount,
            pendingRetryCount = retryCount,
            lastSyncMillis = lastSyncMillis,
            storageSizeBytes = measureStorageBytes(),
            ftsMode = detectedFtsMode,
            lastError = lastError,
        )
    }

    override fun recordPendingSyncTask(task: PendingSyncTaskRecord) {
        val cv = ContentValues().apply {
            put("task_id", task.taskId)
            put("event_type", task.eventType)
            put("payload_id", task.payloadId)
            put("attempts", task.attempts)
            put("last_error", task.lastError)
            put("created_at", task.createdAtMillis)
        }
        withDbWrite { db ->
            db.insertWithOnConflict(TBL_RETRY, null, cv, SQLiteDatabase.CONFLICT_REPLACE)
        }
    }

    override fun getPendingSyncTasks(): List<PendingSyncTaskRecord> = withDbRead(emptyList()) { db ->
        val list = mutableListOf<PendingSyncTaskRecord>()
        db.rawQuery("SELECT * FROM $TBL_RETRY ORDER BY created_at ASC", null).use { c ->
            while (c.moveToNext()) {
                list.add(
                    PendingSyncTaskRecord(
                        taskId = c.getString(c.getColumnIndexOrThrow("task_id")),
                        eventType = c.getString(c.getColumnIndexOrThrow("event_type")),
                        payloadId = c.getString(c.getColumnIndexOrThrow("payload_id")),
                        attempts = c.getInt(c.getColumnIndexOrThrow("attempts")),
                        lastError = c.getString(c.getColumnIndexOrThrow("last_error")),
                        createdAtMillis = c.getLong(c.getColumnIndexOrThrow("created_at")),
                    ),
                )
            }
        }
        list
    }

    override fun removePendingSyncTask(taskId: String) {
        withDbWrite { db ->
            db.delete(TBL_RETRY, "task_id = ?", arrayOf(taskId))
        }
    }

    override fun saveConversation(session: AiConversationSession) {
        withDbTransaction(abortOnCloseRequested = false) { db ->
            val convCv = ContentValues().apply {
                put("id", session.id)
                put("title", session.title)
                put("created_at", session.createdAtMillis)
                put("updated_at", session.updatedAtMillis)
                put("context_course_id", session.contextCourseId)
                put("context_lesson_id", session.contextLessonId)
            }
            db.insertWithOnConflict(TBL_CONV, null, convCv, SQLiteDatabase.CONFLICT_REPLACE)
            db.delete(TBL_MSG, "conversation_id = ?", arrayOf(session.id))
            session.messages.forEach { msg ->
                val citationsArray = JSONArray().apply {
                    msg.citations.forEach { cit ->
                        put(
                            JSONObject().apply {
                                put("sourceType", cit.sourceType.name)
                                put("courseId", cit.courseId ?: "")
                                put("lessonId", cit.lessonId ?: "")
                                put("additionalId", cit.additionalId ?: "")
                                put("gradeLabel", cit.gradeLabel)
                                put("subject", cit.subject)
                                put("courseTitle", cit.courseTitle)
                                put("chapterTitle", cit.chapterTitle)
                                put("lessonTitle", cit.lessonTitle)
                                put("detailLabel", cit.detailLabel)
                            },
                        )
                    }
                }
                val msgCv = ContentValues().apply {
                    put("id", msg.id)
                    put("conversation_id", session.id)
                    put("role", msg.role.name)
                    put("text", msg.text)
                    put("timestamp_millis", msg.timestampMillis)
                    put("intent", msg.intent?.name)
                    put("source_type", msg.sourceType.name)
                    put("confidence_label", msg.confidenceLabel)
                    put("citations_json", citationsArray.toString())
                    put("follow_ups_json", JSONArray(msg.suggestedFollowUps).toString())
                    put("continue_course_id", msg.continueLearningCourseId)
                    put("continue_lesson_id", msg.continueLearningLessonId)
                    put("is_offline_answer", if (msg.isOfflineAnswer) 1 else 0)
                    put("active_topic_hint", msg.activeTopicHint)
                }
                db.insertWithOnConflict(TBL_MSG, null, msgCv, SQLiteDatabase.CONFLICT_REPLACE)
            }
            true
        }
    }

    override fun loadConversations(): List<AiConversationSession> = withDbRead(emptyList()) { db ->
        val result = mutableListOf<AiConversationSession>()
        db.rawQuery("SELECT * FROM $TBL_CONV ORDER BY updated_at DESC", null).use { convCur ->
            while (convCur.moveToNext()) {
                val convId = convCur.getString(convCur.getColumnIndexOrThrow("id"))
                val messages = mutableListOf<AiChatMessage>()
                db.rawQuery(
                    "SELECT * FROM $TBL_MSG WHERE conversation_id = ? ORDER BY timestamp_millis ASC",
                    arrayOf(convId),
                ).use { msgCur ->
                    while (msgCur.moveToNext()) {
                        val citations = parseCitations(msgCur.getString(msgCur.getColumnIndexOrThrow("citations_json")))
                        val followUps = parseStringList(msgCur.getString(msgCur.getColumnIndexOrThrow("follow_ups_json")))
                        val intentName = msgCur.getString(msgCur.getColumnIndexOrThrow("intent"))
                        messages.add(
                            AiChatMessage(
                                id = msgCur.getString(msgCur.getColumnIndexOrThrow("id")),
                                role = runCatching {
                                    AiMessageRole.valueOf(msgCur.getString(msgCur.getColumnIndexOrThrow("role")))
                                }.getOrDefault(AiMessageRole.ASSISTANT),
                                text = msgCur.getString(msgCur.getColumnIndexOrThrow("text")),
                                timestampMillis = msgCur.getLong(msgCur.getColumnIndexOrThrow("timestamp_millis")),
                                intent = intentName?.let { runCatching { AiIntent.valueOf(it) }.getOrNull() },
                                sourceType = runCatching {
                                    KnowledgeSourceType.valueOf(msgCur.getString(msgCur.getColumnIndexOrThrow("source_type")))
                                }.getOrDefault(KnowledgeSourceType.COURSE_CONTENT),
                                confidenceLabel = msgCur.getString(msgCur.getColumnIndexOrThrow("confidence_label")),
                                citations = citations,
                                suggestedFollowUps = followUps,
                                continueLearningCourseId = msgCur.getString(msgCur.getColumnIndexOrThrow("continue_course_id")),
                                continueLearningLessonId = msgCur.getString(msgCur.getColumnIndexOrThrow("continue_lesson_id")),
                                isOfflineAnswer = msgCur.getInt(msgCur.getColumnIndexOrThrow("is_offline_answer")) == 1,
                                activeTopicHint = msgCur.getString(msgCur.getColumnIndexOrThrow("active_topic_hint")),
                            ),
                        )
                    }
                }
                result.add(
                    AiConversationSession(
                        id = convId,
                        title = convCur.getString(convCur.getColumnIndexOrThrow("title")),
                        createdAtMillis = convCur.getLong(convCur.getColumnIndexOrThrow("created_at")),
                        updatedAtMillis = convCur.getLong(convCur.getColumnIndexOrThrow("updated_at")),
                        contextCourseId = convCur.getString(convCur.getColumnIndexOrThrow("context_course_id")),
                        contextLessonId = convCur.getString(convCur.getColumnIndexOrThrow("context_lesson_id")),
                        messages = messages,
                    ),
                )
            }
        }
        result
    }

    override fun deleteConversation(conversationId: String) {
        withDbTransaction(abortOnCloseRequested = false) { db ->
            db.delete(TBL_MSG, "conversation_id = ?", arrayOf(conversationId))
            db.delete(TBL_CONV, "id = ?", arrayOf(conversationId))
            true
        }
    }

    override fun measureStorageBytes(): Long {
        val dbFile = appContext.getDatabasePath(DB_NAME)
        val walFile = java.io.File("${dbFile.path}-wal")
        val shmFile = java.io.File("${dbFile.path}-shm")
        return (if (dbFile.exists()) dbFile.length() else 0L) +
            (if (walFile.exists()) walFile.length() else 0L) +
            (if (shmFile.exists()) shmFile.length() else 0L)
    }

    private fun parseCitations(raw: String): List<AiCitation> = runCatching {
        val arr = JSONArray(raw)
        buildList {
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                add(
                    AiCitation(
                        sourceType = runCatching {
                            KnowledgeSourceType.valueOf(obj.optString("sourceType"))
                        }.getOrDefault(KnowledgeSourceType.COURSE_CONTENT),
                        courseId = obj.optString("courseId").ifBlank { null },
                        lessonId = obj.optString("lessonId").ifBlank { null },
                        additionalId = obj.optString("additionalId").ifBlank { null },
                        gradeLabel = obj.optString("gradeLabel"),
                        subject = obj.optString("subject"),
                        courseTitle = obj.optString("courseTitle"),
                        chapterTitle = obj.optString("chapterTitle"),
                        lessonTitle = obj.optString("lessonTitle"),
                        detailLabel = obj.optString("detailLabel"),
                    ),
                )
            }
        }
    }.getOrDefault(emptyList())

    private fun parseStringList(raw: String): List<String> = runCatching {
        val arr = JSONArray(raw)
        buildList {
            for (i in 0 until arr.length()) add(arr.getString(i))
        }
    }.getOrDefault(emptyList())

    private fun cursorToEntry(c: android.database.Cursor): IndexedKnowledgeEntry = IndexedKnowledgeEntry(
        docKey = c.getString(c.getColumnIndexOrThrow("doc_key")),
        sourceKind = c.getString(c.getColumnIndexOrThrow("source_kind")),
        courseId = c.getString(c.getColumnIndexOrThrow("course_id")),
        lessonId = c.getString(c.getColumnIndexOrThrow("lesson_id")),
        noteId = c.getString(c.getColumnIndexOrThrow("note_id")),
        additionalId = c.getString(c.getColumnIndexOrThrow("additional_id")),
        gradeNumber = c.getInt(c.getColumnIndexOrThrow("grade_number")),
        subject = c.getString(c.getColumnIndexOrThrow("subject")),
        courseTitle = c.getString(c.getColumnIndexOrThrow("course_title")),
        chapterTitle = c.getString(c.getColumnIndexOrThrow("chapter_title")),
        lessonTitle = c.getString(c.getColumnIndexOrThrow("lesson_title")),
        formulaText = c.getString(c.getColumnIndexOrThrow("formula_text")),
        exampleText = c.getString(c.getColumnIndexOrThrow("example_text")),
        bodyText = c.getString(c.getColumnIndexOrThrow("body_text")),
        keywordsText = c.getString(c.getColumnIndexOrThrow("keywords_text")),
        isPublished = c.getInt(c.getColumnIndexOrThrow("is_published")) == 1,
        isAdminPrivate = c.getInt(c.getColumnIndexOrThrow("is_admin_private")) == 1,
        isDownloaded = c.getInt(c.getColumnIndexOrThrow("is_downloaded")) == 1,
        updatedAtMillis = c.getLong(c.getColumnIndexOrThrow("updated_at")),
    )

    companion object {
        private const val DB_NAME = "smart_student_ai_index.db"
        private const val DB_VERSION = 1
        private const val MAX_SQLITE_FIELD_CHARS = 24_000
        private const val TBL_INDEX = "knowledge_index"
        private const val TBL_FTS = "knowledge_fts"
        private const val TBL_RETRY = "sync_retry_queue"
        private const val TBL_CONV = "ai_conversations"
        private const val TBL_MSG = "ai_messages"
    }
}

internal fun tokenizeSearchTerms(query: String): List<String> {
    val stopWords = setOf(
        "the", "is", "are", "was", "were", "what", "how", "why", "when", "where", "which",
        "who", "explain", "define", "give", "show", "tell", "about", "me", "my", "this",
        "that", "these", "for", "with", "from", "and", "or", "in", "on", "of", "to", "a", "an",
        "can", "you", "please", "do", "does", "did", "study", "notes", "summarize", "summary",
        "formula", "formulas", "equation", "equations", "example", "examples",
        "practice", "questions", "course", "lesson", "chapter", "topic", "concept",
        "theory", "principle", "principles", "basics", "overview",
        "generate", "create", "make", "build", "write", "flashcard", "flashcards",
        "quiz", "test", "true", "false", "mcq", "simple", "simply", "briefly", "short", "detail", "detailed",
    )
    val filtered = query.lowercase()
        .replace(Regex("[^a-z0-9+\\-*/^= ]"), " ")
        .split(Regex("\\s+"))
        .map { it.trim() }
        .filter { it.length >= 2 && it !in stopWords }
        .distinct()
    if (filtered.isNotEmpty()) return filtered
    return query.lowercase()
        .replace(Regex("[^a-z0-9 ]"), " ")
        .split(Regex("\\s+"))
        .map { it.trim() }
        .filter { it.length >= 3 }
        .distinct()
}

internal fun scoreEntryMatch(
    entry: IndexedKnowledgeEntry,
    rawQuery: String,
    tokens: List<String>,
): Double {
    val qLower = rawQuery.trim().lowercase()
    val lessonTitleLower = entry.lessonTitle.lowercase()
    val courseTitleLower = entry.courseTitle.lowercase()
    val chapterLower = entry.chapterTitle.lowercase()
    val subjectLower = entry.subject.lowercase()
    val bodyLower = "${entry.bodyText} ${entry.exampleText} ${entry.formulaText}".lowercase()
    val kwLower = entry.keywordsText.lowercase()

    var score = 0.0
    if (qLower.isNotBlank() && lessonTitleLower == qLower) score += 65.0
    else if (qLower.isNotBlank() && (lessonTitleLower.contains(qLower) || courseTitleLower.contains(qLower))) score += 35.0
    if (qLower.isNotBlank() && bodyLower.contains(qLower)) score += 18.0

    var matchedTokens = 0
    var strongAnchorHits = 0
    for (token in tokens) {
        var tokenHit = false
        if (lessonTitleLower.contains(token)) {
            score += 24.0
            tokenHit = true
            strongAnchorHits++
        }
        if (courseTitleLower.contains(token)) {
            score += 14.0
            tokenHit = true
            strongAnchorHits++
        }
        if (kwLower.contains(token)) {
            score += 14.0
            tokenHit = true
            strongAnchorHits++
        }
        if (chapterLower.contains(token)) {
            score += 10.0
            tokenHit = true
            strongAnchorHits++
        }
        if (subjectLower.contains(token)) {
            score += 8.0
            tokenHit = true
            strongAnchorHits++
        }
        if (bodyLower.contains(token)) {
            score += 6.0
            tokenHit = true
        }
        if (tokenHit) matchedTokens++
    }

    val isMeaningfulMatch = strongAnchorHits > 0 || matchedTokens >= 2 || (tokens.size <= 1 && matchedTokens == 1)

    if (matchedTokens > 0 && tokens.isNotEmpty() && isMeaningfulMatch) {
        // Reward entries covering a high fraction of query terms
        score += (matchedTokens.toDouble() / tokens.size.toDouble()) * 28.0
    }

    if (score > 0.0 && isMeaningfulMatch) {
        // Modest course preference when relevance is comparable
        if (entry.sourceKind == "COURSE") {
            score += 12.0
        }
        if (entry.lessonId.isNotBlank()) {
            score += 6.0
        }
    }
    return score
}
