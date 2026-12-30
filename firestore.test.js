import { describe, it, before, after, beforeEach } from "node:test";
import fs from "node:fs";
import {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} from "@firebase/rules-unit-testing";
import {
  doc,
  getDoc,
  setDoc,
  updateDoc,
  deleteDoc,
  collection,
  query,
  where,
  getDocs,
  serverTimestamp,
} from "firebase/firestore";

const PROJECT_ID = "smart-studente";

let testEnv;

before(async () => {
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules: fs.readFileSync("firestore.rules", "utf8"),
      host: "127.0.0.1",
      port: 8085,
    },
  });
});

beforeEach(async () => {
  await testEnv.clearFirestore();
});

after(async () => {
  await testEnv.cleanup();
});

describe("Smart Student Zero-Trust Firestore Security Rules", () => {
  it("forbids all client reads/writes on server-only auth collections", async () => {
    const authed = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const admin = testEnv.authenticatedContext("adm_1", { role: "admin" }).firestore();

    await testEnv.withSecurityRulesDisabled(async (ctx) => {
      await setDoc(doc(ctx.firestore(), "auth_credentials", "stu_1"), {
        uid: "stu_1",
        saltHex: "abc",
        passwordHash: "def",
      });
      await setDoc(doc(ctx.firestore(), "phone_index", "+251911223344"), { uid: "stu_1" });
      await setDoc(doc(ctx.firestore(), "password_resets", "+251911223344"), { codeHash: "xyz" });
    });

    await assertFails(getDoc(doc(authed, "auth_credentials", "stu_1")));
    await assertFails(getDoc(doc(admin, "auth_credentials", "stu_1")));
    await assertFails(getDoc(doc(admin, "phone_index", "+251911223344")));
    await assertFails(getDoc(doc(admin, "password_resets", "+251911223344")));
    await assertFails(setDoc(doc(authed, "auth_credentials", "stu_1"), { hacked: true }));
  });

  it("protects student profile PII, prevents self-escalation, and allows admin edits", async () => {
    await testEnv.withSecurityRulesDisabled(async (ctx) => {
      await setDoc(doc(ctx.firestore(), "users", "stu_1"), {
        uid: "stu_1",
        firstName: "Abebe",
        lastName: "Kebede",
        name: "Abebe Kebede",
        phoneNumber: "+251911223344",
        grade: 12,
        stream: "NATURAL_SCIENCE",
        gender: "MALE",
        schoolName: "Adama High",
        role: "student",
        paymentStatus: "NONE",
        subscriptionPackage: "BASIC",
        basicUnlockedByReferrals: false,
      });
    });

    const ownerDb = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const otherDb = testEnv.authenticatedContext("stu_2", { role: "student" }).firestore();
    const adminDb = testEnv.authenticatedContext("adm_1", { role: "admin" }).firestore();
    const unauthDb = testEnv.unauthenticatedContext().firestore();

    await assertSucceeds(getDoc(doc(ownerDb, "users", "stu_1")));
    await assertFails(getDoc(doc(otherDb, "users", "stu_1")));
    await assertFails(getDoc(doc(unauthDb, "users", "stu_1")));
    await assertFails(getDocs(collection(ownerDb, "users")));
    await assertSucceeds(getDocs(collection(adminDb, "users")));

    // Owner cannot escalate role, paymentStatus, subscriptionPackage, or referral unlock
    await assertFails(updateDoc(doc(ownerDb, "users", "stu_1"), { role: "admin" }));
    await assertFails(updateDoc(doc(ownerDb, "users", "stu_1"), { paymentStatus: "APPROVED" }));
    await assertFails(updateDoc(doc(ownerDb, "users", "stu_1"), { subscriptionPackage: "PREMIUM" }));
    await assertFails(updateDoc(doc(ownerDb, "users", "stu_1"), { basicUnlockedByReferrals: true }));

    // Owner can update allowed profile fields
    await assertSucceeds(
      updateDoc(doc(ownerDb, "users", "stu_1"), {
        firstName: "Abebe",
        lastName: "Bekele",
        name: "Abebe Bekele",
        schoolName: "Addis Secondary",
        updatedAt: serverTimestamp(),
      }),
    );

    // Admin can update student info and approval status
    await assertSucceeds(
      updateDoc(doc(adminDb, "users", "stu_1"), {
        schoolName: "Hawassa STEM Academy",
        paymentStatus: "APPROVED",
        subscriptionPackage: "PREMIUM",
        updatedAt: serverTimestamp(),
      }),
    );

    // Another student cannot delete stu_1 profile, but owner can delete own profile
    await assertFails(deleteDoc(doc(otherDb, "users", "stu_1")));
    await assertSucceeds(deleteDoc(doc(ownerDb, "users", "stu_1")));
  });

  it("enforces payment request ownership, zero initial commission, and admin-only approval", async () => {
    const studentDb = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const otherDb = testEnv.authenticatedContext("stu_2", { role: "student" }).firestore();
    const adminDb = testEnv.authenticatedContext("adm_1", { role: "admin" }).firestore();

    await assertFails(
      setDoc(doc(studentDb, "payment_requests", "req_bad"), {
        userId: "stu_1",
        method: "TELEBIRR",
        amountBirr: 300,
        transactionRef: "TXN999",
        status: "APPROVED",
        createdAt: serverTimestamp(),
      }),
    );

    await assertFails(
      setDoc(doc(studentDb, "payment_requests", "req_bad_comm"), {
        userId: "stu_1",
        method: "TELEBIRR",
        amountBirr: 300,
        transactionRef: "TXN998",
        status: "PENDING",
        commissionBirr: 50,
        createdAt: serverTimestamp(),
      }),
    );

    await assertSucceeds(
      setDoc(doc(studentDb, "payment_requests", "req_1"), {
        userId: "stu_1",
        studentName: "Abebe Kebede",
        phoneNumber: "+251911223344",
        method: "TELEBIRR",
        amountBirr: 300,
        transactionRef: "TXN123456",
        status: "PENDING",
        commissionBirr: 0,
        createdAt: serverTimestamp(),
      }),
    );

    await assertFails(getDoc(doc(otherDb, "payment_requests", "req_1")));
    await assertFails(updateDoc(doc(studentDb, "payment_requests", "req_1"), { status: "APPROVED" }));
    await assertSucceeds(updateDoc(doc(adminDb, "payment_requests", "req_1"), { status: "APPROVED" }));
    await assertSucceeds(
      getDocs(query(collection(studentDb, "payment_requests"), where("userId", "==", "stu_1"))),
    );
  });

  it("hides draft/private courses from students while keeping published courses readable", async () => {
    const unauthDb = testEnv.unauthenticatedContext().firestore();
    const studentDb = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const adminDb = testEnv
      .authenticatedContext("adm_0906", { email: "251906229717@phone.smartstudent.app" })
      .firestore();

    await assertSucceeds(
      setDoc(doc(adminDb, "courses", "course_pub"), {
        id: "course_pub",
        title: "Published Math",
        subject: "Mathematics",
        grade: 12,
        stream: "GENERAL",
        isPublished: true,
        isAdminPrivate: false,
      }),
    );
    await assertSucceeds(
      setDoc(doc(adminDb, "courses", "course_draft"), {
        id: "course_draft",
        title: "Draft Physics",
        subject: "Physics",
        grade: 12,
        stream: "NATURAL_SCIENCE",
        isPublished: false,
        isAdminPrivate: true,
      }),
    );

    // Filtered query succeeds for students/guests; unfiltered query fails for non-admin
    await assertSucceeds(
      getDocs(
        query(
          collection(unauthDb, "courses"),
          where("isPublished", "==", true),
          where("isAdminPrivate", "==", false),
        ),
      ),
    );
    await assertFails(getDocs(collection(studentDb, "courses")));
    await assertFails(getDoc(doc(studentDb, "courses", "course_draft")));
    await assertSucceeds(getDocs(collection(adminDb, "courses")));
    await assertSucceeds(getDoc(doc(adminDb, "courses", "course_draft")));
  });

  it("enforces app_controls, referral_settings, announcements, notifications, exam_results, and referrals", async () => {
    const studentDb = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const otherDb = testEnv.authenticatedContext("stu_2", { role: "student" }).firestore();
    const adminDb = testEnv.authenticatedContext("adm_1", { role: "admin" }).firestore();

    // App controls & referral settings
    await assertSucceeds(
      setDoc(doc(adminDb, "app_config", "app_controls"), {
        paymentsEnabled: true,
        registrationEnabled: true,
        telegramChannelHandle: "@SmartStudentET",
      }),
    );
    await assertSucceeds(getDoc(doc(studentDb, "app_config", "app_controls")));
    await assertFails(
      setDoc(doc(studentDb, "app_config", "app_controls"), { paymentsEnabled: false }),
    );
    await assertSucceeds(
      setDoc(doc(adminDb, "app_config", "referral_settings"), {
        enabled: true,
        commissionPercent: 10,
        durationDays: 30,
        rewardPaidInvitesTarget: 10,
      }),
    );
    await assertFails(
      setDoc(doc(adminDb, "app_config", "referral_settings"), { commissionPercent: 99 }),
    );

    // Announcements
    await assertSucceeds(
      setDoc(doc(adminDb, "announcements", "ann_active"), {
        id: "ann_active",
        title: "Welcome",
        message: "Exams start Friday.",
        isActive: true,
      }),
    );
    await assertSucceeds(
      setDoc(doc(adminDb, "announcements", "ann_draft"), {
        id: "ann_draft",
        title: "Internal Draft",
        message: "Not published yet",
        isActive: false,
      }),
    );
    await assertSucceeds(getDoc(doc(studentDb, "announcements", "ann_active")));
    await assertFails(getDoc(doc(studentDb, "announcements", "ann_draft")));
    await assertSucceeds(getDocs(query(collection(studentDb, "announcements"), where("isActive", "==", true))));
    await assertFails(getDocs(collection(studentDb, "announcements")));
    await assertFails(deleteDoc(doc(studentDb, "announcements", "ann_active")));

    // Notifications
    await assertSucceeds(
      setDoc(doc(adminDb, "notifications", "n_own"), {
        id: "n_own",
        userId: "stu_1",
        title: "Hello",
        message: "Personal alert",
        isUnread: true,
        source: "student",
      }),
    );
    await assertFails(
      setDoc(doc(studentDb, "notifications", "n_fake_bcast"), {
        id: "n_fake_bcast",
        userId: "ALL",
        title: "Spam",
        message: "Fake broadcast",
        isUnread: true,
        source: "admin_broadcast",
      }),
    );
    await assertSucceeds(
      setDoc(doc(adminDb, "notifications", "n_bcast"), {
        id: "n_bcast",
        userId: "ALL",
        title: "Admin News",
        message: "Official notice",
        isUnread: true,
        source: "admin_broadcast",
      }),
    );
    await assertSucceeds(updateDoc(doc(studentDb, "notifications", "n_own"), { isUnread: false }));
    await assertFails(updateDoc(doc(studentDb, "notifications", "n_bcast"), { isUnread: false }));
    await assertFails(getDoc(doc(otherDb, "notifications", "n_own")));

    // Exam results
    await assertSucceeds(
      setDoc(doc(studentDb, "exam_results", "res_1"), {
        id: "res_1",
        userId: "stu_1",
        examId: "ex_1",
        percentage: 85,
      }),
    );
    await assertFails(getDoc(doc(otherDb, "exam_results", "res_1")));
    await assertSucceeds(getDoc(doc(adminDb, "exam_results", "res_1")));

    // Referrals
    await assertSucceeds(
      setDoc(doc(studentDb, "referrals", "ref_1"), {
        id: "ref_1",
        referralCode: "YAD123",
        ownerAccountId: "stu_2",
        referredAccountId: "stu_1",
        isApprovedAndPaid: false,
        commissionBirr: 0,
        paidAmountBirr: 0,
      }),
    );
    await assertFails(
      updateDoc(doc(studentDb, "referrals", "ref_1"), { isApprovedAndPaid: true, commissionBirr: 50 }),
    );
    await assertSucceeds(
      updateDoc(doc(adminDb, "referrals", "ref_1"), {
        isApprovedAndPaid: true,
        paidAmountBirr: 500,
        commissionBirr: 50,
      }),
    );
  });

  it("protects user_progress per owner and limits ai_knowledge ADDITIONAL writes to admins", async () => {
    const unauthDb = testEnv.unauthenticatedContext().firestore();
    const studentDb = testEnv.authenticatedContext("stu_1", { role: "student" }).firestore();
    const otherDb = testEnv.authenticatedContext("stu_2", { role: "student" }).firestore();
    const adminDb = testEnv.authenticatedContext("adm_1", { role: "admin" }).firestore();

    const progressDoc = {
      userId: "stu_1",
      completedLessonKeys: ["c1::l1"],
      readNoteKeys: ["c1::n1"],
      bookmarkedNoteKeys: ["c1::n1"],
      knownFlashcardKeys: ["c1::f1"],
      revisionFlashcardKeys: [],
      completedVideoKeys: ["c1::v1"],
      favoriteCourseIds: ["c1"],
      enrolledCourseIds: ["c1"],
      dayStreak: 4,
      selectedLanguage: "om",
      themeMode: "DARK",
      studyTasks: [],
    };

    await assertFails(setDoc(doc(unauthDb, "user_progress", "stu_1"), progressDoc));
    await assertFails(setDoc(doc(otherDb, "user_progress", "stu_1"), progressDoc));
    await assertFails(setDoc(doc(studentDb, "user_progress", "stu_1"), { ...progressDoc, userId: "stu_2" }));
    await assertSucceeds(setDoc(doc(studentDb, "user_progress", "stu_1"), progressDoc));
    await assertSucceeds(getDoc(doc(studentDb, "user_progress", "stu_1")));
    await assertFails(getDoc(doc(otherDb, "user_progress", "stu_1")));
    await assertFails(getDocs(collection(studentDb, "user_progress")));
    await assertSucceeds(getDoc(doc(adminDb, "user_progress", "stu_1")));
    await assertSucceeds(getDocs(collection(adminDb, "user_progress")));
    await assertFails(deleteDoc(doc(studentDb, "user_progress", "stu_1")));
    await assertSucceeds(deleteDoc(doc(adminDb, "user_progress", "stu_1")));

    const additionalDoc = {
      id: "ak_1",
      kind: "ADDITIONAL",
      title: "Extra Physics",
      grade: 12,
      subject: "Physics",
      content: "F = ma",
    };
    await assertFails(setDoc(doc(studentDb, "ai_knowledge", "ak_1"), additionalDoc));
    await assertSucceeds(setDoc(doc(adminDb, "ai_knowledge", "ak_1"), additionalDoc));
    await assertSucceeds(getDoc(doc(studentDb, "ai_knowledge", "ak_1")));
    await assertSucceeds(deleteDoc(doc(adminDb, "ai_knowledge", "ak_1")));
  });
});
