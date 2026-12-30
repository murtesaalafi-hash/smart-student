package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Login
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*
import com.example.ui.components.*
import com.example.ui.localization.LocalAppStrings
import com.example.ui.theme.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.util.ContactLinks
import com.example.util.CountryCodeCatalog
import com.example.util.CountryCodeOption
import com.example.util.InternationalPhoneUtils

@Composable
fun AuthScreen(
    authMode: AuthMode,
    rememberMe: Boolean,
    rememberedCountryCode: String,
    rememberedPhone: String,
    savedAccounts: List<RegisteredAccount>,
    authErrorMessage: String?,
    isAuthLoading: Boolean,
    selectedLanguage: AppLanguage,
    isDarkMode: Boolean,
    themeMode: AppThemeMode = if (isDarkMode) AppThemeMode.DARK else AppThemeMode.LIGHT,
    showForgotPasswordDialog: Boolean,
    resetChallengeSent: Boolean,
    resetChallengeMessage: String?,
    resetDevVerificationCode: String?,
    preferredRegisterGrade: GradeLevel? = null,
    referralEnabled: Boolean = true,
    referralRemainingLabel: String = "",
    paymentEnabled: Boolean = true,
    registrationEnabled: Boolean = true,
    showTelegramBanner: Boolean = true,
    telegramChannelHandle: String = ContactLinks.TELEGRAM_CHANNEL_HANDLE,
    telegramChannelUrl: String = ContactLinks.TELEGRAM_CHANNEL_URL,
    onLookupReferralOwner: (String) -> String? = { null },
    onSwitchMode: (AuthMode) -> Unit,
    onBack: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onCycleThemeMode: () -> Unit,
    onLogin: (countryCode: String, phoneRaw: String, password: String, rememberMe: Boolean) -> Unit,
    onRegister: (
        firstName: String,
        lastName: String,
        email: String,
        countryCode: String,
        phoneRaw: String,
        grade: GradeLevel,
        stream: AcademicStream,
        gender: Gender,
        schoolName: String,
        password: String,
        confirmPassword: String,
        rememberMe: Boolean,
        subscriptionPackage: SubscriptionPackage,
        referralCode: String,
    ) -> Unit,
    onOpenForgotPassword: (Boolean) -> Unit,
    onRequestPasswordReset: (countryCode: String, phoneRaw: String) -> Unit,
    onConfirmPasswordReset: (
        countryCode: String,
        phoneRaw: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ) -> Unit,
    onClearError: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit = {},
    onOpenTerms: () -> Unit = {},
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current

    BackHandler {
        if (authMode == AuthMode.REGISTER) {
            onSwitchMode(AuthMode.LOGIN)
        } else {
            onBack()
        }
    }

    // Login state (phone + password only)
    var loginCountry by remember(rememberedCountryCode) {
        mutableStateOf(CountryCodeCatalog.findByDialCode(rememberedCountryCode))
    }
    var loginPhone by remember(rememberedPhone) { mutableStateOf(rememberedPhone) }
    var loginPassword by remember { mutableStateOf("") }
    var loginPasswordVisible by remember { mutableStateOf(false) }
    var rememberChecked by remember(rememberMe) { mutableStateOf(rememberMe) }

    // Register state
    var regFirstName by remember { mutableStateOf("") }
    var regLastName by remember { mutableStateOf("") }
    var regEmail by remember { mutableStateOf("") }
    var regCountry by remember { mutableStateOf(CountryCodeCatalog.default) }
    var regPhone by remember { mutableStateOf("") }
    var regGender by remember { mutableStateOf(Gender.MALE) }
    var regGrade by remember(preferredRegisterGrade, authMode) {
        mutableStateOf(preferredRegisterGrade ?: GradeLevel.GRADE_12)
    }
    var regStream by remember(regGrade) {
        mutableStateOf(AcademicStream.availableFor(regGrade).first())
    }
    var regSchool by remember { mutableStateOf("") }
    var regPassword by remember { mutableStateOf("") }
    var regConfirmPassword by remember { mutableStateOf("") }
    var regPasswordVisible by remember { mutableStateOf(false) }
    var regConfirmVisible by remember { mutableStateOf(false) }
    var gradeMenuExpanded by remember { mutableStateOf(false) }
    var pickingCountryForRegister by remember { mutableStateOf<Boolean?>(null) }
    var regSubscriptionPackage by remember { mutableStateOf(SubscriptionPackage.BASIC) }
    var regReferralCode by remember { mutableStateOf("") }
    var acceptedPrivacyPolicy by remember { mutableStateOf(false) }
    var privacyConsentError by remember { mutableStateOf(false) }

    SmartStudentWaveBackground(applyStatusBarPadding = false) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Theme-matched Header (Theme & Language reside strictly in Settings)
            SmartBlueCurvedHeader(
                title = "Smart Student",
                centerTitle = true,
                onBack = onBack,
                backTestTag = "auth_back_button",
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .padding(horizontal = ScreenBorderMargin, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Centered Cap Emblem + Bold Heading matching Panels 3 & 4
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    SmartStudentBrandEmblem(size = 76.dp)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (authMode == AuthMode.LOGIN) "Welcome Back!" else "Create Your Account",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold,
                        ),
                        color = palette.textPrimary,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = if (authMode == AuthMode.LOGIN) {
                            strings.welcomeBackSubtitle
                        } else {
                            strings.createAccountSubtitle
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textSecondary,
                        textAlign = TextAlign.Center,
                    )
                }

                // Square Mode Switcher Tabs (Login | Register)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    color = palette.card,
                    border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.55f)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(5.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        listOf(
                            AuthMode.LOGIN to strings.loginAction,
                            AuthMode.REGISTER to strings.registerButton,
                        ).forEach { (mode, title) ->
                            val selected = authMode == mode
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("auth_mode_tab_${mode.name.lowercase()}"),
                                shape = RoundedCornerShape(4.dp),
                                color = if (selected) palette.accentPrimary else Color.Transparent,
                                onClick = { if (!isAuthLoading) onSwitchMode(mode) },
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 12.dp)) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = if (selected) PureWhite else palette.textSecondary,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                    }
                }

                AnimatedContent(
                    targetState = authMode,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "auth_mode_form",
                ) { mode ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        if (authErrorMessage != null) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.dangerContainer,
                                border = BorderStroke(1.dp, CoralRed.copy(alpha = 0.70f)),
                                modifier = Modifier.testTag("auth_error_banner"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Icon(Icons.Rounded.Error, null, tint = CoralRed, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = authErrorMessage,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CoralRed,
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                            }
                        }

                        if (mode == AuthMode.LOGIN) {
                            PhoneNumberInputCard(
                                country = loginCountry,
                                phoneRaw = loginPhone,
                                onSelectCountryClick = { pickingCountryForRegister = false },
                                onPhoneChange = {
                                    loginPhone = it
                                    onClearError()
                                },
                                placeholder = "Phone number or Email",
                                allowEmail = true,
                                inputTestTag = "login_phone_input",
                            )

                            FramedAuthInputBox(
                                value = loginPassword,
                                onValueChange = {
                                    loginPassword = it
                                    onClearError()
                                },
                                placeholder = strings.passwordLabel,
                                leadingIcon = Icons.Rounded.Lock,
                                isPassword = true,
                                passwordVisible = loginPasswordVisible,
                                onTogglePasswordVisible = { loginPasswordVisible = !loginPasswordVisible },
                                imeAction = ImeAction.Done,
                                testTag = "login_password_input",
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { rememberChecked = !rememberChecked }
                                        .padding(end = 6.dp),
                                ) {
                                    Checkbox(
                                        checked = rememberChecked,
                                        onCheckedChange = { rememberChecked = it },
                                        colors = CheckboxDefaults.colors(checkedColor = palette.accentPrimary),
                                    )
                                    Text(
                                        text = strings.rememberMeLabel,
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                                        color = palette.textSecondary,
                                    )
                                }

                                Text(
                                    text = strings.forgotPasswordLabel,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = palette.accentPrimary,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { onOpenForgotPassword(true) }
                                        .padding(horizontal = 6.dp, vertical = 6.dp)
                                        .testTag("auth_forgot_password_button"),
                                )
                            }

                            AuthSubmitButton(
                                text = strings.loginButton,
                                icon = Icons.AutoMirrored.Rounded.Login,
                                isLoading = isAuthLoading,
                                onClick = {
                                    onLogin(loginCountry.dialCode, loginPhone, loginPassword, rememberChecked)
                                },
                                testTag = "auth_login_submit_button",
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                TextButton(
                                    onClick = onOpenPrivacyPolicy,
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("auth_login_privacy_policy_link"),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                ) {
                                    Text(
                                        text = "Privacy Policy",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = palette.accentPrimary,
                                    )
                                }
                                Text(
                                    text = "•",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                )
                                TextButton(
                                    onClick = onOpenTerms,
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("auth_login_terms_link"),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                ) {
                                    Text(
                                        text = "Terms of Service",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = palette.accentPrimary,
                                    )
                                }
                            }

                            if (savedAccounts.isNotEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = palette.card,
                                    border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.55f)),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Rounded.VerifiedUser, null, tint = palette.accentPrimary, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = "Recent Student Accounts",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                        savedAccounts.take(3).forEach { acc ->
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = palette.glassMint,
                                                border = BorderStroke(1.dp, palette.softBorder),
                                                onClick = {
                                                    val (cc, local) = InternationalPhoneUtils.splitCountryAndLocal(acc.phoneNumber)
                                                    loginCountry = cc
                                                    loginPhone = local
                                                    onClearError()
                                                },
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 10.dp, vertical = 9.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                ) {
                                                    Text(
                                                        text = "${acc.fullName} • ${acc.grade.label} • ${acc.phoneNumber}",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = palette.textPrimary,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                        modifier = Modifier.weight(1f),
                                                    )
                                                    Icon(Icons.Rounded.TouchApp, null, tint = palette.accentPrimary, modifier = Modifier.size(15.dp))
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(Modifier.height(4.dp))
                            AuthFooterSwitchRow(
                                promptText = strings.dontHaveAccount,
                                actionText = strings.registerNowAction,
                                onClick = { onSwitchMode(AuthMode.REGISTER) },
                            )
                        } else {
                            // REGISTRATION PAGE (First Name, Last Name, Email, Country, Phone, Grade, Stream, Gender, Age, School, Password, Confirm)
                            if (preferredRegisterGrade != null) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = palette.glassMint,
                                    border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.65f)),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(Icons.Rounded.LockOpen, null, tint = palette.accentPrimary, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = "Register under ${preferredRegisterGrade.label} to unlock its courses.",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = palette.emeraldText,
                                        )
                                    }
                                }
                            }

                            FramedAuthInputBox(
                                value = regFirstName,
                                onValueChange = {
                                    regFirstName = it
                                    onClearError()
                                },
                                placeholder = "First Name",
                                leadingIcon = Icons.Rounded.PersonOutline,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "register_first_name_input",
                            )

                            FramedAuthInputBox(
                                value = regLastName,
                                onValueChange = {
                                    regLastName = it
                                    onClearError()
                                },
                                placeholder = "Last Name",
                                leadingIcon = Icons.Rounded.Badge,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "register_last_name_input",
                            )

                            FramedAuthInputBox(
                                value = regEmail,
                                onValueChange = {
                                    regEmail = it
                                    onClearError()
                                },
                                placeholder = "Email Address (Optional)",
                                leadingIcon = Icons.Rounded.Email,
                                keyboardType = KeyboardType.Email,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "register_email_input",
                            )

                            // Country selector row
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, palette.softBorder),
                                onClick = { pickingCountryForRegister = true },
                                modifier = Modifier.fillMaxWidth().testTag("register_country_selector"),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 13.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    AuthIconBadge(icon = Icons.Rounded.LocationOn)
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Country",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.textSecondary,
                                        )
                                        Text(
                                            text = "${regCountry.flag} ${regCountry.name} (${regCountry.dialCode})",
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                    }
                                    Icon(Icons.Rounded.ArrowDropDown, "Choose country", tint = palette.textSecondary)
                                }
                            }

                            PhoneNumberInputCard(
                                country = regCountry,
                                phoneRaw = regPhone,
                                onSelectCountryClick = { pickingCountryForRegister = true },
                                onPhoneChange = {
                                    regPhone = it
                                    onClearError()
                                },
                                placeholder = strings.ethiopiaPhoneLabel,
                                inputTestTag = "register_phone_input",
                            )

                            // Select Grade Dropdown Card
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, palette.softBorder),
                                onClick = { gradeMenuExpanded = true },
                                modifier = Modifier.fillMaxWidth().testTag("register_grade_selector"),
                            ) {
                                Box {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 13.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        AuthIconBadge(icon = Icons.Rounded.School)
                                        Spacer(Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = strings.selectGradeLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.textSecondary,
                                            )
                                            Text(
                                                text = regGrade.label,
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                        Icon(Icons.Rounded.ArrowDropDown, "Choose grade", tint = palette.textSecondary)
                                    }
                                    DropdownMenu(
                                        expanded = gradeMenuExpanded,
                                        onDismissRequest = { gradeMenuExpanded = false },
                                    ) {
                                        GradeLevel.entries.forEach { g ->
                                            DropdownMenuItem(
                                                text = { Text(g.label) },
                                                onClick = {
                                                    regGrade = g
                                                    regStream = AcademicStream.availableFor(g).first()
                                                    gradeMenuExpanded = false
                                                },
                                            )
                                        }
                                    }
                                }
                            }

                            if (regGrade == GradeLevel.GRADE_11 || regGrade == GradeLevel.GRADE_12) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = palette.card,
                                    border = BorderStroke(1.dp, palette.softBorder),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            AuthIconBadge(icon = Icons.Rounded.AccountTree)
                                            Spacer(Modifier.width(10.dp))
                                            Text(
                                                text = "Academic Stream",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = palette.textPrimary,
                                            )
                                        }
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        ) {
                                            AcademicStream.availableFor(regGrade).forEach { stream ->
                                                val selected = regStream == stream
                                                Surface(
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .heightIn(min = 46.dp)
                                                        .testTag("register_stream_${stream.name.lowercase()}"),
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = if (selected) palette.accentPrimary else palette.glassMint,
                                                    border = BorderStroke(
                                                        2.dp,
                                                        if (selected) palette.accentPrimary else palette.softBorder,
                                                    ),
                                                    onClick = { regStream = stream },
                                                ) {
                                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp)) {
                                                        Text(
                                                            text = stream.shortLabel,
                                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                            color = if (selected) PureWhite else palette.textPrimary,
                                                            textAlign = TextAlign.Center,
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Gender Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Gender.entries.forEach { gender ->
                                    val selected = regGender == gender
                                    val label = if (gender == Gender.MALE) strings.maleLabel else strings.femaleLabel
                                    val icon = if (gender == Gender.MALE) Icons.Rounded.Male else Icons.Rounded.Female
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 50.dp)
                                            .testTag("register_gender_${gender.name.lowercase()}"),
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (selected) palette.accentPrimary else palette.card,
                                        border = BorderStroke(
                                            2.dp,
                                            if (selected) palette.accentPrimary else palette.softBorder,
                                        ),
                                        onClick = { regGender = gender },
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(vertical = 13.dp, horizontal = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center,
                                        ) {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = label,
                                                tint = if (selected) PureWhite else palette.accentPrimary,
                                                modifier = Modifier.size(19.dp),
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = if (selected) PureWhite else palette.textPrimary,
                                            )
                                        }
                                    }
                                }
                            }

                            FramedAuthInputBox(
                                value = regSchool,
                                onValueChange = { regSchool = it },
                                placeholder = strings.schoolOptionalLabel,
                                leadingIcon = Icons.Rounded.Apartment,
                                testTag = "register_school_input",
                            )

                            FramedAuthInputBox(
                                value = regPassword,
                                onValueChange = {
                                    regPassword = it
                                    onClearError()
                                },
                                placeholder = strings.passwordLabel,
                                leadingIcon = Icons.Rounded.Lock,
                                isPassword = true,
                                passwordVisible = regPasswordVisible,
                                onTogglePasswordVisible = { regPasswordVisible = !regPasswordVisible },
                                testTag = "register_password_input",
                            )

                            FramedAuthInputBox(
                                value = regConfirmPassword,
                                onValueChange = {
                                    regConfirmPassword = it
                                    onClearError()
                                },
                                placeholder = strings.confirmPasswordLabel,
                                leadingIcon = Icons.Rounded.LockReset,
                                isPassword = true,
                                passwordVisible = regConfirmVisible,
                                onTogglePasswordVisible = { regConfirmVisible = !regConfirmVisible },
                                imeAction = ImeAction.Done,
                                testTag = "register_confirm_password_input",
                            )

                            // Subscription Package Selector Card (hidden when admin disables payments)
                            if (paymentEnabled) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, palette.softBorder),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        AuthIconBadge(icon = Icons.Rounded.WorkspacePremium)
                                        Spacer(Modifier.width(10.dp))
                                        Text(
                                            text = "Choose Subscription Package",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = palette.textPrimary,
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        SubscriptionPackage.entries.forEach { pkg ->
                                            val selected = regSubscriptionPackage == pkg
                                            Surface(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .heightIn(min = 72.dp)
                                                    .testTag("register_package_${pkg.name.lowercase()}"),
                                                shape = RoundedCornerShape(6.dp),
                                                color = if (selected) palette.accentPrimary else palette.glassMint,
                                                border = BorderStroke(
                                                    2.dp,
                                                    if (selected) palette.accentPrimary else palette.softBorder,
                                                ),
                                                onClick = { regSubscriptionPackage = pkg },
                                            ) {
                                                Column(
                                                    modifier = Modifier.padding(10.dp),
                                                    verticalArrangement = Arrangement.Center,
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                ) {
                                                    Text(
                                                        text = pkg.label,
                                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                        color = if (selected) PureWhite else palette.textPrimary,
                                                        textAlign = TextAlign.Center,
                                                    )
                                                    Spacer(Modifier.height(2.dp))
                                                    Text(
                                                        text = "${pkg.priceBirr} Birr",
                                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                                        color = if (selected) PureWhite else palette.accentPrimary,
                                                        textAlign = TextAlign.Center,
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    Text(
                                        text = regSubscriptionPackage.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                    )
                                }
                            }
                            }

                            // Optional Referral / Commission Code Input (Never required)
                            if (referralEnabled) {
                                val normalizedRefInput = com.example.data.ReferralCodeGenerator.normalizeCode(regReferralCode)
                                val matchedOwnerName = remember(normalizedRefInput, savedAccounts) {
                                    if (normalizedRefInput.length >= 4) {
                                        onLookupReferralOwner(normalizedRefInput)
                                            ?: savedAccounts.firstOrNull {
                                                com.example.data.ReferralCodeGenerator.normalizeCode(it.referralCode) == normalizedRefInput
                                            }?.fullName
                                    } else {
                                        null
                                    }
                                }
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = palette.card,
                                    border = BorderStroke(
                                        1.8.dp,
                                        when {
                                            matchedOwnerName != null -> PrimaryGreen
                                            normalizedRefInput.isNotEmpty() -> GoldAccent.copy(alpha = 0.75f)
                                            else -> palette.softBorder
                                        },
                                    ),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            ) {
                                                AuthIconBadge(icon = Icons.Rounded.CardGiftcard)
                                                Text(
                                                    text = "Referral / Commission Code (Optional)",
                                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                    color = palette.textPrimary,
                                                )
                                            }
                                            if (referralRemainingLabel.isNotBlank()) {
                                                Text(
                                                    text = referralRemainingLabel,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                                    color = palette.emeraldText,
                                                )
                                            }
                                        }
                                        OutlinedTextField(
                                            value = regReferralCode,
                                            onValueChange = { next ->
                                                regReferralCode = next.uppercase().filter { it.isLetterOrDigit() }.take(8)
                                            },
                                            placeholder = {
                                                Text(
                                                    text = "e.g. YAD482 (Leave blank if none)",
                                                    color = palette.textMuted,
                                                )
                                            },
                                            singleLine = true,
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Rounded.ConfirmationNumber,
                                                    contentDescription = "Referral code",
                                                    tint = if (matchedOwnerName != null) PrimaryGreen else GoldAccent,
                                                )
                                            },
                                            trailingIcon = if (regReferralCode.isNotEmpty()) {
                                                {
                                                    IconButton(onClick = { regReferralCode = "" }) {
                                                        Icon(Icons.Rounded.Close, "Clear referral code", tint = palette.textSecondary)
                                                    }
                                                }
                                            } else null,
                                            shape = RoundedCornerShape(6.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("register_referral_code_input"),
                                        )
                                        when {
                                            matchedOwnerName != null -> {
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = PrimaryGreen.copy(alpha = 0.14f),
                                                    border = BorderStroke(1.dp, PrimaryGreen.copy(alpha = 0.55f)),
                                                ) {
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                    ) {
                                                        Icon(Icons.Rounded.CheckCircle, null, tint = PrimaryGreen, modifier = Modifier.size(16.dp))
                                                        Text(
                                                            text = "Valid code • Commission owner: $matchedOwnerName",
                                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                            color = palette.emeraldText,
                                                        )
                                                    }
                                                }
                                            }
                                            normalizedRefInput.length >= 6 -> {
                                                Text(
                                                    text = "Code not found yet — you can still register without a referral code.",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = GoldAccent,
                                                )
                                            }
                                            else -> {
                                                Text(
                                                    text = "Not required. Enter a friend's 3-letter + 3-digit code if someone invited you.",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.textSecondary,
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Official Telegram Channel prompt during registration
                            if (showTelegramBanner) {
                                val regContext = LocalContext.current
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("register_telegram_channel_card"),
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.accentPrimary.copy(alpha = 0.08f),
                                    border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.55f)),
                                    onClick = { ContactLinks.openUrl(regContext, telegramChannelUrl) },
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = palette.accentPrimary,
                                            modifier = Modifier.size(42.dp),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Campaign,
                                                    contentDescription = "Telegram channel",
                                                    tint = PureWhite,
                                                    modifier = Modifier.size(22.dp),
                                                )
                                            }
                                        }
                                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(
                                                text = "Join Our Official Telegram Channel",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                                color = palette.textPrimary,
                                            )
                                            Text(
                                                text = "Auto-opens after sign-up • $telegramChannelHandle",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.accentPrimary,
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.Rounded.OpenInNew,
                                            contentDescription = "Open Telegram channel",
                                            tint = palette.accentPrimary,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                }
                            }

                            if (!registrationEnabled) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp),
                                    color = CoralRed.copy(alpha = 0.12f),
                                    border = BorderStroke(1.4.dp, CoralRed.copy(alpha = 0.6f)),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Icon(Icons.Rounded.PauseCircleOutline, contentDescription = null, tint = CoralRed, modifier = Modifier.size(20.dp))
                                        Text(
                                            text = "New student registration is temporarily paused by admin.",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = CoralRed,
                                        )
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = palette.card,
                                border = BorderStroke(
                                    1.dp,
                                    if (privacyConsentError) CoralRed else palette.softBorder,
                                ),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(6.dp))
                                            .clickable {
                                                acceptedPrivacyPolicy = !acceptedPrivacyPolicy
                                                if (acceptedPrivacyPolicy) privacyConsentError = false
                                            }
                                            .heightIn(min = 48.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Checkbox(
                                            checked = acceptedPrivacyPolicy,
                                            onCheckedChange = { checked ->
                                                acceptedPrivacyPolicy = checked
                                                if (checked) privacyConsentError = false
                                            },
                                            modifier = Modifier.testTag("auth_register_privacy_checkbox"),
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text(
                                            text = "I have read and agree to the Privacy Policy and Terms of Service. Your details are used only to manage your student account and progress.",
                                            style = MaterialTheme.typography.bodySmall.copy(lineHeight = 16.sp),
                                            color = palette.textPrimary,
                                            modifier = Modifier.weight(1f),
                                        )
                                    }
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        TextButton(
                                            onClick = onOpenPrivacyPolicy,
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("auth_register_privacy_policy_link"),
                                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                                        ) {
                                            Text(
                                                text = "Privacy Policy",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = palette.accentPrimary,
                                            )
                                        }
                                        Text(
                                            text = "•",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.textSecondary,
                                        )
                                        TextButton(
                                            onClick = onOpenTerms,
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("auth_register_terms_link"),
                                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                                        ) {
                                            Text(
                                                text = "Terms of Service",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = palette.accentPrimary,
                                            )
                                        }
                                    }
                                    if (privacyConsentError) {
                                        Text(
                                            text = "Please accept the Privacy Policy and Terms of Service to register.",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = CoralRed,
                                            modifier = Modifier.padding(start = 12.dp, bottom = 4.dp),
                                        )
                                    }
                                }
                            }

                            AuthSubmitButton(
                                text = strings.registerButton,
                                icon = Icons.Rounded.PersonAdd,
                                isLoading = isAuthLoading,
                                onClick = {
                                    if (!registrationEnabled) return@AuthSubmitButton
                                    if (!acceptedPrivacyPolicy) {
                                        privacyConsentError = true
                                        return@AuthSubmitButton
                                    }
                                    onRegister(
                                        regFirstName,
                                        regLastName,
                                        regEmail,
                                        regCountry.dialCode,
                                        regPhone,
                                        regGrade,
                                        regStream,
                                        regGender,
                                        regSchool,
                                        regPassword,
                                        regConfirmPassword,
                                        rememberChecked,
                                        if (paymentEnabled) regSubscriptionPackage else SubscriptionPackage.BASIC,
                                        regReferralCode,
                                    )
                                },
                                testTag = "auth_register_submit_button",
                            )

                            AuthFooterSwitchRow(
                                promptText = strings.alreadyHaveAccount,
                                actionText = strings.loginAction,
                                onClick = { onSwitchMode(AuthMode.LOGIN) },
                            )
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }

    pickingCountryForRegister?.let { isForRegister ->
        CountryCodePickerDialog(
            selected = if (isForRegister) regCountry else loginCountry,
            onSelect = { chosen ->
                if (isForRegister) regCountry = chosen else loginCountry = chosen
                pickingCountryForRegister = null
            },
            onDismiss = { pickingCountryForRegister = null },
        )
    }

    if (showForgotPasswordDialog) {
        PasswordResetDialog(
            initialCountry = loginCountry,
            initialPhone = loginPhone,
            isLoading = isAuthLoading,
            resetChallengeSent = resetChallengeSent,
            resetChallengeMessage = resetChallengeMessage,
            resetDevVerificationCode = resetDevVerificationCode,
            errorMessage = authErrorMessage,
            onRequestCode = onRequestPasswordReset,
            onConfirmReset = onConfirmPasswordReset,
            onDismiss = { onOpenForgotPassword(false) },
        )
    }
}

@Composable
private fun PhoneNumberInputCard(
    country: CountryCodeOption,
    phoneRaw: String,
    onSelectCountryClick: () -> Unit,
    onPhoneChange: (String) -> Unit,
    placeholder: String,
    allowEmail: Boolean = false,
    inputTestTag: String,
) {
    val palette = LocalSmartPalette.current
    val isEmailMode = allowEmail && phoneRaw.contains('@')
    val normalized = if (!isEmailMode) InternationalPhoneUtils.normalizeE164(phoneRaw, country.dialCode) else null
    val preview = if (!isEmailMode) InternationalPhoneUtils.formatDisplay(phoneRaw, country.dialCode) else null
    val isValid = normalized != null || (isEmailMode && phoneRaw.trim().contains('.') && !phoneRaw.contains(' '))

    Surface(
        shape = RoundedCornerShape(6.dp),
        color = palette.card,
        border = BorderStroke(
            width = 1.dp,
            color = if (isValid) palette.accentPrimary else palette.softBorder,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AuthIconBadge(icon = if (isEmailMode) Icons.Rounded.Email else Icons.Rounded.Phone)
                Spacer(Modifier.width(10.dp))
                if (!isEmailMode) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = palette.glassMint,
                        border = BorderStroke(1.dp, palette.softBorder),
                        onClick = onSelectCountryClick,
                        modifier = Modifier.testTag("${inputTestTag}_country_code"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "${country.flag} ${country.dialCode}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = palette.accentPrimary,
                            )
                            Icon(
                                imageVector = Icons.Rounded.ArrowDropDown,
                                contentDescription = "Select country code",
                                tint = palette.accentPrimary,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                    Spacer(Modifier.width(10.dp))
                }
                Box(modifier = Modifier.weight(1f)) {
                    if (phoneRaw.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    BasicTextField(
                        value = phoneRaw,
                        onValueChange = { input ->
                            if (allowEmail) {
                                if (input.length <= 64) onPhoneChange(input)
                            } else {
                                val filtered = input.filter { ch -> ch.isDigit() || ch == '+' || ch == ' ' || ch == '-' || ch == '(' || ch == ')' }
                                if (filtered.length <= 20) onPhoneChange(filtered)
                            }
                        },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Medium,
                        ),
                        cursorBrush = SolidColor(palette.accentPrimary),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = if (allowEmail) KeyboardType.Text else KeyboardType.Phone,
                            imeAction = ImeAction.Next,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag(inputTestTag),
                    )
                }
                if (isValid) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Valid contact identifier",
                        tint = palette.accentPrimary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Text(
                text = when {
                    isEmailMode -> "Email: ${phoneRaw.trim()}"
                    preview != null -> "${country.name}: $preview"
                    allowEmail -> "${country.name} (${country.dialCode}) or enter your email address"
                    else -> "${country.name} (${country.dialCode}) • Enter digits without spaces"
                },
                style = MaterialTheme.typography.labelSmall,
                color = if (isValid) palette.accentPrimary else palette.textSecondary,
                modifier = Modifier.padding(start = 46.dp),
            )
        }
    }
}

@Composable
private fun AuthSubmitButton(
    text: String,
    icon: ImageVector,
    isLoading: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 58.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(6.dp),
        color = palette.accentPrimary,
        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f)),
        enabled = true,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = PureWhite, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, fontWeight = FontWeight.Bold),
                color = PureWhite,
            )
        }
    }
}

@Composable
private fun CountryCodePickerDialog(
    selected: CountryCodeOption,
    onSelect: (CountryCodeOption) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = palette.canvas,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding(),
            ) {
                SmartBlueCurvedHeader(
                    title = "Select Country Code",
                    subtitle = "Choose your phone dialing prefix",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "country_picker_back_button",
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = ScreenBorderMargin, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    CountryCodeCatalog.entries.forEach { option ->
                        val isSelected = option.dialCode == selected.dialCode
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) palette.glassMint else palette.card,
                            border = BorderStroke(
                                if (isSelected) 2.dp else 1.5.dp,
                                if (isSelected) palette.accentPrimary else palette.softBorder,
                            ),
                            onClick = { onSelect(option) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(option.flag, fontSize = 22.sp)
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = option.name,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = palette.textPrimary,
                                    modifier = Modifier.weight(1f),
                                )
                                Text(
                                    text = option.dialCode,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = palette.accentPrimary,
                                )
                                if (isSelected) {
                                    Spacer(Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Selected",
                                        tint = palette.accentPrimary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PasswordResetDialog(
    initialCountry: CountryCodeOption,
    initialPhone: String,
    isLoading: Boolean,
    resetChallengeSent: Boolean,
    resetChallengeMessage: String?,
    resetDevVerificationCode: String?,
    errorMessage: String?,
    onRequestCode: (countryCode: String, phoneRaw: String) -> Unit,
    onConfirmReset: (
        countryCode: String,
        phoneRaw: String,
        verificationCode: String,
        newPassword: String,
        confirmPassword: String,
    ) -> Unit,
    onDismiss: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    val strings = LocalAppStrings.current
    var country by remember(initialCountry) { mutableStateOf(initialCountry) }
    var phone by remember(initialPhone) { mutableStateOf(initialPhone) }
    var code by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showCountryPicker by remember { mutableStateOf(false) }

    LaunchedEffect(resetDevVerificationCode) {
        if (!resetDevVerificationCode.isNullOrBlank() && code.isBlank()) {
            code = resetDevVerificationCode
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = palette.canvas,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding(),
            ) {
                SmartBlueCurvedHeader(
                    title = strings.resetPasswordTitle,
                    subtitle = "Recover access to your Smart Student account",
                    centerTitle = false,
                    onBack = onDismiss,
                    backTestTag = "reset_password_back_button",
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = ScreenBorderMargin, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.softBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PhoneNumberInputCard(
                                country = country,
                                phoneRaw = phone,
                                onSelectCountryClick = { showCountryPicker = true },
                                onPhoneChange = { phone = it },
                                placeholder = "Phone number or Email",
                                allowEmail = true,
                                inputTestTag = "reset_phone_input",
                            )

                            if (!resetChallengeSent) {
                                Text(
                                    text = if (phone.contains('@')) {
                                        "Enter your registered email address to receive a Firebase password reset link."
                                    } else {
                                        "Enter your registered phone number to receive a 6-digit SMS verification code, or enter your email."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary,
                                )
                            } else {
                                if (resetChallengeMessage != null) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = palette.glassMint,
                                        border = BorderStroke(1.dp, palette.accentPrimary.copy(alpha = 0.65f)),
                                    ) {
                                        Text(
                                            text = resetChallengeMessage + (resetDevVerificationCode?.let { "\nCode: $it" } ?: ""),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.emeraldText,
                                            modifier = Modifier.padding(12.dp),
                                        )
                                    }
                                }
                                if (!phone.contains('@')) {
                                    OutlinedTextField(
                                        value = code,
                                        onValueChange = { input ->
                                            val clean = input.filter { it.isDigit() }
                                            if (clean.length <= 6) code = clean
                                        },
                                        label = { Text("6-Digit Verification Code") },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        modifier = Modifier.fillMaxWidth().testTag("reset_code_input"),
                                    )
                                    OutlinedTextField(
                                        value = newPassword,
                                        onValueChange = { newPassword = it },
                                        label = { Text(strings.newPasswordLabel) },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        visualTransformation = PasswordVisualTransformation(),
                                        modifier = Modifier.fillMaxWidth().testTag("reset_new_password_input"),
                                    )
                                    OutlinedTextField(
                                        value = confirmPassword,
                                        onValueChange = { confirmPassword = it },
                                        label = { Text(strings.confirmPasswordLabel) },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        visualTransformation = PasswordVisualTransformation(),
                                        modifier = Modifier.fillMaxWidth().testTag("reset_confirm_password_input"),
                                    )
                                }
                            }

                            if (errorMessage != null) {
                                Text(
                                    text = errorMessage,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = CoralRed,
                                )
                            }
                        }
                    }
                }
                Surface(
                    color = palette.card,
                    shadowElevation = 1.5.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = ScreenBorderMargin, vertical = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        SecondaryGreenButton(
                            text = strings.cancelLabel,
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f),
                            height = 50.dp,
                        )
                        if (!resetChallengeSent) {
                            PrimaryGreenButton(
                                text = if (phone.contains('@')) "Send Reset Link" else "Send Code",
                                showTrailingArrow = false,
                                enabled = true,
                                onClick = { onRequestCode(country.dialCode, phone) },
                                modifier = Modifier.weight(1.3f),
                                height = 50.dp,
                                testTag = "reset_send_code_button",
                            )
                        } else if (phone.contains('@')) {
                            PrimaryGreenButton(
                                text = strings.doneLabel,
                                showTrailingArrow = false,
                                onClick = onDismiss,
                                modifier = Modifier.weight(1.3f),
                                height = 50.dp,
                                testTag = "reset_confirm_button",
                            )
                        } else {
                            PrimaryGreenButton(
                                text = strings.resetPasswordAction,
                                showTrailingArrow = false,
                                enabled = true,
                                onClick = {
                                    onConfirmReset(country.dialCode, phone, code, newPassword, confirmPassword)
                                },
                                modifier = Modifier.weight(1.3f),
                                height = 50.dp,
                                testTag = "reset_confirm_button",
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCountryPicker) {
        CountryCodePickerDialog(
            selected = country,
            onSelect = {
                country = it
                showCountryPicker = false
            },
            onDismiss = { showCountryPicker = false },
        )
    }
}

@Composable
private fun FramedAuthInputBox(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePasswordVisible: (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    testTag: String? = null,
) {
    val palette = LocalSmartPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = palette.card,
        border = BorderStroke(1.dp, if (value.isNotEmpty()) palette.accentPrimary else palette.softBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AuthIconBadge(icon = leadingIcon)
            Spacer(Modifier.width(12.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Medium,
                    ),
                    cursorBrush = SolidColor(palette.accentPrimary),
                    visualTransformation = if (isPassword && !passwordVisible) {
                        PasswordVisualTransformation()
                    } else {
                        VisualTransformation.None
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = if (isPassword) KeyboardType.Password else keyboardType,
                        imeAction = imeAction,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
                )
            }
            if (isPassword && onTogglePasswordVisible != null) {
                IconButton(
                    onClick = onTogglePasswordVisible,
                    modifier = Modifier.size(36.dp),
                ) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                        tint = palette.textSecondary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun AuthIconBadge(icon: ImageVector) {
    val palette = LocalSmartPalette.current
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(palette.glassMint)
            .border(1.dp, palette.accentPrimary.copy(alpha = 0.45f), RoundedCornerShape(6.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = palette.accentPrimary,
            modifier = Modifier.size(19.dp),
        )
    }
}

@Composable
private fun AuthFooterSwitchRow(
    promptText: String,
    actionText: String,
    onClick: () -> Unit,
) {
    val palette = LocalSmartPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = promptText, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
        Spacer(Modifier.width(4.dp))
        Text(
            text = actionText,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            color = palette.accentPrimary,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onClick)
                .padding(horizontal = 6.dp, vertical = 4.dp),
        )
    }
}
