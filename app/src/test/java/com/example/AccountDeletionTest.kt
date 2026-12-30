package com.example

import com.example.data.InMemoryCredentialStore
import com.example.model.AcademicStream
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentStatus
import com.example.model.RegisteredAccount
import com.example.model.SubscriptionPackage
import com.example.ui.SmartStudentViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AccountDeletionTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun removeAccountClearsMatchingAccountSessionAndRememberedPhone() {
        val store = InMemoryCredentialStore()
        val account = RegisteredAccount(
            id = "stu_del_1",
            uid = "stu_del_1",
            fullName = "Dawit Tesfaye",
            email = "dawit@example.com",
            phoneNumber = "+251911223344",
            gender = Gender.MALE,
            grade = GradeLevel.GRADE_12,
            schoolName = "Adama High",
            stream = AcademicStream.NATURAL_SCIENCE,
            paymentStatus = PaymentStatus.NONE,
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        store.saveAccount(account)
        store.setActiveAccountId("stu_del_1")
        store.setRememberedPhone(true, "+251", "+251911223344")

        store.removeAccount("stu_del_1", "+251911223344")

        assertTrue(store.getAccounts().isEmpty())
        assertNull(store.getActiveAccountId())
        assertFalse(store.getRememberMe())
        assertEquals("", store.getRememberedIdentifier())
    }

    @Test
    fun deleteCurrentAccountSignsOutAndScrubsLocalAccountAndData() {
        val credStore = InMemoryCredentialStore()
        val gateway = FakePhoneAuthGateway()
        val vm = SmartStudentViewModel(initialCredentialStorage = credStore)

        vm.registerStudentForTest(
            gateway = gateway,
            firstName = "Hanna",
            lastName = "Bekele",
            email = "hanna@example.com",
            phoneRaw = "0912345678",
            grade = GradeLevel.GRADE_11,
            stream = AcademicStream.SOCIAL_SCIENCE,
            gender = Gender.FEMALE,
            schoolName = "Addis High",
            rememberMe = true,
            subscriptionPackage = SubscriptionPackage.BASIC,
        )
        assertTrue(vm.uiState.value.isSignedIn)

        var deletedCallbackFired = false
        vm.deleteCurrentAccount { deletedCallbackFired = true }
        val deadline = System.currentTimeMillis() + 2500L
        while (!deletedCallbackFired && vm.uiState.value.accountDeleteError == null && System.currentTimeMillis() < deadline) {
            Thread.sleep(10L)
        }

        assertTrue(deletedCallbackFired)
        assertFalse(vm.uiState.value.isSignedIn)
        assertNull(vm.uiState.value.accountDeleteError)
        assertTrue(credStore.getAccounts().isEmpty())
        assertNull(credStore.getActiveAccountId())
        assertTrue(vm.uiState.value.examResults.isEmpty())
        assertTrue(vm.uiState.value.studyTasks.isEmpty())
    }

    @Test
    fun deleteCurrentAccountProtectsPrimaryAdminAccount() {
        val credStore = InMemoryCredentialStore()
        val vm = SmartStudentViewModel(initialCredentialStorage = credStore)

        vm.loginWithPhone(
            countryCode = "+251",
            phoneRaw = "0906229717",
            password = "admin@student",
            rememberMe = false,
        )
        assertTrue(vm.uiState.value.isSignedIn)

        vm.deleteCurrentAccount()

        assertTrue(vm.uiState.value.isSignedIn)
        assertNotNull(vm.uiState.value.accountDeleteError)
    }
}
