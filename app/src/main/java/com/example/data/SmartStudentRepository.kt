package com.example.data

import com.example.model.*

/**
 * Holds default student profile and loads curriculum courses and exams locally from bundled seed assets.
 */
object SmartStudentRepository {

    val initialProfile = StudentProfile(
        name = "Student",
        firstName = "Student",
        email = "",
        grade = GradeLevel.GRADE_12,
        schoolName = "",
        joinedDate = "",
        isVerified = false,
        enrolledCoursesCount = 48,
        overallProgressPercent = 0,
        dayStreak = 0,
        stream = AcademicStream.NATURAL_SCIENCE,
    )

    val initialNotifications: List<NotificationItem> = emptyList()

    val initialUpcomingActivities: List<UpcomingActivity> = emptyList()

    fun createInitialCourses(): List<Course> = LocalAssetSeedLoader.loadCourses(null)

    fun createInitialExams(): List<ExamItem> = LocalAssetSeedLoader.loadExams(null)

    fun createInitialResults(): List<ExamResultRecord> = emptyList()

    fun createInitialStudyTasks(): List<StudyTask> = emptyList()
}
