package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.AcademicStream
import com.example.model.AuthProvider
import com.example.model.Gender
import com.example.model.GradeLevel
import com.example.model.PaymentStatus
import com.example.model.RegisteredAccount
import com.example.model.SubscriptionPackage
import com.example.util.InternationalPhoneUtils
import org.json.JSONArray
import org.json.JSONObject

object EthiopianPhoneUtils {
    fun canonicalDigits(raw: String, countryCode: String = "+251"): String? =
        InternationalPhoneUtils.normalizeE164(raw, countryCode)?.removePrefix("+")

    fun isValid(raw: String, countryCode: String = "+251"): Boolean =
        InternationalPhoneUtils.isValid(raw, countryCode)

    fun formatDisplay(raw: String, countryCode: String = "+251"): String? =
        InternationalPhoneUtils.formatDisplay(raw, countryCode)
}

interface CredentialStorage {
    fun getAccounts(): List<RegisteredAccount>
    fun saveAccount(account: RegisteredAccount)
    fun findByIdentifier(identifier: String): RegisteredAccount?
    fun findByPhone(rawPhone: String, countryCode: String = "+251"): RegisteredAccount? = findByIdentifier(rawPhone)
    fun removeAccount(accountId: String, phoneNumber: String = "") {}

    fun getRememberMe(): Boolean
    fun getRememberedCountryCode(): String = "+251"
    fun getRememberedIdentifier(): String
    fun setRememberedPhone(enabled: Boolean, countryCode: String, phone: String)

    fun getActiveAccountId(): String?
    fun setActiveAccountId(accountId: String?)

    fun getDarkModePreference(): Boolean?
    fun setDarkModePreference(enabled: Boolean)

    fun getThemeModePreference(): String? = null
    fun setThemeModePreference(modeName: String) {}

    fun getLanguageCodePreference(): String?
    fun setLanguageCodePreference(code: String)
}

class InMemoryCredentialStore : CredentialStorage {
    private val accounts = mutableListOf<RegisteredAccount>()
    private var rememberMe: Boolean = false
    private var rememberedCountryCode: String = "+251"
    private var rememberedIdentifier: String = ""
    private var activeAccountId: String? = null
    private var darkModePreference: Boolean? = null
    private var themeModePreference: String? = null
    private var languageCodePreference: String? = null

    override fun getAccounts(): List<RegisteredAccount> = accounts.toList()

    override fun saveAccount(account: RegisteredAccount) {
        val normPhone = InternationalPhoneUtils.normalizeE164(account.phoneNumber) ?: account.phoneNumber
        fun matches(other: RegisteredAccount): Boolean =
            (account.id.isNotBlank() && other.id == account.id) ||
                (account.uid.isNotBlank() && other.uid == account.uid) ||
                (normPhone.isNotBlank() && InternationalPhoneUtils.normalizeE164(other.phoneNumber) == normPhone)
        val idx = accounts.indexOfFirst(::matches)
        if (idx >= 0) {
            accounts[idx] = account
            val iterator = accounts.listIterator(idx + 1)
            while (iterator.hasNext()) {
                if (matches(iterator.next())) {
                    iterator.remove()
                }
            }
        } else {
            accounts.add(0, account)
        }
    }

    override fun findByIdentifier(identifier: String): RegisteredAccount? {
        val trimmed = identifier.trim()
        if (trimmed.isEmpty()) return null
        val targetPhone = InternationalPhoneUtils.normalizeE164(trimmed)
        return accounts.firstOrNull { acc ->
            acc.uid == trimmed ||
                acc.id == trimmed ||
                (acc.email.isNotBlank() && acc.email.equals(trimmed, ignoreCase = true)) ||
                (targetPhone != null && InternationalPhoneUtils.normalizeE164(acc.phoneNumber) == targetPhone)
        }
    }

    override fun removeAccount(accountId: String, phoneNumber: String) {
        val targetId = accountId.trim()
        val normPhone = InternationalPhoneUtils.normalizeE164(phoneNumber) ?: phoneNumber.trim()
        accounts.removeAll { other ->
            (targetId.isNotBlank() && (other.id == targetId || other.uid == targetId)) ||
                (normPhone.isNotBlank() && (InternationalPhoneUtils.normalizeE164(other.phoneNumber) ?: other.phoneNumber) == normPhone)
        }
        if (activeAccountId == targetId || activeAccountId == null) {
            activeAccountId = null
        }
        val remNorm = InternationalPhoneUtils.normalizeE164(rememberedIdentifier) ?: rememberedIdentifier.trim()
        if ((normPhone.isNotBlank() && remNorm == normPhone) || (targetId.isNotBlank() && rememberedIdentifier == targetId)) {
            setRememberedPhone(false, "+251", "")
        }
    }

    override fun getRememberMe(): Boolean = rememberMe
    override fun getRememberedCountryCode(): String = rememberedCountryCode
    override fun getRememberedIdentifier(): String = rememberedIdentifier

    override fun setRememberedPhone(enabled: Boolean, countryCode: String, phone: String) {
        rememberMe = enabled
        if (enabled) {
            rememberedCountryCode = countryCode
            rememberedIdentifier = phone
        } else {
            rememberedCountryCode = "+251"
            rememberedIdentifier = ""
        }
    }

    override fun getActiveAccountId(): String? = activeAccountId
    override fun setActiveAccountId(accountId: String?) {
        activeAccountId = accountId
    }

    override fun getDarkModePreference(): Boolean? = darkModePreference
    override fun setDarkModePreference(enabled: Boolean) {
        darkModePreference = enabled
    }

    override fun getThemeModePreference(): String? = themeModePreference
    override fun setThemeModePreference(modeName: String) {
        themeModePreference = modeName
    }

    override fun getLanguageCodePreference(): String? = languageCodePreference
    override fun setLanguageCodePreference(code: String) {
        languageCodePreference = code
    }
}

class SharedPreferencesCredentialStore(context: Context) : CredentialStorage {
    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE,
    )

    init {
        if (!prefs.contains(KEY_ACCOUNTS)) {
            persistAccounts(emptyList())
        }
        // Scrub any legacy stored password field if present from older builds
        if (prefs.contains("remember_password")) {
            prefs.edit().remove("remember_password").apply()
        }
    }

    override fun getAccounts(): List<RegisteredAccount> {
        val raw = prefs.getString(KEY_ACCOUNTS, null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val gender = runCatching { Gender.valueOf(obj.optString("gender", Gender.MALE.name)) }
                        .getOrDefault(Gender.MALE)
                    val grade = runCatching { GradeLevel.valueOf(obj.optString("grade", GradeLevel.GRADE_12.name)) }
                        .getOrDefault(GradeLevel.GRADE_12)
                    val stream = runCatching {
                        val rawStream = obj.optString("stream", "")
                        if (rawStream.isBlank()) AcademicStream.availableFor(grade).first()
                        else AcademicStream.effectiveFor(grade, AcademicStream.valueOf(rawStream))
                    }.getOrDefault(AcademicStream.availableFor(grade).first())
                    val paymentStatus = runCatching {
                        PaymentStatus.valueOf(obj.optString("paymentStatus", PaymentStatus.NONE.name))
                    }.getOrDefault(PaymentStatus.NONE)
                    val subscriptionPackage = runCatching {
                        SubscriptionPackage.valueOf(obj.optString("subscriptionPackage", SubscriptionPackage.BASIC.name))
                    }.getOrDefault(SubscriptionPackage.BASIC)
                    val fullName = obj.optString("fullName", "Student")
                    add(
                        RegisteredAccount(
                            id = obj.getString("id"),
                            uid = obj.optString("uid", obj.getString("id")),
                            firstName = obj.optString("firstName", fullName.substringBefore(" ")),
                            lastName = obj.optString("lastName", fullName.substringAfter(" ", "")),
                            fullName = fullName,
                            email = obj.optString("email", ""),
                            phoneNumber = obj.optString("phoneNumber", ""),
                            gender = gender,
                            grade = grade,
                            schoolName = obj.optString("schoolName", "High School"),
                            passwordHash = "",
                            authProvider = AuthProvider.PHONE_PASSWORD,
                            createdAtLabel = obj.optString("createdAtLabel", "Active"),
                            isAdmin = obj.optBoolean("isAdmin", false),
                            stream = stream,
                            paymentStatus = paymentStatus,
                            subscriptionPackage = subscriptionPackage,
                            referralCode = obj.optString("referralCode", ""),
                            referredByCode = obj.optString("referredByCode", ""),
                            referredByName = obj.optString("referredByName", ""),
                            basicUnlockedByReferrals = obj.optBoolean("basicUnlockedByReferrals", false),
                        ),
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    override fun saveAccount(account: RegisteredAccount) {
        val list = getAccounts().toMutableList()
        val normPhone = InternationalPhoneUtils.normalizeE164(account.phoneNumber) ?: account.phoneNumber
        fun matches(other: RegisteredAccount): Boolean =
            (account.id.isNotBlank() && other.id == account.id) ||
                (account.uid.isNotBlank() && other.uid == account.uid) ||
                (normPhone.isNotBlank() && InternationalPhoneUtils.normalizeE164(other.phoneNumber) == normPhone)
        val idx = list.indexOfFirst(::matches)
        val scrubbed = account.copy(passwordHash = "")
        if (idx >= 0) {
            list[idx] = scrubbed
            val iterator = list.listIterator(idx + 1)
            while (iterator.hasNext()) {
                if (matches(iterator.next())) {
                    iterator.remove()
                }
            }
        } else {
            list.add(0, scrubbed)
        }
        persistAccounts(list)
    }

    override fun findByIdentifier(identifier: String): RegisteredAccount? {
        val trimmed = identifier.trim()
        if (trimmed.isEmpty()) return null
        val targetPhone = InternationalPhoneUtils.normalizeE164(trimmed)
        return getAccounts().firstOrNull { acc ->
            acc.uid == trimmed ||
                acc.id == trimmed ||
                (acc.email.isNotBlank() && acc.email.equals(trimmed, ignoreCase = true)) ||
                (targetPhone != null && InternationalPhoneUtils.normalizeE164(acc.phoneNumber) == targetPhone)
        }
    }

    override fun removeAccount(accountId: String, phoneNumber: String) {
        val targetId = accountId.trim()
        val normPhone = InternationalPhoneUtils.normalizeE164(phoneNumber) ?: phoneNumber.trim()
        val filtered = getAccounts().filterNot { other ->
            (targetId.isNotBlank() && (other.id == targetId || other.uid == targetId)) ||
                (normPhone.isNotBlank() && (InternationalPhoneUtils.normalizeE164(other.phoneNumber) ?: other.phoneNumber) == normPhone)
        }
        persistAccounts(filtered)
        val active = getActiveAccountId()
        if (active == targetId || active.isNullOrBlank()) {
            setActiveAccountId(null)
        }
        val remembered = getRememberedIdentifier()
        val remNorm = InternationalPhoneUtils.normalizeE164(remembered) ?: remembered.trim()
        if ((normPhone.isNotBlank() && remNorm == normPhone) || (targetId.isNotBlank() && remembered == targetId)) {
            setRememberedPhone(false, "+251", "")
        }
    }

    override fun getRememberMe(): Boolean = prefs.getBoolean(KEY_REMEMBER_ME, false)

    override fun getRememberedCountryCode(): String =
        prefs.getString(KEY_REMEMBER_COUNTRY_CODE, "+251") ?: "+251"

    override fun getRememberedIdentifier(): String =
        prefs.getString(KEY_REMEMBER_IDENTIFIER, "") ?: ""

    override fun setRememberedPhone(enabled: Boolean, countryCode: String, phone: String) {
        prefs.edit()
            .putBoolean(KEY_REMEMBER_ME, enabled)
            .putString(KEY_REMEMBER_COUNTRY_CODE, if (enabled) countryCode else "+251")
            .putString(KEY_REMEMBER_IDENTIFIER, if (enabled) phone else "")
            .apply()
    }

    override fun getActiveAccountId(): String? = prefs.getString(KEY_ACTIVE_ACCOUNT_ID, null)

    override fun setActiveAccountId(accountId: String?) {
        prefs.edit().apply {
            if (accountId == null) remove(KEY_ACTIVE_ACCOUNT_ID)
            else putString(KEY_ACTIVE_ACCOUNT_ID, accountId)
        }.apply()
    }

    override fun getDarkModePreference(): Boolean? {
        return if (prefs.contains(KEY_DARK_MODE)) prefs.getBoolean(KEY_DARK_MODE, false) else null
    }

    override fun setDarkModePreference(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    override fun getThemeModePreference(): String? = prefs.getString(KEY_THEME_MODE, null)

    override fun setThemeModePreference(modeName: String) {
        prefs.edit().putString(KEY_THEME_MODE, modeName).apply()
    }

    override fun getLanguageCodePreference(): String? = prefs.getString(KEY_LANGUAGE_CODE, null)

    override fun setLanguageCodePreference(code: String) {
        prefs.edit().putString(KEY_LANGUAGE_CODE, code).apply()
    }

    private fun persistAccounts(accounts: List<RegisteredAccount>) {
        val array = JSONArray()
        accounts.forEach { acc ->
            val obj = JSONObject().apply {
                put("id", acc.id)
                put("uid", acc.uid)
                put("firstName", acc.firstName)
                put("lastName", acc.lastName)
                put("fullName", acc.fullName)
                put("email", acc.email)
                put("phoneNumber", acc.phoneNumber)
                put("gender", acc.gender.name)
                put("grade", acc.grade.name)
                put("schoolName", acc.schoolName)
                put("createdAtLabel", acc.createdAtLabel)
                put("isAdmin", acc.isAdmin)
                put("stream", acc.stream.name)
                put("paymentStatus", acc.paymentStatus.name)
                put("subscriptionPackage", acc.subscriptionPackage.name)
                put("referralCode", acc.referralCode)
                put("referredByCode", acc.referredByCode)
                put("referredByName", acc.referredByName)
                put("basicUnlockedByReferrals", acc.basicUnlockedByReferrals)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_ACCOUNTS, array.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "smart_student_local_store"
        private const val KEY_ACCOUNTS = "accounts_json"
        private const val KEY_REMEMBER_ME = "remember_me"
        private const val KEY_REMEMBER_COUNTRY_CODE = "remember_country_code"
        private const val KEY_REMEMBER_IDENTIFIER = "remember_identifier"
        private const val KEY_ACTIVE_ACCOUNT_ID = "active_account_id"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_LANGUAGE_CODE = "language_code"
    }
}
