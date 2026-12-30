package com.example.model

enum class AppThemeMode(
    val label: String,
    val isDark: Boolean,
) {
    LIGHT("Light Mode", false),
    DARK("Dark Mode", true),
    GREEN("Green Mode", false),
    RED("Red Mode", false),
    BRAND("Brand Mode", false);

    fun next(): AppThemeMode = entries[(ordinal + 1) % entries.size]
}

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val isRtl: Boolean = false,
) {
    AFAAN_OROMOO("om", "Afaan Oromoo", "Afaan Oromoo", false),
    AMHARIC("am", "አማርኛ", "Amharic", false),
    ENGLISH("en", "English", "English", false),
    ARABIC("ar", "العربية", "Arabic", true),
}

enum class Gender(val label: String) {
    MALE("Male"),
    FEMALE("Female"),
}

enum class AuthMode {
    LOGIN,
    REGISTER,
}

enum class AuthProvider {
    PHONE_PASSWORD,
    LOCAL,
}

enum class PaymentStatus(val label: String) {
    NONE("Not Paid"),
    PENDING("Pending Verification"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
}

enum class PaymentMethod(val label: String, val shortCode: String) {
    EBIRR("eBirr", "EBIRR"),
    TELEBIRR("Telebirr", "TELEBIRR"),
    BANK_TRANSFER("Bank Transfer", "BANK"),
}

data class BankPaymentAccount(
    val id: String,
    val bankName: String,
    val accountNumber: String,
    val accountHolderName: String = "",
    val isEnabled: Boolean = true,
)

data class PaymentSettings(
    val paymentEnabled: Boolean = false,
    val amountBirr: Int = 300,
    val ebirrEnabled: Boolean = true,
    val ebirrAccount: String = "+251 91 000 0001",
    val telebirrEnabled: Boolean = true,
    val telebirrAccount: String = "+251 91 000 0002",
    val bankAccounts: List<BankPaymentAccount> = emptyList(),
    val subjectPaymentEnabled: Map<String, Boolean> = emptyMap(),
    val entranceExamSubjectYearPaymentEnabled: Map<String, Boolean> = emptyMap(),
) {
    fun isPaymentRequiredForSubject(subject: String?): Boolean {
        if (!subject.isNullOrBlank() && subjectPaymentEnabled.isNotEmpty()) {
            val normalizedTarget = subject.trim().lowercase()
            val direct = subjectPaymentEnabled.entries.firstOrNull { (k, _) ->
                val nk = k.trim().lowercase()
                nk == normalizedTarget ||
                    (nk == "ict" && (normalizedTarget == "information technology" || normalizedTarget == "it")) ||
                    (normalizedTarget == "ict" && (nk == "information technology" || nk == "it")) ||
                    (nk == "citizenship education" && (normalizedTarget == "citizenship" || normalizedTarget == "civics")) ||
                    (normalizedTarget == "citizenship education" && (nk == "citizenship" || nk == "civics")) ||
                    (nk == "health and physical education" && (normalizedTarget == "hpe" || normalizedTarget == "physical education")) ||
                    (normalizedTarget == "health and physical education" && (nk == "health and physical education" || nk == "hpe" || nk == "physical education"))
            }
            if (direct != null) return direct.value
        }
        return paymentEnabled
    }

    fun isPaymentRequiredForEntranceExam(subject: String?, year: Int?): Boolean {
        if (!subject.isNullOrBlank() && year != null && entranceExamSubjectYearPaymentEnabled.isNotEmpty()) {
            val normalizedSubject = subject.trim().lowercase()
            val candidateSubjects = buildList {
                add(normalizedSubject)
                if (normalizedSubject in setOf("civics", "citizenship", "citizenship education")) {
                    add("civics"); add("citizenship"); add("citizenship education")
                }
                if (normalizedSubject in setOf("sat", "aptitude", "scholastic aptitude test")) {
                    add("sat"); add("aptitude")
                }
                if (normalizedSubject in setOf("ict", "information technology", "it")) {
                    add("ict"); add("information technology")
                }
                if (normalizedSubject in setOf("hpe", "health and physical education", "physical education")) {
                    add("hpe"); add("health and physical education")
                }
            }.distinct()
            for (cand in candidateSubjects) {
                val key = "${cand}_$year"
                if (entranceExamSubjectYearPaymentEnabled.containsKey(key)) {
                    return entranceExamSubjectYearPaymentEnabled[key] == true
                }
            }
        }
        return isPaymentRequiredForSubject(subject)
    }
}

data class PaymentRequestRecord(
    val id: String,
    val userId: String,
    val studentName: String,
    val phoneNumber: String,
    val method: PaymentMethod,
    val amountBirr: Int,
    val transactionRef: String,
    val status: PaymentStatus,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val screenshotBase64: String = "",
    val screenshotFileName: String = "",
    val subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    val bankName: String = "",
    val bankAccountNumber: String = "",
    val referredByCode: String = "",
    val referredByName: String = "",
    val commissionBirr: Int = 0,
)

sealed interface ProtectedTarget {
    data class CourseDetail(val courseId: String, val lessonId: String? = null) : ProtectedTarget
    data class CourseNotes(val courseId: String) : ProtectedTarget
    data class ExamSelection(
        val examId: String,
        val examMode: ExamMode = ExamMode.TIMED,
        val selectedYear: Int? = null,
    ) : ProtectedTarget
    data class QuickShortcut(val shortcut: String) : ProtectedTarget
}

enum class MainTab(val label: String) {
    HOME("Home"),
    COURSES("Courses"),
    EXAM("Exam"),
    AI("AI Tutor"),
    RESULTS("Results"),
    PROFILE("Profile"),
}

enum class GradeLevel(val number: Int, val label: String) {
    GRADE_9(9, "Grade 9"),
    GRADE_10(10, "Grade 10"),
    GRADE_11(11, "Grade 11"),
    GRADE_12(12, "Grade 12");

    companion object {
        fun fromNumber(number: Int): GradeLevel =
            entries.firstOrNull { it.number == number } ?: GRADE_12
    }
}

enum class ExamType(val label: String, val requiresSemester: Boolean) {
    MID("Mid\nExam", true),
    FINAL("Final\nExam", true),
    MODEL("Model\nExam", false),
    ENTRANCE("Entrance\nExam", false);

    val singleLineLabel: String
        get() = label.replace("\n", " ")

    companion object {
        fun availableFor(grade: GradeLevel): List<ExamType> = when (grade) {
            GradeLevel.GRADE_9, GradeLevel.GRADE_10, GradeLevel.GRADE_11 -> listOf(MID, FINAL)
            GradeLevel.GRADE_12 -> listOf(MID, FINAL, MODEL, ENTRANCE)
        }
    }
}

enum class Semester(val label: String) {
    SEMESTER_1("Semester 1"),
    SEMESTER_2("Semester 2"),
}

enum class AcademicStream(val label: String, val shortLabel: String) {
    GENERAL("General Subjects", "General"),
    NATURAL_SCIENCE("Natural Science", "Natural Sci"),
    SOCIAL_SCIENCE("Social Science", "Social Sci");

    companion object {
        fun availableFor(grade: GradeLevel?): List<AcademicStream> = when (grade) {
            GradeLevel.GRADE_9, GradeLevel.GRADE_10 -> listOf(GENERAL)
            GradeLevel.GRADE_11, GradeLevel.GRADE_12 -> listOf(NATURAL_SCIENCE, SOCIAL_SCIENCE)
            null -> entries
        }

        fun effectiveFor(grade: GradeLevel, stream: AcademicStream?): AcademicStream = when (grade) {
            GradeLevel.GRADE_9, GradeLevel.GRADE_10 -> GENERAL
            GradeLevel.GRADE_11, GradeLevel.GRADE_12 ->
                if (stream == SOCIAL_SCIENCE) SOCIAL_SCIENCE else NATURAL_SCIENCE
        }
    }
}

enum class NoteCategory(val label: String) {
    STUDY_GUIDE("Study Guide"),
    EXTREME_SERIES("Extreme Series"),
    OFFICIAL_HANDOUT("Official Handout"),
}

enum class SubjectTheme {
    MATH,
    PHYSICS,
    CHEMISTRY,
    BIOLOGY,
    ENGLISH,
    ICT,
    AI_DATA,
    GEOGRAPHY,
    HISTORY,
    ECONOMICS,
    CITIZENSHIP,
    HPE,
    AGRICULTURE,
    SAT;

    companion object {
        fun forSubject(subject: String): SubjectTheme = when (subject.trim().lowercase()) {
            "mathematics", "math" -> MATH
            "physics" -> PHYSICS
            "chemistry" -> CHEMISTRY
            "biology" -> BIOLOGY
            "english" -> ENGLISH
            "ict", "information technology", "it" -> ICT
            "ai & data", "ai" -> AI_DATA
            "geography" -> GEOGRAPHY
            "history" -> HISTORY
            "economics" -> ECONOMICS
            "citizenship education", "citizenship", "civics" -> CITIZENSHIP
            "health and physical education", "hpe", "physical education", "health & pe" -> HPE
            "agriculture" -> AGRICULTURE
            "sat", "scholastic aptitude test", "aptitude" -> SAT
            else -> ICT
        }
    }
}

enum class CourseTabFilter(val label: String) {
    COURSES("Courses"),
    MY_COURSES("My Courses"),
    FAVORITES("Favorites"),
    DOWNLOADS("Downloads"),
}

enum class CourseSection(val label: String) {
    SUBJECTS("Lessons"),
    NOTES("Notes"),
    QUIZZES("Quizzes"),
    FLASHCARDS("Flashcards"),
    EXAMS("Exams"),
    ABOUT("About"),
}

enum class ExamMode(val label: String, val subtitle: String) {
    TIMED("Timed Exam", "Official countdown timer with auto-submit"),
    PRACTICE("Practice Mode", "Untimed study mode with instant answer check"),
}

enum class ResultsSection(val label: String) {
    RESULTS("Results"),
    ANALYTICS("Analytics"),
    STUDY_PLANNER("Study Planner"),
}

enum class ExamDifficulty(val label: String) {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard"),
}

enum class ExamStatus(val label: String) {
    NOT_STARTED("Not Started"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    LOCKED("Locked"),
}

enum class QuestionFormat {
    MULTIPLE_CHOICE,
    TRUE_FALSE,
}

enum class TaskPriority(val label: String) {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low"),
}

enum class PlannerFilter(val label: String) {
    TODAY("Today"),
    UPCOMING("Upcoming"),
    OVERDUE("Overdue"),
    COMPLETED("Completed"),
}

enum class PlannerRange(val label: String) {
    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly"),
}

enum class SubscriptionPackage(val label: String, val priceBirr: Int, val description: String) {
    BASIC("Basic Package", 300, "Full units, notes, flashcards, quizzes, Mid/Final, all Models & 2013/2016–2018 exams"),
    PREMIUM("Premium Package", 500, "Access all grades, all years & model exams"),
}

data class StudentProfile(
    val name: String,
    val firstName: String,
    val email: String = "",
    val grade: GradeLevel,
    val schoolName: String,
    val joinedDate: String,
    val isVerified: Boolean,
    val enrolledCoursesCount: Int,
    val overallProgressPercent: Int,
    val dayStreak: Int,
    val phoneNumber: String = "",
    val gender: Gender = Gender.MALE,
    val isAdmin: Boolean = false,
    val stream: AcademicStream = AcademicStream.availableFor(grade).first(),
    val uid: String = "",
    val lastName: String = "",
    val paymentStatus: PaymentStatus = PaymentStatus.NONE,
    val subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    val referralCode: String = "",
    val referredByCode: String = "",
    val referredByName: String = "",
    val basicUnlockedByReferrals: Boolean = false,
)

data class RegisteredAccount(
    val id: String,
    val fullName: String,
    val email: String = "",
    val phoneNumber: String,
    val gender: Gender,
    val grade: GradeLevel,
    val schoolName: String,
    val passwordHash: String = "",
    val authProvider: AuthProvider = AuthProvider.PHONE_PASSWORD,
    val createdAtLabel: String = "Just now",
    val isAdmin: Boolean = false,
    val stream: AcademicStream = AcademicStream.availableFor(grade).first(),
    val uid: String = id,
    val firstName: String = fullName.substringBefore(" "),
    val lastName: String = fullName.substringAfter(" ", ""),
    val paymentStatus: PaymentStatus = PaymentStatus.NONE,
    val subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    val referralCode: String = "",
    val referredByCode: String = "",
    val referredByName: String = "",
    val basicUnlockedByReferrals: Boolean = false,
)

data class LessonExercise(
    val id: String,
    val question: String,
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int = 0,
    val answerExplanation: String = "",
    val isRestrictedKey: Boolean = false,
)

data class SubLesson(
    val id: String,
    val number: Int,
    val title: String,
    val content: String = "",
    val keyPoints: List<String> = emptyList(),
    val formulas: List<String> = emptyList(),
    val workedExamples: List<String> = emptyList(),
)

data class CourseLesson(
    val id: String,
    val number: Int,
    val unitTitle: String,
    val title: String,
    val subtitle: String,
    val objectives: List<String>,
    val durationMinutes: Int,
    val isCompleted: Boolean,
    val isLocked: Boolean,
    val equationBadge: String,
    val lessonText: String = "",
    val formulas: List<String> = emptyList(),
    val workedExamples: List<String> = emptyList(),
    val exercises: List<LessonExercise> = emptyList(),
    val updatedAtMillis: Long = 1700000000000L,
    val youtubeUrl: String = "",
    val subLessons: List<SubLesson> = emptyList(),
)

data class NoteArticle(
    val id: String,
    val title: String,
    val chapter: String,
    val readTimeMinutes: Int,
    val definition: String,
    val formula: String,
    val explanation: String,
    val example: String,
    val keyTakeaways: List<String>,
    val isBookmarked: Boolean = false,
    val isRead: Boolean = false,
    val category: NoteCategory = NoteCategory.STUDY_GUIDE,
)

data class FlashcardItem(
    val id: String,
    val category: String,
    val front: String,
    val back: String,
    val isKnown: Boolean = false,
    val needsRevision: Boolean = false,
)

data class VideoLesson(
    val id: String,
    val number: Int,
    val title: String,
    val description: String,
    val durationText: String,
    val youtubeId: String,
    val watchProgress: Float,
    val isCompleted: Boolean,
    val transcript: String = "",
)

data class Course(
    val id: String,
    val title: String,
    val subject: String,
    val levelBadge: String,
    val grade: GradeLevel,
    val description: String,
    val instructor: String,
    val durationText: String,
    val totalLessonsLabel: String,
    val rating: Double,
    val progressPercent: Int,
    val isEnrolled: Boolean,
    val isFavorite: Boolean,
    val isDownloaded: Boolean,
    val theme: SubjectTheme,
    val overviewSummary: String,
    val lessons: List<CourseLesson>,
    val notes: List<NoteArticle>,
    val flashcards: List<FlashcardItem>,
    val videos: List<VideoLesson>,
    val isPublished: Boolean = true,
    val isAdminPrivate: Boolean = false,
    val updatedAtMillis: Long = 1700000000000L,
    val stream: AcademicStream = AcademicStream.GENERAL,
    val curriculumOrder: Int = 0,
    val coverTag: String = "",
)

fun Course.isAccessibleTo(
    studentGrade: GradeLevel?,
    studentStream: AcademicStream?,
    isAdmin: Boolean,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    isSignedIn: Boolean = true,
    hasPaidOrEarnedBasic: Boolean = true,
): Boolean {
    if (isAdmin) return true
    if (!isPublished || isAdminPrivate) return false
    if (!isSignedIn) return true
    if (hasPaidOrEarnedBasic && subscriptionPackage == SubscriptionPackage.PREMIUM) return true
    val requiredGrade = studentGrade ?: return false
    if (grade != requiredGrade) return false
    val effective = AcademicStream.effectiveFor(requiredGrade, studentStream)
    return when (effective) {
        AcademicStream.GENERAL -> stream == AcademicStream.GENERAL
        AcademicStream.NATURAL_SCIENCE, AcademicStream.SOCIAL_SCIENCE ->
            stream == effective || stream == AcademicStream.GENERAL
    }
}

fun Course.isAccessibleTo(profile: StudentProfile, isSignedIn: Boolean = true): Boolean =
    isAccessibleTo(
        studentGrade = profile.grade,
        studentStream = profile.stream,
        isAdmin = profile.isAdmin,
        subscriptionPackage = profile.subscriptionPackage,
        isSignedIn = isSignedIn,
        hasPaidOrEarnedBasic = profile.isAdmin || profile.paymentStatus == PaymentStatus.APPROVED || profile.basicUnlockedByReferrals,
    )

val ENTRANCE_EXAM_YEARS: List<Int> = (1995..2018).toList()

fun examLetterGradeFor(percentage: Int): String = when {
    percentage >= 90 -> "A+"
    percentage >= 85 -> "A"
    percentage >= 80 -> "A-"
    percentage >= 75 -> "B+"
    percentage >= 70 -> "B"
    percentage >= 60 -> "C+"
    percentage >= 50 -> "C"
    else -> "F"
}

data class ExamQuestion(
    val id: String,
    val prompt: String,
    val format: QuestionFormat,
    val options: List<String>,
    val correctOptionIndex: Int,
    val marks: Int,
    val explanation: String,
    val topicTag: String = "",
    val diagramId: String? = null,
    val contextPassage: String? = null,
)

data class ExamItem(
    val id: String,
    val title: String,
    val grade: GradeLevel,
    val examType: ExamType,
    val semester: Semester?,
    val setLabel: String?,
    val subject: String,
    val theme: SubjectTheme,
    val durationMinutes: Int,
    val difficulty: ExamDifficulty,
    val status: ExamStatus,
    val questions: List<ExamQuestion>,
    val isAnswerKeyRestricted: Boolean = true,
    val examYear: Int? = null,
    val subjectCode: String? = null,
    val bookletCode: String? = null,
    val stream: AcademicStream? = null,
    val courseId: String? = null,
    val expectedQuestionCount: Int = 0,
) {
    val displayQuestionCount: Int
        get() = if (questions.isNotEmpty()) questions.size else expectedQuestionCount
}

fun ExamItem.isAccessibleTo(
    studentGrade: GradeLevel?,
    studentStream: AcademicStream?,
    isAdmin: Boolean,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    isSignedIn: Boolean = true,
    hasPaidOrEarnedBasic: Boolean = true,
): Boolean {
    if (isAdmin || !isSignedIn) return true
    if (!hasPaidOrEarnedBasic) {
        // Free registered students: can attempt 2013 E.C. national exams (10 Qs) across all courses; no Mid/Final/Model
        return examType == ExamType.ENTRANCE && examYear == 2013
    }
    if (subscriptionPackage == SubscriptionPackage.PREMIUM) return true
    if (examType == ExamType.MODEL) {
        val requiredGrade = studentGrade ?: return true
        val effective = AcademicStream.effectiveFor(requiredGrade, studentStream)
        return when (effective) {
            AcademicStream.GENERAL -> true
            AcademicStream.NATURAL_SCIENCE, AcademicStream.SOCIAL_SCIENCE ->
                stream == null || stream == AcademicStream.GENERAL || stream == effective
        }
    }
    if (examType == ExamType.ENTRANCE) {
        val year = examYear ?: 0
        // Basic (300 Birr or 25 paid invites): 2013, 2016, 2017 & 2018 E.C. + all Model exams
        if (year !in com.example.data.AccessPolicy.BASIC_ENTRANCE_YEARS) return false
        val requiredGrade = studentGrade ?: return false
        val effective = AcademicStream.effectiveFor(requiredGrade, studentStream)
        return when (effective) {
            AcademicStream.GENERAL -> true
            AcademicStream.NATURAL_SCIENCE, AcademicStream.SOCIAL_SCIENCE ->
                stream == null || stream == AcademicStream.GENERAL || stream == effective
        }
    }
    val requiredGrade = studentGrade ?: return false
    if (grade != requiredGrade) return false
    val effective = AcademicStream.effectiveFor(requiredGrade, studentStream)
    return when (effective) {
        AcademicStream.GENERAL -> stream == null || stream == AcademicStream.GENERAL
        AcademicStream.NATURAL_SCIENCE, AcademicStream.SOCIAL_SCIENCE ->
            stream == null || stream == AcademicStream.GENERAL || stream == effective
    }
}

fun ExamItem.isAccessibleTo(profile: StudentProfile, isSignedIn: Boolean = true): Boolean =
    isAccessibleTo(
        studentGrade = profile.grade,
        studentStream = profile.stream,
        isAdmin = profile.isAdmin,
        subscriptionPackage = profile.subscriptionPackage,
        isSignedIn = isSignedIn,
        hasPaidOrEarnedBasic = profile.isAdmin || profile.paymentStatus == PaymentStatus.APPROVED || profile.basicUnlockedByReferrals,
    )

data class ExamAnswerReview(
    val question: ExamQuestion,
    val selectedOptionIndex: Int?,
    val isCorrect: Boolean,
)

data class ExamResultRecord(
    val id: String,
    val examId: String,
    val subject: String,
    val examTitle: String,
    val examType: ExamType,
    val grade: GradeLevel,
    val semester: Semester?,
    val dateLabel: String,
    val durationText: String,
    val timeTakenMinutes: Int,
    val totalMarks: Int,
    val marksObtained: Int,
    val percentage: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val unansweredCount: Int,
    val passed: Boolean,
    val theme: SubjectTheme,
    val reviews: List<ExamAnswerReview> = emptyList(),
    val examYear: Int? = null,
    val stream: AcademicStream? = null,
)

data class StudyTask(
    val id: String,
    val title: String,
    val subject: String,
    val dueLabel: String,
    val durationMinutes: Int,
    val priority: TaskPriority,
    val filterBucket: PlannerFilter,
    val isCompleted: Boolean,
    val reminderEnabled: Boolean = true,
)

data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val isUnlocked: Boolean,
    val tierColorHex: Long,
)

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timeAgo: String,
    val isUnread: Boolean,
)

data class UpcomingActivity(
    val id: String,
    val monthShort: String,
    val dayNumber: String,
    val weekdayShort: String,
    val title: String,
    val subtitle: String,
    val timeText: String,
    val linkedExamId: String?,
    val grade: GradeLevel? = null,
    val stream: AcademicStream? = null,
) {
    fun isAccessibleTo(profile: StudentProfile): Boolean {
        if (profile.isAdmin) return true
        if (grade != null && grade != profile.grade) return false
        val effective = AcademicStream.effectiveFor(profile.grade, profile.stream)
        return stream == null || stream == AcademicStream.GENERAL || stream == effective
    }
}

data class TextbookItem(
    val id: String,
    val title: String,
    val subject: String,
    val grade: GradeLevel,
    val stream: AcademicStream = AcademicStream.GENERAL,
    val author: String = "Ministry of Education • Smart Student",
    val editionLabel: String = "New Curriculum Edition",
    val pageCount: Int = 180,
    val fileUri: String = "",
    val fileName: String = "",
    val downloadUrl: String = "",
    val summary: String = "",
    val assetBookSlug: String = "",
    val updatedAtMillis: Long = 1700000000000L,
)

fun TextbookItem.isAccessibleTo(
    studentGrade: GradeLevel?,
    studentStream: AcademicStream?,
    isAdmin: Boolean,
    subscriptionPackage: SubscriptionPackage = SubscriptionPackage.BASIC,
    isSignedIn: Boolean = true,
    hasPaidOrEarnedBasic: Boolean = true,
): Boolean {
    if (isAdmin || !isSignedIn) return true
    if (hasPaidOrEarnedBasic && subscriptionPackage == SubscriptionPackage.PREMIUM) return true
    val requiredGrade = studentGrade ?: return false
    if (grade != requiredGrade) return false
    val effective = AcademicStream.effectiveFor(requiredGrade, studentStream)
    return when (effective) {
        AcademicStream.GENERAL -> stream == AcademicStream.GENERAL
        AcademicStream.NATURAL_SCIENCE, AcademicStream.SOCIAL_SCIENCE ->
            stream == effective || stream == AcademicStream.GENERAL
    }
}

fun TextbookItem.isAccessibleTo(profile: StudentProfile, isSignedIn: Boolean = true): Boolean =
    isAccessibleTo(
        studentGrade = profile.grade,
        studentStream = profile.stream,
        isAdmin = profile.isAdmin,
        subscriptionPackage = if (com.example.data.AccessPolicy.hasPaidOrEarnedBasicAccess(profile)) {
            profile.subscriptionPackage
        } else {
            SubscriptionPackage.BASIC
        },
        isSignedIn = isSignedIn,
    )

data class ActiveExamSession(
    val exam: ExamItem,
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val markedForReview: Set<String> = emptySet(),
    val remainingSeconds: Int,
    val totalSeconds: Int,
    val examMode: ExamMode = ExamMode.TIMED,
    val revealedQuestionIds: Set<String> = emptySet(),
    val isFreePreviewLimited: Boolean = false,
    val originalQuestionCount: Int = exam.questions.size,
)

// --- Course-Powered Educational AI Models ---

enum class KnowledgeSourceType(val displayLabel: String) {
    COURSE_CONTENT("Course Content"),
    ADDITIONAL_AI_KNOWLEDGE("Additional AI Knowledge"),
    MATHEMATICAL_CALCULATION("Mathematical Calculation"),
    GENERAL_KNOWLEDGE("General Knowledge"),
    CONVERSATIONAL("Basirah AI"),
    UNAVAILABLE("Unavailable"),
}

enum class AiIntent(val displayLabel: String) {
    EXPLAIN_TOPIC("Explain Topic"),
    DEFINE_CONCEPT("Define Concept"),
    SOLVE_MATH("Solve Problem"),
    FIND_FORMULA("Find Formula"),
    SUMMARIZE_CHAPTER("Summarize Lesson / Chapter"),
    GENERATE_NOTES("Generate Study Notes"),
    GENERATE_PRACTICE("Practice Questions"),
    FLASHCARD_REQUEST("Flashcard Practice"),
    CHECK_ANSWER("Check Answer"),
    EXAM_PREP("Exam Preparation"),
    STUDY_PLAN("Study Guidance"),
    ENGLISH_COACH("English Language"),
    FOLLOW_UP_CLARIFY("Follow-up Clarification"),
    GREETING("Greeting"),
    PERSONAL_IDENTITY("Basirah Identity"),
    SOCIAL_COURTESY("Social Chat"),
    EMOTIONAL_SUPPORT("Empathy & Encouragement"),
    EVERYDAY_CHAT("Everyday Conversation"),
    FAREWELL("Farewell"),
    GENERAL_QA("Course Q&A"),
}

enum class AiQuestionScope(val label: String) {
    AUTO("All Courses"),
    CURRENT_COURSE("Current Course"),
    CURRENT_LESSON("Current Lesson"),
}

enum class AiMessageRole {
    STUDENT,
    ASSISTANT,
}

data class AiLearningContext(
    val grade: GradeLevel? = null,
    val courseId: String? = null,
    val subject: String? = null,
    val chapterTitle: String? = null,
    val lessonId: String? = null,
)

data class AiCitation(
    val sourceType: KnowledgeSourceType,
    val courseId: String? = null,
    val lessonId: String? = null,
    val additionalId: String? = null,
    val gradeLabel: String = "",
    val subject: String = "",
    val courseTitle: String = "",
    val chapterTitle: String = "",
    val lessonTitle: String = "",
    val detailLabel: String = "",
) {
    val breadcrumb: String
        get() = listOf(gradeLabel, subject, chapterTitle, lessonTitle)
            .filter { it.isNotBlank() }
            .joinToString(" → ")
            .ifBlank { detailLabel.ifBlank { courseTitle } }
}

data class AiChatMessage(
    val id: String,
    val role: AiMessageRole,
    val text: String,
    val timestampMillis: Long = System.currentTimeMillis(),
    val intent: AiIntent? = null,
    val sourceType: KnowledgeSourceType = KnowledgeSourceType.COURSE_CONTENT,
    val citations: List<AiCitation> = emptyList(),
    val confidenceLabel: String = "",
    val suggestedFollowUps: List<String> = emptyList(),
    val continueLearningCourseId: String? = null,
    val continueLearningLessonId: String? = null,
    val isOfflineAnswer: Boolean = false,
    val activeTopicHint: String? = null,
    val failedPrompt: String? = null,
)

data class AiConversationSession(
    val id: String,
    val title: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val contextCourseId: String? = null,
    val contextLessonId: String? = null,
    val messages: List<AiChatMessage> = emptyList(),
)

data class AdditionalKnowledgeItem(
    val id: String,
    val title: String,
    val grade: GradeLevel,
    val subject: String,
    val topic: String,
    val content: String,
    val keyPoints: String = "",
    val exampleOrFormula: String = "",
    val keywords: List<String> = emptyList(),
    val sourceTypeLabel: String = "Additional Reference",
    val languageCode: String = "en",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis(),
    val stream: AcademicStream? = null,
)

sealed class CourseSyncEvent(val payloadId: String) {
    data class CourseCreated(val course: Course) : CourseSyncEvent(course.id)
    data class CourseUpdated(val course: Course) : CourseSyncEvent(course.id)
    data class CourseDeleted(val courseId: String) : CourseSyncEvent(courseId)
    data class LessonCreated(val course: Course, val lesson: CourseLesson) : CourseSyncEvent("${course.id}:${lesson.id}")
    data class LessonUpdated(val course: Course, val lesson: CourseLesson) : CourseSyncEvent("${course.id}:${lesson.id}")
    data class LessonDeleted(val courseId: String, val lessonId: String) : CourseSyncEvent("$courseId:$lessonId")
    data class CourseDownloadChanged(val course: Course) : CourseSyncEvent(course.id)
    data class AdditionalKnowledgeSaved(val item: AdditionalKnowledgeItem) : CourseSyncEvent(item.id)
    data class AdditionalKnowledgeDeleted(val itemId: String) : CourseSyncEvent(itemId)
    data class FullRebuildRequested(val reason: String = "manual") : CourseSyncEvent("rebuild")
}

data class AiSyncStatus(
    val indexedCourseCount: Int = 0,
    val indexedLessonCount: Int = 0,
    val indexedAdditionalCount: Int = 0,
    val pendingRetryCount: Int = 0,
    val lastSyncMillis: Long = 0L,
    val storageSizeBytes: Long = 0L,
    val ftsMode: String = "FTS5",
    val lastError: String? = null,
)
