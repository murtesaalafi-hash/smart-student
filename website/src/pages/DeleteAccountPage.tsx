import React, { useState } from 'react';
import { siteConfig } from '../config/siteConfig';

export const DeleteAccountPage: React.FC<{ onNavigate: (path: string) => void }> = ({ onNavigate }) => {
  const [fullName, setFullName] = useState('');
  const [phone, setPhone] = useState('');
  const [reason, setReason] = useState('');
  const [mailtoPrepared, setMailtoPrepared] = useState(false);

  const handlePrepareEmail = (e: React.FormEvent) => {
    e.preventDefault();
    const subject = encodeURIComponent(`Account Deletion Request — ${siteConfig.appName}`);
    const body = encodeURIComponent(
      `Hello ${siteConfig.brandName} / ${siteConfig.playDeveloperName} Support,\n\n` +
        `Please permanently delete my ${siteConfig.appName} (${siteConfig.packageName}) account and associated personal data.\n\n` +
        `Registered Full Name: ${fullName.trim()}\n` +
        `Registered Phone Number: ${phone.trim()}\n` +
        (reason.trim() ? `Optional Reason: ${reason.trim()}\n` : '') +
        `\nPlease confirm once my deletion request has been reviewed and processed.\n`
    );
    setMailtoPrepared(true);
    window.location.href = `mailto:${siteConfig.activeContactEmail}?subject=${subject}&body=${body}`;
  };

  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Google Play Account Deletion Resource</span>
          <h1>Account &amp; Data Deletion</h1>
          <p>
            How to permanently delete your <strong>{siteConfig.appName}</strong> account and associated
            personal data—either directly inside the Android app or by verified email request.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container grid-2" style={{ alignItems: 'start' }}>
          <div style={{ display: 'grid', gap: '1.25rem' }}>
            <div className="card">
              <h3>Option 1: Delete Directly Inside the App (Fastest)</h3>
              <ol style={{ paddingLeft: '1.25rem', color: 'var(--slate-700)', margin: '0.6rem 0 0' }}>
                <li>Open <strong>{siteConfig.appName}</strong> on your Android device and sign in.</li>
                <li>Tap the <strong>Profile</strong> tab in the bottom navigation bar.</li>
                <li>Open <strong>Privacy &amp; Security</strong> (or go via <strong>App Settings → Privacy Policy / Account Deletion</strong>).</li>
                <li>Scroll to <strong>Delete Your Account</strong> and tap <strong>Delete Account</strong>.</li>
                <li>Confirm by tapping <strong>Delete Permanently</strong>.</li>
              </ol>
              <p style={{ fontSize: '0.88rem', color: 'var(--slate-600)', marginTop: '0.75rem' }}>
                Note: For security, Firebase may ask you to sign out and sign back in if your session is old.
                The primary administrator account is protected from self-service deletion.
              </p>
            </div>

            <div className="card">
              <h3>What Gets Deleted vs. What May Be Retained</h3>
              <ul style={{ paddingLeft: '1.25rem', color: 'var(--slate-700)', margin: '0.5rem 0 0' }}>
                <li><strong>Deleted:</strong> Firebase Authentication account, profile document (<code>/users/&#123;uid&#125;</code>), synced learning progress &amp; study tasks (<code>/user_progress/&#123;uid&#125;</code>), exam summary results (<code>/exam_results</code>), personal notifications (<code>/notifications</code>), referred signup records, authentication credentials/index docs (<code>/auth_credentials</code>, <code>/phone_index</code>, <code>/password_resets</code>), and local cached account/session records on the device.</li>
                <li><strong>Potentially retained briefly:</strong> Limited payment transaction references or security logs only if required by applicable law, fraud prevention, or dispute resolution.</li>
              </ul>
            </div>

            <div className="info-box">
              <strong>Read our full policy:</strong>{' '}
              <a
                href="/privacy-policy"
                onClick={(e) => {
                  e.preventDefault();
                  onNavigate('/privacy-policy');
                }}
              >
                Smart Student Privacy Policy →
              </a>
            </div>
          </div>

          <div className="card">
            <h3>Option 2: Request Deletion by Email (Without App Access)</h3>
            <p style={{ color: 'var(--slate-600)', fontSize: '0.92rem', marginBottom: '1rem' }}>
              This form prepares a pre-addressed email to{' '}
              <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a> in your
              email app so you can send a verified request. <strong>No data is silently deleted from this webpage</strong>—our
              support team verifies ownership before processing email requests.
            </p>

            <form onSubmit={handlePrepareEmail}>
              <div className="form-group">
                <label htmlFor="del-name">Registered Full Name</label>
                <input
                  id="del-name"
                  className="form-input"
                  type="text"
                  required
                  placeholder="Enter your full name"
                  value={fullName}
                  onChange={(e) => setFullName(e.target.value)}
                />
              </div>

              <div className="form-group">
                <label htmlFor="del-phone">Registered Phone Number</label>
                <input
                  id="del-phone"
                  className="form-input"
                  type="tel"
                  required
                  placeholder="e.g., +251 9XX XXX XXX"
                  value={phone}
                  onChange={(e) => setPhone(e.target.value)}
                />
              </div>

              <div className="form-group">
                <label htmlFor="del-reason">Reason (Optional)</label>
                <textarea
                  id="del-reason"
                  className="form-input"
                  rows={3}
                  placeholder="Optional feedback or notes"
                  value={reason}
                  onChange={(e) => setReason(e.target.value)}
                />
              </div>

              <button type="submit" className="btn btn-danger" style={{ width: '100%' }}>
                Open Email App to Send Request
              </button>
            </form>

            {mailtoPrepared && (
              <div className="info-box" style={{ marginTop: '1rem', fontSize: '0.88rem' }}>
                Your email draft has been opened for{' '}
                <strong>{siteConfig.activeContactEmail}</strong>. Please press Send in your email client so our
                team receives your request.
              </div>
            )}
          </div>
        </div>
      </section>
    </>
  );
};
