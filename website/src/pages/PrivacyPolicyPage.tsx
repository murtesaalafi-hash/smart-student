import React from 'react';
import { siteConfig } from '../config/siteConfig';

const TOC = [
  ['intro', '1. Introduction'],
  ['collect', '2. Information We Collect'],
  ['personal', '3. Personal Information'],
  ['auth', '4. Account & Authentication'],
  ['education', '5. Educational & Exam Data'],
  ['technical', '6. Device & Technical Info'],
  ['use', '7. How We Use Information'],
  ['firebase', '8. Firebase & Third Parties'],
  ['security', '9. Data Storage & Security'],
  ['sharing', '10. Information Sharing'],
  ['retention', '11. Data Retention'],
  ['deletion', '12. Account Deletion'],
  ['children', '13. Children & Students'],
  ['rights', '14. User Rights'],
  ['cookies', '15. Cookies & Website'],
  ['changes', '16. Policy Changes'],
  ['contact', '17. Contact Information'],
] as const;

export const PrivacyPolicyPage: React.FC<{ onNavigate: (path: string) => void }> = ({ onNavigate }) => {
  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Google Play Public Privacy Policy</span>
          <h1>Privacy Policy</h1>
          <p>
            <strong>{siteConfig.appName}</strong> (<code>{siteConfig.packageName}</code>) • Brand:{' '}
            <strong>{siteConfig.brandName}</strong> • Developer:{' '}
            <strong>{siteConfig.playDeveloperName}</strong>
            <br />
            Last updated: <strong>{siteConfig.lastUpdatedLegal}</strong>
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container legal-wrapper">
          <aside className="legal-toc" aria-label="Privacy policy table of contents">
            <h3>Contents</h3>
            {TOC.map(([id, label]) => (
              <a key={id} href={`#${id}`}>
                {label}
              </a>
            ))}
          </aside>

          <article className="legal-body">
            <section id="intro">
              <h2>1. Introduction</h2>
              <p>
                This Privacy Policy describes how <strong>{siteConfig.brandName}</strong> (Google Play developer:{' '}
                <strong>{siteConfig.playDeveloperName}</strong>) collects, uses, stores, and protects information
                when you use the <strong>{siteConfig.appName}</strong> Android application (
                <code>{siteConfig.packageName}</code>) and this official website.
              </p>
              <p>
                Some educational content can be browsed without signing in, while quizzes, exams, synced
                learning progress, study planner backup, and manual subscription verification require a student account.
              </p>
            </section>

            <section id="collect">
              <h2>2. Information We Collect</h2>
              <p>
                Based on the actual Android app and Firebase backend implementation, Smart Student collects only
                information needed to run student accounts, sync learning data, deliver exams, and review optional
                manual payment or referral submissions. We do not collect advertising identifiers, precise GPS
                location, contacts, or camera/microphone recordings.
              </p>
            </section>

            <section id="personal">
              <h2>3. Personal Information</h2>
              <ul>
                <li><strong>Name:</strong> First name, last name, and full name to identify and manage your account.</li>
                <li><strong>Phone number (required):</strong> Primary account identifier normalized to international E.164 format (e.g., <code>+251...</code>).</li>
                <li><strong>Email address (optional):</strong> Used for sign-in, account communication, and support if provided during registration.</li>
                <li><strong>Student profile fields:</strong> Grade level (9, 10, 11, or 12), academic stream (General, Natural Science, or Social Science), gender, and optional school name.</li>
                <li><strong>Optional payment verification data:</strong> Only if you submit a manual subscription request—payment method (eBirr, Telebirr, or Bank Transfer), bank name/account number if supplied, amount in Birr, transaction reference, and an optional receipt image selected via the zero-permission Android Photo Picker (stored as Base64 up to ~680 KB in Firestore).</li>
                <li><strong>Optional referral records:</strong> Generated referral code, and (if registering with a code) referrer ID/name, referred student ID/name/phone, paid amount, commission percentage/amount, and approval status.</li>
              </ul>
            </section>

            <section id="auth">
              <h2>4. Account and Authentication Information</h2>
              <ul>
                <li>If you register without an email address, the app derives an internal synthetic email identifier (<code>&lt;digits&gt;@phone.smartstudent.app</code>) solely for Firebase Authentication.</li>
                <li>On our Cloud Functions backend, passwords and 6-digit password-reset verification codes are hashed using per-user random salt with <code>scrypt</code> (<code>N=16384, r=8, p=1</code>) and stored in server-only collections (<code>/auth_credentials</code>, <code>/phone_index</code>, <code>/password_resets</code>) where all client reads and writes are blocked.</li>
                <li>Direct sign-in/registration uses Firebase Authentication managed by Google LLC.</li>
                <li>On the Android device, passwords are never stored in plain text; any cached password field is scrubbed to empty before writing to local storage.</li>
              </ul>
            </section>

            <section id="education">
              <h2>5. Educational Activity and Exam Information</h2>
              <ul>
                <li><strong>Learning progress &amp; preferences</strong> (<code>/user_progress/&#123;uid&#125;</code>): Completed lesson keys, read and bookmarked notes, known and revision flashcards, completed video keys, favorite and enrolled course IDs, daily study streak, study planner tasks (title, subject, due label, duration, priority, completion state, reminder toggle), selected language, and theme mode.</li>
                <li><strong>Exam &amp; quiz results</strong> (<code>/exam_results/&#123;resultId&#125;</code>): Summary records including exam ID, subject, title, exam type, grade, semester, year, stream, date label, duration, time taken, total marks, marks obtained, percentage, correct/incorrect/unanswered counts, and pass/fail status. <em>Question-by-question answer reviews are not uploaded to Cloud Firestore.</em></li>
                <li><strong>Notifications</strong> (<code>/notifications/&#123;id&#125;</code>): Per-user and broadcast notification titles, messages, read/unread status, and timestamps.</li>
              </ul>
            </section>

            <section id="technical">
              <h2>6. Device and Technical Information</h2>
              <p>
                The Android app declares only <code>INTERNET</code> and <code>ACCESS_NETWORK_STATE</code> permissions.
                Standard Google Play Services / Firebase libraries merge routine permissions required for Firebase
                services (such as <code>READ_GSERVICES</code>, <code>WAKE_LOCK</code>, and <code>c2dm.RECEIVE</code>).
                The current app build does not include third-party advertising ID (<code>AD_ID</code>), Firebase
                Analytics, or Crashlytics SDKs.
              </p>
            </section>

            <section id="use">
              <h2>7. How We Use Information</h2>
              <ul>
                <li>Create, authenticate, and secure student and administrator accounts.</li>
                <li>Personalize displayed subjects and enforce grade, stream, and subscription access rules.</li>
                <li>Save and synchronize learning progress, study planner tasks, preferences, and exam summary results.</li>
                <li>Review manual payment requests and referral records when payment gating is enabled.</li>
                <li>Deliver account alerts and educational announcements.</li>
                <li>Respond to user support, privacy, and deletion requests.</li>
              </ul>
              <p>We do <strong>not</strong> use personal information for behavioral advertising.</p>
            </section>

            <section id="firebase">
              <h2>8. Firebase and Third-Party Services</h2>
              <p>
                Smart Student uses <strong>Google Firebase</strong> (operated by Google LLC, project ID{' '}
                <code>{siteConfig.firebaseProjectId}</code>) for backend infrastructure:
              </p>
              <ul>
                <li><strong>Firebase Authentication:</strong> Manages user sign-in sessions and account credentials.</li>
                <li><strong>Cloud Firestore:</strong> Stores profiles, learning progress, exam summary results, payment verification submissions, referral records, notifications, and curriculum data.</li>
                <li><strong>Cloud Functions for Firebase</strong> (<code>{siteConfig.firebaseRegion}</code>): Processes phone registration, login, password reset verification, and self-service account deletion server-side.</li>
              </ul>
              <p>
                Google’s privacy practices are described in the{' '}
                <a href="https://policies.google.com/privacy" target="_blank" rel="noopener noreferrer">
                  Google Privacy Policy
                </a>
                . External links you voluntarily tap (Email, Phone dialer, Telegram support/channel, or YouTube
                video lessons) open outside Smart Student and are governed by those providers’ privacy policies.
              </p>
            </section>

            <section id="security">
              <h2>9. Data Storage and Security</h2>
              <ul>
                <li><strong>In transit:</strong> Communication between the app and Firebase uses HTTPS/TLS encryption.</li>
                <li><strong>Server-side access controls:</strong> Cloud Firestore Security Rules use a default-deny policy restricting private user collections to the authenticated owner and authorized administrators, while denying all client access to authentication-secret collections.</li>
                <li><strong>On-device storage:</strong> Cached study materials, preferences, and session profile metadata (without passwords) are stored in Android private app storage (<code>Context.MODE_PRIVATE</code>) and excluded from Android Auto Backup (<code>smart_student_local_store.xml</code>). Note that this uses standard Android private app storage rather than hardware-backed encrypted preferences.</li>
                <li><strong>No absolute guarantee:</strong> While we apply reasonable technical and organizational safeguards, no internet-connected system can guarantee 100% security.</li>
              </ul>
            </section>

            <section id="sharing">
              <h2>10. Information Sharing</h2>
              <p>We do <strong>not</strong> sell or rent personal information.</p>
              <ul>
                <li><strong>Infrastructure provider:</strong> Google LLC (Firebase) processes data on our behalf strictly to operate the backend.</li>
                <li><strong>Authorized administrators:</strong> Smart Student administrators can view user profiles, payment verification requests, exam summaries, and referral records necessary for support and subscription review.</li>
                <li><strong>Legal &amp; safety:</strong> We may disclose information when required by law or to protect users, rights, and service security.</li>
              </ul>
            </section>

            <section id="retention">
              <h2>11. Data Retention</h2>
              <p>
                Account profiles, synced progress, and exam summary results are retained while your account remains
                active. When you delete your account or submit a verified deletion request, we remove your account
                and personal data from active systems. Limited records—such as payment transaction references or
                security/dispute records—may be retained temporarily only when legally required or necessary to
                prevent fraud or resolve disputes.
              </p>
            </section>

            <section id="deletion">
              <h2>12. Account Deletion</h2>
              <p>Students can delete their account and associated data in two ways:</p>
              <ul>
                <li><strong>In-app:</strong> Open Smart Student and go to <strong>Profile → Privacy &amp; Security → Delete Account</strong>, then confirm deletion.</li>
                <li>
                  <strong>Online / Email request:</strong> Visit our public{' '}
                  <a
                    href="/delete-account"
                    onClick={(e) => {
                      e.preventDefault();
                      onNavigate('/delete-account');
                    }}
                  >
                    Account Deletion page
                  </a>{' '}
                  or email <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a> with
                  subject <code>Account Deletion Request</code>, including your registered phone number and full name.
                </li>
              </ul>
            </section>

            <section id="children">
              <h2>13. Children’s and Students’ Privacy</h2>
              <p>
                Smart Student is built for Grade 9–12 high school students. Users should provide accurate information
                when creating an account. We do not knowingly collect personal information from children in violation
                of applicable law or Google Play’s Families policy. Parents or guardians who believe a student’s
                information should be reviewed or removed may contact{' '}
                <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a>.
              </p>
            </section>

            <section id="rights">
              <h2>14. User Rights</h2>
              <p>Depending on applicable law, you may request to:</p>
              <ul>
                <li>Access and review the profile information stored for your account.</li>
                <li>Update your name, grade, stream, gender, school name, or optional email inside the app.</li>
                <li>Request permanent deletion of your account and associated personal data.</li>
                <li>Ask questions or raise concerns about how your information is handled.</li>
              </ul>
            </section>

            <section id="cookies">
              <h2>15. Cookies and Website Technologies</h2>
              <p>
                This official informational website does not set advertising cookies, run third-party ad pixels,
                or load web analytics trackers. Standard server/hosting logs generated by your hosting provider
                (such as Vercel or Firebase Hosting) may briefly record basic request metadata like IP address and
                browser type to deliver pages reliably and prevent abuse.
              </p>
            </section>

            <section id="changes">
              <h2>16. Changes to This Privacy Policy</h2>
              <p>
                We may update this Privacy Policy when Smart Student’s features, Firebase configuration, or legal
                requirements change. Updates will be published on this permanent URL with a revised “Last updated”
                date at the top of the page.
              </p>
            </section>

            <section id="contact">
              <h2>17. Contact Information</h2>
              <ul>
                <li><strong>Product:</strong> {siteConfig.appName} (<code>{siteConfig.packageName}</code>)</li>
                <li><strong>Brand:</strong> {siteConfig.brandName}</li>
                <li><strong>Google Play Developer:</strong> {siteConfig.playDeveloperName}</li>
                <li><strong>Active Email:</strong> <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a></li>
                <li><strong>Telegram Support:</strong> <a href={siteConfig.telegramSupportUrl} target="_blank" rel="noopener noreferrer">{siteConfig.telegramSupportHandle}</a></li>
              </ul>
              <div className="notice-box">
                <strong>Domain Email Note:</strong> Once your custom domain is live, you may also configure{' '}
                <code>{siteConfig.privacyEmailPlaceholder}</code> and update{' '}
                <code>website/src/config/siteConfig.ts</code>.
              </div>
            </section>
          </article>
        </div>
      </section>
    </>
  );
};
