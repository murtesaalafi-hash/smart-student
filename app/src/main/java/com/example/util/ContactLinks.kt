package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri

/**
 * Official Smart Student & Basirah Infinity contact details and safe Android intent launchers.
 */
object ContactLinks {
    const val DEVELOPER_NAME = "Basirah Infinity"
    const val SUPPORT_EMAIL = "basirahinfinity@gmail.com"
    const val PHONE_PRIMARY = "+251906229717"
    const val PHONE_SECONDARY = "+251708229717"
    const val TELEGRAM_SUPPORT_HANDLE = "@basirah_infinity"
    const val TELEGRAM_SUPPORT_URL = "https://t.me/basirah_infinity"
    const val TELEGRAM_CHANNEL_HANDLE = "@Smart_Student_channel"
    const val TELEGRAM_CHANNEL_URL = "https://t.me/Smart_Student_channel"

    // Replace with your live deployed website domain (e.g. "https://smartstudent.app")
    const val WEBSITE_BASE_URL = "https://YOUR-DOMAIN.com"
    const val PRIVACY_POLICY_URL = "$WEBSITE_BASE_URL/privacy-policy"
    const val TERMS_URL = "$WEBSITE_BASE_URL/terms"
    const val DELETE_ACCOUNT_URL = "$WEBSITE_BASE_URL/delete-account"
    const val CONTACT_URL = "$WEBSITE_BASE_URL/contact"

    fun isWebsiteConfigured(url: String = WEBSITE_BASE_URL): Boolean {
        return url.startsWith("https://") && !url.contains("YOUR-DOMAIN.com", ignoreCase = true)
    }

    fun openWebUrl(
        context: Context,
        url: String,
        onFallback: (() -> Unit)? = null,
    ): Boolean {
        if (!isWebsiteConfigured(url)) {
            onFallback?.invoke()
            return false
        }
        val opened = openUrl(context, url)
        if (!opened) {
            onFallback?.invoke()
        }
        return opened
    }

    fun openEmail(
        context: Context,
        email: String = SUPPORT_EMAIL,
        subject: String = "Smart Student Support Request",
    ): Boolean {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$email")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrElse {
            openUrl(context, "mailto:$email")
        }
    }

    fun dialPhone(context: Context, phoneNumber: String): Boolean {
        val cleanPhone = phoneNumber.trim()
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$cleanPhone")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openUrl(context: Context, url: String): Boolean {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openTelegramSupport(context: Context): Boolean = openUrl(context, TELEGRAM_SUPPORT_URL)

    fun openTelegramChannel(context: Context): Boolean = openUrl(context, TELEGRAM_CHANNEL_URL)
}
