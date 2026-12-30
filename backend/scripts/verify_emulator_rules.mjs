#!/usr/bin/env node
import assert from "node:assert/strict";

const HOST = process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085";
const PROJECT_ID = process.env.FIREBASE_PROJECT_ID || "smart-studente";
const DATABASE_ID = process.env.FIRESTORE_DATABASE_ID || "(default)";
const BASE = `http://${HOST}/v1/projects/${PROJECT_ID}/databases/${DATABASE_ID}/documents`;

async function main() {
  // 1. Seed a private user doc using admin/owner bypass
  const userWrite = await fetch(`${BASE}/users/stu_test`, {
    method: "PATCH",
    headers: {
      "Content-Type": "application/json",
      Authorization: "Bearer owner",
    },
    body: JSON.stringify({
      fields: {
        uid: { stringValue: "stu_test" },
        firstName: { stringValue: "Abebe" },
        lastName: { stringValue: "Kebede" },
        name: { stringValue: "Abebe Kebede" },
        grade: { integerValue: "12" },
        stream: { stringValue: "NATURAL_SCIENCE" },
        gender: { stringValue: "MALE" },
        schoolName: { stringValue: "Adama" },
        role: { stringValue: "student" },
        paymentStatus: { stringValue: "NONE" },
      },
    }),
  });
  assert.equal(userWrite.status, 200, "Admin/owner write to users should succeed");

  // 2. Unauthenticated guest read on public catalog collections MUST succeed (200)
  for (const path of [
    "courses",
    "course_content_chunks?pageSize=5",
    "exams?pageSize=10",
    "exam_question_chunks?pageSize=5",
    "textbooks",
    "textbook_units?pageSize=5",
    "ai_knowledge",
    "app_config/payment_settings",
    "app_config/catalog_meta",
  ]) {
    const res = await fetch(`${BASE}/${path}`);
    assert.equal(res.status, 200, `Guest read on ${path} failed with ${res.status}`);
    const body = await res.json();
    const ok = Array.isArray(body.documents) ? body.documents.length > 0 : Boolean(body.name);
    assert.ok(ok, `Expected seeded content for guest GET ${path}`);
  }

  // 3. Unauthenticated read on private users collection MUST fail (403)
  const piiRes = await fetch(`${BASE}/users/stu_test`);
  assert.equal(piiRes.status, 403, "Guest read on users/stu_test must return 403 PERMISSION_DENIED");

  // 4. Unauthenticated write on catalog collections MUST fail (403)
  const badCourseRes = await fetch(`${BASE}/courses/hack_course`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ fields: { id: { stringValue: "hack_course" } } }),
  });
  assert.equal(badCourseRes.status, 403, "Unauthenticated write to courses must return 403");

  console.log("ALL EMULATOR SEED & SECURITY RULE ASSERTIONS PASSED!");
}

main().catch((err) => {
  console.error("Rule check failed:", err);
  process.exit(1);
});
