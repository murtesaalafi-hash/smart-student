package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.util.YouTubeUtils

private enum class CourseWorkspaceTab(val label: String) {
    OVERVIEW("Overview"),
    LESSONS("Lessons & Sub"),
    NOTES("Notes"),
    FLASHCARDS("Flashcards"),
    EXAMS("Exams"),
    QUIZZES("Quizzes & Exams"),
}

@Composable
fun AdminCourseWorkspaceDialog(
    initialCourse: Course?,
    allCourses: List<Course>,
    courseExams: List<ExamItem>,
    onBack: () -> Unit,
    onSaveCourse: (Course) -> Unit,
    onSaveLesson: (courseId: String, CourseLesson) -> Unit,
    onDeleteLesson: (courseId: String, lessonId: String) -> Unit,
    onBulkSaveLessons: (courseId: String, List<CourseLesson>) -> Unit,
    onSaveSubLessons: (courseId: String, lessonId: String, List<SubLesson>) -> Unit,
    onSaveNote: (courseId: String, NoteArticle) -> Unit,
    onDeleteNote: (courseId: String, noteId: String) -> Unit,
    onBulkSaveNotes: (courseId: String, List<NoteArticle>) -> Unit,
    onSaveFlashcard: (courseId: String, FlashcardItem) -> Unit,
    onDeleteFlashcard: (courseId: String, cardId: String) -> Unit,
    onBulkSaveFlashcards: (courseId: String, List<FlashcardItem>) -> Unit,
    onSaveVideo: (courseId: String, VideoLesson) -> Unit,
    onDeleteVideo: (courseId: String, videoId: String) -> Unit,
    onBulkSaveVideos: (courseId: String, List<VideoLesson>) -> Unit,
    onSaveLessonExercises: (courseId: String, lessonId: String, List<LessonExercise>) -> Unit,
    onOpenExamWorkspace: (ExamItem?) -> Unit,
) {
    val palette = LocalSmartPalette.current
    val liveCourse = allCourses.firstOrNull { it.id == initialCourse?.id } ?: initialCourse
    val isCreating = liveCourse == null

    var activeTab by remember { mutableStateOf(if (isCreating) CourseWorkspaceTab.OVERVIEW else CourseWorkspaceTab.LESSONS) }
    var editingLesson by remember { mutableStateOf<CourseLesson?>(null) }
    var showLessonWorkspace by remember { mutableStateOf(false) }
    var showBulkLessonsDialog by remember { mutableStateOf(false) }

    var editingNote by remember { mutableStateOf<NoteArticle?>(null) }
    var showNoteWorkspace by remember { mutableStateOf(false) }
    var showBulkNotesDialog by remember { mutableStateOf(false) }

    var editingCard by remember { mutableStateOf<FlashcardItem?>(null) }
    var showCardDialog by remember { mutableStateOf(false) }
    var showBulkCardsDialog by remember { mutableStateOf(false) }

    var editingVideo by remember { mutableStateOf<VideoLesson?>(null) }
    var showVideoDialog by remember { mutableStateOf(false) }
    var showBulkVideosDialog by remember { mutableStateOf(false) }

    var selectedQuizLessonId by remember(liveCourse?.id) { mutableStateOf(liveCourse?.lessons?.firstOrNull()?.id) }
    var editingQuiz by remember { mutableStateOf<LessonExercise?>(null) }
    var showQuizDialog by remember { mutableStateOf(false) }
    var showBulkQuizzesDialog by remember { mutableStateOf(false) }

    // Metadata state for overview tab
    var title by remember(liveCourse?.id) { mutableStateOf(liveCourse?.title ?: "") }
    var subject by remember(liveCourse?.id) { mutableStateOf(liveCourse?.subject ?: "Biology") }
    var grade by remember(liveCourse?.id) { mutableStateOf(liveCourse?.grade ?: GradeLevel.GRADE_10) }
    var stream by remember(liveCourse?.id) {
        mutableStateOf(liveCourse?.stream ?: AcademicStream.availableFor(liveCourse?.grade ?: GradeLevel.GRADE_10).first())
    }
    var description by remember(liveCourse?.id) { mutableStateOf(liveCourse?.description ?: "") }
    var overview by remember(liveCourse?.id) { mutableStateOf(liveCourse?.overviewSummary ?: "") }
    var instructor by remember(liveCourse?.id) { mutableStateOf(liveCourse?.instructor ?: "Admin Faculty") }
    var durationText by remember(liveCourse?.id) { mutableStateOf(liveCourse?.durationText ?: "4h 30m") }
    var isPublished by remember(liveCourse?.id) { mutableStateOf(liveCourse?.isPublished ?: true) }
    var isPrivate by remember(liveCourse?.id) { mutableStateOf(liveCourse?.isAdminPrivate ?: false) }
    var isDownloaded by remember(liveCourse?.id) { mutableStateOf(liveCourse?.isDownloaded ?: true) }

    Dialog(
        onDismissRequest = onBack,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        BackHandler { onBack() }
        SmartStudentWaveBackground(applyStatusBarPadding = false) {
            Scaffold(
                containerColor = palette.canvas,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    SmartBlueCurvedHeader(
                        title = if (liveCourse == null) "Build New Course Workspace" else liveCourse.title,
                        subtitle = if (liveCourse == null) "Create course & unlock bulk lessons, notes, videos & quizzes"
                        else "${liveCourse.grade.label} • ${liveCourse.lessons.size} Units • ${liveCourse.notes.size} Notes • ${liveCourse.flashcards.size} Cards",
                        centerTitle = false,
                        onBack = onBack,
                        backTestTag = "workspace_course_back_button",
                    )
                },
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    // Workspace Tabs
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = ScreenBorderMargin, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CourseWorkspaceTab.entries.forEach { tab ->
                            val sel = tab == activeTab
                            val enabled = liveCourse != null || tab == CourseWorkspaceTab.OVERVIEW
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = when {
                                    sel -> palette.accentPrimary
                                    enabled -> palette.glassMint
                                    else -> palette.lockedBg
                                },
                                border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                enabled = enabled,
                                onClick = { activeTab = tab },
                                modifier = Modifier
                                    .heightIn(min = 44.dp)
                                    .testTag("course_workspace_tab_${tab.name.lowercase()}"),
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                ) {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = if (sel) PureWhite else if (enabled) palette.textPrimary else palette.textMuted,
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = palette.softBorder)

                    when (activeTab) {
                        CourseWorkspaceTab.OVERVIEW -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                                    .padding(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Text("Course Identity & Curriculum Placement", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Course Title") }, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject (e.g. Biology, Physics, Mathematics)") }, modifier = Modifier.fillMaxWidth())

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    GradeLevel.entries.forEach { g ->
                                        val sel = g == grade
                                        Surface(
                                            modifier = Modifier.weight(1f).heightIn(min = 44.dp),
                                            shape = RoundedCornerShape(6.dp),
                                            color = if (sel) palette.accentPrimary else palette.glassMint,
                                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                            onClick = {
                                                grade = g
                                                val allowed = AcademicStream.availableFor(g)
                                                if (stream !in allowed) stream = allowed.first()
                                            },
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text("G${g.number}", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary)
                                            }
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    AcademicStream.availableFor(grade).forEach { st ->
                                        val sel = st == stream
                                        Surface(
                                            modifier = Modifier.weight(1f).heightIn(min = 44.dp),
                                            shape = RoundedCornerShape(6.dp),
                                            color = if (sel) palette.accentDeep else palette.glassMint,
                                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                            onClick = { stream = st },
                                        ) {
                                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 8.dp)) {
                                                Text(st.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            }
                                        }
                                    }
                                }

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(value = instructor, onValueChange = { instructor = it }, label = { Text("Instructor") }, modifier = Modifier.weight(1f))
                                    OutlinedTextField(value = durationText, onValueChange = { durationText = it }, label = { Text("Total Duration") }, modifier = Modifier.weight(0.8f))
                                }
                                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Short Course Description") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                                OutlinedTextField(value = overview, onValueChange = { overview = it }, label = { Text("Full Course Overview & Syllabus Scope") }, minLines = 6, modifier = Modifier.fillMaxWidth())

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(checked = isPublished, onCheckedChange = { isPublished = it })
                                    Text("Published", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                                    Spacer(Modifier.width(10.dp))
                                    Checkbox(checked = isPrivate, onCheckedChange = { isPrivate = it })
                                    Text("Admin Private", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                                    Spacer(Modifier.width(10.dp))
                                    Checkbox(checked = isDownloaded, onCheckedChange = { isDownloaded = it })
                                    Text("Offline", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                                }

                                PrimaryGreenButton(
                                    text = if (liveCourse == null) "Create Course & Continue Building" else "Save Course Overview",
                                    leadingIcon = Icons.Rounded.Save,
                                    showTrailingArrow = false,
                                    enabled = title.isNotBlank() && subject.isNotBlank(),
                                    onClick = {
                                        val id = liveCourse?.id ?: "course_admin_${System.currentTimeMillis()}"
                                        val built = (liveCourse ?: Course(
                                            id = id,
                                            title = title.trim(),
                                            subject = subject.trim(),
                                            levelBadge = "${grade.label} • ${stream.shortLabel}",
                                            grade = grade,
                                            description = description.trim().ifBlank { "Course on ${subject.trim()}" },
                                            instructor = instructor.trim().ifBlank { "Admin Faculty" },
                                            durationText = durationText.trim().ifBlank { "4h 30m" },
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
                                            instructor = instructor.trim().ifBlank { "Admin Faculty" },
                                            durationText = durationText.trim().ifBlank { "4h 30m" },
                                            description = description.trim().ifBlank { liveCourse?.description ?: "" },
                                            overviewSummary = overview.trim().ifBlank { description.trim() },
                                            theme = SubjectTheme.forSubject(subject),
                                            isPublished = isPublished,
                                            isAdminPrivate = isPrivate,
                                            isDownloaded = isDownloaded,
                                        )
                                        onSaveCourse(built)
                                        if (liveCourse == null) activeTab = CourseWorkspaceTab.LESSONS
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    testTag = "workspace_save_course_btn",
                                )
                            }
                        }

                        CourseWorkspaceTab.LESSONS -> if (liveCourse != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                item {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PrimaryGreenButton(
                                            text = "Full Lesson Editor",
                                            leadingIcon = Icons.Rounded.Add,
                                            showTrailingArrow = false,
                                            onClick = {
                                                editingLesson = null
                                                showLessonWorkspace = true
                                            },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_add_lesson_btn",
                                        )
                                        SecondaryGreenButton(
                                            text = "Bulk Add Lessons",
                                            leadingIcon = Icons.Rounded.PlaylistAdd,
                                            onClick = { showBulkLessonsDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_bulk_lessons_btn",
                                        )
                                    }
                                }
                                items(liveCourse.lessons, key = { it.id }) { lesson ->
                                    GlassCard(cornerRadius = 6.dp) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("${lesson.number}. ${lesson.title}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                                Text(
                                                    "${lesson.unitTitle} • ${lesson.subLessons.size} Sub-Lessons • ${lesson.formulas.size} Formulas • ${lesson.exercises.size} Quiz Qs",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.textSecondary,
                                                )
                                            }
                                            IconButton(onClick = { editingLesson = lesson; showLessonWorkspace = true }) {
                                                Icon(Icons.Rounded.Edit, "Edit full lesson", tint = palette.accentPrimary)
                                            }
                                            IconButton(onClick = { onDeleteLesson(liveCourse.id, lesson.id) }) {
                                                Icon(Icons.Rounded.DeleteOutline, "Delete lesson", tint = CoralRed)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        CourseWorkspaceTab.NOTES -> if (liveCourse != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                item {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PrimaryGreenButton(
                                            text = "Full-Page Note",
                                            leadingIcon = Icons.Rounded.NoteAdd,
                                            showTrailingArrow = false,
                                            onClick = { editingNote = null; showNoteWorkspace = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_add_note_btn",
                                        )
                                        SecondaryGreenButton(
                                            text = "Bulk Add Notes",
                                            leadingIcon = Icons.Rounded.PlaylistAdd,
                                            onClick = { showBulkNotesDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_bulk_notes_btn",
                                        )
                                    }
                                }
                                items(liveCourse.notes, key = { it.id }) { note ->
                                    GlassCard(cornerRadius = 6.dp) {
                                        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(note.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                                Text("${note.chapter} • ${note.category.label} • ${note.readTimeMinutes}m", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                                            }
                                            IconButton(onClick = { editingNote = note; showNoteWorkspace = true }) {
                                                Icon(Icons.Rounded.Edit, "Edit note", tint = palette.accentPrimary)
                                            }
                                            IconButton(onClick = { onDeleteNote(liveCourse.id, note.id) }) {
                                                Icon(Icons.Rounded.DeleteOutline, "Delete note", tint = CoralRed)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        CourseWorkspaceTab.FLASHCARDS -> if (liveCourse != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                item {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PrimaryGreenButton(
                                            text = "Add Flashcard",
                                            leadingIcon = Icons.Rounded.Style,
                                            showTrailingArrow = false,
                                            onClick = { editingCard = null; showCardDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                        )
                                        SecondaryGreenButton(
                                            text = "Bulk Add Cards",
                                            leadingIcon = Icons.Rounded.PlaylistAdd,
                                            onClick = { showBulkCardsDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_bulk_cards_btn",
                                        )
                                    }
                                }
                                items(liveCourse.flashcards, key = { it.id }) { card ->
                                    GlassCard(cornerRadius = 6.dp) {
                                        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(card.front, style = MaterialTheme.typography.titleSmall, color = palette.textPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                                Text("${card.category} • ${card.back}", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                            }
                                            IconButton(onClick = { editingCard = card; showCardDialog = true }) {
                                                Icon(Icons.Rounded.Edit, "Edit flashcard", tint = palette.accentPrimary)
                                            }
                                            IconButton(onClick = { onDeleteFlashcard(liveCourse.id, card.id) }) {
                                                Icon(Icons.Rounded.DeleteOutline, "Delete flashcard", tint = CoralRed)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        CourseWorkspaceTab.EXAMS -> if (liveCourse != null) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                item {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        PrimaryGreenButton(
                                            text = "Add Video",
                                            leadingIcon = Icons.Rounded.VideoLibrary,
                                            showTrailingArrow = false,
                                            onClick = { editingVideo = null; showVideoDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                        )
                                        SecondaryGreenButton(
                                            text = "Bulk Add Videos",
                                            leadingIcon = Icons.Rounded.PlaylistAdd,
                                            onClick = { showBulkVideosDialog = true },
                                            modifier = Modifier.weight(1f),
                                            height = 50.dp,
                                            testTag = "workspace_bulk_videos_btn",
                                        )
                                    }
                                }
                                items(liveCourse.videos, key = { it.id }) { vid ->
                                    GlassCard(cornerRadius = 6.dp) {
                                        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("${vid.number}. ${vid.title}", style = MaterialTheme.typography.titleSmall, color = palette.textPrimary)
                                                Text("${vid.durationText} • YouTube: ${vid.youtubeId}", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                                            }
                                            IconButton(onClick = { editingVideo = vid; showVideoDialog = true }) {
                                                Icon(Icons.Rounded.Edit, "Edit video", tint = palette.accentPrimary)
                                            }
                                            IconButton(onClick = { onDeleteVideo(liveCourse.id, vid.id) }) {
                                                Icon(Icons.Rounded.DeleteOutline, "Delete video", tint = CoralRed)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        CourseWorkspaceTab.QUIZZES -> if (liveCourse != null) {
                            val activeLesson = liveCourse.lessons.firstOrNull { it.id == selectedQuizLessonId }
                                ?: liveCourse.lessons.firstOrNull()
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(ScreenBorderMargin),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                // Course Mid & Final Exams Section inside Course Workspace
                                item {
                                    ComponentSectionBox {
                                        SectionTitleRow(
                                            title = "Course Mid & Final Exams (${courseExams.size})",
                                            icon = Icons.Rounded.AssignmentTurnedIn,
                                        )
                                        courseExams.forEach { ex ->
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = palette.glassMint,
                                                border = BorderStroke(1.dp, palette.softBorder),
                                            ) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                ) {
                                                    Column(modifier = Modifier.weight(1f)) {
                                                        Text(ex.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                                        Text("${ex.examType.singleLineLabel} • ${ex.questions.size} Questions", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                                                    }
                                                    SecondaryGreenButton(
                                                        text = "Edit Exam",
                                                        onClick = { onOpenExamWorkspace(ex) },
                                                        height = 44.dp,
                                                    )
                                                }
                                            }
                                        }
                                        if (courseExams.none { it.examType == ExamType.MID }) {
                                            SecondaryGreenButton(
                                                text = "Create Course Mid Exam",
                                                leadingIcon = Icons.Rounded.Add,
                                                onClick = {
                                                    onOpenExamWorkspace(
                                                        ExamItem(
                                                            id = "exam_mid_${liveCourse.id}",
                                                            title = "${liveCourse.title} Mid Exam",
                                                            grade = liveCourse.grade,
                                                            examType = ExamType.MID,
                                                            semester = Semester.SEMESTER_1,
                                                            setLabel = "${liveCourse.grade.label} Mid Exam",
                                                            subject = liveCourse.subject,
                                                            theme = liveCourse.theme,
                                                            durationMinutes = 40,
                                                            difficulty = ExamDifficulty.MEDIUM,
                                                            status = ExamStatus.NOT_STARTED,
                                                            questions = emptyList(),
                                                            stream = liveCourse.stream,
                                                            courseId = liveCourse.id,
                                                        ),
                                                    )
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 46.dp,
                                            )
                                        }
                                        if (courseExams.none { it.examType == ExamType.FINAL }) {
                                            SecondaryGreenButton(
                                                text = "Create Course Final Exam",
                                                leadingIcon = Icons.Rounded.Add,
                                                onClick = {
                                                    onOpenExamWorkspace(
                                                        ExamItem(
                                                            id = "exam_final_${liveCourse.id}",
                                                            title = "${liveCourse.title} Final Exam",
                                                            grade = liveCourse.grade,
                                                            examType = ExamType.FINAL,
                                                            semester = Semester.SEMESTER_2,
                                                            setLabel = "${liveCourse.grade.label} Final Exam",
                                                            subject = liveCourse.subject,
                                                            theme = liveCourse.theme,
                                                            durationMinutes = 60,
                                                            difficulty = ExamDifficulty.HARD,
                                                            status = ExamStatus.NOT_STARTED,
                                                            questions = emptyList(),
                                                            stream = liveCourse.stream,
                                                            courseId = liveCourse.id,
                                                        ),
                                                    )
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                height = 46.dp,
                                            )
                                        }
                                    }
                                }

                                if (activeLesson != null) {
                                    item {
                                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Text("Unit Quizzes", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                            Row(
                                                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            ) {
                                                liveCourse.lessons.forEach { l ->
                                                    val sel = l.id == activeLesson.id
                                                    Surface(
                                                        shape = RoundedCornerShape(6.dp),
                                                        color = if (sel) palette.accentPrimary else palette.glassMint,
                                                        border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                                                        onClick = { selectedQuizLessonId = l.id },
                                                    ) {
                                                        Text(
                                                            "U${l.number} (${l.exercises.size})",
                                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                            color = if (sel) PureWhite else palette.textPrimary,
                                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                                        )
                                                    }
                                                }
                                            }
                                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                PrimaryGreenButton(
                                                    text = "Add Quiz Q",
                                                    leadingIcon = Icons.Rounded.Quiz,
                                                    showTrailingArrow = false,
                                                    onClick = { editingQuiz = null; showQuizDialog = true },
                                                    modifier = Modifier.weight(1f),
                                                    height = 48.dp,
                                                )
                                                SecondaryGreenButton(
                                                    text = "Bulk Add Quizzes",
                                                    leadingIcon = Icons.Rounded.PlaylistAdd,
                                                    onClick = { showBulkQuizzesDialog = true },
                                                    modifier = Modifier.weight(1f),
                                                    height = 48.dp,
                                                    testTag = "workspace_bulk_quizzes_btn",
                                                )
                                            }
                                        }
                                    }
                                    items(activeLesson.exercises, key = { it.id }) { ex ->
                                        GlassCard(cornerRadius = 6.dp) {
                                            Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(ex.question, style = MaterialTheme.typography.titleSmall, color = palette.textPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                                    Text("Correct: ${('A' + ex.correctOptionIndex)}", style = MaterialTheme.typography.labelSmall, color = palette.emeraldText)
                                                }
                                                IconButton(onClick = { editingQuiz = ex; showQuizDialog = true }) {
                                                    Icon(Icons.Rounded.Edit, "Edit quiz question", tint = palette.accentPrimary)
                                                }
                                                IconButton(
                                                    onClick = {
                                                        onSaveLessonExercises(liveCourse.id, activeLesson.id, activeLesson.exercises.filterNot { it.id == ex.id })
                                                    },
                                                ) {
                                                    Icon(Icons.Rounded.DeleteOutline, "Delete quiz question", tint = CoralRed)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLessonWorkspace && liveCourse != null) {
        FullLessonBuilderWorkspaceDialog(
            initial = editingLesson,
            onSave = { lesson ->
                onSaveLesson(liveCourse.id, lesson)
                showLessonWorkspace = false
            },
            onSaveSubLessons = { lessonId, subs ->
                onSaveSubLessons(liveCourse.id, lessonId, subs)
            },
            onDismiss = { showLessonWorkspace = false },
        )
    }

    if (showBulkLessonsDialog && liveCourse != null) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Lessons",
            helperText = "Paste multiple lessons separated by a blank line or '---'. Format:\nTitle: Kinesthetics\nUnit: Unit 2\nDuration: 35\nContent: Full lesson body...",
            sampleText = "Title: Wave Optics\nUnit: Unit 4\nDuration: 40\nFormulas: n*lambda = d*sin(theta)\nContent: Interference occurs when coherent waves superpose constructively or destructively.\n---\nTitle: Photoelectric Effect\nUnit: Unit 5\nDuration: 35\nFormulas: Kmax = hf - phi\nContent: Electrons are emitted from metal surfaces when photon energy exceeds the work function.",
            onImport = { raw ->
                val parsed = parseBulkLessons(raw, liveCourse.lessons.size + 1)
                onBulkSaveLessons(liveCourse.id, parsed)
                showBulkLessonsDialog = false
            },
            onDismiss = { showBulkLessonsDialog = false },
        )
    }

    if (showNoteWorkspace && liveCourse != null) {
        FullNoteWorkspaceDialog(
            initial = editingNote,
            onSave = { note ->
                onSaveNote(liveCourse.id, note)
                showNoteWorkspace = false
            },
            onDismiss = { showNoteWorkspace = false },
        )
    }

    if (showBulkNotesDialog && liveCourse != null) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Full Notes",
            helperText = "Separate each note with '---'. Format:\nTitle: ...\nChapter: Unit 1\nDefinition: ...\nFormula: ...\nExplanation: ...",
            sampleText = "Title: Newton's Second Law Summary\nChapter: Unit 2\nDefinition: Net force equals mass times acceleration.\nFormula: F = m * a\nExplanation: Acceleration is directly proportional to net force and inversely proportional to mass.\n---\nTitle: Conservation of Momentum\nChapter: Unit 2\nDefinition: Total momentum in an isolated system stays constant.\nFormula: p1 + p2 = p1' + p2'\nExplanation: Applies to both elastic and inelastic collisions when net external impulse is zero.",
            onImport = { raw ->
                onBulkSaveNotes(liveCourse.id, parseBulkNotes(raw))
                showBulkNotesDialog = false
            },
            onDismiss = { showBulkNotesDialog = false },
        )
    }

    if (showCardDialog && liveCourse != null) {
        AdminQuickFlashcardDialog(
            initial = editingCard,
            onSave = { card ->
                onSaveFlashcard(liveCourse.id, card)
                showCardDialog = false
            },
            onDismiss = { showCardDialog = false },
        )
    }

    if (showBulkCardsDialog && liveCourse != null) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Flashcards",
            helperText = "One flashcard per line in format:\nFront | Back | Category (optional)",
            sampleText = "What is the SI unit of Force? | Newton (N = kg*m/s^2) | Mechanics\nState Ohm's Law | V = I * R at constant temperature | Electricity\nDefine osmosis | Net movement of water across a selectively permeable membrane | Cell Biology",
            onImport = { raw ->
                onBulkSaveFlashcards(liveCourse.id, parseBulkFlashcards(raw))
                showBulkCardsDialog = false
            },
            onDismiss = { showBulkCardsDialog = false },
        )
    }

    if (showVideoDialog && liveCourse != null) {
        AdminQuickVideoDialog(
            initial = editingVideo,
            onSave = { vid ->
                onSaveVideo(liveCourse.id, vid)
                showVideoDialog = false
            },
            onDismiss = { showVideoDialog = false },
        )
    }

    if (showBulkVideosDialog && liveCourse != null) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Videos",
            helperText = "One video per line:\nTitle | YouTube URL or ID | Duration | Description",
            sampleText = "Kinematics Equations Explained | https://youtu.be/dQw4w9WgXcQ | 15:20 | Step-by-step uniformly accelerated motion\nFree Body Diagrams Practice | dQw4w9WgXcQ | 12:10 | Resolving forces on inclined planes",
            onImport = { raw ->
                onBulkSaveVideos(liveCourse.id, parseBulkVideos(raw, liveCourse.videos.size + 1))
                showBulkVideosDialog = false
            },
            onDismiss = { showBulkVideosDialog = false },
        )
    }

    if (showQuizDialog && liveCourse != null) {
        val targetLesson = liveCourse.lessons.firstOrNull { it.id == selectedQuizLessonId } ?: liveCourse.lessons.firstOrNull()
        if (targetLesson != null) {
            AdminQuickQuizDialog(
                initial = editingQuiz,
                onSave = { ex ->
                    val exists = targetLesson.exercises.any { it.id == ex.id }
                    val next = if (exists) targetLesson.exercises.map { if (it.id == ex.id) ex else it } else targetLesson.exercises + ex
                    onSaveLessonExercises(liveCourse.id, targetLesson.id, next)
                    showQuizDialog = false
                },
                onDismiss = { showQuizDialog = false },
            )
        }
    }

    if (showBulkQuizzesDialog && liveCourse != null) {
        val targetLesson = liveCourse.lessons.firstOrNull { it.id == selectedQuizLessonId } ?: liveCourse.lessons.firstOrNull()
        if (targetLesson != null) {
            BulkCourseContentImportDialog(
                title = "Bulk Add Quiz Questions (Unit ${targetLesson.number})",
                helperText = "Separate questions with '---'. Format:\nQ: Question text\nA: Option A\nB: Option B\nC: Option C\nD: Option D\nAns: A\nExp: Explanation",
                sampleText = "Q: What is the SI unit of power?\nA: Joule\nB: Watt\nC: Newton\nD: Pascal\nAns: B\nExp: Power is work per unit time measured in Watts (J/s).\n---\nQ: Which organelle produces ATP?\nA: Ribosome\nB: Lysosome\nC: Mitochondrion\nD: Golgi body\nAns: C\nExp: Cellular respiration in mitochondria generates ATP.",
                onImport = { raw ->
                    val added = parseBulkExercises(raw)
                    onSaveLessonExercises(liveCourse.id, targetLesson.id, targetLesson.exercises + added)
                    showBulkQuizzesDialog = false
                },
                onDismiss = { showBulkQuizzesDialog = false },
            )
        }
    }
}

@Composable
private fun FullLessonBuilderWorkspaceDialog(
    initial: CourseLesson?,
    onSave: (CourseLesson) -> Unit,
    onSaveSubLessons: (lessonId: String, List<SubLesson>) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var unitTitle by remember { mutableStateOf(initial?.unitTitle ?: "Unit 1") }
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var subtitle by remember { mutableStateOf(initial?.subtitle ?: "") }
    var youtubeUrl by remember { mutableStateOf(initial?.youtubeUrl ?: "") }
    var lessonText by remember { mutableStateOf(initial?.lessonText ?: "") }
    var objectivesText by remember { mutableStateOf(initial?.objectives?.joinToString("\n") ?: "") }
    var formulasText by remember { mutableStateOf(initial?.formulas?.joinToString("\n") ?: "") }
    var examplesText by remember { mutableStateOf(initial?.workedExamples?.joinToString("\n") ?: "") }
    var duration by remember { mutableStateOf((initial?.durationMinutes ?: 30).toString()) }
    var subLessons by remember { mutableStateOf(initial?.subLessons ?: emptyList()) }

    var editingSubIndex by remember { mutableStateOf<Int?>(null) }
    var showSubEditor by remember { mutableStateOf(false) }
    var showBulkSubDialog by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Scaffold(
            containerColor = palette.canvas,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "Full Lesson & Sub-Lesson Workspace" else "Edit Unit ${initial.number}: ${initial.title}",
                    subtitle = "Spacious editor for complete lesson notes, formulas & sub-lessons",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "full_lesson_workspace_back",
                )
            },
            bottomBar = {
                Surface(color = palette.card, border = BorderStroke(1.dp, palette.softBorder)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(ScreenBorderMargin),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(0.6f))
                        PrimaryGreenButton(
                            text = "Save Entire Lesson",
                            leadingIcon = Icons.Rounded.Save,
                            showTrailingArrow = false,
                            enabled = title.isNotBlank() && lessonText.isNotBlank(),
                            onClick = {
                                val formulas = formulasText.lines().map { it.trim() }.filter { it.isNotBlank() }
                                val examples = examplesText.lines().map { it.trim() }.filter { it.isNotBlank() }
                                val objectives = objectivesText.lines().map { it.trim() }.filter { it.isNotBlank() }
                                val id = initial?.id ?: "les_${System.currentTimeMillis()}"
                                val built = CourseLesson(
                                    id = id,
                                    number = initial?.number ?: 1,
                                    unitTitle = unitTitle.trim().ifBlank { "Unit 1" },
                                    title = title.trim(),
                                    subtitle = subtitle.trim().ifBlank { title.trim() },
                                    objectives = objectives.ifEmpty { listOf("Master ${title.trim()}") },
                                    durationMinutes = duration.toIntOrNull()?.coerceAtLeast(5) ?: 30,
                                    isCompleted = initial?.isCompleted ?: false,
                                    isLocked = false,
                                    equationBadge = formulas.firstOrNull()?.take(22) ?: initial?.equationBadge.orEmpty(),
                                    lessonText = lessonText.trim(),
                                    formulas = formulas,
                                    workedExamples = examples,
                                    exercises = initial?.exercises ?: emptyList(),
                                    youtubeUrl = youtubeUrl.trim(),
                                    subLessons = subLessons.mapIndexed { idx, s -> s.copy(number = idx + 1) },
                                )
                                onSave(built)
                                if (initial != null) onSaveSubLessons(id, built.subLessons)
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "full_lesson_save_btn",
                        )
                    }
                }
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = unitTitle, onValueChange = { unitTitle = it }, label = { Text("Unit / Chapter") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(
                        value = duration,
                        onValueChange = { if (it.all { c -> c.isDigit() }) duration = it },
                        label = { Text("Minutes") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(0.6f),
                    )
                }
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Lesson Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subtitle, onValueChange = { subtitle = it }, label = { Text("Lesson Subtitle / Focus") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = youtubeUrl,
                    onValueChange = { youtubeUrl = it },
                    label = { Text("YouTube Video URL or ID (optional)") },
                    modifier = Modifier.fillMaxWidth().testTag("lesson_youtube_url_input"),
                )

                Text("Full Lesson Body / Notes Space", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.emeraldText)
                OutlinedTextField(
                    value = lessonText,
                    onValueChange = { lessonText = it },
                    label = { Text("Entire Lesson Content & Detailed Notes") },
                    minLines = 10,
                    maxLines = 24,
                    modifier = Modifier.fillMaxWidth().testTag("full_lesson_text_input"),
                )

                OutlinedTextField(value = objectivesText, onValueChange = { objectivesText = it }, label = { Text("Learning Objectives (one per line)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = formulasText, onValueChange = { formulasText = it }, label = { Text("Key Formulas (one per line)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = examplesText, onValueChange = { examplesText = it }, label = { Text("Worked Examples (one per line)") }, minLines = 4, modifier = Modifier.fillMaxWidth())

                HorizontalDivider(color = palette.softBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Sub-Lessons (${subLessons.size})", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        SecondaryGreenButton(
                            text = "+ Sub-Lesson",
                            onClick = { editingSubIndex = null; showSubEditor = true },
                            height = 42.dp,
                            testTag = "add_sublesson_btn",
                        )
                        SecondaryGreenButton(
                            text = "Bulk Sub",
                            onClick = { showBulkSubDialog = true },
                            height = 42.dp,
                        )
                    }
                }
                subLessons.forEachIndexed { idx, sub ->
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.glassMint,
                        border = BorderStroke(1.dp, palette.softBorder),
                    ) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${idx + 1}. ${sub.title}", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                                Text(sub.content.take(90), style = MaterialTheme.typography.bodySmall, color = palette.textSecondary, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            }
                            IconButton(onClick = { editingSubIndex = idx; showSubEditor = true }) {
                                Icon(Icons.Rounded.Edit, "Edit sub-lesson", tint = palette.accentPrimary)
                            }
                            IconButton(onClick = { subLessons = subLessons.filterIndexed { i, _ -> i != idx } }) {
                                Icon(Icons.Rounded.DeleteOutline, "Remove sub-lesson", tint = CoralRed)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showSubEditor) {
        val current = editingSubIndex?.let { subLessons.getOrNull(it) }
        SubLessonEditorDialog(
            initial = current,
            onSave = { saved ->
                val idx = editingSubIndex
                subLessons = if (idx != null && idx in subLessons.indices) {
                    subLessons.mapIndexed { i, item -> if (i == idx) saved else item }
                } else {
                    subLessons + saved.copy(number = subLessons.size + 1)
                }
                showSubEditor = false
            },
            onDismiss = { showSubEditor = false },
        )
    }

    if (showBulkSubDialog) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Sub-Lessons",
            helperText = "Separate sub-lessons with '---'. Format:\nTitle: Sub-lesson title\nKeyPoints: point 1; point 2\nFormulas: f1; f2\nContent: Full sub-lesson content...",
            sampleText = "Title: Scalar vs Vector Quantities\nKeyPoints: Scalars have magnitude only; Vectors have magnitude and direction\nFormulas: |v| = sqrt(vx^2 + vy^2)\nContent: Speed is a scalar whereas velocity is a vector directed along motion.\n---\nTitle: Graphical Addition of Vectors\nKeyPoints: Head-to-tail method; Polygon rule\nFormulas: R = A + B\nContent: Place the tail of vector B at the head of vector A to read the resultant vector.",
            onImport = { raw ->
                subLessons = subLessons + parseBulkSubLessons(raw, subLessons.size + 1)
                showBulkSubDialog = false
            },
            onDismiss = { showBulkSubDialog = false },
        )
    }
}

@Composable
private fun SubLessonEditorDialog(
    initial: SubLesson?,
    onSave: (SubLesson) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var content by remember { mutableStateOf(initial?.content ?: "") }
    var keyPoints by remember { mutableStateOf(initial?.keyPoints?.joinToString("\n") ?: "") }
    var formulas by remember { mutableStateOf(initial?.formulas?.joinToString("\n") ?: "") }
    var examples by remember { mutableStateOf(initial?.workedExamples?.joinToString("\n") ?: "") }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "New Sub-Lesson" else "Edit Sub-Lesson",
                    subtitle = "Add focused section notes, key points & examples",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Sub-Lesson Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = content, onValueChange = { content = it }, label = { Text("Sub-Lesson Full Explanation") }, minLines = 8, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = keyPoints, onValueChange = { keyPoints = it }, label = { Text("Key Points (one per line)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = formulas, onValueChange = { formulas = it }, label = { Text("Formulas (one per line)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = examples, onValueChange = { examples = it }, label = { Text("Worked Examples (one per line)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Sub-Lesson",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && content.isNotBlank(),
                        onClick = {
                            onSave(
                                SubLesson(
                                    id = initial?.id ?: "sub_${System.currentTimeMillis()}",
                                    number = initial?.number ?: 1,
                                    title = title.trim(),
                                    content = content.trim(),
                                    keyPoints = keyPoints.lines().map { it.trim() }.filter { it.isNotBlank() },
                                    formulas = formulas.lines().map { it.trim() }.filter { it.isNotBlank() },
                                    workedExamples = examples.lines().map { it.trim() }.filter { it.isNotBlank() },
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
private fun FullNoteWorkspaceDialog(
    initial: NoteArticle?,
    onSave: (NoteArticle) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var chapter by remember { mutableStateOf(initial?.chapter ?: "Chapter 1") }
    var category by remember { mutableStateOf(initial?.category ?: NoteCategory.STUDY_GUIDE) }
    var readTime by remember { mutableStateOf((initial?.readTimeMinutes ?: 10).toString()) }
    var definition by remember { mutableStateOf(initial?.definition ?: "") }
    var formula by remember { mutableStateOf(initial?.formula ?: "") }
    var explanation by remember { mutableStateOf(initial?.explanation ?: "") }
    var example by remember { mutableStateOf(initial?.example ?: "") }
    var takeaways by remember { mutableStateOf(initial?.keyTakeaways?.joinToString("\n") ?: "") }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "Full Note Workspace" else "Edit Note: ${initial.title}",
                    subtitle = "Spacious full-screen note writing & study guide studio",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Note Title") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = chapter, onValueChange = { chapter = it }, label = { Text("Chapter") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = readTime, onValueChange = { if (it.all { ch -> ch.isDigit() }) readTime = it }, label = { Text("Read Min") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.weight(0.6f))
                }
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    NoteCategory.entries.forEach { cat ->
                        val sel = cat == category
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { category = cat },
                        ) {
                            Text(cat.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp))
                        }
                    }
                }
                OutlinedTextField(value = definition, onValueChange = { definition = it }, label = { Text("Core Definition / Summary") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = formula, onValueChange = { formula = it }, label = { Text("Key Formula / Rule") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Full Detailed Note Content") }, minLines = 10, maxLines = 24, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = example, onValueChange = { example = it }, label = { Text("Worked Example") }, minLines = 4, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = takeaways, onValueChange = { takeaways = it }, label = { Text("Key Takeaways (one per line)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save Full Note",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank() && (definition.isNotBlank() || explanation.isNotBlank()),
                        onClick = {
                            onSave(
                                NoteArticle(
                                    id = initial?.id ?: "note_${System.currentTimeMillis()}",
                                    title = title.trim(),
                                    chapter = chapter.trim().ifBlank { "Unit 1" },
                                    readTimeMinutes = readTime.toIntOrNull()?.coerceAtLeast(1) ?: 10,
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
fun BulkCourseContentImportDialog(
    title: String,
    helperText: String,
    sampleText: String,
    onImport: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var rawText by remember { mutableStateOf("") }
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            topBar = {
                SmartBlueCurvedHeader(
                    title = title,
                    subtitle = "Paste structured bulk content for instant parsing",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(helperText, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                SecondaryGreenButton(text = "Load Format Example", onClick = { rawText = sampleText }, height = 46.dp)
                OutlinedTextField(
                    value = rawText,
                    onValueChange = { rawText = it },
                    label = { Text("Bulk Content Input") },
                    minLines = 12,
                    maxLines = 26,
                    modifier = Modifier.fillMaxWidth().testTag("bulk_import_text_input"),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Parse & Bulk Save",
                        showTrailingArrow = false,
                        enabled = rawText.isNotBlank(),
                        onClick = { onImport(rawText) },
                        modifier = Modifier.weight(1f),
                        testTag = "bulk_import_save_btn",
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminQuickFlashcardDialog(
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
            Column(modifier = Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(if (initial == null) "Add Flashcard" else "Edit Flashcard", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary)
                OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = front, onValueChange = { front = it }, label = { Text("Front (Question)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = back, onValueChange = { back = it }, label = { Text("Back (Answer)") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save",
                        showTrailingArrow = false,
                        enabled = front.isNotBlank() && back.isNotBlank(),
                        onClick = {
                            onSave(FlashcardItem(initial?.id ?: "fc_${System.currentTimeMillis()}", category.trim(), front.trim(), back.trim(), initial?.isKnown ?: false, initial?.needsRevision ?: false))
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminQuickVideoDialog(
    initial: VideoLesson?,
    onSave: (VideoLesson) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    var title by remember { mutableStateOf(initial?.title ?: "") }
    var desc by remember { mutableStateOf(initial?.description ?: "") }
    var duration by remember { mutableStateOf(initial?.durationText ?: "12:00") }
    var yt by remember { mutableStateOf(initial?.youtubeId ?: "") }
    var transcript by remember { mutableStateOf(initial?.transcript ?: "") }
    Dialog(onDismissRequest = onDismiss) {
        GlassCard(cornerRadius = 8.dp, containerColor = palette.card) {
            Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(if (initial == null) "Add Video" else "Edit Video", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary)
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = yt, onValueChange = { yt = it }, label = { Text("YouTube URL / ID") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = transcript, onValueChange = { transcript = it }, label = { Text("Transcript / Summary") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save",
                        showTrailingArrow = false,
                        enabled = title.isNotBlank(),
                        onClick = {
                            onSave(VideoLesson(initial?.id ?: "vid_${System.currentTimeMillis()}", initial?.number ?: 1, title.trim(), desc.trim().ifBlank { title.trim() }, duration.trim().ifBlank { "10:00" }, YouTubeUtils.extractVideoId(yt) ?: yt.trim(), initial?.watchProgress ?: 0f, initial?.isCompleted ?: false, transcript.trim()))
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminQuickQuizDialog(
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
            Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (initial == null) "Add Quiz Question" else "Edit Quiz Question", style = MaterialTheme.typography.titleLarge, color = palette.textPrimary)
                OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Question") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Answer:", style = MaterialTheme.typography.labelMedium, color = palette.textSecondary)
                    listOf("A" to 0, "B" to 1, "C" to 2, "D" to 3).forEach { (l, idx) ->
                        val sel = correctIdx == idx
                        Surface(shape = RoundedCornerShape(4.dp), color = if (sel) palette.accentPrimary else palette.glassMint, onClick = { correctIdx = idx }) {
                            Text(l, color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp))
                        }
                    }
                }
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Explanation") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(1f))
                    PrimaryGreenButton(
                        text = "Save",
                        showTrailingArrow = false,
                        enabled = question.isNotBlank() && optA.isNotBlank() && optB.isNotBlank(),
                        onClick = {
                            val opts = listOf(optA.trim(), optB.trim(), optC.trim().ifBlank { "Option C" }, optD.trim().ifBlank { "Option D" })
                            onSave(LessonExercise(initial?.id ?: "ex_${System.currentTimeMillis()}", question.trim(), opts, correctIdx, explanation.trim().ifBlank { "Correct: ${opts[correctIdx]}" }, false))
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

private fun parseBulkLessons(raw: String, startNumber: Int): List<CourseLesson> {
    val blocks = raw.split(Regex("\\n-{3,}\\n|\\n\\s*\\n(?=Title:)")).map { it.trim() }.filter { it.isNotBlank() }
    val baseTime = System.currentTimeMillis()
    return blocks.mapIndexed { idx, block ->
        val lines = block.lines()
        var unit = "Unit ${startNumber + idx}"
        var title = "Lesson ${startNumber + idx}"
        var duration = 30
        var formulas = emptyList<String>()
        val contentLines = mutableListOf<String>()
        var inContent = false
        for (line in lines) {
            val trim = line.trim()
            when {
                trim.startsWith("Title:", true) -> title = trim.substringAfter(":").trim()
                trim.startsWith("Unit:", true) -> unit = trim.substringAfter(":").trim()
                trim.startsWith("Duration:", true) -> duration = trim.substringAfter(":").trim().toIntOrNull() ?: 30
                trim.startsWith("Formulas:", true) -> formulas = trim.substringAfter(":").split(";").map { it.trim() }.filter { it.isNotBlank() }
                trim.startsWith("Content:", true) -> {
                    inContent = true
                    contentLines += trim.substringAfter(":").trim()
                }
                inContent -> contentLines += line
                else -> contentLines += trim
            }
        }
        val body = contentLines.joinToString("\n").trim().ifBlank { block }
        CourseLesson(
            id = "les_bulk_${baseTime}_$idx",
            number = startNumber + idx,
            unitTitle = unit,
            title = title,
            subtitle = title,
            objectives = listOf("Understand $title"),
            durationMinutes = duration.coerceAtLeast(5),
            isCompleted = false,
            isLocked = false,
            equationBadge = formulas.firstOrNull()?.take(22) ?: "",
            lessonText = body,
            formulas = formulas,
            workedExamples = emptyList(),
            exercises = emptyList(),
        )
    }
}

private fun parseBulkSubLessons(raw: String, startNumber: Int): List<SubLesson> {
    val blocks = raw.split(Regex("\\n-{3,}\\n|\\n\\s*\\n(?=Title:)")).map { it.trim() }.filter { it.isNotBlank() }
    val baseTime = System.currentTimeMillis()
    return blocks.mapIndexed { idx, block ->
        var title = "Sub-Lesson ${startNumber + idx}"
        var keyPoints = emptyList<String>()
        var formulas = emptyList<String>()
        val contentLines = mutableListOf<String>()
        var inContent = false
        for (line in block.lines()) {
            val trim = line.trim()
            when {
                trim.startsWith("Title:", true) -> title = trim.substringAfter(":").trim()
                trim.startsWith("KeyPoints:", true) -> keyPoints = trim.substringAfter(":").split(";").map { it.trim() }.filter { it.isNotBlank() }
                trim.startsWith("Formulas:", true) -> formulas = trim.substringAfter(":").split(";").map { it.trim() }.filter { it.isNotBlank() }
                trim.startsWith("Content:", true) -> {
                    inContent = true
                    contentLines += trim.substringAfter(":").trim()
                }
                inContent -> contentLines += line
                else -> contentLines += trim
            }
        }
        SubLesson(
            id = "sub_bulk_${baseTime}_$idx",
            number = startNumber + idx,
            title = title,
            content = contentLines.joinToString("\n").trim().ifBlank { block },
            keyPoints = keyPoints,
            formulas = formulas,
        )
    }
}

private fun parseBulkNotes(raw: String): List<NoteArticle> {
    val blocks = raw.split(Regex("\\n-{3,}\\n|\\n\\s*\\n(?=Title:)")).map { it.trim() }.filter { it.isNotBlank() }
    val baseTime = System.currentTimeMillis()
    return blocks.mapIndexed { idx, block ->
        var title = "Study Note ${idx + 1}"
        var chapter = "Unit 1"
        var definition = ""
        var formula = ""
        val expLines = mutableListOf<String>()
        var inExp = false
        for (line in block.lines()) {
            val trim = line.trim()
            when {
                trim.startsWith("Title:", true) -> title = trim.substringAfter(":").trim()
                trim.startsWith("Chapter:", true) -> chapter = trim.substringAfter(":").trim()
                trim.startsWith("Definition:", true) -> definition = trim.substringAfter(":").trim()
                trim.startsWith("Formula:", true) -> formula = trim.substringAfter(":").trim()
                trim.startsWith("Explanation:", true) -> {
                    inExp = true
                    expLines += trim.substringAfter(":").trim()
                }
                inExp -> expLines += line
                else -> expLines += trim
            }
        }
        val exp = expLines.joinToString("\n").trim().ifBlank { block }
        NoteArticle(
            id = "note_bulk_${baseTime}_$idx",
            title = title,
            chapter = chapter,
            readTimeMinutes = 8,
            definition = definition.ifBlank { exp.take(120) },
            formula = formula,
            explanation = exp,
            example = "",
            keyTakeaways = emptyList(),
            isBookmarked = false,
            isRead = false,
            category = NoteCategory.STUDY_GUIDE,
        )
    }
}

private fun parseBulkFlashcards(raw: String): List<FlashcardItem> {
    val baseTime = System.currentTimeMillis()
    return raw.lines().map { it.trim() }.filter { it.contains("|") }.mapIndexedNotNull { idx, line ->
        val parts = line.split("|").map { it.trim() }
        val front = parts.getOrNull(0).orEmpty()
        val back = parts.getOrNull(1).orEmpty()
        if (front.isBlank() || back.isBlank()) null
        else FlashcardItem(
            id = "fc_bulk_${baseTime}_$idx",
            category = parts.getOrNull(2).orEmpty().ifBlank { "Concept" },
            front = front,
            back = back,
            isKnown = false,
            needsRevision = false,
        )
    }
}

private fun parseBulkVideos(raw: String, startNumber: Int): List<VideoLesson> {
    val baseTime = System.currentTimeMillis()
    return raw.lines().map { it.trim() }.filter { it.contains("|") }.mapIndexedNotNull { idx, line ->
        val parts = line.split("|").map { it.trim() }
        val title = parts.getOrNull(0).orEmpty()
        val url = parts.getOrNull(1).orEmpty()
        if (title.isBlank() || url.isBlank()) null
        else VideoLesson(
            id = "vid_bulk_${baseTime}_$idx",
            number = startNumber + idx,
            title = title,
            description = parts.getOrNull(3).orEmpty().ifBlank { title },
            durationText = parts.getOrNull(2).orEmpty().ifBlank { "12:00" },
            youtubeId = YouTubeUtils.extractVideoId(url) ?: url,
            watchProgress = 0f,
            isCompleted = false,
        )
    }
}

fun parseBulkExercises(raw: String): List<LessonExercise> {
    val blocks = raw.split(Regex("\\n-{3,}\\n|\\n\\s*\\n(?=Q:)")).map { it.trim() }.filter { it.isNotBlank() }
    val baseTime = System.currentTimeMillis()
    return blocks.mapIndexedNotNull { idx, block ->
        var q = ""
        var a = ""
        var b = ""
        var c = ""
        var d = ""
        var ans = 0
        var exp = ""
        for (line in block.lines()) {
            val t = line.trim()
            when {
                t.startsWith("Q:", true) -> q = t.substringAfter(":").trim()
                t.startsWith("A:", true) || t.startsWith("A)", true) -> a = t.drop(2).trim()
                t.startsWith("B:", true) || t.startsWith("B)", true) -> b = t.drop(2).trim()
                t.startsWith("C:", true) || t.startsWith("C)", true) -> c = t.drop(2).trim()
                t.startsWith("D:", true) || t.startsWith("D)", true) -> d = t.drop(2).trim()
                t.startsWith("Ans:", true) -> {
                    ans = when (t.substringAfter(":").trim().uppercase().firstOrNull()) {
                        'B' -> 1
                        'C' -> 2
                        'D' -> 3
                        else -> 0
                    }
                }
                t.startsWith("Exp:", true) -> exp = t.substringAfter(":").trim()
            }
        }
        if (q.isBlank() || a.isBlank() || b.isBlank()) null
        else {
            val opts = listOf(a, b, c.ifBlank { "Option C" }, d.ifBlank { "Option D" })
            LessonExercise(
                id = "ex_bulk_${baseTime}_$idx",
                question = q,
                options = opts,
                correctOptionIndex = ans.coerceIn(0, 3),
                answerExplanation = exp.ifBlank { "Correct answer: ${opts[ans.coerceIn(0, 3)]}" },
                isRestrictedKey = false,
            )
        }
    }
}
