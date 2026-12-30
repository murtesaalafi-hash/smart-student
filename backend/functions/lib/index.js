"use strict";
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || (function () {
    var ownKeys = function(o) {
        ownKeys = Object.getOwnPropertyNames || function (o) {
            var ar = [];
            for (var k in o) if (Object.prototype.hasOwnProperty.call(o, k)) ar[ar.length] = k;
            return ar;
        };
        return ownKeys(o);
    };
    return function (mod) {
        if (mod && mod.__esModule) return mod;
        var result = {};
        if (mod != null) for (var k = ownKeys(mod), i = 0; i < k.length; i++) if (k[i] !== "default") __createBinding(result, mod, k[i]);
        __setModuleDefault(result, mod);
        return result;
    };
})();
Object.defineProperty(exports, "__esModule", { value: true });
exports.resetPassword = exports.requestPasswordReset = exports.login = exports.register = void 0;
const crypto = __importStar(require("node:crypto"));
const admin = __importStar(require("firebase-admin"));
const https_1 = require("firebase-functions/v2/https");
const v2_1 = require("firebase-functions/v2");
if (!admin.apps.length) {
    admin.initializeApp();
}
const db = admin.firestore();
const REGION = "us-central1";
const ALLOWED_GENDERS = new Set(["MALE", "FEMALE"]);
const ALLOWED_STREAMS = new Set(["GENERAL", "NATURAL_SCIENCE", "SOCIAL_SCIENCE"]);
const RESET_TTL_MS = 15 * 60 * 1000;
const MAX_RESET_ATTEMPTS = 5;
function asString(value) {
    return typeof value === "string" ? value.trim() : "";
}
function asNumber(value, fallback) {
    return typeof value === "number" && Number.isFinite(value) ? value : fallback;
}
/**
 * Normalizes phone numbers to canonical ITU-T E.164 (e.g. +251911223344).
 * Defaults to Ethiopia (+251) rules when "+251" / "251" country code is supplied.
 */
function normalizePhoneNumber(rawPhone, rawCountryCode = "+251") {
    const cleanedPhone = rawPhone.replace(/[\s\-()]/g, "");
    const cleanedCode = rawCountryCode.replace(/[^\d+]/g, "");
    const codeDigits = cleanedCode.replace(/\D/g, "") || "251";
    let rawCandidate = "";
    if (cleanedPhone.startsWith("+")) {
        rawCandidate = `+${cleanedPhone.slice(1).replace(/\D/g, "")}`;
    }
    else if (cleanedPhone.startsWith("00") && cleanedPhone.length >= 9) {
        rawCandidate = `+${cleanedPhone.slice(2).replace(/\D/g, "")}`;
    }
    else {
        let digits = cleanedPhone.replace(/\D/g, "");
        if (digits.startsWith(codeDigits) && digits.length >= codeDigits.length + 7) {
            rawCandidate = `+${digits}`;
        }
        else {
            if (digits.startsWith("0")) {
                digits = digits.slice(1);
            }
            rawCandidate = `+${codeDigits}${digits}`;
        }
    }
    let candidate = rawCandidate;
    if (rawCandidate.startsWith(`+${codeDigits}0`) && rawCandidate.length > codeDigits.length + 8) {
        candidate = `+${codeDigits}${rawCandidate.slice(codeDigits.length + 2)}`;
    }
    else if (rawCandidate.startsWith("+2510") && rawCandidate.length === 14) {
        candidate = `+251${rawCandidate.slice(5)}`;
    }
    // Strictly validate E.164 (+[1-9][0-9]{6,14})
    if (!/^\+[1-9]\d{6,14}$/.test(candidate)) {
        return null;
    }
    // Enforce Ethiopian subscriber rules (+251 9XXXXXXXX or +251 7XXXXXXXX)
    if (candidate.startsWith("+251")) {
        const local = candidate.slice(4);
        if (!/^[79]\d{8}$/.test(local)) {
            return null;
        }
    }
    return candidate;
}
function hashSecret(secret, saltHex) {
    const salt = saltHex || crypto.randomBytes(16).toString("hex");
    const derived = crypto.scryptSync(secret, salt, 64, {
        N: 16384,
        r: 8,
        p: 1,
    });
    return {
        saltHex: salt,
        hashHex: derived.toString("hex"),
    };
}
function verifySecret(secret, saltHex, expectedHashHex) {
    if (!saltHex || !expectedHashHex || !/^[0-9a-fA-F]+$/.test(expectedHashHex) || expectedHashHex.length % 2 !== 0)
        return false;
    const computed = crypto.scryptSync(secret, saltHex, 64, {
        N: 16384,
        r: 8,
        p: 1,
    });
    const expected = Buffer.from(expectedHashHex, "hex");
    if (computed.length !== expected.length)
        return false;
    return crypto.timingSafeEqual(computed, expected);
}
function resolveGradeNumber(rawGrade) {
    const num = Math.trunc(asNumber(rawGrade, 12));
    return num >= 9 && num <= 12 ? num : 12;
}
function resolveStream(grade, rawStream) {
    if (grade <= 10)
        return "GENERAL";
    const candidate = asString(rawStream).toUpperCase();
    if (candidate === "SOCIAL_SCIENCE")
        return "SOCIAL_SCIENCE";
    if (ALLOWED_STREAMS.has(candidate) && candidate !== "GENERAL")
        return candidate;
    return "NATURAL_SCIENCE";
}
function resolveGender(rawGender) {
    const candidate = asString(rawGender).toUpperCase();
    return ALLOWED_GENDERS.has(candidate) ? candidate : "MALE";
}
function resolveSubscriptionPackage(rawPkg) {
    const candidate = asString(rawPkg).toUpperCase();
    return candidate === "PREMIUM" ? "PREMIUM" : "BASIC";
}
function serializeUserProfile(uid, data) {
    return {
        uid,
        firstName: asString(data.firstName),
        lastName: asString(data.lastName),
        name: asString(data.name),
        email: asString(data.email),
        phoneNumber: asString(data.phoneNumber),
        grade: resolveGradeNumber(data.grade),
        stream: asString(data.stream) || "NATURAL_SCIENCE",
        gender: asString(data.gender) || "MALE",
        schoolName: asString(data.schoolName) || "High School",
        role: asString(data.role) || "student",
        paymentStatus: asString(data.paymentStatus) || "NONE",
        subscriptionPackage: resolveSubscriptionPackage(data.subscriptionPackage),
        isVerified: Boolean(data.isVerified ?? true),
    };
}
async function resolveUserRole(uid, userDocRole) {
    if (userDocRole === "admin")
        return "admin";
    const adminDoc = await db.collection("admins").doc(uid).get();
    return adminDoc.exists ? "admin" : "student";
}
async function deliverResetOtpViaSms(phoneNumber, code) {
    const webhookUrl = process.env.SMS_WEBHOOK_URL;
    if (!webhookUrl) {
        v2_1.logger.info("SMS_WEBHOOK_URL not configured; OTP generated for phone reset", {
            phoneSuffix: phoneNumber.slice(-4),
        });
        return false;
    }
    const res = await fetch(webhookUrl, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            ...(process.env.SMS_WEBHOOK_TOKEN
                ? { Authorization: `Bearer ${process.env.SMS_WEBHOOK_TOKEN}` }
                : {}),
        },
        body: JSON.stringify({
            to: phoneNumber,
            message: `Your Smart Student password reset verification code is ${code}. It expires in 15 minutes.`,
        }),
    });
    return res.ok;
}
exports.register = (0, https_1.onCall)({ region: REGION }, async (request) => {
    try {
        const body = (request.data || {});
        const firstName = asString(body.firstName);
        const lastName = asString(body.lastName);
        const password = typeof body.password === "string" ? body.password : "";
        const confirmPassword = typeof body.confirmPassword === "string" ? body.confirmPassword : "";
        const countryCode = asString(body.countryCode) || "+251";
        const phoneNumber = normalizePhoneNumber(asString(body.phoneNumber), countryCode);
        if (firstName.length < 2) {
            throw new https_1.HttpsError("invalid-argument", "Please enter your first name.");
        }
        if (lastName.length < 2) {
            throw new https_1.HttpsError("invalid-argument", "Please enter your last name.");
        }
        if (!phoneNumber) {
            throw new https_1.HttpsError("invalid-argument", "Please enter a valid phone number with country code.");
        }
        if (password.length < 6) {
            throw new https_1.HttpsError("invalid-argument", "Password must be at least 6 characters.");
        }
        if (password !== confirmPassword) {
            throw new https_1.HttpsError("invalid-argument", "Passwords do not match.");
        }
        const grade = resolveGradeNumber(body.grade);
        const stream = resolveStream(grade, body.stream);
        const gender = resolveGender(body.gender);
        const schoolName = asString(body.schoolName) || "High School";
        const subscriptionPackage = resolveSubscriptionPackage(body.subscriptionPackage);
        const email = asString(body.email).toLowerCase();
        if (email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
            throw new https_1.HttpsError("invalid-argument", "Please enter a valid email address.");
        }
        const fullName = `${firstName} ${lastName}`.trim();
        const phoneRef = db.collection("phone_index").doc(phoneNumber);
        const existingPhoneDoc = await phoneRef.get();
        if (existingPhoneDoc.exists) {
            throw new https_1.HttpsError("already-exists", "An account with this phone number already exists. Please log in instead.");
        }
        let authUser;
        try {
            authUser = await admin.auth().createUser({
                phoneNumber,
                ...(email ? { email } : {}),
                displayName: fullName,
            });
        }
        catch (authErr) {
            const code = authErr?.code;
            if (code === "auth/phone-number-already-exists") {
                throw new https_1.HttpsError("already-exists", "This phone number is already registered. Please log in or reset your password.");
            }
            if (code === "auth/email-already-exists") {
                throw new https_1.HttpsError("already-exists", "An account with this email address already exists.");
            }
            throw authErr;
        }
        const uid = authUser.uid;
        const { saltHex, hashHex } = hashSecret(password);
        const now = admin.firestore.FieldValue.serverTimestamp();
        const authEmail = email || `${phoneNumber.replace(/\D/g, "")}@phone.smartstudent.app`;
        const userPayload = {
            uid,
            firstName,
            lastName,
            name: fullName,
            email,
            phoneNumber,
            grade,
            stream,
            gender,
            schoolName,
            role: "student",
            paymentStatus: "NONE",
            subscriptionPackage,
            isVerified: true,
            createdAt: now,
            updatedAt: now,
        };
        try {
            await db.runTransaction(async (tx) => {
                const snap = await tx.get(phoneRef);
                if (snap.exists) {
                    throw new Error("PHONE_DUPLICATE");
                }
                tx.set(phoneRef, {
                    uid,
                    phoneNumber,
                    authEmail,
                    createdAt: now,
                });
                tx.set(db.collection("auth_credentials").doc(uid), {
                    uid,
                    phoneNumber,
                    saltHex,
                    passwordHash: hashHex,
                    algorithm: "scrypt",
                    updatedAt: now,
                });
                tx.set(db.collection("users").doc(uid), userPayload);
            });
        }
        catch (txErr) {
            await admin.auth().deleteUser(uid).catch(() => undefined);
            if (txErr instanceof Error && txErr.message === "PHONE_DUPLICATE") {
                throw new https_1.HttpsError("already-exists", "This phone number is already registered. Please log in instead.");
            }
            throw txErr;
        }
        const customToken = await admin.auth().createCustomToken(uid, { role: "student" });
        return {
            customToken,
            uid,
            user: serializeUserProfile(uid, userPayload),
        };
    }
    catch (err) {
        if (err instanceof https_1.HttpsError)
            throw err;
        v2_1.logger.error("Register failed", err);
        throw new https_1.HttpsError("internal", "Registration failed. Please try again.");
    }
});
exports.login = (0, https_1.onCall)({ region: REGION }, async (request) => {
    try {
        const body = (request.data || {});
        const rawEmail = asString(body.email).toLowerCase();
        const countryCode = asString(body.countryCode) || "+251";
        const password = typeof body.password === "string" ? body.password : "";
        if (!password) {
            throw new https_1.HttpsError("invalid-argument", "Please enter your password.");
        }
        let uid = "";
        let phoneNumber = "";
        if (rawEmail && /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(rawEmail)) {
            const emailSnap = await db.collection("users").where("email", "==", rawEmail).limit(1).get();
            if (emailSnap.empty) {
                throw new https_1.HttpsError("unauthenticated", "Invalid email or password.");
            }
            uid = emailSnap.docs[0].id;
            phoneNumber = asString(emailSnap.docs[0].data()?.phoneNumber);
        }
        else {
            const parsedPhone = normalizePhoneNumber(asString(body.phoneNumber), countryCode);
            if (!parsedPhone) {
                throw new https_1.HttpsError("invalid-argument", "Enter a valid phone number with country code.");
            }
            phoneNumber = parsedPhone;
            // Built-in Admin Login: 0906229717 (+251906229717) / admin@student
            if (parsedPhone === "+251906229717") {
                if (password !== "admin@student") {
                    throw new https_1.HttpsError("unauthenticated", "Invalid phone number or password.");
                }
                const adminEmail = "251906229717@phone.smartstudent.app";
                let adminUser;
                try {
                    adminUser = await admin.auth().getUserByPhoneNumber(parsedPhone);
                }
                catch {
                    try {
                        adminUser = await admin.auth().getUserByEmail(adminEmail);
                    }
                    catch {
                        adminUser = await admin.auth().createUser({
                            phoneNumber: parsedPhone,
                            email: adminEmail,
                            password,
                            displayName: "Smart Student Admin",
                        });
                    }
                }
                uid = adminUser.uid;
                // Align missing email/phone on the EXISTING admin Auth UID (never create a duplicate user).
                const updateFields = {};
                if (!adminUser.email || adminUser.email.toLowerCase() !== adminEmail) {
                    updateFields.email = adminEmail;
                }
                if (!adminUser.phoneNumber || adminUser.phoneNumber !== parsedPhone) {
                    updateFields.phoneNumber = parsedPhone;
                }
                if (Object.keys(updateFields).length > 0) {
                    await admin.auth().updateUser(uid, updateFields).catch((err) => {
                        v2_1.logger.warn("Admin Auth profile alignment failed", { uid, err: String(err) });
                    });
                }
                const { saltHex, hashHex } = hashSecret(password);
                const now = admin.firestore.FieldValue.serverTimestamp();
                const adminPayload = {
                    uid,
                    firstName: "Smart Student",
                    lastName: "Admin",
                    name: "Smart Student Admin",
                    email: adminEmail,
                    phoneNumber: parsedPhone,
                    grade: 12,
                    stream: "NATURAL_SCIENCE",
                    gender: "MALE",
                    schoolName: "Smart Student Headquarters",
                    role: "admin",
                    paymentStatus: "APPROVED",
                    subscriptionPackage: "PREMIUM",
                    isVerified: true,
                    updatedAt: now,
                };
                await Promise.all([
                    db.collection("admins").doc(uid).set({ uid, email: adminEmail, phoneNumber: parsedPhone, role: "admin", updatedAt: now }, { merge: true }),
                    db.collection("users").doc(uid).set(adminPayload, { merge: true }),
                    db.collection("phone_index").doc(parsedPhone).set({ uid, phoneNumber: parsedPhone, authEmail: adminEmail, updatedAt: now }, { merge: true }),
                    db.collection("auth_credentials").doc(uid).set({ uid, phoneNumber: parsedPhone, saltHex, passwordHash: hashHex, algorithm: "scrypt", updatedAt: now }, { merge: true }),
                ]);
                try {
                    await admin.auth().setCustomUserClaims(uid, { role: "admin" });
                }
                catch (claimErr) {
                    v2_1.logger.error("Failed to set admin custom claim", { uid, err: String(claimErr) });
                    throw new https_1.HttpsError("internal", "Could not verify administrator role claim. Please run grant_admin_role.mjs.");
                }
                const customToken = await admin.auth().createCustomToken(uid, { role: "admin" });
                return {
                    customToken,
                    uid,
                    user: {
                        ...serializeUserProfile(uid, adminPayload),
                        role: "admin",
                    },
                };
            }
            const phoneSnap = await db.collection("phone_index").doc(parsedPhone).get();
            if (!phoneSnap.exists) {
                throw new https_1.HttpsError("unauthenticated", "Invalid phone number or password.");
            }
            uid = asString(phoneSnap.data()?.uid);
        }
        if (!uid) {
            throw new https_1.HttpsError("unauthenticated", "Invalid credentials.");
        }
        const credSnap = await db.collection("auth_credentials").doc(uid).get();
        const credData = credSnap.data();
        if (!credSnap.exists || !credData) {
            throw new https_1.HttpsError("unauthenticated", "Invalid phone number or password.");
        }
        const valid = verifySecret(password, asString(credData.saltHex), asString(credData.passwordHash));
        if (!valid) {
            throw new https_1.HttpsError("unauthenticated", "Invalid phone number or password.");
        }
        const userRef = db.collection("users").doc(uid);
        const userSnap = await userRef.get();
        const userData = userSnap.data() || {
            uid,
            firstName: "Student",
            lastName: "",
            name: "Student",
            phoneNumber,
            grade: 12,
            stream: "NATURAL_SCIENCE",
            gender: "MALE",
            schoolName: "High School",
            role: "student",
            paymentStatus: "NONE",
            isVerified: true,
        };
        const role = await resolveUserRole(uid, asString(userData.role));
        const customToken = await admin.auth().createCustomToken(uid, { role });
        return {
            customToken,
            uid,
            user: {
                ...serializeUserProfile(uid, userData),
                role,
            },
        };
    }
    catch (err) {
        if (err instanceof https_1.HttpsError)
            throw err;
        v2_1.logger.error("Login failed", err);
        throw new https_1.HttpsError("internal", "Sign in failed. Please try again.");
    }
});
exports.requestPasswordReset = (0, https_1.onCall)({ region: REGION }, async (request) => {
    try {
        const body = (request.data || {});
        const countryCode = asString(body.countryCode) || "+251";
        const phoneNumber = normalizePhoneNumber(asString(body.phoneNumber), countryCode);
        if (!phoneNumber) {
            throw new https_1.HttpsError("invalid-argument", "Enter a valid phone number with country code.");
        }
        const phoneSnap = await db.collection("phone_index").doc(phoneNumber).get();
        if (!phoneSnap.exists) {
            throw new https_1.HttpsError("not-found", "No account is registered with this phone number.");
        }
        const uid = asString(phoneSnap.data()?.uid);
        const code = crypto.randomInt(100000, 1000000).toString();
        const { saltHex, hashHex } = hashSecret(code);
        const expiresAt = admin.firestore.Timestamp.fromMillis(Date.now() + RESET_TTL_MS);
        await db.collection("password_resets").doc(phoneNumber).set({
            uid,
            phoneNumber,
            saltHex,
            codeHash: hashHex,
            attempts: 0,
            used: false,
            expiresAt,
            createdAt: admin.firestore.FieldValue.serverTimestamp(),
        });
        const smsSent = await deliverResetOtpViaSms(phoneNumber, code);
        const allowDevCode = process.env.FUNCTIONS_EMULATOR === "true" || process.env.ALLOW_DEV_OTP === "true";
        return {
            ok: true,
            message: smsSent
                ? "A 6-digit verification code has been sent to your phone."
                : "Reset code generated. Enter the 6-digit verification code to set a new password.",
            ...(allowDevCode ? { devVerificationCode: code } : {}),
        };
    }
    catch (err) {
        if (err instanceof https_1.HttpsError)
            throw err;
        v2_1.logger.error("requestPasswordReset failed", err);
        throw new https_1.HttpsError("internal", "Could not start password reset. Please try again.");
    }
});
exports.resetPassword = (0, https_1.onCall)({ region: REGION }, async (request) => {
    try {
        const body = (request.data || {});
        const countryCode = asString(body.countryCode) || "+251";
        const phoneNumber = normalizePhoneNumber(asString(body.phoneNumber), countryCode);
        const verificationCode = asString(body.verificationCode);
        const newPassword = typeof body.newPassword === "string" ? body.newPassword : "";
        const confirmPassword = typeof body.confirmPassword === "string" ? body.confirmPassword : "";
        if (!phoneNumber) {
            throw new https_1.HttpsError("invalid-argument", "Enter a valid phone number with country code.");
        }
        if (!/^\d{6}$/.test(verificationCode)) {
            throw new https_1.HttpsError("invalid-argument", "Enter the 6-digit verification code.");
        }
        if (newPassword.length < 6) {
            throw new https_1.HttpsError("invalid-argument", "New password must be at least 6 characters.");
        }
        if (newPassword !== confirmPassword) {
            throw new https_1.HttpsError("invalid-argument", "Passwords do not match.");
        }
        const resetRef = db.collection("password_resets").doc(phoneNumber);
        const { saltHex, hashHex } = hashSecret(newPassword);
        const now = admin.firestore.FieldValue.serverTimestamp();
        const txResult = await db.runTransaction(async (tx) => {
            const resetSnap = await tx.get(resetRef);
            const resetData = resetSnap.data();
            if (!resetSnap.exists || !resetData) {
                return { error: new https_1.HttpsError("failed-precondition", "No active password reset request found for this phone.") };
            }
            if (resetData.used === true) {
                return { error: new https_1.HttpsError("failed-precondition", "This verification code was already used. Request a new code.") };
            }
            const expiresAt = resetData.expiresAt;
            if (!expiresAt || expiresAt.toMillis() < Date.now()) {
                return { error: new https_1.HttpsError("deadline-exceeded", "Verification code expired. Please request a new code.") };
            }
            const attempts = asNumber(resetData.attempts, 0);
            if (attempts >= MAX_RESET_ATTEMPTS) {
                return { error: new https_1.HttpsError("resource-exhausted", "Too many incorrect codes. Please request a new reset code.") };
            }
            const validCode = verifySecret(verificationCode, asString(resetData.saltHex), asString(resetData.codeHash));
            if (!validCode) {
                tx.update(resetRef, {
                    attempts: admin.firestore.FieldValue.increment(1),
                });
                return { error: new https_1.HttpsError("invalid-argument", "Incorrect verification code.") };
            }
            const uid = asString(resetData.uid);
            if (!uid) {
                return { error: new https_1.HttpsError("failed-precondition", "Reset request is missing an associated account.") };
            }
            tx.set(db.collection("auth_credentials").doc(uid), {
                uid,
                phoneNumber,
                saltHex,
                passwordHash: hashHex,
                algorithm: "scrypt",
                updatedAt: now,
            }, { merge: true });
            tx.update(resetRef, {
                used: true,
                usedAt: now,
            });
            return { uid };
        });
        if ("error" in txResult) {
            throw txResult.error;
        }
        const uid = txResult.uid;
        await admin.auth().revokeRefreshTokens(uid).catch(() => undefined);
        const userSnap = await db.collection("users").doc(uid).get();
        const userData = userSnap.data() || { uid, phoneNumber, role: "student" };
        const role = await resolveUserRole(uid, asString(userData.role));
        const customToken = await admin.auth().createCustomToken(uid, { role });
        return {
            ok: true,
            customToken,
            uid,
            user: {
                ...serializeUserProfile(uid, userData),
                role,
            },
            message: "Password reset complete.",
        };
    }
    catch (err) {
        if (err instanceof https_1.HttpsError)
            throw err;
        v2_1.logger.error("resetPassword failed", err);
        throw new https_1.HttpsError("internal", "Failed to reset password. Please try again.");
    }
});
async function deleteQueryDocsInBatches(query) {
    const BATCH_LIMIT = 400;
    while (true) {
        const snap = await query.limit(BATCH_LIMIT).get();
        if (snap.empty)
            break;
        const batch = db.batch();
        snap.docs.forEach((docSnap) => batch.delete(docSnap.ref));
        await batch.commit();
        if (snap.size < BATCH_LIMIT)
            break;
    }
}
exports.deleteAccount = (0, https_1.onCall)({ region: REGION }, async (request) => {
    try {
        const uid = request.auth?.uid;
        if (!uid) {
            throw new https_1.HttpsError("unauthenticated", "Please sign in before deleting your account.");
        }
        const userRef = db.collection("users").doc(uid);
        const userSnap = await userRef.get();
        const userData = userSnap.data();
        const phoneNumber = asString(userData?.phoneNumber) || asString(request.auth?.token?.phone_number);
        if (phoneNumber === "+251906229717") {
            throw new https_1.HttpsError("permission-denied", "The primary administrator account cannot be deleted from the student self-service flow.");
        }
        await Promise.all([
            deleteQueryDocsInBatches(db.collection("exam_results").where("userId", "==", uid)),
            deleteQueryDocsInBatches(db.collection("notifications").where("userId", "==", uid)),
            deleteQueryDocsInBatches(db.collection("referrals").where("referredAccountId", "==", uid)),
        ]);
        const batch = db.batch();
        batch.delete(db.collection("auth_credentials").doc(uid));
        batch.delete(db.collection("user_progress").doc(uid));
        batch.delete(db.collection("admins").doc(uid));
        batch.delete(userRef);
        if (phoneNumber) {
            const phoneRef = db.collection("phone_index").doc(phoneNumber);
            const phoneSnap = await phoneRef.get();
            if (phoneSnap.exists && asString(phoneSnap.data()?.uid) === uid) {
                batch.delete(phoneRef);
            }
            const resetRef = db.collection("password_resets").doc(phoneNumber);
            const resetSnap = await resetRef.get();
            if (resetSnap.exists && asString(resetSnap.data()?.uid) === uid) {
                batch.delete(resetRef);
            }
        }
        await batch.commit();
        try {
            await admin.auth().deleteUser(uid);
        }
        catch (authErr) {
            const code = authErr?.code;
            if (code !== "auth/user-not-found") {
                throw authErr;
            }
        }
        return {
            ok: true,
            deletedUid: uid,
            message: "Your account and associated personal data have been permanently deleted.",
        };
    }
    catch (err) {
        if (err instanceof https_1.HttpsError)
            throw err;
        v2_1.logger.error("deleteAccount failed", err);
        throw new https_1.HttpsError("internal", "Could not delete account. Please try again or contact basirahinfinity@gmail.com.");
    }
});
//# sourceMappingURL=index.js.map