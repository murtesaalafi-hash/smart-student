import React, { useState } from 'react';
import { siteConfig } from '../config/siteConfig';
import { HOME_FAQS } from '../data/siteData';

export const ContactPage: React.FC = () => {
  const [topic, setTopic] = useState<'Technical Support' | 'Privacy Enquiry' | 'Feedback'>('Technical Support');
  const [message, setMessage] = useState('');
  const [draftOpened, setDraftOpened] = useState(false);

  const handleOpenMail = (e: React.FormEvent) => {
    e.preventDefault();
    const subject = encodeURIComponent(`[${siteConfig.appName}] ${topic}`);
    const body = encodeURIComponent(message.trim());
    setDraftOpened(true);
    window.location.href = `mailto:${siteConfig.activeContactEmail}?subject=${subject}&body=${body}`;
  };

  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Support &amp; Enquiries</span>
          <h1>Contact {siteConfig.appName}</h1>
          <p>
            Reach the {siteConfig.brandName} / {siteConfig.playDeveloperName} team for technical support,
            privacy enquiries, account deletion assistance, or feedback.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container grid-2" style={{ alignItems: 'start' }}>
          <div style={{ display: 'grid', gap: '1.2rem' }}>
            <div className="card">
              <h3>Active Direct Email</h3>
              <p style={{ marginBottom: '0.5rem' }}>
                Verified support email currently active in the Android app:
              </p>
              <a href={`mailto:${siteConfig.activeContactEmail}`} className="btn btn-primary btn-sm">
                Email {siteConfig.activeContactEmail}
              </a>
            </div>

            <div className="card">
              <h3>Configurable Domain Email Placeholders</h3>
              <p style={{ fontSize: '0.9rem', marginBottom: '0.65rem' }}>
                Update these in <code>website/src/config/siteConfig.ts</code> once custom-domain mailboxes are set up:
              </p>
              <ul style={{ paddingLeft: '1.1rem', margin: 0, color: 'var(--slate-700)', fontSize: '0.92rem' }}>
                <li>Support: <code>{siteConfig.supportEmailPlaceholder}</code> <em>(placeholder)</em></li>
                <li>Privacy: <code>{siteConfig.privacyEmailPlaceholder}</code> <em>(placeholder)</em></li>
              </ul>
            </div>

            <div className="card">
              <h3>Telegram Community &amp; Support</h3>
              <p style={{ marginBottom: '0.65rem' }}>
                Direct help and official student announcements:
              </p>
              <div style={{ display: 'flex', flexWrap: 'wrap', gap: '0.6rem' }}>
                <a href={siteConfig.telegramSupportUrl} target="_blank" rel="noopener noreferrer" className="btn btn-secondary btn-sm">
                  Support: {siteConfig.telegramSupportHandle}
                </a>
                <a href={siteConfig.telegramChannelUrl} target="_blank" rel="noopener noreferrer" className="btn btn-secondary btn-sm">
                  Channel: {siteConfig.telegramChannelHandle}
                </a>
              </div>
            </div>
          </div>

          <div className="card">
            <h3>Compose an Email Message</h3>
            <p style={{ fontSize: '0.9rem', color: 'var(--slate-600)', marginBottom: '1rem' }}>
              Because this static site does not run a custom email server, submitting opens a prefilled draft in
              your email app addressed to <strong>{siteConfig.activeContactEmail}</strong>.
            </p>
            <form onSubmit={handleOpenMail}>
              <div className="form-group">
                <label htmlFor="contact-topic">Topic</label>
                <select
                  id="contact-topic"
                  className="form-input"
                  value={topic}
                  onChange={(e) => setTopic(e.target.value as typeof topic)}
                >
                  <option value="Technical Support">Technical Support</option>
                  <option value="Privacy Enquiry">Privacy Enquiry</option>
                  <option value="Feedback">Feedback</option>
                </select>
              </div>
              <div className="form-group">
                <label htmlFor="contact-msg">Message</label>
                <textarea
                  id="contact-msg"
                  className="form-input"
                  rows={5}
                  required
                  placeholder="Describe your question, feedback, or technical issue..."
                  value={message}
                  onChange={(e) => setMessage(e.target.value)}
                />
              </div>
              <button type="submit" className="btn btn-primary" style={{ width: '100%' }}>
                Open Email Draft
              </button>
            </form>
            {draftOpened && (
              <div className="info-box" style={{ marginTop: '1rem', fontSize: '0.88rem' }}>
                Email draft opened for <strong>{siteConfig.activeContactEmail}</strong>. Press Send in your email
                app to deliver it.
              </div>
            )}
          </div>
        </div>
      </section>

      <section className="section section-tinted">
        <div className="container narrow">
          <div className="section-header">
            <h2>Quick Help FAQs</h2>
          </div>
          <div className="grid-2">
            {HOME_FAQS.map((faq) => (
              <div key={faq.question} className="card">
                <h3 style={{ fontSize: '1rem' }}>{faq.question}</h3>
                <p style={{ fontSize: '0.9rem' }}>{faq.answer}</p>
              </div>
            ))}
          </div>
        </div>
      </section>
    </>
  );
};
