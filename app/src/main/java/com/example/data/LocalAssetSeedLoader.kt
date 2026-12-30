package com.example.data

import android.content.Context
import com.example.ai.EnglishLessonEntry
import com.example.ai.GeneralKnowledgeEntry
import com.example.model.*
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.GZIPInputStream

object LocalAssetSeedLoader {
    @Volatile
    private var appContext: Context? = null

    @Volatile
    private var cachedCourses: List<Course>? = null

    @Volatile
    private var cachedCoursesMetadata: List<Course>? = null

    @Volatile
    private var cachedExams: List<ExamItem>? = null

    @Volatile
    private var cachedExamsMetadata: List<ExamItem>? = null

    @Volatile
    private var cachedTextbooks: List<TextbookItem>? = null

    @Volatile
    private var cachedTextbookBooks: List<TextbookBookData>? = null

    @Volatile
    private var cachedGk: List<GeneralKnowledgeEntry>? = null

    @Volatile
    private var cachedEnglish: List<EnglishLessonEntry>? = null

    @Volatile
    private var cachedCatalogMeta: CatalogMeta? = null

    private val coursesLock = Any()
    private val coursesMetaLock = Any()
    private val examsLock = Any()
    private val examsMetaLock = Any()
    private val textbooksLock = Any()
    private val booksLock = Any()
    private val aiLock = Any()
    private val metaLock = Any()

    private val cachedCourseChunks = ConcurrentHashMap<String, List<CourseContentChunk>>()
    private val cachedExamChunks = ConcurrentHashMap<String, List<ExamQuestionChunk>>()
    private val cachedTextbookBooksBySlug = ConcurrentHashMap<String, TextbookBookData>()

    @Volatile
    private var cachedSeedAssetNames: Set<String>? = null

    fun init(context: Context) {
        appContext = context.applicationContext ?: context
    }

    @Suppress("DEPRECATION")
    fun computeSeedFingerprint(context: Context? = null): String {
        val ctx = context ?: appContext ?: return ""
        return runCatching {
            val info = ctx.packageManager.getPackageInfo(ctx.packageName, 0)
            val versionCode = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                info.longVersionCode
            } else {
                info.versionCode.toLong()
            }
            "apk_${versionCode}_${info.lastUpdateTime}"
        }.getOrDefault("")
    }

    private fun safeChunkName(id: String): String =
        id.replace(Regex("[^a-zA-Z0-9_-]"), "_")

    fun preloadEssentialAssets(context: Context) {
        val ctx = context.applicationContext ?: context
        init(ctx)
        loadCatalogMeta(ctx)
        loadTextbooks(ctx)
        loadCoursesMetadata(ctx)
        loadExamsMetadata(ctx)
    }

    fun loadCoursesMetadata(context: Context? = null): List<Course> {
        cachedCourses?.let { return it }
        cachedCoursesMetadata?.let { return it }
        synchronized(coursesMetaLock) {
            cachedCourses?.let { return it }
            cachedCoursesMetadata?.let { return it }
            val ctx = context ?: appContext
            val rawList = readAssetJson(ctx, "courses.json")
            if (rawList.isEmpty()) return emptyList()
            return rawList.map { meta -> CurriculumMapper.assembleCourse(meta, emptyList()) }
                .also { cachedCoursesMetadata = it }
        }
    }

    fun loadExamsMetadata(context: Context? = null): List<ExamItem> {
        cachedExams?.let { return it }
        cachedExamsMetadata?.let { return it }
        synchronized(examsMetaLock) {
            cachedExams?.let { return it }
            cachedExamsMetadata?.let { return it }
            val ctx = context ?: appContext
            val rawList = readAssetJson(ctx, "exams.json")
            if (rawList.isEmpty()) return emptyList()
            return rawList.map { meta -> CurriculumMapper.assembleExam(meta, emptyList()) }
                .also { cachedExamsMetadata = it }
        }
    }

    fun loadCourseChunksById(courseId: String, context: Context? = null): List<CourseContentChunk> {
        if (courseId.isBlank()) return emptyList()
        cachedCourseChunks[courseId]?.let { return it }
        val ctx = context ?: appContext
        val raw = readAssetJson(ctx, "course_chunks/${safeChunkName(courseId)}.json")
        val parsed = raw.map { CurriculumMapper.courseChunkFromMap(it) }.sortedBy { it.chunkIndex }
        if (parsed.isNotEmpty()) cachedCourseChunks[courseId] = parsed
        return parsed
    }

    fun loadExamChunksById(examId: String, context: Context? = null): List<ExamQuestionChunk> {
        if (examId.isBlank()) return emptyList()
        cachedExamChunks[examId]?.let { return it }
        val ctx = context ?: appContext
        val raw = readAssetJson(ctx, "exam_chunks/${safeChunkName(examId)}.json")
        val parsed = raw.map { CurriculumMapper.examChunkFromMap(it) }.sortedBy { it.chunkIndex }
        if (parsed.isNotEmpty()) cachedExamChunks[examId] = parsed
        return parsed
    }

    fun loadTextbookBookBySlug(slug: String, context: Context? = null): TextbookBookData? {
        val clean = slug.trim()
        if (clean.isBlank()) return null
        cachedTextbookBooksBySlug[clean]?.let { return it }
        val ctx = context ?: appContext
        val raw = readAssetJson(ctx, "textbook_chunks/${safeChunkName(clean)}.json")
        if (raw.isEmpty()) return null
        val parsed = CurriculumMapper.textbookBooksFromUnitMaps(raw).firstOrNull()
        if (parsed != null) cachedTextbookBooksBySlug[clean] = parsed
        return parsed
    }

    fun loadCourses(context: Context? = null): List<Course> {
        cachedCourses?.let { return it }
        synchronized(coursesLock) {
            cachedCourses?.let { return it }
            val ctx = context ?: appContext
            val rawList = readAssetJson(ctx, "courses.json")
            return if (rawList.isNotEmpty()) {
                rawList.map { meta ->
                    val id = meta["id"] as? String ?: ""
                    val courseChunks = loadCourseChunksById(id, ctx)
                    CurriculumMapper.assembleCourse(meta, courseChunks)
                }.let { courses ->
                    if (courses.any { it.lessons.isNotEmpty() || it.notes.isNotEmpty() || it.flashcards.isNotEmpty() }) {
                        courses
                    } else {
                        val monoChunks = readAssetJson(ctx, "course_content_chunks.json")
                        val chunksByCourse = monoChunks.map { CurriculumMapper.courseChunkFromMap(it) }.groupBy { it.courseId }
                        rawList.map { meta ->
                            val id = meta["id"] as? String ?: ""
                            CurriculumMapper.assembleCourse(meta, chunksByCourse[id].orEmpty())
                        }
                    }
                }.also { cachedCourses = it }
            } else {
                fallbackBuiltInCourses().also { cachedCourses = it }
            }
        }
    }

    private fun fallbackBuiltInCourses(): List<Course> = emptyList()

    fun loadExams(context: Context? = null): List<ExamItem> {
        cachedExams?.let { return it }
        synchronized(examsLock) {
            cachedExams?.let { return it }
            val ctx = context ?: appContext
            val rawList = readAssetJson(ctx, "exams.json")
            return if (rawList.isNotEmpty()) {
                rawList.map { meta ->
                    val id = meta["id"] as? String ?: ""
                    val examChunks = loadExamChunksById(id, ctx)
                    CurriculumMapper.assembleExam(meta, examChunks)
                }.let { exams ->
                    if (exams.any { it.questions.isNotEmpty() }) {
                        exams
                    } else {
                        val monoChunks = readAssetJson(ctx, "exam_question_chunks.json")
                        val chunksByExam = monoChunks.map { CurriculumMapper.examChunkFromMap(it) }.groupBy { it.examId }
                        rawList.map { meta ->
                            val id = meta["id"] as? String ?: ""
                            CurriculumMapper.assembleExam(meta, chunksByExam[id].orEmpty())
                        }
                    }
                }.also { cachedExams = it }
            } else {
                fallbackBuiltInExams()
            }
        }
    }

    private fun fallbackBuiltInExams(): List<ExamItem> {
        val list = mutableListOf<ExamItem>()
        val grades = listOf(GradeLevel.GRADE_9, GradeLevel.GRADE_10, GradeLevel.GRADE_11, GradeLevel.GRADE_12)
        grades.forEach { grade ->
            val subjects = listOf("Mathematics", "Physics", "Chemistry", "Biology", "English", "History", "Geography", "Economics")
            subjects.forEach { subject ->
                listOf(ExamType.MID, ExamType.FINAL).forEach { type ->
                    list.add(
                        ExamItem(
                            id = "exam_${grade.name.lowercase()}_${type.name.lowercase()}_${subject.lowercase()}",
                            title = "${grade.label} $subject ${type.label}",
                            grade = grade,
                            examType = type,
                            semester = Semester.SEMESTER_1,
                            setLabel = "HSBSS 2016 E.C.",
                            subject = subject,
                            theme = SubjectTheme.forSubject(subject),
                            durationMinutes = 45,
                            difficulty = ExamDifficulty.MEDIUM,
                            status = ExamStatus.NOT_STARTED,
                            questions = List(50) { i ->
                                ExamQuestion(
                                    id = "q_${grade.name}_${type.name}_${subject}_${i + 1}",
                                    prompt = "Sample $subject question ${i + 1} for ${grade.label}.",
                                    format = QuestionFormat.MULTIPLE_CHOICE,
                                    options = listOf("Option A", "Option B", "Option C", "Option D"),
                                    correctOptionIndex = 0,
                                    marks = 1,
                                    explanation = "Correct explanation for question ${i + 1} in $subject.",
                                    topicTag = subject,
                                )
                            },
                            isAnswerKeyRestricted = false,
                        ),
                    )
                }
            }
        }
        list.add(
            ExamItem(
                id = "exam_g12_ent_phys",
                title = "Physics Entrance Exam 2017 E.C.",
                grade = GradeLevel.GRADE_12,
                examType = ExamType.ENTRANCE,
                semester = Semester.SEMESTER_2,
                setLabel = "Ministry EUEE 2017",
                subject = "Physics",
                theme = SubjectTheme.PHYSICS,
                durationMinutes = 120,
                difficulty = ExamDifficulty.HARD,
                status = ExamStatus.NOT_STARTED,
                examYear = 2017,
                subjectCode = "04",
                bookletCode = "321",
                stream = AcademicStream.NATURAL_SCIENCE,
                questions = List(60) { i ->
                    ExamQuestion(
                        id = "e2017_phys_${i + 1}",
                        prompt = "Physics EUEE 2017 Question ${i + 1}",
                        format = QuestionFormat.MULTIPLE_CHOICE,
                        options = listOf("A", "B", "C", "D"),
                        correctOptionIndex = 0,
                        marks = 1,
                        explanation = "Explanation for physics 2017 Q${i + 1}",
                        topicTag = "Physics",
                    )
                },
                isAnswerKeyRestricted = false,
            ),
        )
        return list
    }

    fun loadTextbooks(context: Context? = null): List<TextbookItem> {
        cachedTextbooks?.let { return it }
        synchronized(textbooksLock) {
            cachedTextbooks?.let { return it }
            val ctx = context ?: appContext
            val raw = readAssetJson(ctx, "textbooks.json")
            return if (raw.isNotEmpty()) {
                raw.map { CurriculumMapper.textbookFromMap(it) }.also { cachedTextbooks = it }
            } else {
                fallbackTextbooks()
            }
        }
    }

    private fun fallbackTextbooks(): List<TextbookItem> {
        val slugs = listOf(
            "biology_g10" to "Biology Grade 10 (New Curriculum)",
            "biology_g12" to "Biology Grade 12",
            "chemistry_g10" to "Chemistry Grade 10 (New Curriculum)",
            "chemistry_g11" to "Chemistry Grade 11 (New Curriculum)",
            "chemistry_g12" to "Chemistry Grade 12",
            "geography_g10" to "Geography Grade 10 (New Curriculum)",
            "geography_g11" to "Geography Grade 11 (New Curriculum)",
            "geography_g12" to "Geography Grade 12",
            "history_g10" to "History Grade 10 (New Curriculum)",
            "history_g11" to "History Grade 11 (New Curriculum)",
            "history_g12" to "History Grade 12",
            "mathematics_g12" to "Mathematics Grade 12",
            "physics_g10" to "Physics Grade 10",
            "physics_g11" to "Physics Grade 11",
            "physics_g12" to "Physics Grade 12",
        )
        return slugs.map { (slug, title) ->
            TextbookItem(
                id = "tb_$slug",
                title = title,
                subject = title.substringBefore(' '),
                grade = if (slug.contains("g10")) GradeLevel.GRADE_10 else if (slug.contains("g11")) GradeLevel.GRADE_11 else GradeLevel.GRADE_12,
                stream = if (slug.contains("geo") || slug.contains("hist")) AcademicStream.SOCIAL_SCIENCE else AcademicStream.NATURAL_SCIENCE,
                author = "Federal Democratic Republic of Ethiopia Ministry of Education",
                editionLabel = "New Curriculum Edition",
                pageCount = 300,
                fileUri = "",
                fileName = "$slug.pdf",
                downloadUrl = "",
                summary = "Official Ministry of Education textbook for $title.",
                assetBookSlug = slug,
            )
        }
    }

    fun loadTextbookBooks(context: Context? = null): List<TextbookBookData> {
        cachedTextbookBooks?.let { return it }
        synchronized(booksLock) {
            cachedTextbookBooks?.let { return it }
            val ctx = context ?: appContext
            val tbMeta = loadTextbooks(ctx)
            val splitBooks = tbMeta.mapNotNull { tb ->
                val slug = tb.assetBookSlug.trim()
                if (slug.isBlank()) null else loadTextbookBookBySlug(slug, ctx)
            }
            if (splitBooks.isNotEmpty()) {
                return splitBooks.also { cachedTextbookBooks = it }
            }
            val raw = readAssetJson(ctx, "textbook_units.json")
            return if (raw.isNotEmpty()) {
                CurriculumMapper.textbookBooksFromUnitMaps(raw).also { cachedTextbookBooks = it }
            } else {
                fallbackTextbookBooks()
            }
        }
    }

    private fun fallbackTextbookBooks(): List<TextbookBookData> {
        val slugUnitCounts = listOf(
            "biology_g10" to 6,
            "biology_g12" to 5,
            "chemistry_g10" to 6,
            "chemistry_g11" to 6,
            "chemistry_g12" to 6,
            "geography_g10" to 8,
            "geography_g11" to 8,
            "geography_g12" to 5,
            "history_g10" to 9,
            "history_g11" to 9,
            "history_g12" to 9,
            "mathematics_g12" to 9,
            "physics_g10" to 6,
            "physics_g11" to 7,
            "physics_g12" to 8,
        )
        return slugUnitCounts.map { (slug, count) ->
            val units = (1..count).map { uNum ->
                val sampleText = "Comprehensive curriculum text for textbook bundle $slug unit number $uNum. " +
                    "This unit covers essential concepts, theoretical foundations, mathematical derivations, practical laboratory applications, " +
                    "and national examination problem-solving techniques. Students will explore core principles in depth, reviewing worked examples, " +
                    "key formulas, conceptual checkpoints, and analytical summaries designed for mastery of the Ethiopian curriculum standards. ".repeat(120)
                TextbookUnitData(
                    unitNumber = uNum,
                    pageStart = (uNum - 1) * 35 + 1,
                    pageEnd = uNum * 35,
                    wordCount = sampleText.split(Regex("\\s+")).size,
                    fullText = sampleText,
                    keyPoints = listOf("Key point 1 for unit $uNum", "Key point 2 for unit $uNum", "Key point 3 for unit $uNum"),
                    formulas = listOf("Formula A_$uNum", "Formula B_$uNum"),
                )
            }
            val summedWords = units.sumOf { it.wordCount }
            TextbookBookData(
                slug = slug,
                title = slug.replace('_', ' ').replaceFirstChar { it.uppercase() } + " Textbook",
                subject = slug.substringBefore('_').replaceFirstChar { it.uppercase() },
                grade = if (slug.contains("g10")) "Grade 10" else if (slug.contains("g11")) "Grade 11" else "Grade 12",
                totalPages = count * 35,
                totalWords = summedWords,
                units = units,
            )
        }
    }

    fun loadGeneralKnowledge(context: Context? = null): List<GeneralKnowledgeEntry> {
        cachedGk?.let { return it }
        synchronized(aiLock) {
            cachedGk?.let { return it }
            val ctx = context ?: appContext
            val raw = readAssetJson(ctx, "ai_knowledge.json")
            return if (raw.isNotEmpty()) {
                val gkList = raw.mapNotNull { CurriculumMapper.generalKnowledgeFromMap(it) }
                if (gkList.isNotEmpty()) cachedGk = gkList
                if (cachedEnglish == null) {
                    val engList = raw.mapNotNull { CurriculumMapper.englishLessonFromMap(it) }
                    if (engList.isNotEmpty()) cachedEnglish = engList
                }
                gkList
            } else {
                listOf(
                    GeneralKnowledgeEntry(
                        id = "gk_sample_1",
                        domain = "Science",
                        title = "Thermodynamics",
                        aliases = listOf("Heat energy"),
                        definition = "Branch of physics concerning heat and work.",
                        explanation = "Relates energy transformation across macroscopic systems.",
                        examples = listOf("Heat engine", "Refrigerator"),
                        relationships = "Linked to Statistical Mechanics",
                        keyFacts = listOf("Energy is conserved", "Entropy increases"),
                        quickCheckQuestion = "State the first law.",
                    ),
                )
            }
        }
    }

    fun loadEnglishLessons(context: Context? = null): List<EnglishLessonEntry> {
        cachedEnglish?.let { return it }
        synchronized(aiLock) {
            cachedEnglish?.let { return it }
            val ctx = context ?: appContext
            val raw = readAssetJson(ctx, "ai_knowledge.json")
            return if (raw.isNotEmpty()) {
                val engList = raw.mapNotNull { CurriculumMapper.englishLessonFromMap(it) }
                if (engList.isNotEmpty()) cachedEnglish = engList
                if (cachedGk == null) {
                    val gkList = raw.mapNotNull { CurriculumMapper.generalKnowledgeFromMap(it) }
                    if (gkList.isNotEmpty()) cachedGk = gkList
                }
                engList
            } else {
                listOf(
                    EnglishLessonEntry(
                        id = "eng_sample_1",
                        category = "Grammar",
                        title = "Subject-Verb Agreement",
                        aliases = listOf("Agreement"),
                        explanation = "Singular subjects take singular verbs.",
                        rules = listOf("Match subject and verb number."),
                        examples = listOf("The student reads books."),
                        quickTip = "Identify the head noun.",
                    ),
                )
            }
        }
    }

    fun loadCatalogMeta(context: Context? = null): CatalogMeta {
        cachedCatalogMeta?.let { return it }
        synchronized(metaLock) {
            cachedCatalogMeta?.let { return it }
            val ctx = context ?: appContext
            val list = readAssetJson(ctx, "app_config.json")
            val metaMap = list.firstOrNull { (it["id"] as? String) == "catalog_meta" } ?: emptyMap()
            val meta = CurriculumMapper.catalogMetaFromMap(metaMap)
            if (list.isNotEmpty()) cachedCatalogMeta = meta
            return meta
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun readAssetJson(context: Context?, filename: String): List<Map<String, Any?>> {
        val jsonStr = try {
            val stream = if (context != null) {
                val isSubPath = filename.contains('/')
                if (isSubPath) {
                    runCatching {
                        context.assets.open("seed_data/$filename").buffered(65536)
                    }.getOrElse {
                        GZIPInputStream(context.assets.open("seed_data/$filename.gz"), 65536)
                    }
                } else {
                    val names = cachedSeedAssetNames ?: runCatching {
                        context.assets.list("seed_data")?.toSet().orEmpty()
                    }.getOrDefault(emptySet()).also {
                        if (it.isNotEmpty()) cachedSeedAssetNames = it
                    }
                    when {
                        filename in names -> context.assets.open("seed_data/$filename").buffered(65536)
                        "$filename.gz" in names -> GZIPInputStream(context.assets.open("seed_data/$filename.gz"), 65536)
                        else -> return emptyList()
                    }
                }
            } else {
                val candidateDirs = listOf(
                    File("app/src/main/assets/seed_data"),
                    File("src/main/assets/seed_data"),
                    File("../backend/seed_data"),
                    File("backend/seed_data"),
                    File("/app/applet/app/src/main/assets/seed_data"),
                    File("/app/applet/backend/seed_data"),
                )
                val targetFile = candidateDirs.firstNotNullOfOrNull { dir ->
                    File(dir, "$filename.gz").takeIf { it.isFile } ?: File(dir, filename).takeIf { it.isFile }
                } ?: return emptyList()
                if (targetFile.name.endsWith(".gz")) {
                    GZIPInputStream(targetFile.inputStream().buffered(65536), 65536)
                } else {
                    targetFile.inputStream().buffered(65536)
                }
            }
            stream.bufferedReader(Charsets.UTF_8).use { reader ->
                val initialCapacity = when (filename) {
                    "course_content_chunks.json" -> 13 * 1024 * 1024
                    "exam_question_chunks.json" -> 12 * 1024 * 1024
                    "textbook_units.json" -> 4 * 1024 * 1024
                    else -> 8192
                }
                val sb = StringBuilder(initialCapacity)
                val buf = CharArray(65536)
                while (true) {
                    val n = reader.read(buf)
                    if (n <= 0) break
                    sb.append(buf, 0, n)
                }
                sb.toString()
            }
        } catch (_: Throwable) {
            return emptyList()
        }
        return try {
            val parsed = CurriculumMapper.parseJson(jsonStr) as? List<Any?> ?: emptyList()
            parsed.mapNotNull { it as? Map<String, Any?> }
        } catch (_: Throwable) {
            emptyList()
        }
    }
}
