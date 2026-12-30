package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ai.KnowledgeImportResult
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.util.YouTubeUtils

private enum class AdminTab(val label: String) {
    STUDENTS("Students"),
    CONTROLS("Controls"),
    COURSES("Courses"),
    EXAMS("Exams"),
    TEXTBOOKS("Textbooks"),
    PAYMENTS("Payments"),
    ADDITIONAL_AI("AI Knowledge"),
}

private enum class AdminCourseSubTab(val label: String) {
    UNITS("Units"),
    NOTES("Notes"),
    FLASHCARDS("Cards"),
    EXAMS("Exams"),
    QUIZZES("Quizzes"),
}

@Composable
fun AdminManagementScreen(
    courses: List<Course>,
    additionalKnowledge: List<AdditionalKnowledgeItem>,
    syncStatus: AiSyncStatus,
    onBack: () -> Unit,
    onSaveCourse: (Course) -> Unit,
    onDeleteCourse: (String) -> Unit,
    onSaveLesson: (courseId: String, lesson: CourseLesson) -> Unit,
    onDeleteLesson: (courseId: String, lessonId: String) -> Unit,
    onSaveAdditional: (AdditionalKnowledgeItem) -> Unit,
    onDeleteAdditional: (String) -> Unit,
    onImportAdditional: (rawText: String, grade: GradeLevel, subject: String, onDone: (KnowledgeImportResult) -> Unit) -> Unit,
    onRetryPendingSync: () -> Unit,
    onRebuildIndex: () -> Unit,
    exams: List<ExamItem> = emptyList(),
    paymentSettings: PaymentSettings = PaymentSettings(),
    paymentRequests: List<PaymentRequestRecord> = emptyList(),
    onSaveExam: (ExamItem) -> Unit = {},
    onDeleteExam: (String) -> Unit = {},
    onSavePaymentSettings: (PaymentSettings) -> Unit = {},
    onReviewPaymentRequest: (requestId: String, studentUid: String, approve: Boolean) -> Unit = { _, _, _ -> },
    textbooks: List<TextbookItem> = emptyList(),
    onSaveNote: (courseId: String, NoteArticle) -> Unit = { _, _ -> },
    onDeleteNote: (courseId: String, noteId: String) -> Unit = { _, _ -> },
    onSaveFlashcard: (courseId: String, FlashcardItem) -> Unit = { _, _ -> },
    onDeleteFlashcard: (courseId: String, cardId: String) -> Unit = { _, _ -> },
    onSaveVideo: (courseId: String, VideoLesson) -> Unit = { _, _ -> },
    onDeleteVideo: (courseId: String, videoId: String) -> Unit = { _, _ -> },
    onSaveLessonExercises: (courseId: String, lessonId: String, List<LessonExercise>) -> Unit = { _, _, _ -> },
    onSaveTextbook: (TextbookItem) -> Unit = {},
    onDeleteTextbook: (String) -> Unit = {},
    onBulkSaveLessons: (courseId: String, List<CourseLesson>) -> Unit = { _, _ -> },
    onSaveSubLessons: (courseId: String, lessonId: String, List<SubLesson>) -> Unit = { _, _, _ -> },
    onBulkSaveNotes: (courseId: String, List<NoteArticle>) -> Unit = { _, _ -> },
    onBulkSaveFlashcards: (courseId: String, List<FlashcardItem>) -> Unit = { _, _ -> },
    onBulkSaveVideos: (courseId: String, List<VideoLesson>) -> Unit = { _, _ -> },
    referralSettings: com.example.data.ReferralSettings = com.example.data.ReferralSettings(),
    referralRecords: List<com.example.data.ReferralRecord> = emptyList(),
    onSaveReferralSettings: (com.example.data.ReferralSettings) -> Unit = {},
    onToggleReferralEnabled: (Boolean) -> Unit = {},
    onScheduleReferralWindow: (durationDays: Int, commissionPercent: Int) -> Unit = { _, _ -> },
    appControls: com.example.data.AppControlSettings = com.example.data.AppControlSettings(),
    students: List<com.example.data.AdminStudentSummary> = emptyList(),
    onSaveAppControls: (com.example.data.AppControlSettings) -> Unit = {},
    onApproveStudent: (com.example.data.AdminStudentSummary) -> Unit = {},
) {
    val palette = LocalSmartPalette.current
    val adminContext = LocalContext.current
    var activeTab by remember { mutableStateOf(AdminTab.COURSES) }

    var courseSearch by remember { mutableStateOf("") }
    var courseSubTab by remember { mutableStateOf(AdminCourseSubTab.UNITS) }
    var editingCourse by remember { mutableStateOf<Course?>(null) }
    var showCourseEditor by remember { mutableStateOf(false) }

    var lessonTargetCourseId by remember { mutableStateOf<String?>(null) }
    var editingLesson by remember { mutableStateOf<CourseLesson?>(null) }
    var showLessonEditor by remember { mutableStateOf(false) }

    var noteTargetCourseId by remember { mutableStateOf<String?>(null) }
    var editingNote by remember { mutableStateOf<NoteArticle?>(null) }
    var showNoteEditor by remember { mutableStateOf(false) }

    var flashcardTargetCourseId by remember { mutableStateOf<String?>(null) }
    var editingFlashcard by remember { mutableStateOf<FlashcardItem?>(null) }
    var showFlashcardEditor by remember { mutableStateOf(false) }

    var videoTargetCourseId by remember { mutableStateOf<String?>(null) }
    var editingVideo by remember { mutableStateOf<VideoLesson?>(null) }
    var showVideoEditor by remember { mutableStateOf(false) }

    var selectedQuizLessonIds by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var quizTargetCourseId by remember { mutableStateOf<String?>(null) }
    var quizTargetLessonId by remember { mutableStateOf<String?>(null) }
    var editingQuizExercise by remember { mutableStateOf<LessonExercise?>(null) }
    var showQuizEditor by remember { mutableStateOf(false) }

    var editingExam by remember { mutableStateOf<ExamItem?>(null) }
    var showExamEditor by remember { mutableStateOf(false) }
    var examSearch by remember { mutableStateOf("") }

    var editingTextbook by remember { mutableStateOf<TextbookItem?>(null) }
    var showTextbookEditor by remember { mutableStateOf(false) }
    var textbookSearch by remember { mutableStateOf("") }

    var editingAdditional by remember { mutableStateOf<AdditionalKnowledgeItem?>(null) }
    var showAdditionalEditor by remember { mutableStateOf(false) }
    var showImportDialog by remember { mutableStateOf(false) }
    var additionalSearch by remember { mutableStateOf("") }
    var paymentStatusFilter by remember { mutableStateOf<PaymentStatus?>(null) }
    var expandedCourseId by remember { mutableStateOf<String?>(courses.firstOrNull()?.id) }

    val sortedPayments = remember(paymentRequests) {
        paymentRequests.sortedWith(
            compareBy<PaymentRequestRecord> {
                when (it.status) {
                    PaymentStatus.PENDING -> 0
                    PaymentStatus.REJECTED -> 1
                    PaymentStatus.APPROVED -> 2
                    PaymentStatus.NONE -> 3
                }
            }.thenByDescending { it.createdAtMillis },
        )
    }
    val pendingPaymentCount = remember(paymentRequests) { paymentRequests.count { it.status == PaymentStatus.PENDING } }
    val approvedPaymentCount = remember(paymentRequests) { paymentRequests.count { it.status == PaymentStatus.APPROVED } }
    val rejectedPaymentCount = remember(paymentRequests) { paymentRequests.count { it.status == PaymentStatus.REJECTED } }
    val filteredPayments = remember(sortedPayments, paymentStatusFilter) {
        val activeFilter = paymentStatusFilter
        if (activeFilter == null) sortedPayments else sortedPayments.filter { it.status == activeFilter }
    }

    BackHandler { onBack() }

    SmartStudentWaveBackground(applyStatusBarPadding = false) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 6.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // 1. Header
            item {
                SmartBlueCurvedHeader(
                    title = "Admin Studio Dashboard",
                    subtitle = "Courses, YouTube lessons, exams, payments & AI",
                    onBack = onBack,
                    backTestTag = "admin_back_button",
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = palette.glassMint,
                        border = BorderStroke(1.dp, palette.accentPrimary),
                    ) {
                        Text(
                            text = "ADMIN",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = palette.accentPrimary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            // 2. Live AI Index & Storage Telemetry Card
            item {
                ComponentSectionBox {
                    SectionTitleRow(
                        title = "Platform & AI Sync Overview",
                        icon = Icons.Rounded.Sync,
                        actionText = null,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AdminStatTile("Students", students.size.toString(), Modifier.weight(1f))
                        AdminStatTile("Courses", courses.size.toString(), Modifier.weight(1f))
                        AdminStatTile("Exams", exams.size.toString(), Modifier.weight(1f))
                        AdminStatTile("Books", textbooks.size.toString(), Modifier.weight(1f))
                        AdminStatTile(
                            "Queue",
                            paymentRequests.count { it.status == PaymentStatus.PENDING }.toString(),
                            Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Index: ${syncStatus.ftsMode} • Pending: ${syncStatus.pendingRetryCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (syncStatus.pendingRetryCount > 0) CoralRed else palette.textSecondary,
                            modifier = Modifier.weight(1f),
                        )
                        if (syncStatus.pendingRetryCount > 0) {
                            SecondaryGreenButton(
                                text = "Retry Sync",
                                leadingIcon = Icons.Rounded.Replay,
                                onClick = onRetryPendingSync,
                                height = 46.dp,
                            )
                        }
                        SecondaryGreenButton(
                            text = "Rebuild AI",
                            leadingIcon = Icons.Rounded.Autorenew,
                            onClick = onRebuildIndex,
                            height = 46.dp,
                        )
                    }
                }
            }

            // 3. Mode Switcher Tabs (4 Tabs)
            item {
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ScreenBorderMargin),
                    cornerRadius = 6.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AdminTab.entries.forEach { tab ->
                            val selected = tab == activeTab
                            Surface(
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("admin_tab_${tab.name.lowercase()}"),
                                shape = RoundedCornerShape(6.dp),
                                color = if (selected) palette.accentPrimary else palette.glassMint,
                                border = BorderStroke(1.dp, if (selected) palette.accentBright else palette.softBorder),
                                onClick = { activeTab = tab },
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                ) {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = if (selected) PureWhite else palette.textPrimary,
                                        maxLines = 1,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            when (activeTab) {
                AdminTab.STUDENTS -> {
                    item(key = "admin_students_directory") {
                        AdminStudentsDirectorySection(
                            students = students,
                            onApproveStudent = onApproveStudent,
                        )
                    }
                }

                AdminTab.CONTROLS -> {
                    item(key = "admin_controls_and_telegram") {
                        AdminControlsAndTelegramSection(
                            appControls = appControls,
                            referralSettings = referralSettings,
                            onSaveControls = onSaveAppControls,
                            onToggleReferralEnabled = onToggleReferralEnabled,
                            onTestOpenTelegram = { url ->
                                com.example.util.ContactLinks.openUrl(adminContext, url)
                            },
                        )
                    }
                }

                AdminTab.COURSES -> {
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PrimaryGreenButton(
                                text = "Create New Course",
                                leadingIcon = Icons.Rounded.Add,
                                showTrailingArrow = false,
                                onClick = {
                                    editingCourse = null
                                    showCourseEditor = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "admin_create_course_btn",
                            )
                            GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
                                TextField(
                                    value = courseSearch,
                                    onValueChange = { courseSearch = it },
                                    placeholder = { Text("Search courses by title, subject, or grade...", color = palette.textMuted) },
                                    leadingIcon = { Icon(Icons.Rounded.Search, null, tint = PrimaryGreen) },
                                    singleLine = true,
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedTextColor = palette.textPrimary,
                                        unfocusedTextColor = palette.textPrimary,
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }

                    val filteredCourses = courses.filter { c ->
                        courseSearch.isBlank() ||
                            c.title.contains(courseSearch, ignoreCase = true) ||
                            c.subject.contains(courseSearch, ignoreCase = true) ||
                            c.grade.label.contains(courseSearch, ignoreCase = true)
                    }

                    items(filteredCourses, key = { it.id }) { course ->
                        val isExpanded = expandedCourseId == course.id
                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin),
                            cornerRadius = 6.dp,
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    SeparatedCourseCover(
                                        grade = course.grade,
                                        stream = course.stream,
                                        subject = course.subject,
                                        contentDescription = "${course.grade.label} ${course.subject} cover",
                                        cornerRadius = 5.dp,
                                        modifier = Modifier.size(width = 46.dp, height = 60.dp),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = course.title,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                        Text(
                                            text = "${course.grade.label} • ${course.lessons.size} Units • ${course.notes.size} Notes • ${course.flashcards.size} Cards • ${course.videos.size} Videos",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.textSecondary,
                                        )
                                    }
                                    GreenIconBox(
                                        icon = Icons.Rounded.Edit,
                                        contentDescription = "Edit course",
                                        onClick = {
                                            editingCourse = course
                                            showCourseEditor = true
                                        },
                                        size = 46.dp,
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    GreenIconBox(
                                        icon = Icons.Rounded.DeleteOutline,
                                        contentDescription = "Delete course",
                                        onClick = { onDeleteCourse(course.id) },
                                        size = 46.dp,
                                        iconTint = CoralRed,
                                    )
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    AdminStatusPill(
                                        label = if (course.isPublished) "Published" else "Draft",
                                        active = course.isPublished,
                                        onClick = { onSaveCourse(course.copy(isPublished = !course.isPublished)) },
                                    )
                                    AdminStatusPill(
                                        label = if (course.isAdminPrivate) "Admin Private" else "Student Visible",
                                        active = !course.isAdminPrivate,
                                        onClick = { onSaveCourse(course.copy(isAdminPrivate = !course.isAdminPrivate)) },
                                    )
                                    AdminStatusPill(
                                        label = if (course.isDownloaded) "Offline Ready" else "Online Only",
                                        active = course.isDownloaded,
                                        onClick = { onSaveCourse(course.copy(isDownloaded = !course.isDownloaded)) },
                                    )
                                    AdminStatusPill(
                                        label = if (isExpanded) "Hide Content" else "Quick Content",
                                        active = isExpanded,
                                        onClick = { expandedCourseId = if (isExpanded) null else course.id },
                                    )
                                    AdminStatusPill(
                                        label = "Full Workspace & Bulk",
                                        active = true,
                                        onClick = {
                                            editingCourse = course
                                            showCourseEditor = true
                                        },
                                    )
                                }

                                if (isExpanded) {
                                    HorizontalDivider(color = palette.softBorder)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        AdminCourseSubTab.entries.forEach { subTab ->
                                            val sel = subTab == courseSubTab
                                            val countSuffix = when (subTab) {
                                                AdminCourseSubTab.UNITS -> " (${course.lessons.size})"
                                                AdminCourseSubTab.NOTES -> " (${course.notes.size})"
                                                AdminCourseSubTab.FLASHCARDS -> " (${course.flashcards.size})"
                                                AdminCourseSubTab.EXAMS -> " (${course.videos.size})"
                                                AdminCourseSubTab.QUIZZES -> " (${course.lessons.sumOf { it.exercises.size }})"
                                            }
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = if (sel) palette.accentPrimary else palette.glassMint,
                                                border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                                onClick = { courseSubTab = subTab },
                                                modifier = Modifier.testTag("admin_course_subtab_${subTab.name.lowercase()}"),
                                            ) {
                                                Text(
                                                    text = "${subTab.label}$countSuffix",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = if (sel) PureWhite else palette.textPrimary,
                                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                                )
                                            }
                                        }
                                    }

                                    when (courseSubTab) {
                                        AdminCourseSubTab.UNITS -> {
                                            course.lessons.forEach { lesson ->
                                                val ytId = YouTubeUtils.extractVideoId(lesson.youtubeUrl)
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = palette.glassMint.copy(alpha = 0.65f),
                                                    border = BorderStroke(1.dp, palette.softBorder),
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                    ) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = "${lesson.number}. ${lesson.title}",
                                                                style = MaterialTheme.typography.titleSmall,
                                                                color = palette.textPrimary,
                                                            )
                                                            Text(
                                                                text = "${lesson.unitTitle} • ${lesson.formulas.size} formulas • ${lesson.exercises.size} quiz Qs" +
                                                                    if (ytId != null) " • YouTube" else "",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = palette.textSecondary,
                                                            )
                                                        }
                                                        IconButton(
                                                            onClick = {
                                                                lessonTargetCourseId = course.id
                                                                editingLesson = lesson
                                                                showLessonEditor = true
                                                            },
                                                        ) {
                                                            Icon(Icons.Rounded.Edit, "Edit lesson", tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                                                        }
                                                        IconButton(
                                                            onClick = { onDeleteLesson(course.id, lesson.id) },
                                                        ) {
                                                            Icon(Icons.Rounded.DeleteOutline, "Delete lesson", tint = CoralRed, modifier = Modifier.size(18.dp))
                                                        }
                                                    }
                                                }
                                            }
                                            SecondaryGreenButton(
                                                text = "Add Unit / Lesson",
                                                leadingIcon = Icons.Rounded.Add,
                                                onClick = {
                                                    lessonTargetCourseId = course.id
                                                    editingLesson = null
                                                    showLessonEditor = true
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 50.dp,
                                                testTag = "admin_add_lesson_${course.id}",
                                            )
                                        }

                                        AdminCourseSubTab.NOTES -> {
                                            course.notes.forEach { note ->
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = palette.glassMint.copy(alpha = 0.65f),
                                                    border = BorderStroke(1.dp, palette.softBorder),
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                    ) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = note.title,
                                                                style = MaterialTheme.typography.titleSmall,
                                                                color = palette.textPrimary,
                                                            )
                                                            Text(
                                                                text = "${note.chapter} • ${note.category.label} • ${note.readTimeMinutes} min read",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = palette.textSecondary,
                                                            )
                                                        }
                                                        IconButton(
                                                            onClick = {
                                                                noteTargetCourseId = course.id
                                                                editingNote = note
                                                                showNoteEditor = true
                                                            },
                                                        ) {
                                                            Icon(Icons.Rounded.Edit, "Edit note", tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                                                        }
                                                        IconButton(onClick = { onDeleteNote(course.id, note.id) }) {
                                                            Icon(Icons.Rounded.DeleteOutline, "Delete note", tint = CoralRed, modifier = Modifier.size(18.dp))
                                                        }
                                                    }
                                                }
                                            }
                                            SecondaryGreenButton(
                                                text = "Add Study Note",
                                                leadingIcon = Icons.Rounded.NoteAdd,
                                                onClick = {
                                                    noteTargetCourseId = course.id
                                                    editingNote = null
                                                    showNoteEditor = true
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 50.dp,
                                                testTag = "admin_add_note_${course.id}",
                                            )
                                        }

                                        AdminCourseSubTab.FLASHCARDS -> {
                                            course.flashcards.forEach { card ->
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = palette.glassMint.copy(alpha = 0.65f),
                                                    border = BorderStroke(1.dp, palette.softBorder),
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                    ) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = card.front,
                                                                style = MaterialTheme.typography.titleSmall,
                                                                color = palette.textPrimary,
                                                                maxLines = 2,
                                                                overflow = TextOverflow.Ellipsis,
                                                            )
                                                            Text(
                                                                text = "${card.category} • Answer: ${card.back}",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = palette.textSecondary,
                                                                maxLines = 1,
                                                                overflow = TextOverflow.Ellipsis,
                                                            )
                                                        }
                                                        IconButton(
                                                            onClick = {
                                                                flashcardTargetCourseId = course.id
                                                                editingFlashcard = card
                                                                showFlashcardEditor = true
                                                            },
                                                        ) {
                                                            Icon(Icons.Rounded.Edit, "Edit flashcard", tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                                                        }
                                                        IconButton(onClick = { onDeleteFlashcard(course.id, card.id) }) {
                                                            Icon(Icons.Rounded.DeleteOutline, "Delete flashcard", tint = CoralRed, modifier = Modifier.size(18.dp))
                                                        }
                                                    }
                                                }
                                            }
                                            SecondaryGreenButton(
                                                text = "Add Flashcard",
                                                leadingIcon = Icons.Rounded.Style,
                                                onClick = {
                                                    flashcardTargetCourseId = course.id
                                                    editingFlashcard = null
                                                    showFlashcardEditor = true
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 50.dp,
                                                testTag = "admin_add_flashcard_${course.id}",
                                            )
                                        }

                                        AdminCourseSubTab.EXAMS -> {
                                            course.videos.forEach { video ->
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = palette.glassMint.copy(alpha = 0.65f),
                                                    border = BorderStroke(1.dp, palette.softBorder),
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                    ) {
                                                        Column(modifier = Modifier.weight(1f)) {
                                                            Text(
                                                                text = "${video.number}. ${video.title}",
                                                                style = MaterialTheme.typography.titleSmall,
                                                                color = palette.textPrimary,
                                                            )
                                                            Text(
                                                                text = "${video.durationText} • YouTube: ${video.youtubeId.ifBlank { "Local" }}",
                                                                style = MaterialTheme.typography.labelSmall,
                                                                color = palette.textSecondary,
                                                            )
                                                        }
                                                        IconButton(
                                                            onClick = {
                                                                videoTargetCourseId = course.id
                                                                editingVideo = video
                                                                showVideoEditor = true
                                                            },
                                                        ) {
                                                            Icon(Icons.Rounded.Edit, "Edit video", tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                                                        }
                                                        IconButton(onClick = { onDeleteVideo(course.id, video.id) }) {
                                                            Icon(Icons.Rounded.DeleteOutline, "Delete video", tint = CoralRed, modifier = Modifier.size(18.dp))
                                                        }
                                                    }
                                                }
                                            }
                                            SecondaryGreenButton(
                                                text = "Add Video Lesson",
                                                leadingIcon = Icons.Rounded.VideoLibrary,
                                                onClick = {
                                                    videoTargetCourseId = course.id
                                                    editingVideo = null
                                                    showVideoEditor = true
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 50.dp,
                                                testTag = "admin_add_video_${course.id}",
                                            )
                                        }

                                        AdminCourseSubTab.QUIZZES -> {
                                            val activeLesson = course.lessons.firstOrNull {
                                                it.id == selectedQuizLessonIds[course.id]
                                            } ?: course.lessons.firstOrNull()

                                            if (course.lessons.isEmpty()) {
                                                Text(
                                                    text = "Add a Unit/Lesson first under the Units tab before creating unit quiz questions.",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = palette.textSecondary,
                                                )
                                            } else {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .horizontalScroll(rememberScrollState()),
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                ) {
                                                    course.lessons.forEach { l ->
                                                        val sel = l.id == activeLesson?.id
                                                        Surface(
                                                            shape = RoundedCornerShape(4.dp),
                                                            color = if (sel) palette.accentDeep else palette.card,
                                                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                                            onClick = {
                                                                selectedQuizLessonIds = selectedQuizLessonIds + (course.id to l.id)
                                                            },
                                                        ) {
                                                            Text(
                                                                text = "U${l.number} (${l.exercises.size})",
                                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                                color = if (sel) PureWhite else palette.textPrimary,
                                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                            )
                                                        }
                                                    }
                                                }

                                                if (activeLesson != null) {
                                                    Text(
                                                        text = "${activeLesson.unitTitle}: ${activeLesson.title}",
                                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                        color = palette.emeraldText,
                                                    )
                                                    activeLesson.exercises.forEachIndexed { idx, ex ->
                                                        Surface(
                                                            shape = RoundedCornerShape(6.dp),
                                                            color = palette.glassMint.copy(alpha = 0.65f),
                                                            border = BorderStroke(1.dp, palette.softBorder),
                                                        ) {
                                                            Row(
                                                                modifier = Modifier
                                                                    .fillMaxWidth()
                                                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                                                verticalAlignment = Alignment.CenterVertically,
                                                            ) {
                                                                Column(modifier = Modifier.weight(1f)) {
                                                                    Text(
                                                                        text = "Q${idx + 1}. ${ex.question}",
                                                                        style = MaterialTheme.typography.titleSmall,
                                                                        color = palette.textPrimary,
                                                                        maxLines = 2,
                                                                        overflow = TextOverflow.Ellipsis,
                                                                    )
                                                                    val ansText = ex.options.getOrElse(ex.correctOptionIndex) { "" }
                                                                    Text(
                                                                        text = "Correct: ${('A' + ex.correctOptionIndex)}. $ansText",
                                                                        style = MaterialTheme.typography.labelSmall,
                                                                        color = palette.emeraldText,
                                                                        maxLines = 1,
                                                                        overflow = TextOverflow.Ellipsis,
                                                                    )
                                                                }
                                                                IconButton(
                                                                    onClick = {
                                                                        quizTargetCourseId = course.id
                                                                        quizTargetLessonId = activeLesson.id
                                                                        editingQuizExercise = ex
                                                                        showQuizEditor = true
                                                                    },
                                                                ) {
                                                                    Icon(Icons.Rounded.Edit, "Edit question", tint = palette.emeraldText, modifier = Modifier.size(18.dp))
                                                                }
                                                                IconButton(
                                                                    onClick = {
                                                                        val updated = activeLesson.exercises.filterNot { it.id == ex.id }
                                                                        onSaveLessonExercises(course.id, activeLesson.id, updated)
                                                                    },
                                                                ) {
                                                                    Icon(Icons.Rounded.DeleteOutline, "Delete question", tint = CoralRed, modifier = Modifier.size(18.dp))
                                                                }
                                                            }
                                                        }
                                                    }
                                                    SecondaryGreenButton(
                                                        text = "Add Quiz Question to Unit ${activeLesson.number}",
                                                        leadingIcon = Icons.Rounded.Quiz,
                                                        onClick = {
                                                            quizTargetCourseId = course.id
                                                            quizTargetLessonId = activeLesson.id
                                                            editingQuizExercise = null
                                                            showQuizEditor = true
                                                        },
                                                        modifier = Modifier.fillMaxWidth(),
                                                        height = 50.dp,
                                                        testTag = "admin_add_quiz_${course.id}",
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

                AdminTab.EXAMS -> {
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PrimaryGreenButton(
                                text = "Create New Exam",
                                leadingIcon = Icons.Rounded.Quiz,
                                showTrailingArrow = false,
                                onClick = {
                                    editingExam = null
                                    showExamEditor = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "admin_create_exam_btn",
                            )
                            GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
                                TextField(
                                    value = examSearch,
                                    onValueChange = { examSearch = it },
                                    placeholder = { Text("Search exams by title, subject or grade...", color = palette.textMuted) },
                                    leadingIcon = { Icon(Icons.Rounded.Search, null, tint = PrimaryGreen) },
                                    singleLine = true,
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedTextColor = palette.textPrimary,
                                        unfocusedTextColor = palette.textPrimary,
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }

                    val filteredExams = exams.filter { ex ->
                        examSearch.isBlank() ||
                            ex.title.contains(examSearch, ignoreCase = true) ||
                            ex.subject.contains(examSearch, ignoreCase = true) ||
                            ex.grade.label.contains(examSearch, ignoreCase = true) ||
                            ex.examType.singleLineLabel.contains(examSearch, ignoreCase = true)
                    }

                    items(filteredExams, key = { it.id }) { exam ->
                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = ScreenBorderMargin),
                            cornerRadius = 6.dp,
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                if (exam.examType == ExamType.ENTRANCE) {
                                    EntranceExamCoverArtwork(
                                        subject = exam.subject,
                                        theme = exam.theme,
                                        examYear = exam.examYear,
                                        stream = exam.stream,
                                        subjectCode = exam.subjectCode,
                                        bookletCode = exam.bookletCode,
                                        cornerRadius = 5.dp,
                                        modifier = Modifier.size(width = 44.dp, height = 58.dp),
                                    )
                                } else {
                                    SeparatedCourseCover(
                                        grade = exam.grade,
                                        stream = exam.stream,
                                        subject = exam.subject,
                                        contentDescription = "${exam.grade.label} ${exam.subject} cover",
                                        cornerRadius = 5.dp,
                                        modifier = Modifier.size(width = 44.dp, height = 58.dp),
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = exam.title,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = palette.textPrimary,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    val streamText = exam.stream?.shortLabel?.let { " • $it" } ?: ""
                                    val yearText = exam.examYear?.let { " • EE $it" } ?: ""
                                    val prefix = if (exam.examType == ExamType.ENTRANCE) {
                                        exam.examType.singleLineLabel
                                    } else {
                                        "${exam.grade.label} • ${exam.examType.singleLineLabel}"
                                    }
                                    Text(
                                        text = "$prefix$streamText$yearText • ${exam.questions.size} Qs • ${exam.durationMinutes} min",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                GreenIconBox(
                                    icon = Icons.Rounded.Edit,
                                    contentDescription = "Edit exam",
                                    onClick = {
                                        editingExam = exam
                                        showExamEditor = true
                                    },
                                    size = 46.dp,
                                )
                                Spacer(Modifier.width(8.dp))
                                GreenIconBox(
                                    icon = Icons.Rounded.DeleteOutline,
                                    contentDescription = "Delete exam",
                                    onClick = { onDeleteExam(exam.id) },
                                    size = 46.dp,
                                    iconTint = CoralRed,
                                )
                            }
                        }
                    }
                }

                AdminTab.TEXTBOOKS -> {
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PrimaryGreenButton(
                                text = "Upload / Add Textbook",
                                leadingIcon = Icons.Rounded.MenuBook,
                                showTrailingArrow = false,
                                onClick = {
                                    editingTextbook = null
                                    showTextbookEditor = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "admin_add_textbook_btn",
                            )
                            GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
                                TextField(
                                    value = textbookSearch,
                                    onValueChange = { textbookSearch = it },
                                    placeholder = { Text("Search textbooks by title, subject or grade...", color = palette.textMuted) },
                                    leadingIcon = { Icon(Icons.Rounded.Search, null, tint = PrimaryGreen) },
                                    singleLine = true,
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedTextColor = palette.textPrimary,
                                        unfocusedTextColor = palette.textPrimary,
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }

                    val filteredBooks = textbooks.filter { book ->
                        textbookSearch.isBlank() ||
                            book.title.contains(textbookSearch, ignoreCase = true) ||
                            book.subject.contains(textbookSearch, ignoreCase = true) ||
                            book.grade.label.contains(textbookSearch, ignoreCase = true)
                    }

                    if (filteredBooks.isEmpty()) {
                        item {
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                cornerRadius = 6.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(Icons.Rounded.MenuBook, null, tint = PrimaryGreen, modifier = Modifier.size(34.dp))
                                    Text(
                                        text = "No matching textbooks found. Upload a PDF or add a digital textbook link for students.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredBooks, key = { it.id }) { book ->
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                cornerRadius = 6.dp,
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    SeparatedCourseCover(
                                        grade = book.grade,
                                        stream = book.stream,
                                        subject = book.subject,
                                        contentDescription = book.title,
                                        cornerRadius = 5.dp,
                                        modifier = Modifier.size(width = 46.dp, height = 60.dp),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = book.title,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = "${book.grade.label} • ${book.subject} • ${book.stream.shortLabel} • ${book.pageCount} pp",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.textSecondary,
                                        )
                                        val sourceTag = when {
                                            book.fileName.isNotBlank() -> "File: ${book.fileName}"
                                            book.downloadUrl.isNotBlank() -> "Link attached"
                                            book.assetBookSlug.isNotBlank() -> "Built-in MOET Reader"
                                            else -> book.editionLabel
                                        }
                                        Text(
                                            text = sourceTag,
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = palette.emeraldText,
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    GreenIconBox(
                                        icon = Icons.Rounded.Edit,
                                        contentDescription = "Edit textbook",
                                        onClick = {
                                            editingTextbook = book
                                            showTextbookEditor = true
                                        },
                                        size = 46.dp,
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    GreenIconBox(
                                        icon = Icons.Rounded.DeleteOutline,
                                        contentDescription = "Delete textbook",
                                        onClick = { onDeleteTextbook(book.id) },
                                        size = 46.dp,
                                        iconTint = CoralRed,
                                    )
                                }
                            }
                        }
                    }
                }

                AdminTab.PAYMENTS -> {
                    item {
                        AdminReferralControlCard(
                            currentSettings = referralSettings,
                            referralRecords = referralRecords,
                            registrationFeeBirr = paymentSettings.amountBirr,
                            onSaveSettings = onSaveReferralSettings,
                            onToggleEnabled = onToggleReferralEnabled,
                            onScheduleWindow = onScheduleReferralWindow,
                        )
                    }

                    item {
                        AdminPaymentConfigCard(
                            currentSettings = paymentSettings,
                            onSave = onSavePaymentSettings,
                        )
                    }

                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                text = "Student Payment Verification Queue (${paymentRequests.size})",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = palette.textPrimary,
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                val filterOptions = listOf(
                                    Triple<PaymentStatus?, String, Int>(null, "All", paymentRequests.size),
                                    Triple(PaymentStatus.PENDING, "Pending", pendingPaymentCount),
                                    Triple(PaymentStatus.APPROVED, "Approved", approvedPaymentCount),
                                    Triple(PaymentStatus.REJECTED, "Rejected", rejectedPaymentCount),
                                )
                                filterOptions.forEach { (statusOption, label, count) ->
                                    val selected = paymentStatusFilter == statusOption
                                    val accent = when (statusOption) {
                                        PaymentStatus.PENDING -> GoldAccent
                                        PaymentStatus.APPROVED -> PrimaryGreen
                                        PaymentStatus.REJECTED -> CoralRed
                                        else -> palette.accentPrimary
                                    }
                                    Surface(
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("admin_payment_filter_${statusOption?.name?.lowercase() ?: "all"}"),
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (selected) accent else palette.glassMint,
                                        border = BorderStroke(1.dp, if (selected) accent else palette.softBorder),
                                        onClick = { paymentStatusFilter = statusOption },
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        ) {
                                            Text(
                                                text = "$label ($count)",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = if (selected) PureWhite else palette.textPrimary,
                                                maxLines = 1,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (filteredPayments.isEmpty()) {
                        item {
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                cornerRadius = 6.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(Icons.Rounded.Payments, null, tint = PrimaryGreen, modifier = Modifier.size(34.dp))
                                    Text(
                                        text = if (paymentRequests.isEmpty()) {
                                            "No student payment submissions yet. When students pay ${paymentSettings.amountBirr} Birr via eBirr, Telebirr, or Bank Transfer and submit their receipt screenshot or reference code, requests appear here for instant approval."
                                        } else {
                                            "No ${paymentStatusFilter?.label?.lowercase().orEmpty()} payment requests found."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredPayments, key = { it.id }) { req ->
                            AdminPaymentRequestCard(
                                req = req,
                                commissionPercent = referralSettings.commissionPercent,
                                onReviewPaymentRequest = onReviewPaymentRequest,
                                modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            )
                        }
                    }
                }

                AdminTab.ADDITIONAL_AI -> {
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = ScreenBorderMargin),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                PrimaryGreenButton(
                                    text = "Add Knowledge",
                                    leadingIcon = Icons.Rounded.Add,
                                    showTrailingArrow = false,
                                    onClick = {
                                        editingAdditional = null
                                        showAdditionalEditor = true
                                    },
                                    modifier = Modifier.weight(1f),
                                    height = 50.dp,
                                    testTag = "admin_add_knowledge_btn",
                                )
                                SecondaryGreenButton(
                                    text = "Import JSON/Text",
                                    leadingIcon = Icons.Rounded.UploadFile,
                                    onClick = { showImportDialog = true },
                                    modifier = Modifier.weight(1f),
                                    height = 50.dp,
                                    testTag = "admin_import_knowledge_btn",
                                )
                            }

                            GlassCard(cornerRadius = 6.dp, elevation = 1.dp) {
                                TextField(
                                    value = additionalSearch,
                                    onValueChange = { additionalSearch = it },
                                    placeholder = { Text("Search supplemental AI knowledge...", color = palette.textMuted) },
                                    leadingIcon = { Icon(Icons.Rounded.Search, null, tint = PrimaryGreen) },
                                    singleLine = true,
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                                        focusedTextColor = palette.textPrimary,
                                        unfocusedTextColor = palette.textPrimary,
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }

                    val filteredAdditional = additionalKnowledge.filter { item ->
                        additionalSearch.isBlank() ||
                            item.title.contains(additionalSearch, ignoreCase = true) ||
                            item.topic.contains(additionalSearch, ignoreCase = true) ||
                            item.subject.contains(additionalSearch, ignoreCase = true) ||
                            item.content.contains(additionalSearch, ignoreCase = true)
                    }

                    if (filteredAdditional.isEmpty()) {
                        item {
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                cornerRadius = 6.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Icon(Icons.Rounded.LibraryAdd, null, tint = PrimaryGreen, modifier = Modifier.size(34.dp))
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        text = "No supplemental AI knowledge items yet. Course content stays primary; add FAQs, formulas, or reference notes here.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredAdditional, key = { it.id }) { item ->
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = ScreenBorderMargin),
                                cornerRadius = 6.dp,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${item.grade.label} • ${item.subject} • ${item.sourceTypeLabel}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.emeraldText,
                                            )
                                            Text(
                                                text = item.title,
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                editingAdditional = item
                                                showAdditionalEditor = true
                                            },
                                        ) {
                                            Icon(Icons.Rounded.Edit, "Edit knowledge", tint = palette.emeraldText)
                                        }
                                        IconButton(onClick = { onDeleteAdditional(item.id) }) {
                                            Icon(Icons.Rounded.DeleteOutline, "Delete knowledge", tint = CoralRed)
                                        }
                                    }
                                    Text(
                                        text = item.content,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        maxLines = 3,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    if (item.exampleOrFormula.isNotBlank()) {
                                        Text(
                                            text = "Formula/Example: ${item.exampleOrFormula}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.emeraldText,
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

    if (showCourseEditor) {
        val activeWorkspaceCourse = courses.firstOrNull { it.id == editingCourse?.id } ?: editingCourse
        val linkedExams = remember(exams, activeWorkspaceCourse) {
            if (activeWorkspaceCourse == null) emptyList()
            else exams.filter { exam ->
                (exam.examType == ExamType.MID || exam.examType == ExamType.FINAL) && (
                    exam.courseId == activeWorkspaceCourse.id || (
                        exam.grade == activeWorkspaceCourse.grade &&
                            exam.subject.equals(activeWorkspaceCourse.subject, ignoreCase = true) &&
                            (exam.stream == activeWorkspaceCourse.stream || exam.stream == AcademicStream.GENERAL || activeWorkspaceCourse.stream == AcademicStream.GENERAL)
                        )
                    )
            }
        }
        AdminCourseWorkspaceDialog(
            initialCourse = activeWorkspaceCourse,
            allCourses = courses,
            courseExams = linkedExams,
            onBack = { showCourseEditor = false },
            onSaveCourse = { course ->
                editingCourse = course
                onSaveCourse(course)
            },
            onSaveLesson = onSaveLesson,
            onDeleteLesson = onDeleteLesson,
            onBulkSaveLessons = onBulkSaveLessons,
            onSaveSubLessons = onSaveSubLessons,
            onSaveNote = onSaveNote,
            onDeleteNote = onDeleteNote,
            onBulkSaveNotes = onBulkSaveNotes,
            onSaveFlashcard = onSaveFlashcard,
            onDeleteFlashcard = onDeleteFlashcard,
            onBulkSaveFlashcards = onBulkSaveFlashcards,
            onSaveVideo = onSaveVideo,
            onDeleteVideo = onDeleteVideo,
            onBulkSaveVideos = onBulkSaveVideos,
            onSaveLessonExercises = onSaveLessonExercises,
            onOpenExamWorkspace = { ex ->
                editingExam = ex
                showExamEditor = true
            },
        )
    }

    val activeLessonCourseId = lessonTargetCourseId
    if (showLessonEditor && activeLessonCourseId != null) {
        LessonEditorDialog(
            initial = editingLesson,
            onSave = { lesson ->
                onSaveLesson(activeLessonCourseId, lesson)
                showLessonEditor = false
            },
            onDismiss = { showLessonEditor = false },
        )
    }

    if (showExamEditor) {
        FullExamBuilderWorkspaceDialog(
            initial = editingExam,
            courses = courses,
            onSave = { exam ->
                onSaveExam(exam)
                showExamEditor = false
            },
            onDismiss = { showExamEditor = false },
        )
    }

    val activeNoteCourseId = noteTargetCourseId
    if (showNoteEditor && activeNoteCourseId != null) {
        NoteEditorDialog(
            initial = editingNote,
            onSave = { note ->
                onSaveNote(activeNoteCourseId, note)
                showNoteEditor = false
            },
            onDismiss = { showNoteEditor = false },
        )
    }

    val activeFlashcardCourseId = flashcardTargetCourseId
    if (showFlashcardEditor && activeFlashcardCourseId != null) {
        FlashcardEditorDialog(
            initial = editingFlashcard,
            onSave = { card ->
                onSaveFlashcard(activeFlashcardCourseId, card)
                showFlashcardEditor = false
            },
            onDismiss = { showFlashcardEditor = false },
        )
    }

    val activeVideoCourseId = videoTargetCourseId
    if (showVideoEditor && activeVideoCourseId != null) {
        VideoEditorDialog(
            initial = editingVideo,
            onSave = { video ->
                onSaveVideo(activeVideoCourseId, video)
                showVideoEditor = false
            },
            onDismiss = { showVideoEditor = false },
        )
    }

    val activeQuizCourseId = quizTargetCourseId
    val activeQuizLessonId = quizTargetLessonId
    if (showQuizEditor && activeQuizCourseId != null && activeQuizLessonId != null) {
        val targetCourse = courses.firstOrNull { it.id == activeQuizCourseId }
        val targetLesson = targetCourse?.lessons?.firstOrNull { it.id == activeQuizLessonId }
        if (targetLesson != null) {
            LessonQuizQuestionEditorDialog(
                initial = editingQuizExercise,
                onSave = { exercise ->
                    val exists = targetLesson.exercises.any { it.id == exercise.id }
                    val nextList = if (exists) {
                        targetLesson.exercises.map { if (it.id == exercise.id) exercise else it }
                    } else {
                        targetLesson.exercises + exercise
                    }
                    onSaveLessonExercises(activeQuizCourseId, activeQuizLessonId, nextList)
                    showQuizEditor = false
                },
                onDismiss = { showQuizEditor = false },
            )
        }
    }

    if (showTextbookEditor) {
        FullTextbookWorkspaceDialog(
            initial = editingTextbook,
            courses = courses,
            onSave = { book ->
                onSaveTextbook(book)
                showTextbookEditor = false
            },
            onDismiss = { showTextbookEditor = false },
        )
    }

    if (showAdditionalEditor) {
        FullAiKnowledgeWorkspaceDialog(
            initial = editingAdditional,
            onSave = { item ->
                onSaveAdditional(item)
                showAdditionalEditor = false
            },
            onDismiss = { showAdditionalEditor = false },
        )
    }

    if (showImportDialog) {
        FullKnowledgeBulkImportDialog(
            onImport = onImportAdditional,
            onDismiss = { showImportDialog = false },
        )
    }
}

@Composable
private fun AdminPaymentConfigCard(
    currentSettings: PaymentSettings,
    onSave: (PaymentSettings) -> Unit,
) {
    val palette = LocalSmartPalette.current
    var paymentEnabled by remember(currentSettings) { mutableStateOf(currentSettings.paymentEnabled) }
    var amountText by remember(currentSettings) { mutableStateOf(currentSettings.amountBirr.toString()) }
    var ebirrEnabled by remember(currentSettings) { mutableStateOf(currentSettings.ebirrEnabled) }
    var ebirrAccount by remember(currentSettings) { mutableStateOf(currentSettings.ebirrAccount) }
    var telebirrEnabled by remember(currentSettings) { mutableStateOf(currentSettings.telebirrEnabled) }
    var telebirrAccount by remember(currentSettings) { mutableStateOf(currentSettings.telebirrAccount) }
    var bankAccounts by remember(currentSettings) { mutableStateOf(currentSettings.bankAccounts) }
    var newBankName by remember { mutableStateOf("") }
    var newBankAccountNumber by remember { mutableStateOf("") }
    var newBankHolderName by remember { mutableStateOf("") }
    var editingBankId by remember { mutableStateOf<String?>(null) }
    var bankFormError by remember { mutableStateOf<String?>(null) }

    val allSubjects = listOf("Mathematics", "Physics", "Chemistry", "Biology", "English", "History", "Geography", "Economics", "Citizenship Education", "ICT", "Agriculture", "Health and Physical Education", "SAT")
    var subjectMap by remember(currentSettings) { mutableStateOf(currentSettings.subjectPaymentEnabled) }
    val years = ENTRANCE_EXAM_YEARS.reversed()
    var selectedEntranceYear by remember { mutableStateOf(years.firstOrNull() ?: 2017) }
    var entranceExamMap by remember(currentSettings) { mutableStateOf(currentSettings.entranceExamSubjectYearPaymentEnabled) }

    fun buildCurrentSettings(nextBanks: List<BankPaymentAccount> = bankAccounts): PaymentSettings {
        return PaymentSettings(
            paymentEnabled = paymentEnabled,
            amountBirr = amountText.toIntOrNull()?.coerceAtLeast(1) ?: 300,
            ebirrEnabled = ebirrEnabled,
            ebirrAccount = ebirrAccount.trim().ifBlank { "+251 91 000 0001" },
            telebirrEnabled = telebirrEnabled,
            telebirrAccount = telebirrAccount.trim().ifBlank { "+251 91 000 0002" },
            bankAccounts = nextBanks,
            subjectPaymentEnabled = subjectMap,
            entranceExamSubjectYearPaymentEnabled = entranceExamMap,
        )
    }

    ComponentSectionBox {
        SectionTitleRow(
            title = "Payment Gate & Fee Management",
            icon = Icons.Rounded.AccountBalanceWallet,
            actionText = if (paymentEnabled) "Active" else "Free Access",
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Require Payment for Courses & Exams",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )
                Text(
                    text = "When enabled, students pay ${amountText.toIntOrNull() ?: 300} Birr via eBirr, Telebirr, or Bank Transfer to unlock content.",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )
            }
            Switch(
                checked = paymentEnabled,
                onCheckedChange = {
                    paymentEnabled = it
                    onSave(buildCurrentSettings().copy(paymentEnabled = it))
                },
                modifier = Modifier.testTag("admin_payment_gate_switch"),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = PureWhite,
                    checkedTrackColor = PrimaryGreen,
                ),
            )
        }

        OutlinedTextField(
            value = amountText,
            onValueChange = { next -> if (next.all { it.isDigit() } && next.length <= 6) amountText = next },
            label = { Text("Course & Exam Fee (Birr)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_payment_amount_input"),
            shape = RoundedCornerShape(6.dp),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(checked = ebirrEnabled, onCheckedChange = { ebirrEnabled = it })
            Text("Enable eBirr", style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary, modifier = Modifier.weight(1f))
            Checkbox(checked = telebirrEnabled, onCheckedChange = { telebirrEnabled = it })
            Text("Enable Telebirr", style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary, modifier = Modifier.weight(1f))
        }

        if (ebirrEnabled) {
            OutlinedTextField(
                value = ebirrAccount,
                onValueChange = { ebirrAccount = it },
                label = { Text("eBirr Merchant / Receiving Phone") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_ebirr_account_input"),
                shape = RoundedCornerShape(6.dp),
            )
        }

        if (telebirrEnabled) {
            OutlinedTextField(
                value = telebirrAccount,
                onValueChange = { telebirrAccount = it },
                label = { Text("Telebirr Merchant / Receiving Phone") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_telebirr_account_input"),
                shape = RoundedCornerShape(6.dp),
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = palette.glassMint.copy(alpha = 0.55f),
            border = BorderStroke(1.2.dp, palette.softBorder),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AccountBalance,
                        contentDescription = "Bank Accounts",
                        tint = PrimaryGreen,
                        modifier = Modifier.size(20.dp),
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bank Payment Accounts (By Bank Name)",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = palette.textPrimary,
                        )
                        Text(
                            text = "Add bank accounts by bank name so students can pay via bank transfer.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                        )
                    }
                    AdminStatusPill(
                        label = "${bankAccounts.count { it.isEnabled }} Active",
                        active = bankAccounts.any { it.isEnabled },
                        onClick = {},
                    )
                }

                val suggestedBanks = listOf(
                    "Commercial Bank of Ethiopia (CBE)",
                    "Awash Bank",
                    "Bank of Abyssinia",
                    "Dashen Bank",
                    "Coop Bank (COOP)",
                    "Hijra Bank",
                    "Nib Bank",
                    "Zemen Bank",
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    suggestedBanks.forEach { presetBank ->
                        val isChosen = newBankName.equals(presetBank, ignoreCase = true)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isChosen) palette.accentPrimary else palette.card,
                            border = BorderStroke(1.dp, if (isChosen) palette.accentBright else palette.softBorder),
                            onClick = {
                                newBankName = presetBank
                                bankFormError = null
                            },
                            modifier = Modifier.testTag("admin_bank_preset_${presetBank.lowercase().replace(Regex("[^a-z0-9]+"), "_")}"),
                        ) {
                            Text(
                                text = presetBank,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                color = if (isChosen) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = newBankName,
                    onValueChange = {
                        newBankName = it
                        bankFormError = null
                    },
                    label = { Text("Bank Name (e.g. Commercial Bank of Ethiopia)") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_bank_name_input"),
                    shape = RoundedCornerShape(6.dp),
                )

                OutlinedTextField(
                    value = newBankAccountNumber,
                    onValueChange = {
                        newBankAccountNumber = it
                        bankFormError = null
                    },
                    label = { Text("Bank Account Number") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_bank_account_input"),
                    shape = RoundedCornerShape(6.dp),
                )

                OutlinedTextField(
                    value = newBankHolderName,
                    onValueChange = { newBankHolderName = it },
                    label = { Text("Account Holder Name (Optional)") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_bank_holder_input"),
                    shape = RoundedCornerShape(6.dp),
                )

                if (bankFormError != null) {
                    Text(
                        text = bankFormError!!,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = CoralRed,
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    PrimaryGreenButton(
                        text = if (editingBankId != null) "Update Bank Account" else "Add Bank Account",
                        leadingIcon = if (editingBankId != null) Icons.Rounded.Save else Icons.Rounded.Add,
                        showTrailingArrow = false,
                        onClick = {
                            val cleanName = newBankName.trim()
                            val cleanAccount = newBankAccountNumber.trim()
                            val cleanHolder = newBankHolderName.trim()
                            if (cleanName.isBlank()) {
                                bankFormError = "Please enter or select a bank name."
                                return@PrimaryGreenButton
                            }
                            if (cleanAccount.length < 4) {
                                bankFormError = "Please enter a valid bank account number."
                                return@PrimaryGreenButton
                            }
                            val targetEditId = editingBankId
                            val updatedBanks = if (targetEditId != null) {
                                bankAccounts.map { existing ->
                                    if (existing.id == targetEditId) {
                                        existing.copy(
                                            bankName = cleanName,
                                            accountNumber = cleanAccount,
                                            accountHolderName = cleanHolder,
                                        )
                                    } else {
                                        existing
                                    }
                                }
                            } else {
                                val nextEntry = BankPaymentAccount(
                                    id = "bank_${System.currentTimeMillis()}_${bankAccounts.size + 1}",
                                    bankName = cleanName,
                                    accountNumber = cleanAccount,
                                    accountHolderName = cleanHolder,
                                    isEnabled = true,
                                )
                                bankAccounts + nextEntry
                            }
                            bankAccounts = updatedBanks
                            editingBankId = null
                            newBankName = ""
                            newBankAccountNumber = ""
                            newBankHolderName = ""
                            bankFormError = null
                            onSave(buildCurrentSettings(updatedBanks))
                        },
                        modifier = Modifier.weight(1f),
                        height = 48.dp,
                        testTag = "admin_add_bank_account_btn",
                    )
                    if (editingBankId != null) {
                        SecondaryGreenButton(
                            text = "Cancel",
                            onClick = {
                                editingBankId = null
                                newBankName = ""
                                newBankAccountNumber = ""
                                newBankHolderName = ""
                                bankFormError = null
                            },
                            height = 48.dp,
                        )
                    }
                }

                if (bankAccounts.isEmpty()) {
                    Text(
                        text = "No bank accounts added yet. Add a bank name and account number above.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary,
                    )
                } else {
                    bankAccounts.forEach { bank ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, if (bank.isEnabled) palette.softBorder else palette.textMuted.copy(alpha = 0.3f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_bank_item_${bank.id}"),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AccountBalance,
                                    contentDescription = bank.bankName,
                                    tint = if (bank.isEnabled) PrimaryGreen else palette.textMuted,
                                    modifier = Modifier.size(20.dp),
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = bank.bankName,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = palette.textPrimary,
                                    )
                                    Text(
                                        text = buildString {
                                            append(bank.accountNumber)
                                            if (bank.accountHolderName.isNotBlank()) {
                                                append(" • ")
                                                append(bank.accountHolderName)
                                            }
                                        },
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = palette.emeraldText,
                                    )
                                }
                                Switch(
                                    checked = bank.isEnabled,
                                    onCheckedChange = { checked ->
                                        val updated = bankAccounts.map {
                                            if (it.id == bank.id) it.copy(isEnabled = checked) else it
                                        }
                                        bankAccounts = updated
                                        onSave(buildCurrentSettings(updated))
                                    },
                                    modifier = Modifier.testTag("admin_bank_toggle_${bank.id}"),
                                )
                                IconButton(
                                    onClick = {
                                        editingBankId = bank.id
                                        newBankName = bank.bankName
                                        newBankAccountNumber = bank.accountNumber
                                        newBankHolderName = bank.accountHolderName
                                        bankFormError = null
                                    },
                                    modifier = Modifier.testTag("admin_bank_edit_${bank.id}"),
                                ) {
                                    Icon(Icons.Rounded.Edit, contentDescription = "Edit ${bank.bankName}", tint = palette.emeraldText)
                                }
                                IconButton(
                                    onClick = {
                                        val updated = bankAccounts.filterNot { it.id == bank.id }
                                        bankAccounts = updated
                                        if (editingBankId == bank.id) {
                                            editingBankId = null
                                            newBankName = ""
                                            newBankAccountNumber = ""
                                            newBankHolderName = ""
                                        }
                                        onSave(buildCurrentSettings(updated))
                                    },
                                    modifier = Modifier.testTag("admin_bank_delete_${bank.id}"),
                                ) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete ${bank.bankName}", tint = CoralRed)
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Enable / Disable Payment Separately by Subject",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = palette.textPrimary,
        )
        allSubjects.forEach { subj ->
            val isSubjEnabled = subjectMap[subj] ?: paymentEnabled
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(subj, style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary, modifier = Modifier.weight(1f))
                Switch(
                    checked = isSubjEnabled,
                    onCheckedChange = { checked ->
                        subjectMap = subjectMap + (subj to checked)
                    },
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Entrance Exams by Subject & Year Payment Config",
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = palette.textPrimary,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            years.forEach { yr ->
                val selected = selectedEntranceYear == yr
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (selected) palette.accentPrimary else palette.glassMint,
                    border = BorderStroke(1.dp, if (selected) palette.accentBright else palette.softBorder),
                    onClick = { selectedEntranceYear = yr },
                ) {
                    Text(
                        text = "EE $yr",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (selected) PureWhite else palette.textPrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }

        val entranceSubjects = listOf("Physics", "Mathematics", "Biology", "Chemistry", "English", "History", "Geography", "Economics", "SAT", "Civics")
        val draftSettingsPreview = PaymentSettings(
            paymentEnabled = paymentEnabled,
            subjectPaymentEnabled = subjectMap,
            entranceExamSubjectYearPaymentEnabled = entranceExamMap,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Entrance Subjects for Year $selectedEntranceYear",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = palette.emeraldText,
                modifier = Modifier.weight(1f),
            )
            AdminStatusPill(
                label = "Enable All $selectedEntranceYear",
                active = true,
                onClick = {
                    val updates = entranceSubjects.associate { "${it.lowercase()}_$selectedEntranceYear" to true }
                    entranceExamMap = entranceExamMap + updates
                },
            )
            AdminStatusPill(
                label = "Disable All $selectedEntranceYear",
                active = false,
                onClick = {
                    val updates = entranceSubjects.associate { "${it.lowercase()}_$selectedEntranceYear" to false }
                    entranceExamMap = entranceExamMap + updates
                },
            )
        }
        entranceSubjects.forEach { subj ->
            val key = "${subj.lowercase()}_$selectedEntranceYear"
            val isEntSubjEnabled = draftSettingsPreview.isPaymentRequiredForEntranceExam(subj, selectedEntranceYear)
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("$subj ($selectedEntranceYear)", style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary, modifier = Modifier.weight(1f))
                Switch(
                    checked = isEntSubjEnabled,
                    onCheckedChange = { checked ->
                        entranceExamMap = entranceExamMap + (key to checked)
                    },
                    modifier = Modifier.testTag("admin_ee_switch_${subj.lowercase()}_$selectedEntranceYear"),
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        PrimaryGreenButton(
            text = "Save Payment Settings",
            leadingIcon = Icons.Rounded.Save,
            showTrailingArrow = false,
            onClick = { onSave(buildCurrentSettings()) },
            modifier = Modifier.fillMaxWidth(),
            testTag = "admin_save_payment_settings_btn",
        )
    }
}

@Composable
private fun AdminStatTile(label: String, value: String, modifier: Modifier = Modifier) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = palette.card,
        border = BorderStroke(1.dp, palette.softBorder),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.emeraldText)
            Text(label, style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp), color = palette.textSecondary)
        }
    }
}

@Composable
private fun AdminStatusPill(label: String, active: Boolean, onClick: () -> Unit) {
    val palette = LocalSmartPalette.current
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = if (active) palette.glassMint else palette.lockedBg,
        border = BorderStroke(1.dp, if (active) PrimaryGreen.copy(alpha = 0.65f) else palette.neutralBorder),
        onClick = onClick,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (active) palette.emeraldText else palette.textSecondary,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
        )
    }
}

@Composable
private fun CourseEditorDialog(
    initial: Course?,
    onSave: (Course) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var subject by remember { mutableStateOf(initial?.subject ?: "Biology") }
    var grade by remember { mutableStateOf(initial?.grade ?: GradeLevel.GRADE_10) }
    var stream by remember {
        mutableStateOf(
            initial?.stream ?: AcademicStream.availableFor(initial?.grade ?: GradeLevel.GRADE_10).first(),
        )
    }
    var description by remember { mutableStateOf(initial?.description ?: "") }
    var overview by remember { mutableStateOf(initial?.overviewSummary ?: "") }
    var isPublished by remember { mutableStateOf(initial?.isPublished ?: true) }
    var isPrivate by remember { mutableStateOf(initial?.isAdminPrivate ?: false) }
    var isDownloaded by remember { mutableStateOf(initial?.isDownloaded ?: true) }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Create Course" else "Edit Course",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Course Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject (e.g. Biology, Mathematics)") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = {
                                grade = g
                                val allowed = AcademicStream.availableFor(g)
                                if (stream !in allowed) stream = allowed.first()
                            },
                        ) {
                            Text(
                                text = "G${g.number}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                val allowedStreams = AcademicStream.availableFor(grade)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allowedStreams.forEach { st ->
                        val sel = st == stream
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentDeep else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { stream = st },
                        ) {
                            Text(
                                text = st.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                            )
                        }
                    }
                }

                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = overview, onValueChange = { overview = it }, label = { Text("Overview Summary") }, modifier = Modifier.fillMaxWidth())

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isPublished, onCheckedChange = { isPublished = it })
                    Text("Published", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.width(8.dp))
                    Checkbox(checked = isPrivate, onCheckedChange = { isPrivate = it })
                    Text("Admin Private", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isDownloaded, onCheckedChange = { isDownloaded = it })
                    Text("Available Offline Immediately", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Course",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && subject.isNotBlank(),
                        onClick = {
                            val id = initial?.id ?: "course_admin_${System.currentTimeMillis()}"
                            val built = (initial ?: Course(
                                id = id,
                                title = title.trim(),
                                subject = subject.trim(),
                                levelBadge = "${grade.label} • ${stream.shortLabel}",
                                grade = grade,
                                description = description.trim().ifBlank { "Course on ${subject.trim()}" },
                                instructor = "Admin Faculty",
                                durationText = "4h 00m",
                                totalLessonsLabel = "0 Lessons",
                                rating = 4.8,
                                progressPercent = 0,
                                isEnrolled = true,
                                isFavorite = false,
                                isDownloaded = isDownloaded,
                                theme = SubjectTheme.forSubject(subject),
                                overviewSummary = overview.trim().ifBlank { description.trim() },
                                lessons = emptyList(),
                                notes = emptyList(),
                                flashcards = emptyList(),
                                videos = emptyList(),
                                stream = stream,
                                curriculumOrder = 0,
                                coverTag = "${subject.trim()} • ${stream.shortLabel}",
                            )).copy(
                                title = title.trim(),
                                subject = subject.trim(),
                                grade = grade,
                                stream = stream,
                                levelBadge = "${grade.label} • ${stream.shortLabel}",
                                description = description.trim().ifBlank { initial?.description ?: "" },
                                overviewSummary = overview.trim().ifBlank { description.trim() },
                                theme = SubjectTheme.forSubject(subject),
                                isPublished = isPublished,
                                isAdminPrivate = isPrivate,
                                isDownloaded = isDownloaded,
                                coverTag = initial?.coverTag?.ifBlank { "${subject.trim()} • ${stream.shortLabel}" }
                                    ?: "${subject.trim()} • ${stream.shortLabel}",
                            )
                            onSave(built)
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonEditorDialog(
    initial: CourseLesson?,
    onSave: (CourseLesson) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var unitTitle by remember { mutableStateOf(initial?.unitTitle ?: "Unit 1") }
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var subtitle by remember { mutableStateOf(initial?.subtitle ?: "") }
    var youtubeUrl by remember { mutableStateOf(initial?.youtubeUrl ?: "") }
    var lessonText by remember { mutableStateOf(initial?.lessonText ?: "") }
    var formulasText by remember { mutableStateOf(initial?.formulas?.joinToString("\n") ?: "") }
    var examplesText by remember { mutableStateOf(initial?.workedExamples?.joinToString("\n") ?: "") }
    var duration by remember { mutableStateOf((initial?.durationMinutes ?: 30).toString()) }

    val extractedYtId = YouTubeUtils.extractVideoId(youtubeUrl)

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add Lesson" else "Edit Lesson",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = unitTitle, onValueChange = { unitTitle = it }, label = { Text("Chapter / Unit Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Lesson Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subtitle, onValueChange = { subtitle = it }, label = { Text("Subtitle") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = youtubeUrl,
                    onValueChange = { youtubeUrl = it },
                    label = { Text("YouTube Video URL or ID (optional)") },
                    placeholder = { Text("https://youtube.com/watch?v=... or youtu.be/...") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lesson_youtube_url_input"),
                )
                if (youtubeUrl.isNotBlank()) {
                    Text(
                        text = if (extractedYtId != null) {
                            "Embedded YouTube ID ready: $extractedYtId"
                        } else {
                            "Enter a valid YouTube link or 11-character video ID."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (extractedYtId != null) palette.emeraldText else CoralRed,
                    )
                }
                OutlinedTextField(
                    value = lessonText,
                    onValueChange = { lessonText = it },
                    label = { Text("Lesson Educational Content") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = formulasText,
                    onValueChange = { formulasText = it },
                    label = { Text("Formulas (one per line)") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = examplesText,
                    onValueChange = { examplesText = it },
                    label = { Text("Worked Examples (one per line)") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration (minutes)") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Lesson",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && lessonText.isNotBlank(),
                        onClick = {
                            val formulas = formulasText.lines().map { it.trim() }.filter { it.isNotBlank() }
                            val examples = examplesText.lines().map { it.trim() }.filter { it.isNotBlank() }
                            val built = CourseLesson(
                                id = initial?.id ?: "les_${System.currentTimeMillis()}",
                                number = initial?.number ?: 1,
                                unitTitle = unitTitle.trim().ifBlank { "Unit 1" },
                                title = title.trim(),
                                subtitle = subtitle.trim().ifBlank { title.trim() },
                                objectives = initial?.objectives?.takeIf { it.isNotEmpty() } ?: listOf("Understand ${title.trim()}"),
                                durationMinutes = duration.toIntOrNull()?.coerceAtLeast(5) ?: 30,
                                isCompleted = initial?.isCompleted ?: false,
                                isLocked = false,
                                equationBadge = formulas.firstOrNull()?.take(22) ?: initial?.equationBadge.orEmpty(),
                                lessonText = lessonText.trim(),
                                formulas = formulas,
                                workedExamples = examples,
                                exercises = initial?.exercises ?: emptyList(),
                                youtubeUrl = youtubeUrl.trim(),
                            )
                            onSave(built)
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun ExamEditorDialog(
    initial: ExamItem?,
    onSave: (ExamItem) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var subject by remember { mutableStateOf(initial?.subject ?: "Physics") }
    var grade by remember { mutableStateOf(initial?.grade ?: GradeLevel.GRADE_12) }
    var examType by remember { mutableStateOf(initial?.examType ?: ExamType.MID) }
    var semester by remember { mutableStateOf(initial?.semester ?: Semester.SEMESTER_1) }
    var stream by remember { mutableStateOf(initial?.stream ?: AcademicStream.NATURAL_SCIENCE) }
    var yearText by remember { mutableStateOf(initial?.examYear?.toString() ?: "") }
    var durationText by remember { mutableStateOf((initial?.durationMinutes ?: 45).toString()) }
    var difficulty by remember { mutableStateOf(initial?.difficulty ?: ExamDifficulty.MEDIUM) }

    var questions by remember { mutableStateOf(initial?.questions ?: emptyList()) }
    var newPrompt by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableStateOf(0) }
    var explanation by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Create Exam" else "Edit Exam",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Exam Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("exam_editor_title_input"),
                )
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject (e.g. Physics, Mathematics)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("exam_editor_subject_input"),
                )

                // Grade selector
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = {
                                grade = g
                                val allowedTypes = ExamType.availableFor(g)
                                if (examType !in allowedTypes) examType = allowedTypes.first()
                                stream = AcademicStream.effectiveFor(g, stream)
                            },
                        ) {
                            Text(
                                text = "G${g.number}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                // Exam Type selector
                val allowedTypes = ExamType.availableFor(grade)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allowedTypes.forEach { t ->
                        val sel = t == examType
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentDeep else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { examType = t },
                        ) {
                            Text(
                                text = t.singleLineLabel.replace(" Exam", ""),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                if (examType.requiresSemester) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Semester.entries.forEach { sem ->
                            val sel = sem == semester
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(6.dp),
                                color = if (sel) palette.accentPrimary else palette.glassMint,
                                border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                onClick = { semester = sem },
                            ) {
                                Text(
                                    text = sem.label,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (sel) PureWhite else palette.textPrimary,
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                                )
                            }
                        }
                    }
                }

                val allowedStreams = AcademicStream.availableFor(grade)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allowedStreams.forEach { st ->
                        val sel = st == stream
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentDeep else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { stream = st },
                        ) {
                            Text(
                                text = st.shortLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = durationText,
                        onValueChange = { if (it.all { c -> c.isDigit() }) durationText = it },
                        label = { Text("Duration (min)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedTextField(
                        value = yearText,
                        onValueChange = { if (it.all { c -> c.isDigit() } && it.length <= 4) yearText = it },
                        label = { Text("Year (opt)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ExamDifficulty.entries.forEach { d ->
                        val sel = d == difficulty
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { difficulty = d },
                        ) {
                            Text(
                                text = d.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 7.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                HorizontalDivider(thickness = 2.dp, color = palette.softBorder)
                Text(
                    text = "Questions (${questions.size})",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = palette.textPrimary,
                )

                questions.forEachIndexed { idx, q ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.glassMint,
                        border = BorderStroke(1.dp, palette.softBorder),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Q${idx + 1}. ${q.prompt}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(
                                onClick = { questions = questions.filterNot { it.id == q.id } },
                            ) {
                                Icon(Icons.Rounded.DeleteOutline, "Remove question", tint = CoralRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }

                // Add question builder
                OutlinedTextField(
                    value = newPrompt,
                    onValueChange = { newPrompt = it },
                    label = { Text("New Question Prompt") },
                    modifier = Modifier.fillMaxWidth().testTag("exam_question_prompt_input"),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Correct:", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                    listOf("A" to 0, "B" to 1, "C" to 2, "D" to 3).forEach { (label, idx) ->
                        val sel = correctIdx == idx
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { correctIdx = idx },
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = explanation,
                    onValueChange = { explanation = it },
                    label = { Text("Answer Explanation (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                )
                SecondaryGreenButton(
                    text = "Add Question to Exam",
                    leadingIcon = Icons.Rounded.AddCircleOutline,
                    onClick = {
                        if (newPrompt.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                            val opts = listOf(
                                optA.trim(),
                                optB.trim(),
                                optC.trim().ifBlank { "Option C" },
                                optD.trim().ifBlank { "Option D" },
                            )
                            val newQ = ExamQuestion(
                                id = "q_admin_${System.currentTimeMillis()}_${questions.size}",
                                prompt = newPrompt.trim(),
                                format = QuestionFormat.MULTIPLE_CHOICE,
                                options = opts,
                                correctOptionIndex = correctIdx.coerceIn(0, 3),
                                marks = 1,
                                explanation = explanation.trim().ifBlank {
                                    "Correct answer is ${opts[correctIdx.coerceIn(0, 3)]}."
                                },
                                topicTag = subject.trim(),
                            )
                            questions = questions + newQ
                            newPrompt = ""
                            optA = ""
                            optB = ""
                            optC = ""
                            optD = ""
                            explanation = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    height = 48.dp,
                    testTag = "exam_add_question_btn",
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Exam",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && subject.isNotBlank(),
                        onClick = {
                            val finalQuestions = if (questions.isNotEmpty()) {
                                questions
                            } else if (newPrompt.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                                val opts = listOf(
                                    optA.trim(),
                                    optB.trim(),
                                    optC.trim().ifBlank { "Option C" },
                                    optD.trim().ifBlank { "Option D" },
                                )
                                listOf(
                                    ExamQuestion(
                                        id = "q_admin_${System.currentTimeMillis()}",
                                        prompt = newPrompt.trim(),
                                        format = QuestionFormat.MULTIPLE_CHOICE,
                                        options = opts,
                                        correctOptionIndex = correctIdx.coerceIn(0, 3),
                                        marks = 1,
                                        explanation = explanation.trim().ifBlank { "Correct answer: ${opts[correctIdx.coerceIn(0, 3)]}" },
                                        topicTag = subject.trim(),
                                    ),
                                )
                            } else {
                                listOf(
                                    ExamQuestion(
                                        id = "q_admin_default_${System.currentTimeMillis()}",
                                        prompt = "Which key concept best summarizes ${title.trim()} in ${subject.trim()}?",
                                        format = QuestionFormat.MULTIPLE_CHOICE,
                                        options = listOf("Core Concept", "Secondary Term", "Exception Case", "None of the above"),
                                        correctOptionIndex = 0,
                                        marks = 1,
                                        explanation = "Core Concept directly covers the primary learning objective for ${title.trim()}.",
                                        topicTag = subject.trim(),
                                    ),
                                )
                            }
                            onSave(
                                ExamItem(
                                    id = initial?.id ?: "exam_admin_${System.currentTimeMillis()}",
                                    title = title.trim(),
                                    grade = grade,
                                    examType = examType,
                                    semester = if (examType.requiresSemester) semester else null,
                                    setLabel = initial?.setLabel ?: "Admin Created Exam",
                                    subject = subject.trim(),
                                    theme = SubjectTheme.forSubject(subject),
                                    durationMinutes = durationText.toIntOrNull()?.coerceAtLeast(5) ?: 45,
                                    difficulty = difficulty,
                                    status = initial?.status ?: ExamStatus.NOT_STARTED,
                                    questions = finalQuestions,
                                    isAnswerKeyRestricted = false,
                                    examYear = yearText.toIntOrNull(),
                                    stream = stream,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "exam_save_btn",
                    )
                }
            }
        }
    }
}

@Composable
private fun AdditionalKnowledgeEditorDialog(
    initial: AdditionalKnowledgeItem?,
    onSave: (AdditionalKnowledgeItem) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var topic by remember { mutableStateOf(initial?.topic ?: "") }
    var subject by remember { mutableStateOf(initial?.subject ?: "Physics") }
    var grade by remember { mutableStateOf(initial?.grade ?: GradeLevel.GRADE_11) }
    var content by remember { mutableStateOf(initial?.content ?: "") }
    var formula by remember { mutableStateOf(initial?.exampleOrFormula ?: "") }
    var keywords by remember { mutableStateOf(initial?.keywords?.joinToString(", ") ?: "") }
    var sourceType by remember { mutableStateOf(initial?.sourceTypeLabel ?: "Additional Reference") }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add AI Knowledge" else "Edit AI Knowledge",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Topic") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { grade = g },
                        ) {
                            Text(
                                text = "G${g.number}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Educational Explanation / Content") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(value = formula, onValueChange = { formula = it }, label = { Text("Formula or Example") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = keywords, onValueChange = { keywords = it }, label = { Text("Keywords (comma-separated)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = sourceType, onValueChange = { sourceType = it }, label = { Text("Source Type (e.g. FAQ, Formula Sheet)") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && content.isNotBlank(),
                        onClick = {
                            val now = System.currentTimeMillis()
                            onSave(
                                AdditionalKnowledgeItem(
                                    id = initial?.id ?: "ak_$now",
                                    title = title.trim(),
                                    grade = grade,
                                    subject = subject.trim(),
                                    topic = topic.trim().ifBlank { title.trim() },
                                    content = content.trim(),
                                    exampleOrFormula = formula.trim(),
                                    keywords = keywords.split(",").map { it.trim() }.filter { it.isNotBlank() },
                                    sourceTypeLabel = sourceType.trim().ifBlank { "Additional Reference" },
                                    createdAtMillis = initial?.createdAtMillis ?: now,
                                    updatedAtMillis = now,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun KnowledgeImportDialog(
    onImport: (rawText: String, grade: GradeLevel, subject: String, onDone: (KnowledgeImportResult) -> Unit) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var rawText by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf(GradeLevel.GRADE_10) }
    var subject by remember { mutableStateOf("Biology") }
    var statusText by remember { mutableStateOf<String?>(null) }

    val sampleJson = """
        [
          {
            "id": "bio_g10_transpiration",
            "grade": 10,
            "subject": "Biology",
            "topic": "Transpiration in Plants",
            "content_type": "reference_note",
            "language": "en",
            "explanation": "Transpiration is the evaporation of water vapor from plant leaves through stomata, creating suction pull inside xylem vessels.",
            "key_points": "Regulated by guard cells; cools leaves and aids mineral transport.",
            "example_or_formula": "Higher wind & warmth increase transpiration rate",
            "tags": ["transpiration", "stomata", "xylem"]
          }
        ]
    """.trimIndent()

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Import JSON / JSONL / Text Knowledge", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary)
                Text(
                    "Paste JSON (matching knowledge_record.schema.json), JSONL lines, or structured text blocks.",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                )
                SecondaryGreenButton(
                    text = "Load Schema Sample JSON",
                    onClick = { rawText = sampleJson },
                    height = 46.dp,
                )
                OutlinedTextField(
                    value = rawText,
                    onValueChange = { rawText = it },
                    label = { Text("Paste JSON / JSONL / Plain Text") },
                    minLines = 5,
                    maxLines = 9,
                    modifier = Modifier.fillMaxWidth(),
                )
                statusText?.let { currentStatusText ->
                    Text(
                        text = currentStatusText,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (currentStatusText.contains("Error", ignoreCase = true)) CoralRed else palette.emeraldText,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Close", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Validate & Import",
                        showTrailingArrow = false,
                        enabled = rawText.isNotBlank(),
                        onClick = {
                            onImport(rawText, grade, subject) { res ->
                                statusText = if (res.errors.isEmpty()) {
                                    "Successfully imported ${res.importedItems.size} item(s) into AI index."
                                } else {
                                    "Imported ${res.importedItems.size}. Error(s): ${res.errors.joinToString("; ")}"
                                }
                            }
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun NoteEditorDialog(
    initial: NoteArticle?,
    onSave: (NoteArticle) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var chapter by remember { mutableStateOf(initial?.chapter ?: "Chapter 1") }
    var category by remember { mutableStateOf(initial?.category ?: NoteCategory.STUDY_GUIDE) }
    var readTime by remember { mutableStateOf((initial?.readTimeMinutes ?: 8).toString()) }
    var definition by remember { mutableStateOf(initial?.definition ?: "") }
    var formula by remember { mutableStateOf(initial?.formula ?: "") }
    var explanation by remember { mutableStateOf(initial?.explanation ?: "") }
    var example by remember { mutableStateOf(initial?.example ?: "") }
    var takeaways by remember { mutableStateOf(initial?.keyTakeaways?.joinToString("\n") ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add Study Note" else "Edit Study Note",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Note Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = chapter, onValueChange = { chapter = it }, label = { Text("Unit / Chapter") }, modifier = Modifier.fillMaxWidth())
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    NoteCategory.entries.forEach { cat ->
                        val sel = cat == category
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { category = cat },
                        ) {
                            Text(
                                text = cat.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = readTime,
                    onValueChange = { if (it.all { ch -> ch.isDigit() }) readTime = it },
                    label = { Text("Read Time (minutes)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(value = definition, onValueChange = { definition = it }, label = { Text("Core Definition") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = formula, onValueChange = { formula = it }, label = { Text("Key Formula / Rule (optional)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Detailed Explanation") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = example, onValueChange = { example = it }, label = { Text("Worked Example (optional)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = takeaways, onValueChange = { takeaways = it }, label = { Text("Key Takeaways (one per line)") }, minLines = 2, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Note",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && (definition.isNotBlank() || explanation.isNotBlank()),
                        onClick = {
                            onSave(
                                NoteArticle(
                                    id = initial?.id ?: "note_${System.currentTimeMillis()}",
                                    title = title.trim(),
                                    chapter = chapter.trim().ifBlank { "Unit 1" },
                                    readTimeMinutes = readTime.toIntOrNull()?.coerceAtLeast(1) ?: 8,
                                    definition = definition.trim().ifBlank { explanation.trim().take(120) },
                                    formula = formula.trim(),
                                    explanation = explanation.trim().ifBlank { definition.trim() },
                                    example = example.trim(),
                                    keyTakeaways = takeaways.lines().map { it.trim() }.filter { it.isNotBlank() },
                                    isBookmarked = initial?.isBookmarked ?: false,
                                    isRead = initial?.isRead ?: false,
                                    category = category,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun FlashcardEditorDialog(
    initial: FlashcardItem?,
    onSave: (FlashcardItem) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var category by remember { mutableStateOf(initial?.category ?: "Core Concept") }
    var front by remember { mutableStateOf(initial?.front ?: "") }
    var back by remember { mutableStateOf(initial?.back ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add Flashcard" else "Edit Flashcard",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category / Topic") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text("Front (Question / Term)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Back (Answer / Definition)") }, minLines = 3, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Card",
                        showTrailingArrow = false,
                        enabled = front.isNotBlank() && back.isNotBlank(),
                        onClick = {
                            onSave(
                                FlashcardItem(
                                    id = initial?.id ?: "fc_${System.currentTimeMillis()}",
                                    category = category.trim().ifBlank { "Concept" },
                                    front = front.trim(),
                                    back = back.trim(),
                                    isKnown = initial?.isKnown ?: false,
                                    needsRevision = initial?.needsRevision ?: false,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun VideoEditorDialog(
    initial: VideoLesson?,
    onSave: (VideoLesson) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var description by remember { mutableStateOf(initial?.description ?: "") }
    var duration by remember { mutableStateOf(initial?.durationText ?: "12:00") }
    var youtubeInput by remember { mutableStateOf(initial?.youtubeId ?: "") }
    var transcript by remember { mutableStateOf(initial?.transcript ?: "") }
    val resolvedId = YouTubeUtils.extractVideoId(youtubeInput)

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add Video Lesson" else "Edit Video Lesson",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Video Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Video Description") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration (e.g. 14:25)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = youtubeInput,
                    onValueChange = { youtubeInput = it },
                    label = { Text("YouTube Video URL or ID") },
                    placeholder = { Text("https://youtu.be/... or 11-char ID") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (youtubeInput.isNotBlank()) {
                    Text(
                        text = if (resolvedId != null) "YouTube ID ready: $resolvedId" else "Could not parse YouTube ID; will store raw value.",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (resolvedId != null) palette.emeraldText else CoralRed,
                    )
                }
                OutlinedTextField(value = transcript, onValueChange = { transcript = it }, label = { Text("Video Summary / Transcript (optional)") }, minLines = 2, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Video",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank(),
                        onClick = {
                            onSave(
                                VideoLesson(
                                    id = initial?.id ?: "vid_${System.currentTimeMillis()}",
                                    number = initial?.number ?: 1,
                                    title = title.trim(),
                                    description = description.trim().ifBlank { title.trim() },
                                    durationText = duration.trim().ifBlank { "10:00" },
                                    youtubeId = resolvedId ?: youtubeInput.trim(),
                                    watchProgress = initial?.watchProgress ?: 0f,
                                    isCompleted = initial?.isCompleted ?: false,
                                    transcript = transcript.trim(),
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonQuizQuestionEditorDialog(
    initial: LessonExercise?,
    onSave: (LessonExercise) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var question by remember { mutableStateOf(initial?.question ?: "") }
    var optA by remember { mutableStateOf(initial?.options?.getOrNull(0) ?: "") }
    var optB by remember { mutableStateOf(initial?.options?.getOrNull(1) ?: "") }
    var optC by remember { mutableStateOf(initial?.options?.getOrNull(2) ?: "") }
    var optD by remember { mutableStateOf(initial?.options?.getOrNull(3) ?: "") }
    var correctIdx by remember { mutableIntStateOf(initial?.correctOptionIndex?.coerceIn(0, 3) ?: 0) }
    var explanation by remember { mutableStateOf(initial?.answerExplanation ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Add Unit Quiz Question" else "Edit Unit Quiz Question",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )
                OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Question Prompt") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Correct:", style = MaterialTheme.typography.labelMedium, color = palette.textSecondary)
                    listOf("A" to 0, "B" to 1, "C" to 2, "D" to 3).forEach { (label, idx) ->
                        val sel = correctIdx == idx
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { correctIdx = idx },
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            )
                        }
                    }
                }
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Answer Explanation") }, minLines = 2, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Quiz Q",
                        showTrailingArrow = false,
                        enabled = question.isNotBlank() && optA.isNotBlank() && optB.isNotBlank(),
                        onClick = {
                            val opts = listOf(
                                optA.trim(),
                                optB.trim(),
                                optC.trim().ifBlank { "Option C" },
                                optD.trim().ifBlank { "Option D" },
                            )
                            onSave(
                                LessonExercise(
                                    id = initial?.id ?: "ex_${System.currentTimeMillis()}",
                                    question = question.trim(),
                                    options = opts,
                                    correctOptionIndex = correctIdx.coerceIn(0, 3),
                                    answerExplanation = explanation.trim().ifBlank {
                                        "Correct answer is ${opts[correctIdx.coerceIn(0, 3)]}."
                                    },
                                    isRestrictedKey = false,
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun TextbookEditorDialog(
    initial: TextbookItem?,
    courses: List<Course>,
    onSave: (TextbookItem) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val context = LocalContext.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var subject by remember { mutableStateOf(initial?.subject ?: "Mathematics") }
    var grade by remember { mutableStateOf(initial?.grade ?: GradeLevel.GRADE_12) }
    var stream by remember {
        mutableStateOf(initial?.stream ?: AcademicStream.availableFor(initial?.grade ?: GradeLevel.GRADE_12).first())
    }
    var author by remember { mutableStateOf(initial?.author ?: "Ministry of Education • Smart Student") }
    var edition by remember { mutableStateOf(initial?.editionLabel ?: "New Curriculum Edition") }
    var pageCountText by remember { mutableStateOf((initial?.pageCount ?: 180).toString()) }
    var summary by remember { mutableStateOf(initial?.summary ?: "") }
    var downloadUrl by remember { mutableStateOf(initial?.downloadUrl ?: "") }
    var fileUri by remember { mutableStateOf(initial?.fileUri ?: "") }
    var fileName by remember { mutableStateOf(initial?.fileName ?: "") }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION,
                )
            }
            val resolvedName = runCatching {
                context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                        if (idx >= 0) cursor.getString(idx) else null
                    } else null
                }
            }.getOrNull().orEmpty().ifBlank { uri.lastPathSegment ?: "textbook.pdf" }

            fileUri = uri.toString()
            fileName = resolvedName
            if (title.isBlank()) {
                title = resolvedName.substringBeforeLast('.').replace('_', ' ')
            }
            // Try reading plaintext or text content if .txt
            if (resolvedName.endsWith(".txt", true)) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { stream ->
                        val text = stream.bufferedReader().readText()
                        if (text.isNotBlank() && summary.isBlank()) {
                            summary = text.take(300) + "..."
                        }
                    }
                }
            }
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = if (initial == null) "Upload / Add Textbook" else "Edit Textbook",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                )

                SecondaryGreenButton(
                    text = if (fileName.isNotBlank()) "Picked: $fileName" else "Pick PDF, Word, EPUB or TXT",
                    leadingIcon = Icons.Rounded.UploadFile,
                    onClick = {
                        runCatching {
                            documentPickerLauncher.launch(
                                arrayOf(
                                    "application/pdf",
                                    "application/msword",
                                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                    "application/epub+zip",
                                    "text/plain",
                                    "application/octet-stream",
                                    "*/*",
                                ),
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    height = 50.dp,
                    testTag = "admin_pick_textbook_file_btn",
                )

                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Textbook Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject (e.g. Physics, Biology)") }, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = {
                                grade = g
                                val allowed = AcademicStream.availableFor(g)
                                if (stream !in allowed) stream = allowed.first()
                            },
                        ) {
                            Text(
                                text = "G${g.number}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                            )
                        }
                    }
                }

                val allowedStreams = AcademicStream.availableFor(grade)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    allowedStreams.forEach { st ->
                        val sel = st == stream
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentDeep else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { stream = st },
                        ) {
                            Text(
                                text = st.shortLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (sel) PureWhite else palette.textPrimary,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                            )
                        }
                    }
                }

                // Subject quick pills from matching grade courses
                val matchingCourses = courses.filter { it.grade == grade }
                if (matchingCourses.isNotEmpty()) {
                    Text("Quick Subject Match:", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        matchingCourses.map { it.subject }.distinct().forEach { subj ->
                            val sel = subject.equals(subj, ignoreCase = true)
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = if (sel) palette.accentPrimary else palette.glassMint,
                                border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                onClick = { subject = subj },
                            ) {
                                Text(
                                    text = subj,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (sel) PureWhite else palette.textPrimary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(value = downloadUrl, onValueChange = { downloadUrl = it }, label = { Text("Online PDF / Textbook URL (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = edition, onValueChange = { edition = it }, label = { Text("Edition") }, singleLine = true, modifier = Modifier.weight(1.2f))
                    OutlinedTextField(
                        value = pageCountText,
                        onValueChange = { if (it.all { ch -> ch.isDigit() }) pageCountText = it },
                        label = { Text("Pages") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(0.8f),
                    )
                }
                OutlinedTextField(value = author, onValueChange = { author = it }, label = { Text("Author / Publisher") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Textbook Summary") }, minLines = 2, modifier = Modifier.fillMaxWidth())

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Textbook",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && subject.isNotBlank(),
                        onClick = {
                            onSave(
                                TextbookItem(
                                    id = initial?.id ?: "tb_admin_${System.currentTimeMillis()}",
                                    title = title.trim(),
                                    subject = subject.trim(),
                                    grade = grade,
                                    stream = stream,
                                    author = author.trim().ifBlank { "Ministry of Education • Smart Student" },
                                    editionLabel = edition.trim().ifBlank { "New Curriculum Edition" },
                                    pageCount = pageCountText.toIntOrNull()?.coerceAtLeast(1) ?: 180,
                                    fileUri = fileUri.trim(),
                                    fileName = fileName.trim(),
                                    downloadUrl = downloadUrl.trim(),
                                    summary = summary.trim().ifBlank { "${grade.label} ${subject.trim()} student textbook." },
                                    assetBookSlug = initial?.assetBookSlug ?: "",
                                    updatedAtMillis = System.currentTimeMillis(),
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "admin_save_textbook_btn",
                    )
                }
            }
        }
    }
}
