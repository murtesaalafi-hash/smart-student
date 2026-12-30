#!/usr/bin/env node
/**
 * Securely inspects and grants Firebase Admin privileges to the EXISTING Smart Student
 * administrator account without creating duplicate accounts or modifying student data.
 *
 * Usage (requires Firebase Admin credentials via GOOGLE_APPLICATION_CREDENTIALS or `gcloud auth application-default login`):
 *   node backend/scripts/grant_admin_role.mjs
 *   node backend/scripts/grant_admin_role.mjs --uid=<EXISTING_FIREBASE_UID>
 */
import path from "node:path";
import { createRequire } from "node:module";
import { fileURLToPath } from "node:url";

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const ROOT_DIR = path.resolve(__dirname, "../..");
const require = createRequire(path.join(ROOT_DIR, "backend", "functions", "package.json"));

let admin;
try {
  admin = require("firebase-admin");
} catch {
  console.error(
    "Missing firebase-admin. Run `npm --prefix backend/functions install` before executing grant_admin_role.mjs.",
  );
  process.exit(1);
}

const ADMIN_PHONE = "+251906229717";
const ADMIN_EMAIL = "251906229717@phone.smartstudent.app";
const PROJECT_ID = process.env.FIREBASE_PROJECT_ID || "smart-studente";

function parseUidArg() {
  const arg = process.argv.find((a) => a.startsWith("--uid="));
  return arg ? arg.slice("--uid=".length).trim() : "";
}

async function resolveExistingAdminUser(auth) {
  const explicitUid = parseUidArg();
  if (explicitUid) {
    return auth.getUser(explicitUid);
  }
  try {
    return await auth.getUserByEmail(ADMIN_EMAIL);
  } catch {
    return auth.getUserByPhoneNumber(ADMIN_PHONE);
  }
}

async function main() {
  admin.initializeApp({
    projectId: PROJECT_ID,
  });

  const auth = admin.auth();
  const db = admin.firestore();

  const user = await resolveExistingAdminUser(auth);
  const uid = user.uid;

  console.log("Found existing administrator Auth record:");
  console.log(JSON.stringify({
    uid,
    email: user.email || null,
    phoneNumber: user.phoneNumber || null,
    customClaimsBefore: user.customClaims || {},
  }, null, 2));

  // Set custom claim { role: "admin" } while preserving any unrelated existing claims.
  const mergedClaims = { ...(user.customClaims || {}), role: "admin" };
  await auth.setCustomUserClaims(uid, mergedClaims);

  const now = admin.firestore.FieldValue.serverTimestamp();
  await Promise.all([
    db.collection("admins").doc(uid).set(
      {
        uid,
        email: user.email || ADMIN_EMAIL,
        phoneNumber: user.phoneNumber || ADMIN_PHONE,
        role: "admin",
        updatedAt: now,
      },
      { merge: true },
    ),
    db.collection("users").doc(uid).set(
      {
        uid,
        email: user.email || ADMIN_EMAIL,
        phoneNumber: user.phoneNumber || ADMIN_PHONE,
        role: "admin",
        paymentStatus: "APPROVED",
        subscriptionPackage: "PREMIUM",
        isVerified: true,
        updatedAt: now,
      },
      { merge: true },
    ),
  ]);

  const refreshed = await auth.getUser(uid);
  const adminDoc = await db.collection("admins").doc(uid).get();
  const userDoc = await db.collection("users").doc(uid).get();

  console.log("Admin authorization verified:");
  console.log(JSON.stringify({
    uid: refreshed.uid,
    email: refreshed.email || null,
    phoneNumber: refreshed.phoneNumber || null,
    customClaimsAfter: refreshed.customClaims || {},
    adminsDocExists: adminDoc.exists,
    usersDocRole: userDoc.data()?.role || null,
  }, null, 2));
}

main().catch((err) => {
  console.error("Failed to grant admin role:", err?.message || err);
  process.exit(1);
});
