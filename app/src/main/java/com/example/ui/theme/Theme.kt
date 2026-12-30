package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import com.example.ui.localization.LocalAppStrings
import com.example.ui.localization.LocalExtendedStrings
import com.example.ui.localization.extendedStringsFor
import com.example.ui.localization.stringsFor

@Immutable
data class SmartStudentPalette(
    val isDark: Boolean,
    val canvas: Color,
    val card: Color,
    val glassWhite: Color,
    val glassMint: Color,
    val mintSurface: Color,
    val softBorder: Color,
    val neutralBorder: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val emeraldText: Color,
    val lockedBg: Color,
    val dangerContainer: Color,
    val goldContainer: Color,
    val themeMode: AppThemeMode = if (isDark) AppThemeMode.DARK else AppThemeMode.LIGHT,
    val accentPrimary: Color = RoyalBlue,
    val accentDeep: Color = CobaltDeep,
    val accentBright: Color = SkyCobalt,
    val accentDark: Color = CobaltDark,
    val accentHighlight: Color = SkyHighlight,
)

val LightSmartPalette = SmartStudentPalette(
    isDark = false,
    canvas = SoftCanvas,
    card = PureWhite,
    glassWhite = PureWhite,
    glassMint = GlassMint,
    mintSurface = MintSurface,
    softBorder = SoftBorder,
    neutralBorder = NeutralBorder,
    textPrimary = DarkNavy,
    textSecondary = SecondarySlate,
    textMuted = MutedSlate,
    emeraldText = CobaltDeep,
    lockedBg = Color(0xFFF1F5F9),
    dangerContainer = CoralLight,
    goldContainer = GoldLight,
    themeMode = AppThemeMode.LIGHT,
    accentPrimary = RoyalBlue,
    accentDeep = CobaltDeep,
    accentBright = SkyCobalt,
    accentDark = CobaltDark,
    accentHighlight = SkyHighlight,
)

val DarkSmartPalette = SmartStudentPalette(
    isDark = true,
    canvas = DarkNightCanvas,
    card = DarkCardSurface,
    glassWhite = DarkGlassCard,
    glassMint = DarkMintSurface,
    mintSurface = DarkMintElevated,
    softBorder = DarkEmeraldBorder,
    neutralBorder = DarkNeutralBorder,
    textPrimary = DarkTextPrimary,
    textSecondary = DarkTextSecondary,
    textMuted = DarkMutedSlate,
    emeraldText = Color(0xFF93C5FD),
    lockedBg = Color(0xFF1E293B),
    dangerContainer = DarkCoralContainer,
    goldContainer = DarkGoldContainer,
    themeMode = AppThemeMode.DARK,
    accentPrimary = Color(0xFF3B82F6),
    accentDeep = Color(0xFF2563EB),
    accentBright = Color(0xFF60A5FA),
    accentDark = Color(0xFF1D4ED8),
    accentHighlight = Color(0xFF93C5FD),
)

val GreenSmartPalette = SmartStudentPalette(
    isDark = false,
    canvas = GreenCanvas,
    card = GreenCardSurface,
    glassWhite = GreenGlassCard,
    glassMint = GreenGlassTint,
    mintSurface = GreenElevatedSurface,
    softBorder = GreenSoftBorder,
    neutralBorder = GreenNeutralBorder,
    textPrimary = GreenDarkText,
    textSecondary = GreenSecondaryText,
    textMuted = GreenMutedText,
    emeraldText = GreenForestDeep,
    lockedBg = Color(0xFFD6F2E0),
    dangerContainer = CoralLight,
    goldContainer = GoldLight,
    themeMode = AppThemeMode.GREEN,
    accentPrimary = GreenVibrantPrimary,
    accentDeep = GreenForestDeep,
    accentBright = GreenLuminous,
    accentDark = Color(0xFF006B35),
    accentHighlight = MintHighlight,
)

val RedSmartPalette = SmartStudentPalette(
    isDark = false,
    canvas = RedCanvas,
    card = RedCardSurface,
    glassWhite = RedGlassCard,
    glassMint = RedGlassTint,
    mintSurface = RedElevatedSurface,
    softBorder = RedSoftBorder,
    neutralBorder = RedNeutralBorder,
    textPrimary = RedTextPrimary,
    textSecondary = RedTextSecondary,
    textMuted = RedMutedText,
    emeraldText = DarkBurgundy,
    lockedBg = Color(0xFFFCE7E9),
    dangerContainer = CoralLight,
    goldContainer = RedGoldContainer,
    themeMode = AppThemeMode.RED,
    accentPrimary = RubyPrimary,
    accentDeep = CrimsonDeep,
    accentBright = BrightCrimson,
    accentDark = DarkBurgundy,
    accentHighlight = RoseHighlight,
)

val BrandSmartPalette = SmartStudentPalette(
    isDark = false,
    canvas = BrandCanvas,
    card = BrandCardSurface,
    glassWhite = BrandGlassCard,
    glassMint = BrandGlassTint,
    mintSurface = BrandElevatedSurface,
    softBorder = BrandSoftBorder,
    neutralBorder = BrandNeutralBorder,
    textPrimary = BrandTextPrimary,
    textSecondary = BrandTextSecondary,
    textMuted = BrandMutedText,
    emeraldText = BrandForestDeep,
    lockedBg = Color(0xFFE6EFE9),
    dangerContainer = CoralLight,
    goldContainer = BrandGoldLight,
    themeMode = AppThemeMode.BRAND,
    accentPrimary = BrandEmeraldPrimary,
    accentDeep = BrandForestDeep,
    accentBright = BrandLeafBright,
    accentDark = BrandForestDark,
    accentHighlight = BrandMintHighlight,
)

val LocalSmartPalette = compositionLocalOf { LightSmartPalette }
val LocalIsDarkMode = compositionLocalOf { false }
val LocalAppThemeMode = compositionLocalOf { AppThemeMode.LIGHT }
val LocalAppLanguage = compositionLocalOf { AppLanguage.ENGLISH }

private val SmartStudentLightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = PureWhite,
    primaryContainer = GlassMint,
    onPrimaryContainer = CobaltDark,
    secondary = CobaltDeep,
    onSecondary = PureWhite,
    secondaryContainer = MintSurface,
    onSecondaryContainer = CobaltDark,
    tertiary = GoldAccent,
    onTertiary = PureWhite,
    tertiaryContainer = GoldLight,
    onTertiaryContainer = DarkNavy,
    background = SoftCanvas,
    onBackground = DarkNavy,
    surface = PureWhite,
    onSurface = DarkNavy,
    surfaceVariant = GlassMint,
    onSurfaceVariant = SecondarySlate,
    outline = SoftBorder,
    outlineVariant = NeutralBorder,
    error = CoralRed,
    onError = PureWhite,
    errorContainer = CoralLight,
    onErrorContainer = CoralRed,
)

private val SmartStudentDarkColorScheme = darkColorScheme(
    primary = Color(0xFF3B82F6),
    onPrimary = PureWhite,
    primaryContainer = DarkMintSurface,
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary = Color(0xFF2563EB),
    onSecondary = PureWhite,
    secondaryContainer = DarkMintElevated,
    onSecondaryContainer = Color(0xFF93C5FD),
    tertiary = GoldAccent,
    onTertiary = DarkNightCanvas,
    tertiaryContainer = DarkGoldContainer,
    onTertiaryContainer = GoldLight,
    background = DarkNightCanvas,
    onBackground = DarkTextPrimary,
    surface = DarkCardSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkMintSurface,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkEmeraldBorder,
    outlineVariant = DarkNeutralBorder,
    error = CoralRed,
    onError = PureWhite,
    errorContainer = DarkCoralContainer,
    onErrorContainer = CoralLight,
)

private val SmartStudentGreenColorScheme = lightColorScheme(
    primary = GreenForestDeep,
    onPrimary = PureWhite,
    primaryContainer = GreenGlassTint,
    onPrimaryContainer = GreenDarkText,
    secondary = GreenVibrantPrimary,
    onSecondary = PureWhite,
    secondaryContainer = GreenElevatedSurface,
    onSecondaryContainer = GreenDarkText,
    tertiary = GoldAccent,
    onTertiary = PureWhite,
    tertiaryContainer = GoldLight,
    onTertiaryContainer = GreenDarkText,
    background = GreenCanvas,
    onBackground = GreenDarkText,
    surface = GreenCardSurface,
    onSurface = GreenDarkText,
    surfaceVariant = GreenGlassTint,
    onSurfaceVariant = GreenSecondaryText,
    outline = GreenSoftBorder,
    outlineVariant = GreenNeutralBorder,
    error = CoralRed,
    onError = PureWhite,
    errorContainer = CoralLight,
    onErrorContainer = CoralRed,
)

private val SmartStudentRedColorScheme = lightColorScheme(
    primary = CrimsonDeep,
    onPrimary = PureWhite,
    primaryContainer = RedGlassTint,
    onPrimaryContainer = DarkBurgundy,
    secondary = RubyPrimary,
    onSecondary = PureWhite,
    secondaryContainer = RedElevatedSurface,
    onSecondaryContainer = DarkBurgundy,
    tertiary = GoldAccent,
    onTertiary = PureWhite,
    tertiaryContainer = RedGoldContainer,
    onTertiaryContainer = RedTextPrimary,
    background = RedCanvas,
    onBackground = RedTextPrimary,
    surface = RedCardSurface,
    onSurface = RedTextPrimary,
    surfaceVariant = RedGlassTint,
    onSurfaceVariant = RedTextSecondary,
    outline = RedSoftBorder,
    outlineVariant = RedNeutralBorder,
    error = CoralRed,
    onError = PureWhite,
    errorContainer = CoralLight,
    onErrorContainer = CoralRed,
)

private val SmartStudentBrandColorScheme = lightColorScheme(
    primary = BrandEmeraldPrimary,
    onPrimary = PureWhite,
    primaryContainer = BrandGlassTint,
    onPrimaryContainer = BrandForestDark,
    secondary = BrandForestDeep,
    onSecondary = PureWhite,
    secondaryContainer = BrandElevatedSurface,
    onSecondaryContainer = BrandTextPrimary,
    tertiary = BrandGoldAccent,
    onTertiary = BrandTextPrimary,
    tertiaryContainer = BrandGoldLight,
    onTertiaryContainer = BrandTextPrimary,
    background = BrandCanvas,
    onBackground = BrandTextPrimary,
    surface = BrandCardSurface,
    onSurface = BrandTextPrimary,
    surfaceVariant = BrandGlassTint,
    onSurfaceVariant = BrandTextSecondary,
    outline = BrandSoftBorder,
    outlineVariant = BrandNeutralBorder,
    error = CoralRed,
    onError = PureWhite,
    errorContainer = CoralLight,
    onErrorContainer = CoralRed,
)

val SmartBorderWidth = 1.dp
val SmartBorderWidthBold = 1.dp
val SmartCardCorner = 14.dp
val SmartButtonCorner = 12.dp
val SmartChipCorner = 10.dp

val SmartStudentShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(18.dp),
)

@Composable
fun SmartStudentTheme(
    darkTheme: Boolean = false,
    themeMode: AppThemeMode = if (darkTheme) AppThemeMode.DARK else AppThemeMode.LIGHT,
    language: AppLanguage = AppLanguage.ENGLISH,
    content: @Composable () -> Unit,
) {
    val palette = when (themeMode) {
        AppThemeMode.LIGHT -> LightSmartPalette
        AppThemeMode.DARK -> DarkSmartPalette
        AppThemeMode.GREEN -> GreenSmartPalette
        AppThemeMode.RED -> RedSmartPalette
        AppThemeMode.BRAND -> BrandSmartPalette
    }
    val colorScheme = when (themeMode) {
        AppThemeMode.LIGHT -> SmartStudentLightColorScheme
        AppThemeMode.DARK -> SmartStudentDarkColorScheme
        AppThemeMode.GREEN -> SmartStudentGreenColorScheme
        AppThemeMode.RED -> SmartStudentRedColorScheme
        AppThemeMode.BRAND -> SmartStudentBrandColorScheme
    }
    val layoutDirection = if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    val strings = stringsFor(language)
    val extStrings = extendedStringsFor(language)

    CompositionLocalProvider(
        LocalIsDarkMode provides themeMode.isDark,
        LocalAppThemeMode provides themeMode,
        LocalAppLanguage provides language,
        LocalSmartPalette provides palette,
        LocalAppStrings provides strings,
        LocalExtendedStrings provides extStrings,
        LocalLayoutDirection provides layoutDirection,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = SmartStudentTypography,
            shapes = SmartStudentShapes,
            content = content,
        )
    }
}
