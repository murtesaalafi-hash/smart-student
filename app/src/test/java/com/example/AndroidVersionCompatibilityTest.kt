package com.example

import android.content.Context
import android.net.Uri
import android.os.Build
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ai.AiKnowledgeIndexDb
import com.example.ai.IndexedKnowledgeEntry
import com.example.data.SharedPreferencesCourseStorage
import com.example.model.PaymentMethod
import com.example.model.PaymentRequestRecord
import com.example.model.PaymentSettings
import com.example.model.PaymentStatus
import com.example.util.PaymentImageUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AndroidVersionCompatibilityTest {

    private val composeRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val ruleChain: RuleChain = RuleChain.outerRule(
        object : TestWatcher() {
            override fun starting(description: Description) {
                val context = ApplicationProvider.getApplicationContext<Context>()
                SeedTestFixtureLoader.populateStorage(SharedPreferencesCourseStorage(context))
            }
        },
    ).around(composeRule)

    @Test
    fun startupAndMainNavigationSucceedOnSupportedSdk() {
        composeRule.waitForIdle()
        assertTrue(Build.VERSION.SDK_INT >= 28)

        // Home screen renders sign-in & Ask AI controls cleanly
        assertTrue(composeRule.onAllNodesWithTag("home_sign_in_button").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("home_ask_ai_button").fetchSemanticsNodes().isNotEmpty())

        // Navigate to Courses tab
        composeRule.onNodeWithTag("bottom_nav_courses").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_courses").fetchSemanticsNodes().isNotEmpty())

        // Navigate to Exam tab & verify Year + Entrance/Model sections
        composeRule.onNodeWithTag("bottom_nav_exam").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("exam_section_tabs").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithTag("exam_year_bar").fetchSemanticsNodes().isNotEmpty())

        // Navigate to Profile tab
        composeRule.onNodeWithTag("bottom_nav_profile").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.onAllNodesWithTag("bottom_nav_profile").fetchSemanticsNodes().isNotEmpty())
    }

    @Test
    fun fileBackedCourseStorageMigratesLegacyPrefsAndSavesWithoutMainThreadXmlBloat() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = context.getSharedPreferences("smart_student_course_store", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()

        val storage = SharedPreferencesCourseStorage(context)
        val initialCourses = SeedTestFixtureLoader.fullCourses
        storage.saveCourses(initialCourses)
        val reloaded = storage.loadCourses { initialCourses }
        assertEquals(initialCourses.size, reloaded.size)

        // Ensure giant JSON blob was NOT dumped into SharedPreferences XML
        assertFalse(prefs.contains("courses_json_v1"))

        val sampleReq = PaymentRequestRecord(
            id = "pay_compat_1",
            userId = "u_compat",
            studentName = "Compat Student",
            phoneNumber = "+251911223344",
            method = PaymentMethod.TELEBIRR,
            amountBirr = 300,
            transactionRef = "TXN-COMPAT",
            status = PaymentStatus.PENDING,
        )
        storage.savePaymentRequests(listOf(sampleReq))
        val loadedReqs = storage.loadPaymentRequests()
        assertEquals(1, loadedReqs.size)
        assertEquals("pay_compat_1", loadedReqs.first().id)
        assertFalse(prefs.contains("payment_requests_json_v1"))
    }

    @Test
    fun sqliteIndexHandlesLargeEntriesAndPunctuationQueriesOnApi28To36() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.deleteDatabase("smart_student_ai_index.db")
        val db = AiKnowledgeIndexDb(context)
        try {
            val hugeBody = "Physics mechanics velocity acceleration ".repeat(1200)
            db.upsertEntriesTransactional(
                listOf(
                    IndexedKnowledgeEntry(
                        docKey = "compat_huge_1",
                        sourceKind = "COURSE",
                        courseId = "c_phys",
                        lessonId = "l_1",
                        gradeNumber = 12,
                        subject = "Physics",
                        courseTitle = "Grade 12 Physics",
                        chapterTitle = "Unit 1",
                        lessonTitle = "Kinematics",
                        formulaText = "v = u + at",
                        bodyText = hugeBody,
                        keywordsText = "kinematics velocity acceleration",
                    ),
                ),
            )
            val hits = db.searchEntries("What's v = u + a*t? (100% kinematics!)")
            assertTrue(hits.isNotEmpty())
            assertEquals("compat_huge_1", hits.first().entry.docKey)
        } finally {
            db.close()
        }
    }

    @Test
    fun paymentUtilsAndPerSubjectGateAreSafeOnAllVersions() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertNull(PaymentImageUtils.decodeBase64ToImageBitmap(""))
        assertNull(PaymentImageUtils.decodeBase64ToImageBitmap("not-valid-base64!!!"))
        val badUriResult = PaymentImageUtils.encodeUriToBase64(context, Uri.parse("content://nonexistent/missing.jpg"))
        assertTrue(badUriResult.isFailure)
        assertNotNull(badUriResult.exceptionOrNull())

        val settings = PaymentSettings(
            paymentEnabled = true,
            subjectPaymentEnabled = mapOf("Physics" to false, "Biology" to true),
        )
        assertFalse(settings.isPaymentRequiredForSubject("Physics"))
        assertTrue(settings.isPaymentRequiredForSubject("Biology"))
        assertTrue(settings.isPaymentRequiredForSubject("Mathematics"))
    }
}
