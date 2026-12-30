#!/usr/bin/env node
import fs from "node:fs";
import path from "node:path";
import { createRequire } from "node:module";
import { fileURLToPath } from "node:url";

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);
const ROOT_DIR = path.resolve(__dirname, "../..");
const SEED_DIR = path.join(ROOT_DIR, "backend", "seed_data");

const PROJECT_ID = process.env.FIREBASE_PROJECT_ID || "smart-studente";
const DATABASE_ID = process.env.FIRESTORE_DATABASE_ID || "(default)";

const COLLECTION_FILES = [
  { file: "courses.json", collection: "courses" },
  { file: "course_content_chunks.json", collection: "course_content_chunks" },
  { file: "exams.json", collection: "exams" },
  { file: "exam_question_chunks.json", collection: "exam_question_chunks" },
  { file: "textbooks.json", collection: "textbooks" },
  { file: "textbook_units.json", collection: "textbook_units" },
  { file: "ai_knowledge.json", collection: "ai_knowledge" },
  { file: "app_config.json", collection: "app_config" },
];

function loadSeedDocs() {
  return COLLECTION_FILES.map(({ file, collection }) => {
    const fullPath = path.join(SEED_DIR, file);
    if (!fs.existsSync(fullPath)) {
      throw new Error(`Missing seed file: ${fullPath}`);
    }
    const docs = JSON.parse(fs.readFileSync(fullPath, "utf8"));
    if (!Array.isArray(docs)) {
      throw new Error(`Expected array in ${file}`);
    }
    return { collection, docs };
  });
}

function toFirestoreValue(val) {
  if (val === null || val === undefined) return { nullValue: null };
  if (typeof val === "boolean") return { booleanValue: val };
  if (typeof val === "number") {
    if (!Number.isFinite(val)) return { integerValue: "0" };
    if (Number.isInteger(val)) return { integerValue: String(val) };
    return { doubleValue: val };
  }
  if (typeof val === "string") return { stringValue: val };
  if (Array.isArray(val)) {
    return { arrayValue: { values: val.map((v) => toFirestoreValue(v)) } };
  }
  if (typeof val === "object") {
    const fields = {};
    for (const [k, v] of Object.entries(val)) {
      if (v !== undefined) fields[k] = toFirestoreValue(v);
    }
    return { mapValue: { fields } };
  }
  return { stringValue: String(val) };
}

async function seedViaFirebaseAdmin(batches) {
  const require = createRequire(path.join(ROOT_DIR, "backend", "functions", "package.json"));
  const admin = require("firebase-admin");
  if (!admin.apps.length) {
    admin.initializeApp({ projectId: PROJECT_ID });
  }
  const db = admin.firestore();
  let total = 0;
  for (const { collection, docs } of batches) {
    const BATCH_LIMIT = 250;
    const MAX_BATCH_BYTES = 3 * 1024 * 1024;
    let slice = [];
    let sliceBytes = 0;
    const flush = async () => {
      if (slice.length === 0) return;
      const batch = db.batch();
      for (const item of slice) {
        batch.set(db.collection(collection).doc(item.id), item, { merge: false });
      }
      await batch.commit();
      slice = [];
      sliceBytes = 0;
    };
    for (const item of docs) {
      if (!item.id || typeof item.id !== "string") {
        throw new Error(`Missing string id in ${collection}`);
      }
      const itemBytes = Buffer.byteLength(JSON.stringify(item), "utf8");
      if (slice.length > 0 && (slice.length >= BATCH_LIMIT || sliceBytes + itemBytes > MAX_BATCH_BYTES)) {
        await flush();
      }
      slice.push(item);
      sliceBytes += itemBytes;
    }
    await flush();
    total += docs.length;
    console.log(`  ✓ ${collection}: seeded ${docs.length} document(s) [firebase-admin]`);
  }
  return total;
}

async function seedViaRestApi(batches) {
  const emulatorHost = process.env.FIRESTORE_EMULATOR_HOST;
  const accessToken = process.env.FIRESTORE_ACCESS_TOKEN;
  const baseUrl = emulatorHost
    ? `http://${emulatorHost}/v1/projects/${PROJECT_ID}/databases/${DATABASE_ID}`
    : `https://firestore.googleapis.com/v1/projects/${PROJECT_ID}/databases/${DATABASE_ID}`;
  const docPrefix = `projects/${PROJECT_ID}/databases/${DATABASE_ID}/documents`;
  const headers = { "Content-Type": "application/json" };
  if (emulatorHost) {
    headers.Authorization = "Bearer owner";
  } else if (accessToken) {
    headers.Authorization = `Bearer ${accessToken}`;
  } else {
    throw new Error(
      "Install backend/functions dependencies (`npm --prefix backend/functions install`) with GOOGLE_APPLICATION_CREDENTIALS, or set FIRESTORE_ACCESS_TOKEN.",
    );
  }

  let total = 0;
  for (const { collection, docs } of batches) {
    const BATCH_LIMIT = 100;
    const MAX_REQUEST_BYTES = 3 * 1024 * 1024;
    let writes = [];
    let bodyBytes = 0;
    const flush = async () => {
      if (writes.length === 0) return;
      const res = await fetch(`${baseUrl}/documents:commit`, {
        method: "POST",
        headers,
        body: JSON.stringify({ writes }),
      });
      if (!res.ok) {
        const errText = await res.text();
        throw new Error(`REST commit failed for ${collection} (${res.status}): ${errText}`);
      }
      writes = [];
      bodyBytes = 0;
    };
    for (const item of docs) {
      if (!item.id || typeof item.id !== "string") {
        throw new Error(`Missing string id in ${collection}`);
      }
      const fields = {};
      for (const [k, v] of Object.entries(item)) {
        if (v !== undefined) fields[k] = toFirestoreValue(v);
      }
      const write = {
        update: {
          name: `${docPrefix}/${collection}/${item.id}`,
          fields,
        },
      };
      const writeBytes = Buffer.byteLength(JSON.stringify(write), "utf8");
      if (writes.length > 0 && (writes.length >= BATCH_LIMIT || bodyBytes + writeBytes > MAX_REQUEST_BYTES)) {
        await flush();
      }
      writes.push(write);
      bodyBytes += writeBytes;
    }
    await flush();
    total += docs.length;
    console.log(`  ✓ ${collection}: seeded ${docs.length} document(s) [REST]`);
  }
  return total;
}

async function main() {
  const emulatorHost = process.env.FIRESTORE_EMULATOR_HOST;
  console.log(
    `Seeding Firestore project="${PROJECT_ID}" ${
      emulatorHost ? `(emulator=${emulatorHost})` : "(production)"
    } from ${SEED_DIR}`,
  );
  const batches = loadSeedDocs();
  let hasAdmin = false;
  try {
    const require = createRequire(path.join(ROOT_DIR, "backend", "functions", "package.json"));
    require.resolve("firebase-admin");
    hasAdmin = true;
  } catch {
    hasAdmin = false;
  }

  const total = hasAdmin
    ? await seedViaFirebaseAdmin(batches)
    : await seedViaRestApi(batches);

  console.log(`Done! Seeded ${total} total document(s) into Firestore.`);
}

main().catch((err) => {
  console.error("Seed failed:", err);
  process.exit(1);
});
