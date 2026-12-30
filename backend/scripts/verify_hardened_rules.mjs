#!/usr/bin/env node
import assert from "node:assert/strict";

const HOST = process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085";
const PROJECT_ID = process.env.FIREBASE_PROJECT_ID || "smart-studente";
const DATABASE_ID = process.env.FIRESTORE_DATABASE_ID || "(default)";
const BASE = `http://${HOST}/v1/projects/${PROJECT_ID}/databases/${DATABASE_ID}/documents`;
const QUERY_URL = `http://${HOST}/v1/projects/${PROJECT_ID}/databases/${DATABASE_ID}/documents:runQuery`;

function b64url(obj) {
  return Buffer.from(JSON.stringify(obj)).toString("base64url");
}

function fakeJwt(uid, extraClaims = {}) {
  const header = b64url({ alg: "none", typ: "JWT" });
  const now = Math.floor(Date.now() / 1000);
  const payload = b64url({
    iss: `https://securetoken.google.com/${PROJECT_ID}`,
    aud: PROJECT_ID,
    sub: uid,
    user_id: uid,
    iat: now - 10,
    exp: now + 3600,
    ...extraClaims,
  });
  return `${header}.${payload}.`;
}

async function req(path, { method = "GET", token = null, body = null } = {}) {
  const headers = { "Content-Type": "application/json" };
  if (token) headers.Authorization = `Bearer ${token}`;
  return fetch(`${BASE}/${path}`, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined,
  });
}

async function runQuery(structuredQuery, token = null) {
  const headers = { "Content-Type": "application/json" };
  if (token) headers.Authorization = `Bearer ${token}`;
  return fetch(QUERY_URL, {
    method: "POST",
    headers,
    body: JSON.stringify({ structuredQuery }),
  });
}

async function main() {
  const owner = "owner";
  const stu1 = fakeJwt("stu_1", { role: "student" });
  const stu2 = fakeJwt("stu_2", { role: "student" });
  const adm1 = fakeJwt("adm_1", { role: "admin" });

  // Seed initial state via owner bypass
  assert.equal(
    (
      await req("users/stu_1", {
        method: "PATCH",
        token: owner,
        body: {
          fields: {
            uid: { stringValue: "stu_1" },
            firstName: { stringValue: "Abebe" },
            lastName: { stringValue: "Kebede" },
            name: { stringValue: "Abebe Kebede" },
            phoneNumber: { stringValue: "+251911223344" },
            grade: { integerValue: "12" },
            stream: { stringValue: "NATURAL_SCIENCE" },
            gender: { stringValue: "MALE" },
            schoolName: { stringValue: "Adama High" },
            role: { stringValue: "student" },
            paymentStatus: { stringValue: "NONE" },
            subscriptionPackage: { stringValue: "BASIC" },
            basicUnlockedByReferrals: { booleanValue: false },
          },
        },
      })
    ).status,
    200,
  );

  // 1. Server-only auth collections denied even for admin
  assert.equal((await req("phone_index/+251911223344", { token: adm1 })).status, 403);
  assert.equal((await req("auth_credentials/stu_1", { token: adm1 })).status, 403);

  // 2. Users PII & escalation protection
  assert.equal((await req("users/stu_1", { token: null })).status, 403);
  assert.equal((await req("users/stu_1", { token: stu2 })).status, 403);
  assert.equal((await req("users/stu_1", { token: stu1 })).status, 200);
  assert.equal((await req("users", { token: stu1 })).status, 403);
  assert.equal((await req("users", { token: adm1 })).status, 200);
  // Self-escalation blocked
  assert.equal(
    (
      await req("users/stu_1?updateMask.fieldPaths=role", {
        method: "PATCH",
        token: stu1,
        body: { fields: { role: { stringValue: "admin" } } },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("users/stu_1?updateMask.fieldPaths=paymentStatus", {
        method: "PATCH",
        token: stu1,
        body: { fields: { paymentStatus: { stringValue: "APPROVED" } } },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("users/stu_1?updateMask.fieldPaths=subscriptionPackage", {
        method: "PATCH",
        token: stu1,
        body: { fields: { subscriptionPackage: { stringValue: "PREMIUM" } } },
      })
    ).status,
    403,
  );
  // Allowed owner update works
  assert.equal(
    (
      await req("users/stu_1?updateMask.fieldPaths=schoolName", {
        method: "PATCH",
        token: stu1,
        body: { fields: { schoolName: { stringValue: "Addis Secondary" } } },
      })
    ).status,
    200,
  );
  // Admin student update works
  assert.equal(
    (
      await req(
        "users/stu_1?updateMask.fieldPaths=schoolName&updateMask.fieldPaths=paymentStatus&updateMask.fieldPaths=subscriptionPackage",
        {
          method: "PATCH",
          token: adm1,
          body: {
            fields: {
              schoolName: { stringValue: "Hawassa STEM" },
              paymentStatus: { stringValue: "APPROVED" },
              subscriptionPackage: { stringValue: "PREMIUM" },
            },
          },
        },
      )
    ).status,
    200,
  );

  // 3. Courses published vs draft
  assert.equal(
    (
      await req("courses/c_pub", {
        method: "PATCH",
        token: adm1,
        body: {
          fields: {
            id: { stringValue: "c_pub" },
            title: { stringValue: "Published Math" },
            isPublished: { booleanValue: true },
            isAdminPrivate: { booleanValue: false },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("courses/c_draft", {
        method: "PATCH",
        token: adm1,
        body: {
          fields: {
            id: { stringValue: "c_draft" },
            title: { stringValue: "Draft Physics" },
            isPublished: { booleanValue: false },
            isAdminPrivate: { booleanValue: true },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal((await req("courses/c_pub", { token: stu1 })).status, 200);
  assert.equal((await req("courses/c_draft", { token: stu1 })).status, 403);
  assert.equal((await req("courses/c_draft", { token: adm1 })).status, 200);
  // Student unfiltered list denied; filtered list allowed
  assert.equal((await req("courses", { token: stu1 })).status, 403);
  const pubQuery = await runQuery(
    {
      from: [{ collectionId: "courses" }],
      where: {
        compositeFilter: {
          op: "AND",
          filters: [
            { fieldFilter: { field: { fieldPath: "isPublished" }, op: "EQUAL", value: { booleanValue: true } } },
            { fieldFilter: { field: { fieldPath: "isAdminPrivate" }, op: "EQUAL", value: { booleanValue: false } } },
          ],
        },
      },
    },
    stu1,
  );
  assert.equal(pubQuery.status, 200, `Expected filtered courses query 200, got ${pubQuery.status}`);

  // 4. Payment requests: owner PENDING allowed, APPROVED & cross-user denied, admin approve allowed
  const pastIso = new Date(Date.now() - 2000).toISOString();
  assert.equal(
    (
      await req("payment_requests/req_bad", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            userId: { stringValue: "stu_1" },
            method: { stringValue: "TELEBIRR" },
            amountBirr: { integerValue: "500" },
            transactionRef: { stringValue: "TXN123" },
            status: { stringValue: "APPROVED" },
            commissionBirr: { integerValue: "0" },
            createdAt: { timestampValue: pastIso },
          },
        },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("payment_requests/req_1", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            userId: { stringValue: "stu_1" },
            method: { stringValue: "TELEBIRR" },
            amountBirr: { integerValue: "500" },
            transactionRef: { stringValue: "TXN123" },
            status: { stringValue: "PENDING" },
            commissionBirr: { integerValue: "0" },
            createdAt: { timestampValue: pastIso },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal((await req("payment_requests/req_1", { token: stu2 })).status, 403);
  assert.equal(
    (
      await req("payment_requests/req_1?updateMask.fieldPaths=status", {
        method: "PATCH",
        token: stu1,
        body: { fields: { status: { stringValue: "APPROVED" } } },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("payment_requests/req_1?updateMask.fieldPaths=status", {
        method: "PATCH",
        token: adm1,
        body: { fields: { status: { stringValue: "APPROVED" } } },
      })
    ).status,
    200,
  );

  // 5. Announcements, notifications, app_controls, referral_settings, exam_results, referrals
  assert.equal(
    (
      await req("app_config/app_controls", {
        method: "PATCH",
        token: adm1,
        body: { fields: { paymentsEnabled: { booleanValue: true } } },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("app_config/app_controls", {
        method: "PATCH",
        token: stu1,
        body: { fields: { paymentsEnabled: { booleanValue: false } } },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("app_config/referral_settings", {
        method: "PATCH",
        token: adm1,
        body: { fields: { commissionPercent: { integerValue: "10" } } },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("announcements/ann_1", {
        method: "PATCH",
        token: adm1,
        body: {
          fields: {
            id: { stringValue: "ann_1" },
            title: { stringValue: "Exam Notice" },
            message: { stringValue: "Starts Friday" },
            isActive: { booleanValue: true },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal((await req("announcements/ann_1", { token: stu1 })).status, 200);
  assert.equal(
    (
      await req("announcements/ann_draft", {
        method: "PATCH",
        token: adm1,
        body: {
          fields: {
            id: { stringValue: "ann_draft" },
            title: { stringValue: "Draft" },
            message: { stringValue: "Hidden" },
            isActive: { booleanValue: false },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal((await req("announcements/ann_draft", { token: stu1 })).status, 403);
  assert.equal(
    (
      await req("notifications/n_bad", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            userId: { stringValue: "ALL" },
            source: { stringValue: "admin_broadcast" },
            isUnread: { booleanValue: true },
          },
        },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("notifications/n_own", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            userId: { stringValue: "stu_1" },
            source: { stringValue: "student" },
            isUnread: { booleanValue: true },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("notifications/n_own?updateMask.fieldPaths=isUnread", {
        method: "PATCH",
        token: stu1,
        body: { fields: { isUnread: { booleanValue: false } } },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("exam_results/res_1", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            userId: { stringValue: "stu_1" },
            examId: { stringValue: "ex_1" },
            percentage: { integerValue: "88" },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal((await req("exam_results/res_1", { token: stu2 })).status, 403);
  assert.equal((await req("exam_results/res_1", { token: adm1 })).status, 200);
  assert.equal(
    (
      await req("referrals/ref_1", {
        method: "PATCH",
        token: stu1,
        body: {
          fields: {
            ownerAccountId: { stringValue: "stu_2" },
            referredAccountId: { stringValue: "stu_1" },
            isApprovedAndPaid: { booleanValue: false },
            commissionBirr: { integerValue: "0" },
            paidAmountBirr: { integerValue: "0" },
          },
        },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("referrals/ref_1?updateMask.fieldPaths=isApprovedAndPaid", {
        method: "PATCH",
        token: stu1,
        body: { fields: { isApprovedAndPaid: { booleanValue: true } } },
      })
    ).status,
    403,
  );
  assert.equal(
    (
      await req("referrals/ref_1?updateMask.fieldPaths=isApprovedAndPaid&updateMask.fieldPaths=commissionBirr", {
        method: "PATCH",
        token: adm1,
        body: {
          fields: {
            isApprovedAndPaid: { booleanValue: true },
            commissionBirr: { integerValue: "50" },
          },
        },
      })
    ).status,
    200,
  );

  // 6. Admin writes to exams succeed, student denied
  assert.equal(
    (
      await req("exams/ex_2017", {
        method: "PATCH",
        token: adm1,
        body: { fields: { id: { stringValue: "ex_2017" }, title: { stringValue: "Mock Exam" } } },
      })
    ).status,
    200,
  );
  assert.equal(
    (
      await req("exams/ex_bad", {
        method: "PATCH",
        token: stu1,
        body: { fields: { id: { stringValue: "ex_bad" } } },
      })
    ).status,
    403,
  );

  // 7. user_progress: owner read/write, cross-user read/write/list denied, admin read/write, mismatched userId denied
  const stuProgressBody = {
    fields: {
      userId: { stringValue: "stu_1" },
      completedLessonKeys: { arrayValue: { values: [{ stringValue: "c_1::l_1" }] } },
      readNoteKeys: { arrayValue: { values: [{ stringValue: "c_1::n_1" }] } },
      bookmarkedNoteKeys: { arrayValue: { values: [{ stringValue: "c_1::n_1" }] } },
      knownFlashcardKeys: { arrayValue: { values: [{ stringValue: "c_1::f_1" }] } },
      revisionFlashcardKeys: { arrayValue: {} },
      completedVideoKeys: { arrayValue: { values: [{ stringValue: "c_1::v_1" }] } },
      favoriteCourseIds: { arrayValue: { values: [{ stringValue: "c_1" }] } },
      enrolledCourseIds: { arrayValue: { values: [{ stringValue: "c_1" }] } },
      dayStreak: { integerValue: "5" },
      selectedLanguage: { stringValue: "om" },
      themeMode: { stringValue: "DARK" },
      studyTasks: { arrayValue: {} },
    },
  };
  assert.equal((await req("user_progress/stu_1", { method: "PATCH", token: null, body: stuProgressBody })).status, 403);
  assert.equal((await req("user_progress/stu_1", { method: "PATCH", token: stu2, body: stuProgressBody })).status, 403);
  assert.equal(
    (
      await req("user_progress/stu_1", {
        method: "PATCH",
        token: stu1,
        body: { fields: { userId: { stringValue: "stu_2" }, dayStreak: { integerValue: "1" } } },
      })
    ).status,
    403,
  );
  assert.equal((await req("user_progress/stu_1", { method: "PATCH", token: stu1, body: stuProgressBody })).status, 200);
  assert.equal((await req("user_progress/stu_1", { token: stu1 })).status, 200);
  assert.equal((await req("user_progress/stu_1", { token: stu2 })).status, 403);
  assert.equal((await req("user_progress", { token: stu1 })).status, 403);
  assert.equal((await req("user_progress/stu_1", { token: adm1 })).status, 200);
  assert.equal((await req("user_progress", { token: adm1 })).status, 200);
  assert.equal((await req("user_progress/stu_1", { method: "DELETE", token: stu1 })).status, 403);
  assert.equal((await req("user_progress/stu_1", { method: "DELETE", token: adm1 })).status, 200);

  // 8. ai_knowledge ADDITIONAL entries: admin write allowed, student write denied, signed-in read allowed
  const addKnowledgeBody = {
    fields: {
      id: { stringValue: "ak_1" },
      kind: { stringValue: "ADDITIONAL" },
      title: { stringValue: "Newton Laws Extra" },
      grade: { integerValue: "12" },
      subject: { stringValue: "Physics" },
      content: { stringValue: "F = ma" },
    },
  };
  assert.equal((await req("ai_knowledge/ak_1", { method: "PATCH", token: stu1, body: addKnowledgeBody })).status, 403);
  assert.equal((await req("ai_knowledge/ak_1", { method: "PATCH", token: adm1, body: addKnowledgeBody })).status, 200);
  assert.equal((await req("ai_knowledge/ak_1", { token: stu1 })).status, 200);
  assert.equal((await req("ai_knowledge/ak_1", { method: "DELETE", token: adm1 })).status, 200);

  // 9. Unified admin authorization paths on app_config/payment_settings & admins/{uid}
  const paySettingsBody = {
    fields: {
      paymentEnabled: { booleanValue: true },
      amountBirr: { integerValue: "300" },
      ebirrEnabled: { booleanValue: true },
      ebirrAccount: { stringValue: "0906229717" },
      telebirrEnabled: { booleanValue: true },
      telebirrAccount: { stringValue: "0906229717" },
      bankAccounts: { arrayValue: {} },
    },
  };
  // Student MUST be denied writing payment_settings or admins/{uid}
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: stu1, body: paySettingsBody })).status, 403);
  assert.equal(
    (
      await req("admins/stu_1", {
        method: "PATCH",
        token: stu1,
        body: { fields: { uid: { stringValue: "stu_1" }, role: { stringValue: "admin" } } },
      })
    ).status,
    403,
  );
  // Admin via custom claim role == 'admin'
  // Admin via designated admin UID
  const admUidDirect = fakeJwt("I5C1KAT2fvRelUaxNCXntDeKmFs1");
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: admUidDirect, body: paySettingsBody })).status, 200);
  // Admin via mixed-case designated email
  const admEmailMixed = fakeJwt("adm_email", { email: "251906229717@Phone.SmartStudent.App" });
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: admEmailMixed, body: paySettingsBody })).status, 200);
  // Admin via E.164 phone_number claim
  const admPhoneClaim = fakeJwt("adm_phone", { phone_number: "+251906229717" });
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: admPhoneClaim, body: paySettingsBody })).status, 200);
  // Admin via admins/{uid} allowlist document
  assert.equal(
    (
      await req("admins/adm_allowlist", {
        method: "PATCH",
        token: owner,
        body: { fields: { uid: { stringValue: "adm_allowlist" }, role: { stringValue: "admin" } } },
      })
    ).status,
    200,
  );
  const admAllowlistToken = fakeJwt("adm_allowlist", { role: "student" });
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: admAllowlistToken, body: paySettingsBody })).status, 200);
  // Admin via users/{uid}.role == 'admin'
  assert.equal(
    (
      await req("users/adm_userdoc", {
        method: "PATCH",
        token: owner,
        body: { fields: { uid: { stringValue: "adm_userdoc" }, role: { stringValue: "admin" } } },
      })
    ).status,
    200,
  );
  const admUserDocToken = fakeJwt("adm_userdoc");
  assert.equal((await req("app_config/payment_settings", { method: "PATCH", token: admUserDocToken, body: paySettingsBody })).status, 200);

  console.log("ALL HARDENED FIRESTORE SECURITY RULES EMULATOR CHECKS PASSED (60+ assertions)!");
}

main().catch((err) => {
  console.error("Hardened rules check failed:", err);
  process.exit(1);
});
