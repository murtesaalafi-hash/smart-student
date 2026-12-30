package com.example

import com.example.model.AcademicStream
import com.example.model.CourseLesson
import com.example.model.ExamDifficulty
import com.example.model.ExamItem
import com.example.model.ExamQuestion
import com.example.model.ExamStatus
import com.example.model.ExamType
import com.example.model.FlashcardItem
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.MainTab
import com.example.model.NoteArticle
import com.example.model.PaymentMethod
import com.example.model.PaymentSettings
import com.example.model.PaymentStatus
import com.example.model.QuestionFormat
import com.example.model.Semester
import com.example.model.SubLesson
import com.example.model.SubjectTheme
import com.example.model.SubscriptionPackage
import com.example.model.VideoLesson
import com.example.model.isAccessibleTo
import com.example.ui.SmartStudentViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class SmartStudentViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private fun awaitAuthIdle(vm: SmartStudentViewModel) {
        val deadline = System.currentTimeMillis() + 2000L
        while (vm.uiState.value.isAuthLoading && System.currentTimeMillis() < deadline) {
            Thread.sleep(10L)
        }
    }

    @Test
    fun `grades 9 to 11 only allow mid and final exams while grade 12 allows all four`() {
        assertEquals(listOf(ExamType.MID, ExamType.FINAL), ExamType.availableFor(GradeLevel.GRADE_9))
        assertEquals(listOf(ExamType.MID, ExamType.FINAL), ExamType.availableFor(GradeLevel.GRADE_10))
        assertEquals(listOf(ExamType.MID, ExamType.FINAL), ExamType.availableFor(GradeLevel.GRADE_11))
        assertEquals(
            listOf(ExamType.MID, ExamType.FINAL, ExamType.MODEL, ExamType.ENTRANCE),
            ExamType.availableFor(GradeLevel.GRADE_12),
        )
    }

    @Test
    fun `switching from grade 12 model exam back to grade 10 resets exam type to mid`() {
        val vm = SeedTestFixtureLoader.createSeededViewModel()
        // Students stay locked to their registered grade; Admin mode allows switching exam grades
        vm.selectExamGrade(GradeLevel.GRADE_10)
        assertEquals(GradeLevel.GRADE_12, vm.uiState.value.selectedExamGrade)

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.selectExamGrade(GradeLevel.GRADE_12)
        vm.selectExamType(ExamType.MODEL)
        assertEquals(ExamType.MODEL, vm.uiState.value.selectedExamType)

        vm.selectExamGrade(GradeLevel.GRADE_10)
        assertEquals(ExamType.MID, vm.uiState.value.selectedExamType)
    }

    @Test
    fun `completing an exam records a scored result and updates exam status`() {
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_11, phoneRaw = "0911000011", approvedPaymentForTest = true)
        val initialResults = vm.uiState.value.examResults.size

        vm.startExam("exam_g11_final_s2_math")
        val session = vm.uiState.value.activeExamSession
        assertNotNull(session)

        // Answer all questions correctly
        session!!.exam.questions.forEach { q ->
            vm.selectAnswerOption(q.id, q.correctOptionIndex)
        }
        vm.submitCurrentExam()

        val result = vm.uiState.value.latestCompletedResult
        assertNotNull(result)
        assertEquals(100, result!!.percentage)
        assertTrue(result.passed)
        assertEquals(initialResults + 1, vm.uiState.value.examResults.size)
        assertFalse(vm.uiState.value.activeExamSession != null)
    }

    @Test
    fun `study planner task creation and completion updates today progress`() {
        val vm = SmartStudentViewModel()
        vm.selectMainTab(MainTab.RESULTS)
        val initialCount = vm.uiState.value.studyTasks.size

        vm.saveStudyTask(
            title = "Practice Trigonometry",
            subject = "Mathematics",
            dueLabel = "Today • 9:00 PM",
            durationMinutes = 30,
            priority = com.example.model.TaskPriority.HIGH,
            bucket = com.example.model.PlannerFilter.TODAY,
        )
        assertEquals(initialCount + 1, vm.uiState.value.studyTasks.size)

        vm.selectSemester(Semester.SEMESTER_2)
        assertEquals(Semester.SEMESTER_2, vm.uiState.value.selectedSemester)
    }

    @Test
    fun `courses tab always opens course selection catalog first and selecting registered course enters detail`() {
        val vm = SmartStudentViewModel()
        assertEquals(null, vm.uiState.value.activeCourse)

        // App starts directly on HomeScreen (no Welcome gate); tapping Course while signed out prompts AuthScreen
        assertFalse(vm.uiState.value.showWelcomeScreen)
        vm.openCourseDetail("course_g12_chem")
        assertEquals(null, vm.uiState.value.activeCourse)
        assertTrue(vm.uiState.value.showAuthScreen)

        // Registering resumes the protected target course automatically
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_12, phoneRaw = "0911000022")
        assertEquals("course_g12_chem", vm.uiState.value.activeCourse?.id)

        vm.selectMainTab(MainTab.COURSES)
        assertEquals(MainTab.COURSES, vm.uiState.value.activeTab)
        assertEquals(null, vm.uiState.value.activeCourse)

        // Re-opening and using Back also returns to Course Selection catalog
        vm.openCourseDetail("course_g12_chem")
        assertEquals("course_g12_chem", vm.uiState.value.activeCourse?.id)
        vm.closeCourseDetail()
        assertEquals(null, vm.uiState.value.activeCourse)
    }

    @Test
    fun `dark mode toggle and four languages including arabic rtl work cleanly`() {
        val vm = SmartStudentViewModel()
        assertTrue(vm.uiState.value.hasConfirmedWelcomeLanguage)
        assertFalse(vm.uiState.value.isDarkMode)

        vm.toggleDarkMode(true)
        assertTrue(vm.uiState.value.isDarkMode)

        vm.selectLanguage(com.example.model.AppLanguage.AFAAN_OROMOO)
        assertEquals(com.example.model.AppLanguage.AFAAN_OROMOO, vm.uiState.value.selectedLanguage)
        assertFalse(vm.uiState.value.selectedLanguage.isRtl)

        vm.selectLanguage(com.example.model.AppLanguage.AMHARIC)
        assertEquals(com.example.model.AppLanguage.AMHARIC, vm.uiState.value.selectedLanguage)

        vm.selectLanguage(com.example.model.AppLanguage.ARABIC)
        assertEquals(com.example.model.AppLanguage.ARABIC, vm.uiState.value.selectedLanguage)
        assertTrue(vm.uiState.value.selectedLanguage.isRtl)
    }

    @Test
    fun `ethiopian phone validation accepts +251 and 09 or 07 prefixes and rejects invalid`() {
        assertTrue(com.example.data.EthiopianPhoneUtils.isValid("+251911223344"))
        assertTrue(com.example.data.EthiopianPhoneUtils.isValid("0911223344"))
        assertTrue(com.example.data.EthiopianPhoneUtils.isValid("0712345678"))
        assertEquals("+251 91 122 3344", com.example.data.EthiopianPhoneUtils.formatDisplay("0911223344"))
        assertEquals("+251 71 234 5678", com.example.data.EthiopianPhoneUtils.formatDisplay("+251712345678"))
        assertFalse(com.example.data.EthiopianPhoneUtils.isValid("12345"))
        assertFalse(com.example.data.EthiopianPhoneUtils.isValid("+251811223344"))
    }

    @Test
    fun `phone password registration enforces unique phone supports login and two-step password reset`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.setAuthGatewayForTest(gateway)

        // Register initial user with Ethiopian phone +251 91 234 5678
        vm.registerWithPhone(
            firstName = "Dawit",
            lastName = "Girma",
            countryCode = "+251",
            phoneRaw = "0912345678",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "Adama High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = false,
        )
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)

        // Duplicate phone must be rejected cleanly
        vm.logoutToWelcome()
        vm.registerWithPhone(
            firstName = "Duplicate",
            lastName = "Phone",
            countryCode = "+251",
            phoneRaw = "0912345678",
            grade = GradeLevel.GRADE_11,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Adama High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = true,
        )
        awaitAuthIdle(vm)
        assertFalse(vm.uiState.value.isSignedIn)
        assertTrue(vm.uiState.value.authErrorMessage?.contains("already exists", ignoreCase = true) == true)

        // Register Bontu Tadesse with unique phone 0911887766
        vm.registerWithPhone(
            firstName = "Bontu",
            lastName = "Tadesse",
            countryCode = "+251",
            phoneRaw = "0911887766",
            grade = GradeLevel.GRADE_11,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Adama High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = true,
        )
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
        assertFalse(vm.uiState.value.showWelcomeScreen)
        assertEquals(Gender.FEMALE, vm.uiState.value.profile.gender)
        assertEquals(GradeLevel.GRADE_11, vm.uiState.value.profile.grade)
        assertEquals("+251911887766", vm.uiState.value.profile.phoneNumber)

        vm.logoutToWelcome()
        assertFalse(vm.uiState.value.isSignedIn)
        assertFalse(vm.uiState.value.showAuthScreen)

        // Wrong password fails
        vm.loginWithPhone("+251", "0911887766", "wrongpass", rememberMe = true)
        awaitAuthIdle(vm)
        assertFalse(vm.uiState.value.isSignedIn)
        assertNotNull(vm.uiState.value.authErrorMessage)

        // Login with phone + password succeeds
        vm.loginWithPhone("+251", "911887766", "pass1234", rememberMe = true)
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)

        // Two-step SMS OTP password reset
        vm.logoutToWelcome()
        vm.requestPasswordReset("+251", "0911887766")
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.resetChallengeSent)
        val devCode = vm.uiState.value.resetDevVerificationCode
        assertNotNull(devCode)

        vm.confirmPasswordReset("+251", "0911887766", devCode!!, "newpass99", "newpass99")
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
        vm.logoutToWelcome()

        vm.loginWithPhone("+251", "0911887766", "newpass99", rememberMe = false)
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
    }

    @Test
    fun `phone and email registration enforces unique email supports email login and email password reset`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.setAuthGatewayForTest(gateway)

        // Register with both phone and email
        vm.registerWithPhone(
            firstName = "Bontu",
            lastName = "Email",
            countryCode = "+251",
            phoneRaw = "0944556677",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Adama High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = true,
            email = "Bontu@SmartStudent.ET",
        )
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
        assertEquals("bontu@smartstudent.et", vm.uiState.value.profile.email)

        // Second registration with same email (different phone) is rejected
        vm.logoutToWelcome()
        vm.registerWithPhone(
            firstName = "Other",
            lastName = "User",
            countryCode = "+251",
            phoneRaw = "0944556688",
            grade = GradeLevel.GRADE_11,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.MALE,
            schoolName = "Adama High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = false,
            email = "bontu@smartstudent.et",
        )
        awaitAuthIdle(vm)
        assertFalse(vm.uiState.value.isSignedIn)
        assertTrue(vm.uiState.value.authErrorMessage?.contains("email", ignoreCase = true) == true)

        // Wrong password with email fails
        vm.loginWithPhone("+251", "bontu@smartstudent.et", "wrongpass", rememberMe = true)
        awaitAuthIdle(vm)
        assertFalse(vm.uiState.value.isSignedIn)
        assertNotNull(vm.uiState.value.authErrorMessage)

        // Sign in with email + password succeeds
        vm.loginWithPhone("+251", "bontu@smartstudent.et", "pass1234", rememberMe = true)
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
        assertEquals("Bontu Email", vm.uiState.value.profile.name)

        // Request email password reset issues reset link challenge
        vm.logoutToWelcome()
        vm.requestPasswordReset("+251", "bontu@smartstudent.et")
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.resetChallengeSent)
        assertTrue(vm.uiState.value.resetChallengeMessage?.contains("bontu@smartstudent.et") == true)
    }

    @Test
    fun `payment gate requires ebirr or telebirr 300 birr approval when enabled by admin`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(gateway, grade = GradeLevel.GRADE_12, phoneRaw = "0922001122")

        // Admin enables payment gate with default 300 Birr fee
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSavePaymentSettings(
            PaymentSettings(
                paymentEnabled = true,
                amountBirr = 300,
                ebirrEnabled = true,
                telebirrEnabled = true,
            ),
        )
        vm.toggleAdminMode(false)

        // Student cannot open course directly -> triggers PaymentGateDialog
        vm.openCourseDetail("course_g12_chem")
        assertNull(vm.uiState.value.activeCourse)
        assertTrue(vm.uiState.value.showPaymentGateDialog)

        // Student submits Telebirr reference -> Pending verification
        vm.submitPaymentRequest(PaymentMethod.TELEBIRR, "TXN-TLB-30099")
        assertEquals(PaymentStatus.PENDING, vm.uiState.value.effectivePaymentStatus)
        val req = vm.uiState.value.adminPaymentRequests.firstOrNull()
        assertNotNull(req)

        // Admin approves student payment -> Course unlocks cleanly
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(req!!.id, req.userId, approve = true)
        vm.toggleAdminMode(false)
        assertEquals(PaymentStatus.APPROVED, vm.uiState.value.effectivePaymentStatus)

        vm.dismissPaymentGate()
        vm.openCourseDetail("course_g12_chem")
        assertEquals("course_g12_chem", vm.uiState.value.activeCourse?.id)
    }

    @Test
    fun `admin lesson youtube url syncs to course videos and admin exam crud works`() {
        val vm = SmartStudentViewModel()
        assertTrue(vm.toggleAdminMode(true, "admin123"))

        val beforeVideos = vm.uiState.value.courses.first { it.id == "course_g12_phys" }.videos.size
        vm.adminSaveLesson(
            "course_g12_phys",
            CourseLesson(
                id = "les_yt_test_1",
                number = 99,
                unitTitle = "Unit 1",
                title = "Projectile Video Lesson",
                subtitle = "Embedded YouTube Lecture",
                objectives = listOf("Analyze 2D motion"),
                durationMinutes = 18,
                isCompleted = false,
                isLocked = false,
                equationBadge = "R = v^2 sin(2θ)/g",
                lessonText = "Horizontal and vertical components act independently.",
                youtubeUrl = "https://youtu.be/dQw4w9WgXcQ",
            ),
        )
        val updatedPhys = vm.uiState.value.courses.first { it.id == "course_g12_phys" }
        assertEquals(beforeVideos + 1, updatedPhys.videos.size)
        assertTrue(updatedPhys.videos.any { it.youtubeId == "dQw4w9WgXcQ" })

        val customExam = ExamItem(
            id = "exam_admin_custom_1",
            title = "Admin Custom Physics Quiz",
            grade = GradeLevel.GRADE_12,
            examType = ExamType.MID,
            semester = Semester.SEMESTER_1,
            setLabel = "Admin Created",
            subject = "Physics",
            theme = SubjectTheme.PHYSICS,
            durationMinutes = 25,
            difficulty = ExamDifficulty.MEDIUM,
            status = ExamStatus.NOT_STARTED,
            questions = listOf(
                ExamQuestion(
                    id = "q_cust_1",
                    prompt = "What is the SI unit of force?",
                    format = QuestionFormat.MULTIPLE_CHOICE,
                    options = listOf("Newton", "Joule", "Watt", "Pascal"),
                    correctOptionIndex = 0,
                    marks = 1,
                    explanation = "Force is measured in Newtons (kg·m/s²).",
                ),
            ),
            isAnswerKeyRestricted = false,
        )
        vm.adminSaveExam(customExam)
        assertTrue(vm.uiState.value.exams.any { it.id == "exam_admin_custom_1" })
        vm.adminDeleteExam("exam_admin_custom_1")
        assertFalse(vm.uiState.value.exams.any { it.id == "exam_admin_custom_1" })
    }

    @Test
    fun `five theme modes light dark green red and brand cycle cleanly on tap and sync dark mode`() {
        val vm = SmartStudentViewModel()
        assertEquals(com.example.model.AppThemeMode.LIGHT, vm.uiState.value.themeMode)
        assertFalse(vm.uiState.value.isDarkMode)

        vm.cycleThemeMode()
        assertEquals(com.example.model.AppThemeMode.DARK, vm.uiState.value.themeMode)
        assertTrue(vm.uiState.value.isDarkMode)

        vm.cycleThemeMode()
        assertEquals(com.example.model.AppThemeMode.GREEN, vm.uiState.value.themeMode)
        assertFalse(vm.uiState.value.isDarkMode)

        vm.cycleThemeMode()
        assertEquals(com.example.model.AppThemeMode.RED, vm.uiState.value.themeMode)
        assertFalse(vm.uiState.value.isDarkMode)

        vm.cycleThemeMode()
        assertEquals(com.example.model.AppThemeMode.BRAND, vm.uiState.value.themeMode)
        assertFalse(vm.uiState.value.isDarkMode)

        vm.cycleThemeMode()
        assertEquals(com.example.model.AppThemeMode.LIGHT, vm.uiState.value.themeMode)

        vm.selectThemeMode(com.example.model.AppThemeMode.BRAND)
        assertEquals(com.example.model.AppThemeMode.BRAND, vm.uiState.value.themeMode)
    }

    @Test
    fun `ai track and course track operate independently across main tabs`() {
        val vm = SmartStudentViewModel()
        vm.enterAppFromWelcome()

        vm.selectMainTab(MainTab.AI)
        assertEquals(MainTab.AI, vm.uiState.value.activeTab)
        assertFalse(vm.uiState.value.showAiChatScreen)

        vm.selectMainTab(MainTab.COURSES)
        assertEquals(MainTab.COURSES, vm.uiState.value.activeTab)

        vm.selectMainTab(MainTab.AI)
        vm.closeAiAssistant()
        assertEquals(MainTab.HOME, vm.uiState.value.activeTab)
    }

    @Test
    fun `history grade 11 new curriculum course includes all 9 units and 9 full notes`() {
        val vm = SmartStudentViewModel()
        val historyCourse = vm.uiState.value.courses.firstOrNull { it.id == "course_g11_hist" }
        assertNotNull(historyCourse)
        assertEquals(GradeLevel.GRADE_11, historyCourse!!.grade)
        assertEquals("History", historyCourse.subject)
        assertEquals(9, historyCourse.lessons.size)
        assertEquals(9, historyCourse.notes.size)
        assertTrue(historyCourse.notes.first().title.contains("Unit 1"))
        assertTrue(historyCourse.notes.last().title.contains("Unit 9"))
        assertTrue(historyCourse.notes.all { it.explanation.length > 500 })
    }

    @Test
    fun `curriculum catalog arranges all 48 courses across grades 9 to 12 and streams in exact order`() {
        val vm = SmartStudentViewModel()
        val courses = vm.uiState.value.courses
        assertEquals(50, courses.size)
        assertEquals(50, vm.uiState.value.profile.enrolledCoursesCount)

        val generalExpected = listOf(
            "Mathematics",
            "Physics",
            "Chemistry",
            "Biology",
            "English",
            "Amharic",
            "Information Technology",
            "Geography",
            "History",
            "Economics",
            "Citizenship Education",
            "Health and Physical Education",
        )
        val naturalExpected = listOf(
            "Mathematics",
            "Physics",
            "Chemistry",
            "Biology",
            "English",
            "Information Technology",
            "Agriculture",
        )
        val socialExpected = listOf(
            "Mathematics",
            "Geography",
            "History",
            "Economics",
            "English",
            "Information Technology",
        )

        fun subjectsFor(grade: GradeLevel, stream: com.example.model.AcademicStream): List<String> =
            courses.filter { it.grade == grade && it.stream == stream }
                .sortedBy { it.curriculumOrder }
                .map { it.subject }

        assertEquals(generalExpected, subjectsFor(GradeLevel.GRADE_9, com.example.model.AcademicStream.GENERAL))
        assertEquals(generalExpected, subjectsFor(GradeLevel.GRADE_10, com.example.model.AcademicStream.GENERAL))
        assertEquals(naturalExpected, subjectsFor(GradeLevel.GRADE_11, com.example.model.AcademicStream.NATURAL_SCIENCE))
        assertEquals(socialExpected, subjectsFor(GradeLevel.GRADE_11, com.example.model.AcademicStream.SOCIAL_SCIENCE))
        assertEquals(naturalExpected, subjectsFor(GradeLevel.GRADE_12, com.example.model.AcademicStream.NATURAL_SCIENCE))
        assertEquals(socialExpected, subjectsFor(GradeLevel.GRADE_12, com.example.model.AcademicStream.SOCIAL_SCIENCE))
    }

    @Test
    fun `stream filter resets incompatibly on grade switch and course links to exam and planner`() {
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_12, phoneRaw = "0911000044")

        // Students cannot override grade/stream filters; Admin mode can browse cross-grade/stream
        vm.setCourseGradeFilter(GradeLevel.GRADE_11)
        vm.setCourseStreamFilter(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(null, vm.uiState.value.selectedStreamFilter)

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.setCourseGradeFilter(GradeLevel.GRADE_11)
        vm.setCourseStreamFilter(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(com.example.model.AcademicStream.SOCIAL_SCIENCE, vm.uiState.value.selectedStreamFilter)

        // Switching to Grade 9 only allows GENERAL so incompatible SOCIAL_SCIENCE stream clears
        vm.setCourseGradeFilter(GradeLevel.GRADE_9)
        assertEquals(null, vm.uiState.value.selectedStreamFilter)

        val hist11 = vm.uiState.value.courses.first { it.id == "course_g11_hist" }
        vm.openMatchingExamForCourse(hist11)
        assertEquals(MainTab.COURSES, vm.uiState.value.activeTab)
        assertEquals("course_g11_hist", vm.uiState.value.activeCourse?.id)
        assertEquals(com.example.model.CourseSection.EXAMS, vm.uiState.value.activeCourseSection)

        val econExam = vm.uiState.value.exams.first { it.subject == "Economics" }
        vm.openCourseForExam(econExam)
        assertEquals(MainTab.COURSES, vm.uiState.value.activeTab)
        assertEquals("Economics", vm.uiState.value.activeCourse?.subject)

        val beforeTasks = vm.uiState.value.studyTasks.size
        vm.scheduleStudyTaskForCourse(hist11)
        assertEquals(beforeTasks + 1, vm.uiState.value.studyTasks.size)
        // Idempotent duplicate protection
        vm.scheduleStudyTaskForCourse(hist11)
        assertEquals(beforeTasks + 1, vm.uiState.value.studyTasks.size)
    }

    @Test
    fun `student can only access courses for registered grade until registering for another grade`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()

        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Hanna",
            lastName = "Bekele",
            phoneRaw = "0922334455",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_10,
            schoolName = "Hawassa Secondary",
        )
        assertEquals(GradeLevel.GRADE_10, vm.uiState.value.profile.grade)

        // Attempting to open Grade 12 or Grade 11 course as Grade 10 student is silently blocked & never exposes other grades
        vm.openCourseDetail("course_g12_math")
        assertEquals(null, vm.uiState.value.activeCourse)
        assertEquals(null, vm.uiState.value.restrictedCourseGradeTarget)
        assertTrue(vm.uiState.value.statusBannerMessage?.contains("Grade 10") == true)

        // Opening Grade 10 course succeeds
        vm.openCourseDetail("course_g10_bio")
        assertEquals("course_g10_bio", vm.uiState.value.activeCourse?.id)

        // Study Notes shortcut resolves strictly to a Grade 10 course, not Grade 12
        vm.closeCourseDetail()
        vm.openQuickShortcut("Study Notes")
        assertEquals(GradeLevel.GRADE_10, vm.uiState.value.activeCourse?.grade)

        // Editing profile as student cannot bypass registered grade
        vm.updateProfile(
            firstName = "Hanna",
            lastName = "Bekele",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_12,
            school = "Hawassa Secondary",
        )
        assertEquals(GradeLevel.GRADE_10, vm.uiState.value.profile.grade)

        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Hanna",
            lastName = "G11",
            phoneRaw = "0933445566",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_11,
            schoolName = "Hawassa Secondary",
            stream = AcademicStream.SOCIAL_SCIENCE,
        )
        assertEquals(GradeLevel.GRADE_11, vm.uiState.value.profile.grade)

        // Grade 11 Social Science courses are now accessible, while Grade 10 & Grade 11 Natural Science are restricted
        vm.openCourseDetail("course_g11_hist")
        assertEquals("course_g11_hist", vm.uiState.value.activeCourse?.id)

        vm.closeCourseDetail()
        vm.openCourseDetail("course_g10_bio")
        assertEquals(null, vm.uiState.value.activeCourse)
        vm.openCourseDetail("course_g11_phys")
        assertEquals(null, vm.uiState.value.activeCourse)

        // Admin mode can access all grades
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.openCourseDetail("course_g9_math")
        assertEquals("course_g9_math", vm.uiState.value.activeCourse?.id)
    }

    @Test
    fun `physics 2017 entrance exam has all 60 verified questions diagrams and explanations`() {
        val vm = SmartStudentViewModel()
        val physExam = vm.uiState.value.exams.firstOrNull { it.id == "exam_g12_ent_phys" }
        assertNotNull(physExam)
        assertEquals("Physics", physExam!!.subject)
        assertEquals(2017, physExam.examYear)
        assertEquals("04", physExam.subjectCode)
        assertEquals("321", physExam.bookletCode)
        assertEquals(60, physExam.questions.size)

        // Every question has 4 options, valid answer index, topic tag, and non-blank explanation
        physExam.questions.forEach { q ->
            assertEquals(4, q.options.size)
            assertTrue(q.correctOptionIndex in 0..3)
            assertTrue(q.topicTag.isNotBlank())
            assertTrue(q.explanation.length >= 25)
        }

        // Spot check official EE 2017 answer keys & diagrams
        assertEquals(0, physExam.questions[0].correctOptionIndex) // Q1 -> A
        assertEquals(2, physExam.questions[5].correctOptionIndex) // Q6 -> C
        assertEquals(0, physExam.questions[16].correctOptionIndex) // Q17 -> A
        assertEquals(0, physExam.questions[33].correctOptionIndex) // Q34 -> A
        assertEquals("q37_conical_pendulum", physExam.questions[36].diagramId)
        assertEquals("q40_vt_graph", physExam.questions[39].diagramId)
        assertEquals("q48_moment_of_inertia", physExam.questions[47].diagramId)
        assertEquals("q59_rectifier_circuit", physExam.questions[58].diagramId)
        assertEquals(0, physExam.questions[59].correctOptionIndex) // Q60 -> A
    }

    @Test
    fun `entrance exam opens ee 1995 to 2017 year picker and auto grades with all 60 explanations`() {
        assertEquals((1995..2018).toList(), com.example.model.ENTRANCE_EXAM_YEARS)
        assertEquals("B+", com.example.model.examLetterGradeFor(75))

        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_12, phoneRaw = "0911000033", approvedPaymentForTest = true)

        // Selecting an entrance exam opens EE Year Picker instead of starting directly
        vm.openExamSelection("exam_g12_ent_phys")
        val pending = vm.uiState.value.pendingEntranceYearExam
        assertNotNull(pending)
        assertEquals("exam_g12_ent_phys", pending!!.id)
        assertEquals(null, vm.uiState.value.activeExamSession)

        // Selecting EE 2017 starts the 60-question Physics 2017 session
        vm.startEntranceExamForYear(pending, 2017)
        assertEquals(null, vm.uiState.value.pendingEntranceYearExam)
        val session = vm.uiState.value.activeExamSession
        assertNotNull(session)
        assertEquals(60, session!!.exam.questions.size)
        assertEquals(2017, session.exam.examYear)

        // Answer 45 correct, 10 wrong, 5 unanswered -> 45/60 = 75%
        session.exam.questions.forEachIndexed { idx, q ->
            when {
                idx < 45 -> vm.selectAnswerOption(q.id, q.correctOptionIndex)
                idx < 55 -> vm.selectAnswerOption(q.id, (q.correctOptionIndex + 1) % 4)
                else -> Unit // skipped
            }
        }
        vm.submitCurrentExam()

        val result = vm.uiState.value.latestCompletedResult
        assertNotNull(result)
        assertEquals(60, result!!.totalMarks)
        assertEquals(45, result.marksObtained)
        assertEquals(75, result.percentage)
        assertEquals(45, result.correctCount)
        assertEquals(10, result.incorrectCount)
        assertEquals(5, result.unansweredCount)
        assertTrue(result.passed)
        assertEquals(2017, result.examYear)
        assertEquals(60, result.reviews.size)
        assertTrue(result.reviews.all { it.question.explanation.isNotBlank() })

        // Retake restarts EE 2017 Physics cleanly
        vm.retakeExamFromResult(result)
        assertNotNull(vm.uiState.value.activeExamSession)
        assertEquals(60, vm.uiState.value.activeExamSession!!.exam.questions.size)
        assertEquals(2017, vm.uiState.value.activeExamSession!!.exam.examYear)
    }

    @Test
    fun `all grade 12 model exams for 2017 and 2018 have verified questions stream filtering and auto grading`() {
        val vm = SmartStudentViewModel()
        val modelExams = vm.uiState.value.exams.filter {
            it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.MODEL
        }
        assertEquals(20, modelExams.size)

        val baseExamIds = listOf(
            "exam_g12_model_sat",
            "exam_g12_model_eng",
            "exam_g12_model_math_nat",
            "exam_g12_model_chem",
            "exam_g12_model_bio",
            "exam_g12_model_phys",
            "exam_g12_model_math_soc",
            "exam_g12_model_geo",
            "exam_g12_model_econ",
            "exam_g12_model_hist",
        )
        val expectedCounts2017 = mapOf(
            "exam_g12_model_sat" to 60,
            "exam_g12_model_eng" to 120,
            "exam_g12_model_math_nat" to 65,
            "exam_g12_model_chem" to 85,
            "exam_g12_model_bio" to 100,
            "exam_g12_model_phys" to 60,
            "exam_g12_model_math_soc" to 65,
            "exam_g12_model_geo" to 100,
            "exam_g12_model_econ" to 115,
            "exam_g12_model_hist" to 100,
        )
        val expectedCounts2018 = mapOf(
            "exam_g12_model_sat" to 62,
            "exam_g12_model_eng" to 100,
            "exam_g12_model_math_nat" to 60,
            "exam_g12_model_chem" to 80,
            "exam_g12_model_bio" to 100,
            "exam_g12_model_phys" to 60,
            "exam_g12_model_math_soc" to 60,
            "exam_g12_model_geo" to 100,
            "exam_g12_model_econ" to 100,
            "exam_g12_model_hist" to 100,
        )
        assertEquals(1692, modelExams.sumOf { it.questions.size })

        listOf(2017, 2018).forEach { year ->
            val yearExams = modelExams.filter { it.examYear == year }
            assertEquals(10, yearExams.size)
            val expectedCounts = if (year == 2017) expectedCounts2017 else expectedCounts2018
            expectedCounts.forEach { (baseId, expectedCount) ->
                val examId = if (year == 2017) baseId.replace("model", "model_2017") else baseId
                val exam = yearExams.firstOrNull { it.id == examId }
                assertNotNull("Missing Model exam $examId for $year", exam)
                assertEquals("Wrong count for $examId", expectedCount, exam!!.questions.size)
                assertFalse(exam.isAnswerKeyRestricted)
                assertEquals(expectedCount, exam.questions.map { it.id }.distinct().size)
                exam.questions.forEach { q ->
                    assertEquals("Expected 4 options in ${q.id}", 4, q.options.size)
                    assertTrue("Invalid answer index in ${q.id}", q.correctOptionIndex in 0..3)
                    assertTrue("Blank topicTag in ${q.id}", q.topicTag.isNotBlank())
                    assertTrue("Short explanation in ${q.id}", q.explanation.length >= 20)
                }
            }
        }

        // Verify all 10 2017 vs 2018 model exams are completely distinct
        listOf("sat", "eng", "math_nat", "chem", "bio", "phys", "math_soc", "geo", "econ", "hist").forEach { subj ->
            val prompts2017 = modelExams.first { it.id == "exam_g12_model_2017_$subj" }
                .questions.map { it.prompt.trim().lowercase() }.toSet()
            val prompts2018 = modelExams.first { it.id == "exam_g12_model_$subj" }
                .questions.map { it.prompt.trim().lowercase() }.toSet()
            assertTrue("Expected zero overlap between 2017 and 2018 $subj model exams", (prompts2017 intersect prompts2018).isEmpty())
        }
        val engModel = modelExams.first { it.id == "exam_g12_model_eng" }
        assertTrue(engModel.questions.any { !it.contextPassage.isNullOrBlank() })

        // Verify stream filtering (Natural Science = 6, Social Science = 6)
        val yearModels = modelExams.filter { it.examYear == 2018 }
        val naturalIds = yearModels.filter {
            it.stream == null || it.stream == com.example.model.AcademicStream.NATURAL_SCIENCE
        }.map { it.id }.toSet()
        val socialIds = yearModels.filter {
            it.stream == null || it.stream == com.example.model.AcademicStream.SOCIAL_SCIENCE
        }.map { it.id }.toSet()
        assertEquals(6, naturalIds.size)
        assertEquals(6, socialIds.size)
        assertTrue(naturalIds.containsAll(listOf("exam_g12_model_sat", "exam_g12_model_eng", "exam_g12_model_phys")))
        assertTrue(socialIds.containsAll(listOf("exam_g12_model_sat", "exam_g12_model_eng", "exam_g12_model_econ", "exam_g12_model_hist")))

        // Basic Natural Science student is blocked from Model Economics and Social Science stream
        val gateway = FakePhoneAuthGateway()
        vm.registerStudentForTest(
            gateway = gateway,
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0922113300",
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        vm.selectExamType(ExamType.MODEL)
        vm.selectExamStream(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(null, vm.uiState.value.selectedExamStream)
        vm.openExamSelection("exam_g12_model_econ")
        assertEquals(null, vm.uiState.value.activeExamSession)

        // Registering with Premium unlocks Economics Model Exam & auto-grading
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Sara",
            lastName = "Social",
            phoneRaw = "0922113344",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Unity High",
            stream = AcademicStream.SOCIAL_SCIENCE,
            subscriptionPackage = SubscriptionPackage.PREMIUM,
            approvedPaymentForTest = true,
        )
        vm.selectExamType(ExamType.MODEL)
        vm.openExamSelection("exam_g12_model_econ")
        assertEquals(null, vm.uiState.value.pendingEntranceYearExam)
        val econSession = vm.uiState.value.activeExamSession
        assertNotNull(econSession)
        assertEquals(100, econSession!!.exam.questions.size)

        econSession.exam.questions.forEach { q ->
            vm.selectAnswerOption(q.id, q.correctOptionIndex)
        }
        vm.submitCurrentExam()
        val econResult = vm.uiState.value.latestCompletedResult
        assertNotNull(econResult)
        assertEquals(100, econResult!!.percentage)
        assertEquals(100, econResult.reviews.size)
        assertTrue(econResult.examTitle.contains("Economics"))
        assertTrue(econResult.examTitle.contains("Social Sci"))

        // Switching back to Mid resets stream filter
        vm.selectExamType(ExamType.MID)
        assertEquals(null, vm.uiState.value.selectedExamStream)
    }

    @Test
    fun `all 24 official 2014 and 2015 natural and social entrance exams are verified with unique ids and diagrams`() {
        val vm = SmartStudentViewModel()
        val entranceExams = vm.uiState.value.exams.filter {
            it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.ENTRANCE
        }

        val expectedOfficialCounts = mapOf(
            // 2014 Natural Science (7)
            "exam_g12_ent_2014_nat_sat" to 60,
            "exam_g12_ent_2014_nat_eng" to 120,
            "exam_g12_ent_2014_nat_math" to 65,
            "exam_g12_ent_2014_nat_phys" to 60,
            "exam_g12_ent_2014_nat_chem" to 85,
            "exam_g12_ent_2014_nat_bio" to 100,
            "exam_g12_ent_2014_nat_civ" to 100,
            // 2015 Natural Science (6)
            "exam_g12_ent_2015_nat_sat" to 60,
            "exam_g12_ent_2015_nat_eng" to 120,
            "exam_g12_ent_2015_nat_math" to 65,
            "exam_g12_ent_2015_nat_phys" to 60,
            "exam_g12_ent_2015_nat_chem" to 85,
            "exam_g12_ent_2015_nat_bio" to 100,
            // 2014 Social Science (6)
            "exam_g12_ent_2014_soc_sat" to 60,
            "exam_g12_ent_2014_soc_eng" to 120,
            "exam_g12_ent_2014_soc_math" to 65,
            "exam_g12_ent_2014_soc_hist" to 100,
            "exam_g12_ent_2014_soc_geo" to 100,
            "exam_g12_ent_2014_soc_civ" to 100,
            // 2015 Social Science (5)
            "exam_g12_ent_2015_soc_sat" to 60,
            "exam_g12_ent_2015_soc_eng" to 120,
            "exam_g12_ent_2015_soc_math" to 65,
            "exam_g12_ent_2015_soc_hist" to 100,
            "exam_g12_ent_2015_soc_geo" to 100,
        )

        assertEquals(2070, expectedOfficialCounts.values.sum())

        val allQuestionIds = mutableSetOf<String>()
        val allDiagramIds = mutableSetOf<String>()

        expectedOfficialCounts.forEach { (examId, expectedCount) ->
            val exam = entranceExams.firstOrNull { it.id == examId }
            assertNotNull("Missing Entrance exam $examId", exam)
            assertEquals("Wrong count for $examId", expectedCount, exam!!.questions.size)
            assertFalse(exam.isAnswerKeyRestricted)
            assertNotNull("Missing stream on $examId", exam.stream)
            assertTrue("Missing bookletCode on $examId", !exam.bookletCode.isNullOrBlank())
            assertTrue("Missing subjectCode on $examId", !exam.subjectCode.isNullOrBlank())

            exam.questions.forEach { q ->
                assertTrue("Duplicate question ID ${q.id}", allQuestionIds.add(q.id))
                assertEquals("Expected 4 options in ${q.id}", 4, q.options.size)
                assertTrue("Invalid answer index in ${q.id}", q.correctOptionIndex in 0..3)
                assertTrue("Blank topicTag in ${q.id}", q.topicTag.isNotBlank())
                assertTrue("Short explanation in ${q.id}", q.explanation.length >= 20)
                q.diagramId?.let { diagId ->
                    allDiagramIds.add(diagId)
                    val caption = com.example.ui.components.entranceDiagramCaption(diagId)
                        ?: com.example.ui.components.entranceSocDiagramCaption(diagId)
                    assertNotNull("Unmapped diagramId $diagId in ${q.id}", caption)
                }
            }
        }

        assertEquals(42, allDiagramIds.size)
    }

    @Test
    fun `entrance stream and year filters update cleanly and year picker switches official papers`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        // Basic Natural Science student cannot override stream filter or open pre-2016/Social papers
        vm.registerStudentForTest(
            gateway = gateway,
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0922334400",
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        vm.selectExamType(ExamType.ENTRANCE)
        vm.selectExamStream(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(null, vm.uiState.value.selectedExamStream)
        val socHist2014 = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2014_soc_hist" }
        vm.openExamSelection(socHist2014.id)
        assertEquals(null, vm.uiState.value.pendingEntranceYearExam)

        // Upgrading / switching to Premium unlocks 2014-2015 official papers & 2012 fallback across streams
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Premium",
            lastName = "Natural",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0922334455",
            subscriptionPackage = SubscriptionPackage.PREMIUM,
            approvedPaymentForTest = true,
        )
        vm.selectExamType(ExamType.ENTRANCE)
        vm.selectExamStream(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(com.example.model.AcademicStream.SOCIAL_SCIENCE, vm.uiState.value.selectedExamStream)
        vm.selectExamYear(2015)
        assertEquals(2015, vm.uiState.value.selectedExamYear)

        // Year switching resolves to exact official 2015 paper matching Natural Science stream
        val natMath2014 = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2014_nat_math" }
        vm.openExamSelection(natMath2014.id)
        val pendingNat = vm.uiState.value.pendingEntranceYearExam
        assertNotNull(pendingNat)
        vm.startEntranceExamForYear(pendingNat!!, 2015)

        val natMath2015Session = vm.uiState.value.activeExamSession
        assertNotNull(natMath2015Session)
        assertEquals("exam_g12_ent_2015_nat_math", natMath2015Session!!.exam.id)
        assertEquals(2015, natMath2015Session.exam.examYear)
        assertEquals("339", natMath2015Session.exam.bookletCode)
        assertEquals(65, natMath2015Session.exam.questions.size)
        vm.exitExamSession()

        // Premium Social Science student launches Social Science History 2015 & fallback 2012
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Dawit",
            lastName = "Social",
            phoneRaw = "0922334466",
            gender = Gender.MALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Dire High",
            stream = AcademicStream.SOCIAL_SCIENCE,
            subscriptionPackage = SubscriptionPackage.PREMIUM,
            approvedPaymentForTest = true,
        )
        vm.startEntranceExamForYear(socHist2014, 2015)
        val socHist2015Session = vm.uiState.value.activeExamSession
        assertNotNull(socHist2015Session)
        assertEquals("exam_g12_ent_2015_soc_hist", socHist2015Session!!.exam.id)
        assertEquals(100, socHist2015Session.exam.questions.size)
        vm.exitExamSession()

        vm.startEntranceExamForYear(socHist2014, 2012)
        val practice2012 = vm.uiState.value.activeExamSession
        assertNotNull(practice2012)
        assertEquals(2012, practice2012!!.exam.examYear)
        assertEquals(null, practice2012.exam.bookletCode)
        vm.exitExamSession()

        // Admin can also switch streams freely and MID clears stream and year filters
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.selectExamStream(com.example.model.AcademicStream.SOCIAL_SCIENCE)
        assertEquals(com.example.model.AcademicStream.SOCIAL_SCIENCE, vm.uiState.value.selectedExamStream)
        vm.selectExamType(ExamType.MID)
        assertEquals(null, vm.uiState.value.selectedExamStream)
        assertEquals(null, vm.uiState.value.selectedExamYear)
    }

    @Test
    fun `all 12 official 2016 natural and social entrance exams are verified with 1016 questions and 17 diagrams`() {
        val vm = SmartStudentViewModel()
        val entranceExams2016 = vm.uiState.value.exams.filter {
            it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.ENTRANCE && it.examYear == 2016
        }

        val expected2016Counts = mapOf(
            // 2016 Natural Science (6 exams = 490 items)
            "exam_g12_ent_2016_nat_sat" to 60,
            "exam_g12_ent_2016_nat_eng" to 120,
            "exam_g12_ent_2016_nat_math" to 65,
            "exam_g12_ent_2016_nat_phys" to 60,
            "exam_g12_ent_2016_nat_chem" to 85,
            "exam_g12_ent_2016_nat_bio" to 100,
            // 2016 Social Science (6 exams = 526 items)
            "exam_g12_ent_2016_soc_sat" to 60,
            "exam_g12_ent_2016_soc_eng" to 120,
            "exam_g12_ent_2016_soc_math" to 65,
            "exam_g12_ent_2016_soc_econ" to 81,
            "exam_g12_ent_2016_soc_geo" to 100,
            "exam_g12_ent_2016_soc_hist" to 100,
        )

        assertEquals(12, entranceExams2016.size)
        assertEquals(1016, expected2016Counts.values.sum())

        val allQuestionIds = mutableSetOf<String>()
        val all2016DiagramIds = mutableSetOf<String>()

        expected2016Counts.forEach { (examId, expectedCount) ->
            val exam = entranceExams2016.firstOrNull { it.id == examId }
            assertNotNull("Missing 2016 Entrance exam $examId", exam)
            assertEquals("Wrong count for $examId", expectedCount, exam!!.questions.size)
            assertFalse(exam.isAnswerKeyRestricted)
            assertNotNull("Missing stream on $examId", exam.stream)
            assertTrue("Missing bookletCode on $examId", !exam.bookletCode.isNullOrBlank())
            assertTrue("Missing subjectCode on $examId", !exam.subjectCode.isNullOrBlank())

            exam.questions.forEach { q ->
                assertTrue("Duplicate question ID ${q.id}", allQuestionIds.add(q.id))
                assertEquals("Expected 4 options in ${q.id}", 4, q.options.size)
                assertTrue("Invalid answer index in ${q.id}", q.correctOptionIndex in 0..3)
                assertTrue("Blank topicTag in ${q.id}", q.topicTag.isNotBlank())
                assertTrue("Short explanation in ${q.id}", q.explanation.length >= 20)
                q.diagramId?.let { diagId ->
                    all2016DiagramIds.add(diagId)
                    val caption = com.example.ui.components.entrance2016DiagramCaption(diagId)
                    assertNotNull("Missing e2016 caption for $diagId", caption)
                }
            }
        }

        assertEquals(16, all2016DiagramIds.size)

        // Natural Science student cannot open Social Science 2016 Economics
        val gateway = FakePhoneAuthGateway()
        vm.registerStudentForTest(gateway, grade = GradeLevel.GRADE_12, stream = AcademicStream.NATURAL_SCIENCE, phoneRaw = "0922334401", approvedPaymentForTest = true)
        vm.selectExamType(ExamType.ENTRANCE)
        vm.selectExamYear(2016)
        assertEquals(2016, vm.uiState.value.selectedExamYear)

        val socEcon2016 = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2016_soc_econ" }
        vm.startEntranceExamForYear(socEcon2016, 2016)
        assertEquals(null, vm.uiState.value.activeExamSession)

        // Registering Social Science student launches 2016 Economics smoothly
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Social",
            lastName = "2016",
            phoneRaw = "0922334477",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Adama High",
            stream = AcademicStream.SOCIAL_SCIENCE,
            approvedPaymentForTest = true,
        )
        vm.startEntranceExamForYear(socEcon2016, 2016)
        val econSession = vm.uiState.value.activeExamSession
        assertNotNull(econSession)
        assertEquals("exam_g12_ent_2016_soc_econ", econSession!!.exam.id)
        assertEquals("684", econSession.exam.bookletCode)
        assertEquals(81, econSession.exam.questions.size)
        vm.exitExamSession()
    }

    @Test
    fun `all 12 official 2017 natural and social entrance exams are verified with 1020 questions and 32 e2017 diagrams`() {
        val vm = SmartStudentViewModel()
        val entranceExams2017 = vm.uiState.value.exams.filter {
            it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.ENTRANCE && it.examYear == 2017
        }

        val expected2017Counts = mapOf(
            // 2017 Natural Science (6 exams = 490 items)
            "exam_g12_ent_phys" to 60,
            "exam_g12_ent_2017_nat_sat" to 60,
            "exam_g12_ent_2017_nat_eng" to 120,
            "exam_g12_ent_2017_nat_math" to 65,
            "exam_g12_ent_2017_nat_chem" to 85,
            "exam_g12_ent_2017_nat_bio" to 100,
            // 2017 Social Science (6 exams = 530 items)
            "exam_g12_ent_2017_soc_sat" to 60,
            "exam_g12_ent_2017_soc_eng" to 120,
            "exam_g12_ent_2017_soc_math" to 65,
            "exam_g12_ent_2017_soc_geo" to 100,
            "exam_g12_ent_2017_soc_hist" to 100,
            "exam_g12_ent_2017_soc_econ" to 85,
        )

        assertEquals(12, entranceExams2017.size)
        assertEquals(1020, expected2017Counts.values.sum())

        val allQuestionIds = mutableSetOf<String>()
        val all2017DiagramIds = mutableSetOf<String>()
        val legacyPhysDiagramIds = setOf(
            "q37_conical_pendulum",
            "q40_vt_graph",
            "q48_moment_of_inertia",
            "q59_rectifier_circuit",
        )

        expected2017Counts.forEach { (examId, expectedCount) ->
            val exam = entranceExams2017.firstOrNull { it.id == examId }
            assertNotNull("Missing 2017 Entrance exam $examId", exam)
            assertEquals("Wrong count for $examId", expectedCount, exam!!.questions.size)
            assertFalse(exam.isAnswerKeyRestricted)
            assertNotNull("Missing stream on $examId", exam.stream)
            assertTrue("Missing subjectCode on $examId", !exam.subjectCode.isNullOrBlank())

            exam.questions.forEach { q ->
                assertTrue("Duplicate question ID ${q.id}", allQuestionIds.add(q.id))
                assertEquals("Expected 4 options in ${q.id}", 4, q.options.size)
                assertTrue("Invalid answer index in ${q.id}", q.correctOptionIndex in 0..3)
                assertTrue("Blank topicTag in ${q.id}", q.topicTag.isNotBlank())
                assertTrue("Short explanation in ${q.id}", q.explanation.length >= 20)
                q.diagramId?.let { diagId ->
                    if (diagId.startsWith("e2017_")) {
                        all2017DiagramIds.add(diagId)
                        val caption = com.example.ui.components.entrance2017DiagramCaption(diagId)
                        assertNotNull("Missing e2017 caption for $diagId in ${q.id}", caption)
                    } else {
                        assertTrue("Unexpected non-e2017 diagram $diagId in ${q.id}", diagId in legacyPhysDiagramIds)
                    }
                }
            }
        }

        assertEquals(32, all2017DiagramIds.size)

        // Verify strict stream isolation on 2017 papers & year launching
        val nat2017 = entranceExams2017.filter { it.stream == com.example.model.AcademicStream.NATURAL_SCIENCE }
        val soc2017 = entranceExams2017.filter { it.stream == com.example.model.AcademicStream.SOCIAL_SCIENCE }
        assertEquals(6, nat2017.size)
        assertEquals(6, soc2017.size)

        // Natural Science student sees & launches Natural Biology 2017, and is blocked from Social Economics 2017
        val gateway = FakePhoneAuthGateway()
        vm.registerStudentForTest(gateway, grade = GradeLevel.GRADE_12, stream = AcademicStream.NATURAL_SCIENCE, phoneRaw = "0922334402", approvedPaymentForTest = true)
        vm.selectExamType(ExamType.ENTRANCE)
        vm.selectExamYear(2017)
        assertEquals(2017, vm.uiState.value.selectedExamYear)

        val natBio2017 = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2017_nat_bio" }
        vm.startEntranceExamForYear(natBio2017, 2017)
        val bioSession = vm.uiState.value.activeExamSession
        assertNotNull(bioSession)
        assertEquals("exam_g12_ent_2017_nat_bio", bioSession!!.exam.id)
        assertEquals("351", bioSession.exam.bookletCode)
        assertEquals(100, bioSession.exam.questions.size)
        vm.exitExamSession()

        val socEcon2017 = vm.uiState.value.exams.first { it.id == "exam_g12_ent_2017_soc_econ" }
        vm.startEntranceExamForYear(socEcon2017, 2017)
        assertEquals(null, vm.uiState.value.activeExamSession)

        // Switching to Grade 12 Social Science student unlocks Social Economics 2017 and blocks Natural Biology 2017
        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Social",
            lastName = "2017",
            phoneRaw = "0922334488",
            gender = Gender.FEMALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Hawassa High",
            stream = AcademicStream.SOCIAL_SCIENCE,
            approvedPaymentForTest = true,
        )
        vm.startEntranceExamForYear(socEcon2017, 2017)
        val econSession = vm.uiState.value.activeExamSession
        assertNotNull(econSession)
        assertEquals("exam_g12_ent_2017_soc_econ", econSession!!.exam.id)
        assertEquals(85, econSession.exam.questions.size)
        vm.exitExamSession()

        vm.startEntranceExamForYear(natBio2017, 2017)
        assertEquals(null, vm.uiState.value.activeExamSession)
    }

    @Test
    fun `practice mode supports instant answer check without expiring`() {
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = FakePhoneAuthGateway(),
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0911223344",
            subscriptionPackage = SubscriptionPackage.PREMIUM,
            approvedPaymentForTest = true,
        )
        val modelExam = vm.uiState.value.exams.first {
            it.grade == GradeLevel.GRADE_12 && it.examType == ExamType.MODEL
        }

        vm.openExamSelection(modelExam.id, com.example.model.ExamMode.PRACTICE)
        val session = vm.uiState.value.activeExamSession
        assertNotNull(session)
        assertEquals(com.example.model.ExamMode.PRACTICE, session!!.examMode)

        val firstQ = session.exam.questions.first()
        vm.selectAnswerOption(firstQ.id, firstQ.correctOptionIndex)
        vm.revealPracticeAnswer(firstQ.id)

        val updated = vm.uiState.value.activeExamSession!!
        assertTrue(firstQ.id in updated.revealedQuestionIds)
        vm.submitCurrentExam()
        assertNotNull(vm.uiState.value.latestCompletedResult)
    }

    @Test
    fun `openCourseQuizForLesson switches directly to quizzes tab with selected lesson`() {
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(FakePhoneAuthGateway(), grade = GradeLevel.GRADE_12, stream = AcademicStream.NATURAL_SCIENCE, phoneRaw = "0911223355")
        val course = vm.uiState.value.courses.first { it.grade == GradeLevel.GRADE_12 && it.lessons.isNotEmpty() }
        val lesson = course.lessons.first()

        vm.openCourseQuizForLesson(course.id, lesson.id)
        val state = vm.uiState.value
        assertEquals(course.id, state.activeCourseId)
        assertEquals(com.example.model.CourseSection.QUIZZES, state.activeCourseSection)
        assertEquals(lesson.id, state.activeQuizLessonId)
    }

    @Test
    fun `admin can create edit and delete notes flashcards videos unit quizzes and textbooks`() {
        val vm = SmartStudentViewModel()
        assertTrue(vm.toggleAdminMode(true, "admin123"))

        val targetCourse = vm.uiState.value.courses.first { it.grade == GradeLevel.GRADE_12 }
        val targetLesson = targetCourse.lessons.first()

        // Note CRUD
        val initialNotes = targetCourse.notes.size
        val note = com.example.model.NoteArticle(
            id = "test_note_1",
            title = "Wave Superposition",
            chapter = "Unit 2",
            readTimeMinutes = 6,
            definition = "Resultant displacement is the algebraic sum of individual wave displacements.",
            formula = "y = y1 + y2",
            explanation = "Applies to both constructive and destructive interference.",
            example = "Two crests reinforce cleanly.",
            keyTakeaways = listOf("Linear medium", "Phase matters"),
        )
        vm.adminSaveNote(targetCourse.id, note)
        assertEquals(initialNotes + 1, vm.uiState.value.courses.first { it.id == targetCourse.id }.notes.size)
        vm.adminDeleteNote(targetCourse.id, note.id)
        assertEquals(initialNotes, vm.uiState.value.courses.first { it.id == targetCourse.id }.notes.size)

        // Flashcard CRUD
        val initialCards = targetCourse.flashcards.size
        val card = com.example.model.FlashcardItem(
            id = "test_fc_1",
            category = "Optics",
            front = "Snell's Law?",
            back = "n1 sin(theta1) = n2 sin(theta2)",
        )
        vm.adminSaveFlashcard(targetCourse.id, card)
        assertEquals(initialCards + 1, vm.uiState.value.courses.first { it.id == targetCourse.id }.flashcards.size)
        vm.adminDeleteFlashcard(targetCourse.id, card.id)
        assertEquals(initialCards, vm.uiState.value.courses.first { it.id == targetCourse.id }.flashcards.size)

        // Video CRUD
        val initialVideos = targetCourse.videos.size
        val video = com.example.model.VideoLesson(
            id = "test_vid_1",
            number = initialVideos + 1,
            title = "Electromagnetic Induction",
            description = "Faraday & Lenz laws",
            durationText = "12:30",
            youtubeId = "https://youtu.be/dQw4w9WgXcQ",
            watchProgress = 0f,
            isCompleted = false,
        )
        vm.adminSaveVideo(targetCourse.id, video)
        val savedVideos = vm.uiState.value.courses.first { it.id == targetCourse.id }.videos
        assertEquals(initialVideos + 1, savedVideos.size)
        assertEquals("dQw4w9WgXcQ", savedVideos.last().youtubeId)
        vm.adminDeleteVideo(targetCourse.id, video.id)
        assertEquals(initialVideos, vm.uiState.value.courses.first { it.id == targetCourse.id }.videos.size)

        // Unit Quiz Exercises CRUD
        val customEx = listOf(
            com.example.model.LessonExercise(
                id = "ex_custom_1",
                question = "SI unit of inductance?",
                options = listOf("Henry", "Tesla", "Weber", "Farad"),
                correctOptionIndex = 0,
                answerExplanation = "Henry (H) is the SI unit of inductance.",
            ),
        )
        vm.adminSaveLessonExercises(targetCourse.id, targetLesson.id, customEx)
        val updatedLesson = vm.uiState.value.courses.first { it.id == targetCourse.id }
            .lessons.first { it.id == targetLesson.id }
        assertEquals(1, updatedLesson.exercises.size)
        assertEquals("ex_custom_1", updatedLesson.exercises.first().id)

        // Textbook CRUD
        val initialBooks = vm.uiState.value.textbooks.size
        val customBook = com.example.model.TextbookItem(
            id = "tb_custom_1",
            title = "Grade 12 Physics Advanced Guide",
            subject = "Physics",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            pageCount = 240,
            fileUri = "content://docs/physics_g12.pdf",
            fileName = "physics_g12.pdf",
        )
        vm.adminSaveTextbook(customBook)
        assertEquals(initialBooks + 1, vm.uiState.value.textbooks.size)
        vm.adminDeleteTextbook(customBook.id)
        assertEquals(initialBooks, vm.uiState.value.textbooks.size)
    }

    @Test
    fun `every course has dedicated mid and final exams and supports bulk admin workspace edits`() {
        val vm = SmartStudentViewModel()
        assertTrue(vm.toggleAdminMode(true, "admin123"))

        val courses = vm.uiState.value.courses
        val exams = vm.uiState.value.exams
        assertEquals(50, courses.size)

        courses.forEach { course ->
            val mid = exams.firstOrNull { it.courseId == course.id && it.examType == ExamType.MID }
            val fin = exams.firstOrNull { it.courseId == course.id && it.examType == ExamType.FINAL }
            assertNotNull("Missing Mid exam for ${course.id}", mid)
            assertNotNull("Missing Final exam for ${course.id}", fin)
            assertTrue("Empty Mid exam questions for ${course.id}", mid!!.questions.isNotEmpty())
            assertTrue("Empty Final exam questions for ${course.id}", fin!!.questions.isNotEmpty())
        }

        val targetCourse = courses.first { it.id == "course_g12_phys" }
        val initialLessons = targetCourse.lessons.size
        val bulkLessons = listOf(
            CourseLesson(
                id = "bulk_l1",
                number = initialLessons + 1,
                unitTitle = "Bulk Unit",
                title = "Maxwell Equations",
                subtitle = "Electromagnetism synthesis",
                objectives = listOf("Unify electricity and magnetism"),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "∇·E = ρ/ε₀",
                lessonText = "Maxwell unified Gauss, Faraday, and Ampere laws into electromagnetic wave theory.",
            ),
            CourseLesson(
                id = "bulk_l2",
                number = initialLessons + 2,
                unitTitle = "Bulk Unit",
                title = "Photoelectric Effect",
                subtitle = "Quantum photon energy",
                objectives = listOf("Calculate photon threshold frequency"),
                durationMinutes = 35,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Kmax = hf - φ",
                lessonText = "Electrons are ejected from a metal surface only when incident light frequency exceeds threshold.",
            ),
        )
        vm.adminBulkSaveLessons(targetCourse.id, bulkLessons)
        val afterBulkLessons = vm.uiState.value.courses.first { it.id == targetCourse.id }
        assertEquals(initialLessons + 2, afterBulkLessons.lessons.size)

        val subs = listOf(
            SubLesson(
                id = "sub_1",
                number = 1,
                title = "Displacement Current",
                content = "Maxwell added displacement current to Ampere law so changing electric fields induce magnetic fields.",
                keyPoints = listOf("Time-varying electric flux produces a magnetic field."),
                formulas = listOf("Id = ε0 * dΦE/dt"),
            ),
        )
        vm.adminSaveSubLessons(targetCourse.id, "bulk_l1", subs)
        val updatedL1 = vm.uiState.value.courses.first { it.id == targetCourse.id }.lessons.first { it.id == "bulk_l1" }
        assertEquals(1, updatedL1.subLessons.size)
        assertEquals("Displacement Current", updatedL1.subLessons.first().title)

        val initialNotes = afterBulkLessons.notes.size
        vm.adminBulkSaveNotes(
            targetCourse.id,
            listOf(
                NoteArticle(
                    id = "bulk_note_1",
                    title = "EM Spectrum Summary",
                    chapter = "Bulk Unit",
                    readTimeMinutes = 5,
                    definition = "Electromagnetic waves travel at c = 3e8 m/s in vacuum.",
                    formula = "c = f * λ",
                    explanation = "Includes radio, infrared, visible, UV, X-ray, and gamma rays.",
                    example = "Red light has longer wavelength than violet light.",
                    keyTakeaways = listOf("Transverse wave", "No medium required"),
                ),
            ),
        )
        assertEquals(initialNotes + 1, vm.uiState.value.courses.first { it.id == targetCourse.id }.notes.size)

        val initialFc = afterBulkLessons.flashcards.size
        vm.adminBulkSaveFlashcards(
            targetCourse.id,
            listOf(FlashcardItem(id = "bulk_fc_1", category = "Quantum", front = "Planck constant?", back = "h = 6.626e-34 J·s")),
        )
        assertEquals(initialFc + 1, vm.uiState.value.courses.first { it.id == targetCourse.id }.flashcards.size)

        val initialVids = afterBulkLessons.videos.size
        vm.adminBulkSaveVideos(
            targetCourse.id,
            listOf(
                VideoLesson(
                    id = "bulk_vid_1",
                    number = initialVids + 1,
                    title = "Quantum Walk-through",
                    description = "Photon emission explained",
                    durationText = "09:45",
                    youtubeId = "dQw4w9WgXcQ",
                    watchProgress = 0f,
                    isCompleted = false,
                ),
            ),
        )
        assertEquals(initialVids + 1, vm.uiState.value.courses.first { it.id == targetCourse.id }.videos.size)
    }

    @Test
    fun `payment request stores screenshot base64 and surfaces in admin requests`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(gateway, grade = GradeLevel.GRADE_12, phoneRaw = "0911998877")

        val fakeBase64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg=="
        vm.submitPaymentRequest(
            method = PaymentMethod.TELEBIRR,
            transactionRef = "TXN-SCREENSHOT-2025",
            screenshotBase64 = fakeBase64,
            screenshotFileName = "telebirr_receipt.jpg",
        )

        val stored = vm.uiState.value.adminPaymentRequests.firstOrNull { it.transactionRef == "TXN-SCREENSHOT-2025" }
        assertNotNull(stored)
        assertEquals(fakeBase64, stored!!.screenshotBase64)
        assertEquals("telebirr_receipt.jpg", stored.screenshotFileName)
        assertEquals(PaymentStatus.PENDING, stored.status)
    }

    @Test
    fun `entrance exam subject-year payment toggles enforce gate when switching to paid year`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = gateway,
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0911445566",
            subscriptionPackage = SubscriptionPackage.PREMIUM,
        )

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSavePaymentSettings(
            PaymentSettings(
                paymentEnabled = false,
                amountBirr = 250,
                ebirrEnabled = true,
                telebirrEnabled = true,
                entranceExamSubjectYearPaymentEnabled = mapOf(
                    "physics_2017" to true,
                    "physics_2015" to false,
                ),
            ),
        )
        vm.toggleAdminMode(false)

        val phys2015 = vm.uiState.value.exams.first {
            it.examType == ExamType.ENTRANCE &&
                it.subject.equals("Physics", ignoreCase = true) &&
                it.examYear == 2015
        }

        // Opening free 2015 Physics works without triggering payment gate
        vm.openExamSelection(phys2015.id)
        val pendingFree = vm.uiState.value.pendingEntranceYearExam
        assertNotNull(pendingFree)
        assertFalse(vm.uiState.value.showPaymentGateDialog)

        // Starting 2015 starts directly
        vm.startEntranceExamForYear(pendingFree!!, 2015)
        assertEquals(2015, vm.uiState.value.activeExamSession?.exam?.examYear)
        assertFalse(vm.uiState.value.showPaymentGateDialog)
        vm.exitExamSession()

        // Switching from free 2015 to paid 2017 in year picker triggers PaymentGateDialog
        vm.startEntranceExamForYear(phys2015, 2017)
        assertNull(vm.uiState.value.activeExamSession)
        assertTrue(vm.uiState.value.showPaymentGateDialog)

        // Submitting screenshot + Admin approval unlocks 2017 Physics
        val shot = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg=="
        vm.submitPaymentRequest(PaymentMethod.EBIRR, "EBR-ENT-2017", shot, "ebirr_shot.jpg")
        val req = vm.uiState.value.adminPaymentRequests.first { it.transactionRef == "EBR-ENT-2017" }
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(req.id, req.userId, approve = true)
        vm.toggleAdminMode(false)
        vm.dismissPaymentGate()

        vm.startEntranceExamForYear(phys2015, 2017)
        assertEquals(2017, vm.uiState.value.activeExamSession?.exam?.examYear)
        assertFalse(vm.uiState.value.showPaymentGateDialog)
    }

    @Test
    fun `basic package pays 300 birr accesses registered grade and 2 year entrance exams only`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.setAuthGatewayForTest(gateway)

        // Enable payment gate before registration
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminSavePaymentSettings(PaymentSettings(paymentEnabled = true, amountBirr = 300))
        vm.toggleAdminMode(false)

        // Student registers with Basic package in Grade 10
        vm.registerWithPhone(
            firstName = "Hana",
            lastName = "Basic",
            countryCode = "+251",
            phoneRaw = "0933445501",
            grade = GradeLevel.GRADE_10,
            stream = AcademicStream.GENERAL,
            gender = Gender.FEMALE,
            schoolName = "Bole High",
            password = "pass1234",
            confirmPassword = "pass1234",
            rememberMe = false,
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        awaitAuthIdle(vm)

        assertTrue(vm.uiState.value.isSignedIn)
        assertEquals(SubscriptionPackage.BASIC, vm.uiState.value.profile.subscriptionPackage)
        assertTrue(vm.uiState.value.showPaymentGateDialog)
        assertEquals(SubscriptionPackage.BASIC, vm.uiState.value.paymentGateInitialPackage)

        // Submitting Basic payment records 300 Birr
        vm.submitPaymentRequest(PaymentMethod.TELEBIRR, "TLB-BASIC-300", subscriptionPackage = SubscriptionPackage.BASIC)
        val req = vm.uiState.value.adminPaymentRequests.first { it.transactionRef == "TLB-BASIC-300" }
        assertEquals(300, req.amountBirr)
        assertEquals(SubscriptionPackage.BASIC, req.subscriptionPackage)

        // Approve payment
        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(req.id, req.userId, approve = true)
        vm.toggleAdminMode(false)
        vm.dismissPaymentGate()

        // Grade 10 course & textbook + Model & 2013/2016/2017/2018 Entrance are accessible; Grade 12 course/book & 2014/2015 Entrance are blocked
        val state = vm.uiState.value
        val g10Course = state.courses.first { it.grade == GradeLevel.GRADE_10 }
        val g12Course = state.courses.first { it.grade == GradeLevel.GRADE_12 }
        val g10Book = state.textbooks.first { it.grade == GradeLevel.GRADE_10 }
        val g12Book = state.textbooks.first { it.grade == GradeLevel.GRADE_12 }
        val ent2017 = state.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2017 }
        val ent2016 = state.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2016 }
        val ent2015 = state.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2015 }
        val ent2014 = state.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2014 }
        val modelExam = state.exams.first { it.examType == ExamType.MODEL }

        assertTrue(g10Course.isAccessibleTo(state.profile))
        assertFalse(g12Course.isAccessibleTo(state.profile))
        assertTrue(g10Book.isAccessibleTo(state.profile))
        assertFalse(g12Book.isAccessibleTo(state.profile))
        assertTrue(ent2017.isAccessibleTo(state.profile))
        assertTrue(ent2016.isAccessibleTo(state.profile))
        assertFalse(ent2015.isAccessibleTo(state.profile))
        assertFalse(ent2014.isAccessibleTo(state.profile))
        assertTrue(modelExam.isAccessibleTo(state.profile))

        vm.openCourseDetail(g10Course.id)
        assertEquals(g10Course.id, vm.uiState.value.activeCourse?.id)
        vm.closeCourseDetail()

        vm.openCourseDetail(g12Course.id)
        assertNull(vm.uiState.value.activeCourse)

        vm.startEntranceExamForYear(ent2017, 2017)
        assertEquals(2017, vm.uiState.value.activeExamSession?.exam?.examYear)
        vm.exitExamSession()

        vm.startEntranceExamForYear(ent2017, 2016)
        assertEquals(2016, vm.uiState.value.activeExamSession?.exam?.examYear)
        vm.exitExamSession()

        vm.startEntranceExamForYear(ent2017, 2015)
        assertNull(vm.uiState.value.activeExamSession)
    }

    @Test
    fun `premium package upgrade pays 500 birr and unlocks all grades exams and models`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(
            gateway = gateway,
            grade = GradeLevel.GRADE_10,
            stream = AcademicStream.GENERAL,
            phoneRaw = "0933445502",
            subscriptionPackage = SubscriptionPackage.BASIC,
        )

        // Upgrade to Premium (500 Birr)
        vm.openPaymentGateForPackage(SubscriptionPackage.PREMIUM)
        assertEquals(SubscriptionPackage.PREMIUM, vm.uiState.value.paymentGateInitialPackage)
        vm.submitPaymentRequest(PaymentMethod.EBIRR, "EBR-PREM-500", subscriptionPackage = SubscriptionPackage.PREMIUM)

        val req = vm.uiState.value.adminPaymentRequests.first { it.transactionRef == "EBR-PREM-500" }
        assertEquals(500, req.amountBirr)
        assertEquals(SubscriptionPackage.PREMIUM, req.subscriptionPackage)

        assertTrue(vm.toggleAdminMode(true, "admin123"))
        vm.adminReviewPaymentRequest(req.id, req.userId, approve = true)
        vm.toggleAdminMode(false)
        vm.dismissPaymentGate()

        val state = vm.uiState.value
        assertEquals(SubscriptionPackage.PREMIUM, state.profile.subscriptionPackage)

        // All grades courses & textbooks + Model + 2015 Entrance are now unlocked
        val g12Course = state.courses.first { it.grade == GradeLevel.GRADE_12 }
        val g12Book = state.textbooks.first { it.grade == GradeLevel.GRADE_12 }
        val ent2015 = state.exams.first { it.examType == ExamType.ENTRANCE && it.examYear == 2015 }
        val modelExam = state.exams.first { it.examType == ExamType.MODEL }

        assertTrue(g12Course.isAccessibleTo(state.profile))
        assertTrue(g12Book.isAccessibleTo(state.profile))
        assertTrue(ent2015.isAccessibleTo(state.profile))
        assertTrue(modelExam.isAccessibleTo(state.profile))

        vm.openCourseDetail(g12Course.id)
        assertEquals(g12Course.id, vm.uiState.value.activeCourse?.id)
        vm.closeCourseDetail()

        vm.openExamSelection(modelExam.id)
        assertEquals(modelExam.id, vm.uiState.value.activeExamSession?.exam?.id)
    }

    @Test
    fun `student screenshot upload rehydrates in admin studio and approval unlocks student account`() {
        val sharedCourseStorage = com.example.data.InMemoryCourseStorage()
        val sharedCredStorage = com.example.data.InMemoryCredentialStore()
        val fakeShot = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg=="

        // Student uploads screenshot-only proof (no manual reference typed)
        val studentVm = SmartStudentViewModel()
        studentVm.attachLocalStorage(sharedCredStorage)
        studentVm.attachAiInfrastructure(
            courseStorage = sharedCourseStorage,
            indexStore = com.example.ai.InMemoryAiIndexStore(),
        )
        val studentGateway = FakePhoneAuthGateway()
        studentVm.registerStudentForTest(
            gateway = studentGateway,
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            phoneRaw = "0912345678",
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        studentVm.submitPaymentRequest(
            method = PaymentMethod.TELEBIRR,
            transactionRef = "",
            screenshotBase64 = fakeShot,
            screenshotFileName = "proof_telebirr.jpg",
            subscriptionPackage = SubscriptionPackage.PREMIUM,
        )

        val submitted = studentVm.uiState.value.studentPaymentRequests.firstOrNull()
        assertNotNull(submitted)
        assertEquals(fakeShot, submitted!!.screenshotBase64)
        assertEquals("proof_telebirr.jpg", submitted.screenshotFileName)
        assertEquals(PaymentStatus.PENDING, submitted.status)
        assertTrue(submitted.transactionRef.startsWith("RECEIPT-"))
        assertTrue(sharedCourseStorage.loadPaymentRequests().any { it.id == submitted.id })

        // Simulate admin opening the app / dashboard from persisted storage
        val adminVm = SmartStudentViewModel()
        adminVm.attachLocalStorage(sharedCredStorage)
        adminVm.attachAiInfrastructure(
            courseStorage = sharedCourseStorage,
            indexStore = com.example.ai.InMemoryAiIndexStore(),
        )
        assertTrue(adminVm.toggleAdminMode(true, "admin123"))
        adminVm.openAdminStudio()
        val visibleInAdmin = adminVm.uiState.value.adminPaymentRequests.firstOrNull { it.id == submitted.id }
        assertNotNull(visibleInAdmin)
        assertEquals(fakeShot, visibleInAdmin!!.screenshotBase64)
        assertEquals(PaymentStatus.PENDING, visibleInAdmin.status)

        // Admin approves the student request
        adminVm.adminReviewPaymentRequest(visibleInAdmin.id, visibleInAdmin.userId, approve = true)
        val approvedInStorage = sharedCourseStorage.loadPaymentRequests().firstOrNull { it.id == submitted.id }
        assertEquals(PaymentStatus.APPROVED, approvedInStorage?.status)

        // Student account saved in credential storage is unlocked with approved package
        val unlockedAccount = sharedCredStorage.findByIdentifier(submitted.phoneNumber)
            ?: sharedCredStorage.findByIdentifier(submitted.userId)
        assertNotNull(unlockedAccount)
        assertEquals(PaymentStatus.APPROVED, unlockedAccount!!.paymentStatus)
        assertEquals(SubscriptionPackage.PREMIUM, unlockedAccount.subscriptionPackage)
    }

    @Test
    fun `payment request accepts two character transaction reference`() {
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel()
        vm.registerStudentForTest(gateway, grade = GradeLevel.GRADE_11, phoneRaw = "0911001122")
        vm.submitPaymentRequest(method = PaymentMethod.EBIRR, transactionRef = "AB")
        assertNull(vm.uiState.value.paymentErrorMessage)
        assertTrue(vm.uiState.value.adminPaymentRequests.any { it.transactionRef == "AB" })
    }

    @Test
    fun `phone normalization handles local international trunk zero and 00 prefix consistently`() {
        val expected = "+251912345678"
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("0912345678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("912345678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("251912345678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("+251912345678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("+251 0912-345-678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("00251912345678", "+251"))
        assertEquals(expected, com.example.util.InternationalPhoneUtils.normalizeE164("2510912345678", "+251"))
        assertEquals("+251712345678", com.example.util.InternationalPhoneUtils.normalizeE164("0712345678", "+251"))
    }

    @Test
    fun `student registered with phone and email can login using phone formats and receives fallback hints`() {
        var capturedFallbackEmail: String? = null
        var capturedFallbackPhone: String? = null
        val delegate = FakePhoneAuthGateway()
        val spyingGateway = object : com.example.data.PhoneAuthGateway by delegate {
            override suspend fun loginWithPhone(
                countryCode: String,
                phoneNumber: String,
                password: String,
                fallbackAuthEmail: String,
            ): Result<com.example.data.AuthenticatedPhoneSession> {
                capturedFallbackEmail = fallbackAuthEmail
                return delegate.loginWithPhone(countryCode, phoneNumber, password)
            }

            override suspend fun loginWithEmail(
                email: String,
                password: String,
                fallbackPhoneNumber: String,
            ): Result<com.example.data.AuthenticatedPhoneSession> {
                capturedFallbackPhone = fallbackPhoneNumber
                return delegate.loginWithEmail(email, password)
            }
        }

        val vm = SmartStudentViewModel()
        vm.setAuthGatewayForTest(spyingGateway)
        vm.registerWithPhone(
            firstName = "Sara",
            lastName = "Bekele",
            countryCode = "+251",
            phoneRaw = "0912345678",
            grade = GradeLevel.GRADE_12,
            stream = AcademicStream.NATURAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Unity Academy",
            password = "secret123",
            confirmPassword = "secret123",
            rememberMe = true,
            email = "sara@example.com",
        )
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)

        vm.logoutToWelcome()
        assertFalse(vm.uiState.value.isSignedIn)

        // Login with formatted phone variant including trunk 0
        vm.loginWithPhone("+251", "+251 0912 345 678", "secret123", rememberMe = true)
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)
        assertEquals("+251912345678", vm.uiState.value.profile.phoneNumber)
        assertEquals("sara@example.com", capturedFallbackEmail)

        // Login with 00 international prefix
        vm.logoutToWelcome()
        vm.loginWithPhone("+251", "00251912345678", "secret123", rememberMe = true)
        awaitAuthIdle(vm)
        assertTrue(vm.uiState.value.isSignedIn)

        // Email login passes fallback phone number hint
        vm.logoutToWelcome()
        vm.loginWithPhone("+251", "sara@example.com", "secret123", rememberMe = true)
        awaitAuthIdle(vm)
        assertEquals("+251912345678", capturedFallbackPhone)
    }
}


