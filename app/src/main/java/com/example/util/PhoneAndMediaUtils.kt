package com.example.util

import java.net.URI

data class CountryCodeOption(
    val iso: String,
    val name: String,
    val dialCode: String,
    val flag: String,
)

object CountryCodeCatalog {
    val entries: List<CountryCodeOption> = listOf(
        CountryCodeOption("ET", "Ethiopia", "+251", "\uD83C\uDDEA\uD83C\uDDF9"),
        CountryCodeOption("KE", "Kenya", "+254", "\uD83C\uDDF0\uD83C\uDDEA"),
        CountryCodeOption("DJ", "Djibouti", "+253", "\uD83C\uDDE9\uD83C\uDDEF"),
        CountryCodeOption("ER", "Eritrea", "+291", "\uD83C\uDDEA\uD83C\uDDF7"),
        CountryCodeOption("SO", "Somalia", "+252", "\uD83C\uDDF8\uD83C\uDDF4"),
        CountryCodeOption("SD", "Sudan", "+249", "\uD83C\uDDF8\uD83C\uDDE9"),
        CountryCodeOption("UG", "Uganda", "+256", "\uD83C\uDDFA\uD83C\uDDEC"),
        CountryCodeOption("AE", "UAE", "+971", "\uD83C\uDDE6\uD83C\uDDEA"),
        CountryCodeOption("SA", "Saudi Arabia", "+966", "\uD83C\uDDF8\uD83C\uDDE6"),
        CountryCodeOption("US", "USA / Canada", "+1", "\uD83C\uDDFA\uD83C\uDDF8"),
        CountryCodeOption("GB", "United Kingdom", "+44", "\uD83C\uDDEC\uD83C\uDDE7"),
        CountryCodeOption("DE", "Germany", "+49", "\uD83C\uDDE9\uD83C\uDDEA"),
    )

    val default: CountryCodeOption = entries.first()

    fun findByDialCode(dialCode: String): CountryCodeOption {
        val clean = dialCode.trim().let { if (it.startsWith("+")) it else "+$it" }
        return entries.firstOrNull { it.dialCode == clean } ?: default
    }
}

object InternationalPhoneUtils {
    private val e164Regex = Regex("^\\+[1-9]\\d{6,14}$")
    private val ethiopiaLocalRegex = Regex("^[79]\\d{8}$")

    fun normalizeE164(rawPhone: String, countryCode: String = "+251"): String? {
        val cleaned = rawPhone.replace(Regex("[\\s\\-()]"), "")
        if (cleaned.isEmpty()) return null

        val codeDigits = countryCode.filter { it.isDigit() }.ifEmpty { "251" }
        val rawCandidate = when {
            cleaned.startsWith("+") -> "+" + cleaned.drop(1).filter { it.isDigit() }
            cleaned.startsWith("00") && cleaned.length >= 9 -> "+" + cleaned.drop(2).filter { it.isDigit() }
            else -> {
                var digits = cleaned.filter { it.isDigit() }
                if (digits.startsWith(codeDigits) && digits.length >= codeDigits.length + 7) {
                    "+$digits"
                } else {
                    if (digits.startsWith("0")) {
                        digits = digits.drop(1)
                    }
                    "+$codeDigits$digits"
                }
            }
        }

        // Strip accidental trunk '0' right after the selected country code (e.g. "+251 0912345678" -> "+251912345678")
        val candidate = if (rawCandidate.startsWith("+${codeDigits}0") && rawCandidate.length > codeDigits.length + 8) {
            "+$codeDigits" + rawCandidate.removePrefix("+${codeDigits}0")
        } else if (rawCandidate.startsWith("+2510") && rawCandidate.length == 14) {
            "+251" + rawCandidate.removePrefix("+2510")
        } else {
            rawCandidate
        }

        if (!e164Regex.matches(candidate)) return null
        if (candidate.startsWith("+251")) {
            val local = candidate.removePrefix("+251")
            if (!ethiopiaLocalRegex.matches(local)) return null
        }
        return candidate
    }

    fun isValid(rawPhone: String, countryCode: String = "+251"): Boolean =
        normalizeE164(rawPhone, countryCode) != null

    fun formatDisplay(rawPhone: String, countryCode: String = "+251"): String? {
        val e164 = normalizeE164(rawPhone, countryCode) ?: return null
        if (e164.startsWith("+251") && e164.length == 13) {
            val local = e164.removePrefix("+251")
            return "+251 ${local.substring(0, 2)} ${local.substring(2, 5)} ${local.substring(5, 9)}"
        }
        return e164
    }

    fun splitCountryAndLocal(e164OrRaw: String): Pair<CountryCodeOption, String> {
        val trimmed = e164OrRaw.trim()
        val matched = CountryCodeCatalog.entries
            .sortedByDescending { it.dialCode.length }
            .firstOrNull { trimmed.replace(" ", "").startsWith(it.dialCode) }
        return if (matched != null) {
            val local = trimmed.replace(" ", "").removePrefix(matched.dialCode)
            matched to local
        } else {
            CountryCodeCatalog.default to trimmed
        }
    }
}

object YouTubeUtils {
    private val videoIdRegex = Regex("^[A-Za-z0-9_-]{11}$")

    fun extractVideoId(rawUrlOrId: String): String? {
        val trimmed = rawUrlOrId.trim()
        if (trimmed.isEmpty()) return null
        if (videoIdRegex.matches(trimmed)) return trimmed

        return try {
            val normalized = if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
                trimmed
            } else {
                "https://$trimmed"
            }
            val uri = URI(normalized)
            val host = (uri.host ?: "").lowercase()
            val pathSegments = (uri.path ?: "").split('/').filter { it.isNotBlank() }

            when {
                host.contains("youtu.be") -> {
                    pathSegments.firstOrNull()?.takeIf { videoIdRegex.matches(it) }
                }
                host.contains("youtube.com") || host.contains("youtube-nocookie.com") -> {
                    val queryParams = (uri.query ?: "")
                        .split('&')
                        .mapNotNull { pair ->
                            val idx = pair.indexOf('=')
                            if (idx > 0) pair.substring(0, idx) to pair.substring(idx + 1) else null
                        }
                        .toMap()
                    val vParam = queryParams["v"]?.takeIf { videoIdRegex.matches(it) }
                    if (vParam != null) return vParam

                    val markerIdx = pathSegments.indexOfFirst { it in setOf("embed", "shorts", "live", "v") }
                    if (markerIdx >= 0 && markerIdx + 1 < pathSegments.size) {
                        pathSegments[markerIdx + 1].takeIf { videoIdRegex.matches(it) }
                    } else {
                        null
                    }
                }
                else -> null
            }
        } catch (_: Throwable) {
            null
        }
    }

    fun buildEmbedUrl(rawUrlOrId: String): String? {
        val id = extractVideoId(rawUrlOrId) ?: return null
        return "https://www.youtube.com/embed/$id?playsinline=1&rel=0&modestbranding=1"
    }

    fun buildWatchUrl(rawUrlOrId: String): String? {
        val id = extractVideoId(rawUrlOrId) ?: return null
        return "https://www.youtube.com/watch?v=$id"
    }
}
