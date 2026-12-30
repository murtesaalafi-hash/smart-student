package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ai.KnowledgeImportResult
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.util.PaymentImageUtils

@Composable
fun FullExamBuilderWorkspaceDialog(
    initial: ExamItem?,
    courses: List<Course>,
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
    var courseId by remember { mutableStateOf(initial?.courseId ?: "") }
    var yearText by remember { mutableStateOf(initial?.examYear?.toString() ?: "") }
    var durationText by remember { mutableStateOf((initial?.durationMinutes ?: 45).toString()) }
    var difficulty by remember { mutableStateOf(initial?.difficulty ?: ExamDifficulty.MEDIUM) }

    var questions by remember { mutableStateOf(initial?.questions ?: emptyList()) }
    var newPrompt by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanation by remember { mutableStateOf("") }
    var showBulkQuestionsDialog by remember { mutableStateOf(false) }

    val matchingCourses = remember(courses, grade) {
        courses.filter { it.grade == grade }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Scaffold(
            containerColor = palette.canvas,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "Build Exam Workspace" else "Edit Exam: ${initial.title}",
                    subtitle = "Independent workspace for Entrance (1995–2018), Model, Mid & Final Exams",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "exam_workspace_back_btn",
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
                            text = "Save Exam",
                            leadingIcon = Icons.Rounded.Save,
                            showTrailingArrow = false,
                            enabled = title.isNotBlank() && subject.isNotBlank(),
                            onClick = {
                                val finalQuestions = if (questions.isNotEmpty()) {
                                    questions
                                } else if (newPrompt.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                                    val opts = listOf(optA.trim(), optB.trim(), optC.trim().ifBlank { "Option C" }, optD.trim().ifBlank { "Option D" })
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
                                            explanation = "Core Concept covers the primary objective for ${title.trim()}.",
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
                                        courseId = courseId.ifBlank { null },
                                    ),
                                )
                            },
                            modifier = Modifier.weight(1f),
                            testTag = "exam_save_btn",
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
                    label = { Text("Subject") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("exam_editor_subject_input"),
                )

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
                            Text("G${g.number}", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp))
                        }
                    }
                }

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
                            Text(t.singleLineLabel.replace(" Exam", ""), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp))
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
                                Text(sem.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp))
                            }
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AcademicStream.availableFor(grade).forEach { st ->
                        val sel = st == stream
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentDeep else palette.glassMint,
                            border = BorderStroke(1.dp, if (sel) palette.accentBright else palette.softBorder),
                            onClick = { stream = st },
                        ) {
                            Text(st.shortLabel, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp))
                        }
                    }
                }

                // Linked Course selector (useful for Mid & Final per-course exams)
                if (matchingCourses.isNotEmpty()) {
                    Text("Link to Course (for Mid & Final Exams):", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = palette.textSecondary)
                    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        val noCourseSel = courseId.isBlank()
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (noCourseSel) palette.accentPrimary else palette.glassMint,
                            onClick = { courseId = "" },
                        ) {
                            Text("Unlinked", style = MaterialTheme.typography.labelSmall, color = if (noCourseSel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                        matchingCourses.forEach { c ->
                            val sel = courseId == c.id
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (sel) palette.accentPrimary else palette.glassMint,
                                onClick = {
                                    courseId = c.id
                                    subject = c.subject
                                    stream = c.stream
                                },
                            ) {
                                Text(c.subject, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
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
                        label = { Text("Exam Year (1995–2018)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                    )
                }

                // Quick year chips for 2017 down to 1995
                Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ENTRANCE_EXAM_YEARS.reversed().forEach { yr ->
                        val sel = yearText == yr.toString()
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            onClick = { yearText = yr.toString() },
                        ) {
                            Text(yr.toString(), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                    }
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
                            Text(d.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(vertical = 7.dp, horizontal = 8.dp))
                        }
                    }
                }

                HorizontalDivider(thickness = 2.dp, color = palette.softBorder)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Questions (${questions.size})", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                    SecondaryGreenButton(
                        text = "Bulk Add Qs",
                        leadingIcon = Icons.Rounded.PlaylistAdd,
                        onClick = { showBulkQuestionsDialog = true },
                        height = 44.dp,
                        testTag = "exam_bulk_questions_btn",
                    )
                }

                questions.forEachIndexed { idx, q ->
                    Surface(shape = RoundedCornerShape(6.dp), color = palette.glassMint, border = BorderStroke(1.dp, palette.softBorder)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Q${idx + 1}. ${q.prompt}", style = MaterialTheme.typography.bodySmall, color = palette.textPrimary, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                            IconButton(onClick = { questions = questions.filterNot { it.id == q.id } }) {
                                Icon(Icons.Rounded.DeleteOutline, "Remove question", tint = CoralRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }

                OutlinedTextField(value = newPrompt, onValueChange = { newPrompt = it }, label = { Text("New Question Prompt") }, minLines = 2, modifier = Modifier.fillMaxWidth().testTag("exam_question_prompt_input"))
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
                            Text(label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                        }
                    }
                }
                OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Answer Explanation (optional)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                SecondaryGreenButton(
                    text = "Add Question to Exam",
                    leadingIcon = Icons.Rounded.AddCircleOutline,
                    onClick = {
                        if (newPrompt.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                            val opts = listOf(optA.trim(), optB.trim(), optC.trim().ifBlank { "Option C" }, optD.trim().ifBlank { "Option D" })
                            val newQ = ExamQuestion(
                                id = "q_admin_${System.currentTimeMillis()}_${questions.size}",
                                prompt = newPrompt.trim(),
                                format = QuestionFormat.MULTIPLE_CHOICE,
                                options = opts,
                                correctOptionIndex = correctIdx.coerceIn(0, 3),
                                marks = 1,
                                explanation = explanation.trim().ifBlank { "Correct answer is ${opts[correctIdx.coerceIn(0, 3)]}." },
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
            }
        }
    }

    if (showBulkQuestionsDialog) {
        BulkCourseContentImportDialog(
            title = "Bulk Add Exam Questions",
            helperText = "Separate questions with '---'. Format:\nQ: Prompt...\nA: Option A\nB: Option B\nC: Option C\nD: Option D\nAns: A\nExp: Explanation",
            sampleText = "Q: What is Newton's First Law?\nA: F = ma\nB: Inertia law\nC: Action-Reaction\nD: Gravitation\nAns: B\nExp: An object maintains velocity unless acted upon by net force.",
            onImport = { raw ->
                val added = parseBulkExercises(raw).mapIndexed { idx, ex ->
                    ExamQuestion(
                        id = "q_bulk_${System.currentTimeMillis()}_$idx",
                        prompt = ex.question,
                        format = QuestionFormat.MULTIPLE_CHOICE,
                        options = ex.options,
                        correctOptionIndex = ex.correctOptionIndex,
                        marks = 1,
                        explanation = ex.answerExplanation,
                        topicTag = subject.trim(),
                    )
                }
                questions = questions + added
                showBulkQuestionsDialog = false
            },
            onDismiss = { showBulkQuestionsDialog = false },
        )
    }
}

@Composable
fun FullTextbookWorkspaceDialog(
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
    var stream by remember { mutableStateOf(initial?.stream ?: AcademicStream.availableFor(initial?.grade ?: GradeLevel.GRADE_12).first()) }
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
            runCatching { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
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
            if (title.isBlank()) title = resolvedName.substringBeforeLast('.').replace('_', ' ')
        }
    }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "Upload / Build Textbook Workspace" else "Edit Textbook",
                    subtitle = "Attach textbook PDF/DOC/EPUB files and spacious chapter notes",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
            bottomBar = {
                Surface(color = palette.card, border = BorderStroke(1.dp, palette.softBorder)) {
                    Row(modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(ScreenBorderMargin), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(0.6f))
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
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SecondaryGreenButton(
                    text = if (fileName.isNotBlank()) "Picked: $fileName" else "Pick PDF, Word, EPUB or TXT",
                    leadingIcon = Icons.Rounded.UploadFile,
                    onClick = {
                        runCatching {
                            documentPickerLauncher.launch(arrayOf("application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/epub+zip", "text/plain", "*/*"))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    height = 50.dp,
                    testTag = "admin_pick_textbook_file_btn",
                )
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Textbook Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            onClick = {
                                grade = g
                                val allowed = AcademicStream.availableFor(g)
                                if (stream !in allowed) stream = allowed.first()
                            },
                        ) {
                            Text("G${g.number}", color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(8.dp))
                        }
                    }
                }
                OutlinedTextField(value = downloadUrl, onValueChange = { downloadUrl = it }, label = { Text("Online PDF / Textbook URL (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = edition, onValueChange = { edition = it }, label = { Text("Edition") }, singleLine = true, modifier = Modifier.weight(1.2f))
                    OutlinedTextField(value = pageCountText, onValueChange = { if (it.all { ch -> ch.isDigit() }) pageCountText = it }, label = { Text("Pages") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.weight(0.8f))
                }
                OutlinedTextField(value = author, onValueChange = { author = it }, label = { Text("Author / Publisher") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Full Textbook Notes & Chapter Summary") }, minLines = 8, maxLines = 20, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
fun FullAiKnowledgeWorkspaceDialog(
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

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                SmartBlueCurvedHeader(
                    title = if (initial == null) "AI Knowledge Editor Workspace" else "Edit AI Knowledge",
                    subtitle = "Write full explanations & notes indexed for Basirah AI",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
            bottomBar = {
                Surface(color = palette.card, border = BorderStroke(1.dp, palette.softBorder)) {
                    Row(modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(ScreenBorderMargin), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SecondaryGreenButton("Cancel", onClick = onDismiss, modifier = Modifier.weight(0.6f))
                        PrimaryGreenButton(
                            text = "Save Knowledge",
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
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Knowledge Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = topic, onValueChange = { topic = it }, label = { Text("Topic") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    GradeLevel.entries.forEach { g ->
                        val sel = g == grade
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(6.dp),
                            color = if (sel) palette.accentPrimary else palette.glassMint,
                            onClick = { grade = g },
                        ) {
                            Text("G${g.number}", color = if (sel) PureWhite else palette.textPrimary, modifier = Modifier.padding(8.dp))
                        }
                    }
                }
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Full Explanation / Study Note Content") },
                    minLines = 10,
                    maxLines = 24,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(value = formula, onValueChange = { formula = it }, label = { Text("Formula / Worked Example") }, minLines = 3, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = keywords, onValueChange = { keywords = it }, label = { Text("Keywords (comma-separated)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = sourceType, onValueChange = { sourceType = it }, label = { Text("Source Type") }, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
fun FullKnowledgeBulkImportDialog(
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

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Scaffold(
            containerColor = palette.canvas,
            topBar = {
                SmartBlueCurvedHeader(
                    title = "Bulk AI Knowledge Importer",
                    subtitle = "Import JSON, JSONL, or multi-block knowledge notes into Basirah AI",
                    centerTitle = false,
                    onBack = onDismiss,
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()).padding(ScreenBorderMargin),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SecondaryGreenButton(text = "Load Schema Sample JSON", onClick = { rawText = sampleJson }, height = 46.dp)
                OutlinedTextField(
                    value = rawText,
                    onValueChange = { rawText = it },
                    label = { Text("Paste JSON / JSONL / Plain Text Blocks") },
                    minLines = 12,
                    maxLines = 24,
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
fun AdminPaymentRequestCard(
    req: PaymentRequestRecord,
    onReviewPaymentRequest: (requestId: String, studentUid: String, approve: Boolean) -> Unit,
    modifier: Modifier = Modifier,
    commissionPercent: Int = 10,
) {
    val palette = LocalSmartPalette.current
    val statusColor = when (req.status) {
        PaymentStatus.APPROVED -> PrimaryGreen
        PaymentStatus.PENDING -> GoldAccent
        PaymentStatus.REJECTED -> CoralRed
        PaymentStatus.NONE -> palette.textMuted
    }
    var isDecodingScreenshot by remember(req.screenshotBase64) { mutableStateOf(req.screenshotBase64.isNotBlank()) }
    val screenshotBitmap by produceState<ImageBitmap?>(initialValue = null, req.screenshotBase64) {
        if (req.screenshotBase64.isBlank()) {
            isDecodingScreenshot = false
            value = null
        } else {
            isDecodingScreenshot = true
            value = withContext(Dispatchers.Default) {
                PaymentImageUtils.decodeBase64ToImageBitmap(req.screenshotBase64)
            }
            isDecodingScreenshot = false
        }
    }
    var showFullScreenshot by remember { mutableStateOf(false) }

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 6.dp,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(req.studentName.ifBlank { "Student" }, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = palette.textPrimary)
                    val methodSummary = if (req.method == PaymentMethod.BANK_TRANSFER && req.bankName.isNotBlank()) {
                        "${req.method.label} (${req.bankName})"
                    } else {
                        req.method.label
                    }
                    Text("${req.phoneNumber} • ${req.subscriptionPackage.label} • $methodSummary • ${req.amountBirr} Birr", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                }
                Surface(shape = RoundedCornerShape(4.dp), color = statusColor.copy(alpha = 0.14f), border = BorderStroke(1.dp, statusColor.copy(alpha = 0.55f))) {
                    Text(req.status.label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = statusColor, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                }
            }

            if (req.bankName.isNotBlank()) {
                val accountNote = if (req.bankAccountNumber.isNotBlank()) " (${req.bankAccountNumber})" else ""
                Text("Bank: ${req.bankName}$accountNote", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold), color = palette.textPrimary)
            }

            if (req.transactionRef.isNotBlank()) {
                Text("Transaction Ref: ${req.transactionRef}", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold), color = palette.emeraldText)
            }

            if (req.referredByCode.isNotBlank() || req.referredByName.isNotBlank()) {
                val displayCommission = if (req.commissionBirr > 0) {
                    req.commissionBirr
                } else {
                    com.example.data.AccessPolicy.calculateCommissionBirr(req.amountBirr, commissionPercent)
                }
                val ownerLabel = req.referredByName.ifBlank { "Commission Owner" }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = GoldAccent.copy(alpha = 0.14f),
                    border = BorderStroke(1.3.dp, GoldAccent.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CardGiftcard,
                            contentDescription = "Referral commission owner",
                            tint = GoldAccent,
                            modifier = Modifier.size(18.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Referred by: $ownerLabel (${req.referredByCode.ifBlank { "CODE" }})",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = palette.textPrimary,
                            )
                            Text(
                                text = "Commission ($commissionPercent%): $displayCommission Birr",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.emeraldText,
                            )
                        }
                    }
                }
            }

            val receiptPreview = screenshotBitmap
            if (receiptPreview != null) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = palette.glassMint,
                    border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.55f)),
                    onClick = { showFullScreenshot = true },
                    modifier = Modifier.fillMaxWidth().testTag("admin_payment_screenshot_${req.id}"),
                ) {
                    Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "Receipt Screenshot${if (req.screenshotFileName.isNotBlank()) " • ${req.screenshotFileName}" else ""}",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = palette.accentPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Tap to Zoom", style = MaterialTheme.typography.labelSmall, color = palette.textSecondary)
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color.Black.copy(alpha = 0.08f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Image(
                                bitmap = receiptPreview,
                                contentDescription = "Payment receipt screenshot",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp),
                            )
                        }
                    }
                }
            } else if (req.screenshotBase64.isNotBlank() && !isDecodingScreenshot) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = palette.dangerContainer,
                    border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(Icons.Rounded.BrokenImage, contentDescription = null, tint = CoralRed, modifier = Modifier.size(18.dp))
                        Text(
                            text = "Could not decode receipt image${if (req.screenshotFileName.isNotBlank()) " (${req.screenshotFileName})" else ""}. Verify transaction reference before approving.",
                            style = MaterialTheme.typography.labelSmall,
                            color = CoralRed,
                        )
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryGreenButton(
                    text = if (req.status == PaymentStatus.APPROVED) "Approved" else "Approve Access",
                    leadingIcon = Icons.Rounded.CheckCircle,
                    showTrailingArrow = false,
                    enabled = req.status != PaymentStatus.APPROVED,
                    onClick = { onReviewPaymentRequest(req.id, req.userId, true) },
                    modifier = Modifier.weight(1f),
                    height = 48.dp,
                    testTag = "admin_approve_payment_${req.id}",
                )
                SecondaryGreenButton(
                    text = "Reject",
                    leadingIcon = Icons.Rounded.Cancel,
                    onClick = { onReviewPaymentRequest(req.id, req.userId, false) },
                    modifier = Modifier.weight(0.75f),
                    height = 48.dp,
                    testTag = "admin_reject_payment_${req.id}",
                )
            }
        }
    }

    val fullPreview = screenshotBitmap
    if (showFullScreenshot && fullPreview != null) {
        var scale by remember { mutableFloatStateOf(1f) }
        Dialog(onDismissRequest = { showFullScreenshot = false }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.94f)),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    bitmap = fullPreview,
                    contentDescription = "Full payment screenshot",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(scaleX = scale, scaleY = scale)
                        .pointerInput(Unit) {
                            detectTransformGestures { _, _, zoom, _ ->
                                scale = (scale * zoom).coerceIn(1f, 4f)
                            }
                        },
                )
                IconButton(
                    onClick = { showFullScreenshot = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(16.dp)
                        .size(48.dp),
                ) {
                    Icon(Icons.Rounded.Close, "Close preview", tint = PureWhite, modifier = Modifier.size(28.dp))
                }
            }
        }
    }
}
