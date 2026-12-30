import React from 'react';
import { siteConfig } from '../config/siteConfig';

export const TermsPage: React.FC<{ onNavigate: (path: string) => void }> = ({ onNavigate }) => {
  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Legal Terms</span>
          <h1>Terms and Conditions</h1>
          <p>
            <strong>{siteConfig.appName}</strong> by <strong>{siteConfig.brandName}</strong> • Developer:{' '}
            <strong>{siteConfig.playDeveloperName}</strong>
            <br />
            Last updated: <strong>{siteConfig.lastUpdatedLegal}</strong>
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container narrow">
          <article className="legal-body">
            <section>
              <h2>1. Acceptance of Terms</h2>
              <p>
                By downloading, accessing, or using the <strong>{siteConfig.appName}</strong> Android application (
                <code>{siteConfig.packageName}</code>) or this website, you agree to these Terms and Conditions and
                our{' '}
                <a
                  href="/privacy-policy"
                  onClick={(e) => {
                    e.preventDefault();
                    onNavigate('/privacy-policy');
                  }}
                >
                  Privacy Policy
                </a>
                .
              </p>
            </section>

            <section>
              <h2>2. User Responsibilities</h2>
              <ul>
                <li>Provide accurate registration information (such as your name, phone number, grade, and stream).</li>
                <li>Use the app strictly for personal, lawful educational study and exam preparation.</li>
                <li>Comply with any applicable school rules, local laws, and Google Play policies.</li>
              </ul>
            </section>

            <section>
              <h2>3. Account Security</h2>
              <p>
                You are responsible for keeping your password confidential and for activity occurring under your
                account. Notify us promptly at{' '}
                <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a> if you
                suspect unauthorized access. You can delete your account anytime through the{' '}
                <a
                  href="/delete-account"
                  onClick={(e) => {
                    e.preventDefault();
                    onNavigate('/delete-account');
                  }}
                >
                  Account Deletion page
                </a>{' '}
                or inside the app.
              </p>
            </section>

            <section>
              <h2>4. Educational Content Usage</h2>
              <p>
                Courses, notes, flashcards, textbooks, quizzes, and exam materials provided in Smart Student are
                intended for individual student learning and revision. They may not be scraped, resold, or
                redistributed commercially without permission from the respective rights holders.
              </p>
            </section>

            <section>
              <h2>5. Intellectual Property</h2>
              <p>
                The Smart Student application software, interface design, branding, and custom study compilations
                are owned by {siteConfig.brandName} / {siteConfig.playDeveloperName} or used with permission from
                educational curriculum sources. All trademarks remain the property of their respective owners.
              </p>
            </section>

            <section>
              <h2>6. Acceptable Use</h2>
              <ul>
                <li>Do not attempt to bypass authentication, Firestore Security Rules, or subscription access checks.</li>
                <li>Do not upload false payment receipts or fraudulent transaction references.</li>
                <li>Do not interfere with or abuse backend services or Cloud Functions.</li>
              </ul>
            </section>

            <section>
              <h2>7. Subscriptions &amp; Service Availability</h2>
              <p>
                Access rules (free vs. paid packages) are configurable by app administrators. We strive to keep
                Smart Student available and accurate, but maintenance, connectivity issues, or Firebase service
                outages may temporarily interrupt online syncing or access.
              </p>
            </section>

            <section>
              <h2>8. Third-Party Services</h2>
              <p>
                Smart Student relies on Google Firebase (Authentication, Cloud Firestore, and Cloud Functions) and
                may link externally to services such as Telegram, email clients, or YouTube. We are not responsible
                for the availability, policies, or content of external third-party platforms.
              </p>
            </section>

            <section>
              <h2>9. Limitations and Disclaimers</h2>
              <p>
                Smart Student is provided as an educational study aid on an “as is” and “as available” basis. While
                we work to keep questions, notes, and explanations helpful and accurate, we cannot guarantee
                error-free content or specific exam outcomes. To the extent permitted by applicable law,{' '}
                {siteConfig.brandName} and {siteConfig.playDeveloperName} are not liable for indirect or
                consequential damages arising from use of the app or website.
              </p>
            </section>

            <section>
              <h2>10. Contact Information</h2>
              <p>
                For questions about these Terms and Conditions, contact{' '}
                <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a> or reach
                support via Telegram at{' '}
                <a href={siteConfig.telegramSupportUrl} target="_blank" rel="noopener noreferrer">
                  {siteConfig.telegramSupportHandle}
                </a>
                .
              </p>
            </section>
          </article>
        </div>
      </section>
    </>
  );
};
