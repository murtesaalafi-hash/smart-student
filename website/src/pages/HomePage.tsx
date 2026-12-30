import React, { useState } from 'react';
import { siteConfig } from '../config/siteConfig';
import { HOME_FAQS, REAL_COURSES, REAL_FEATURES } from '../data/siteData';

interface PageProps {
  onNavigate: (path: string) => void;
}

export const HomePage: React.FC<PageProps> = ({ onNavigate }) => {
  const [openFaq, setOpenFaq] = useState<number | null>(0);

  const go = (e: React.MouseEvent, path: string) => {
    e.preventDefault();
    onNavigate(path);
  };

  return (
    <>
      <section className="hero">
        <div className="container hero-grid">
          <div>
            <span className="eyebrow">Grade 9–12 Learning • Android v{siteConfig.appVersion}</span>
            <h1>
              {siteConfig.appName} — <span className="gradient-text">{siteConfig.tagline}</span>
            </h1>
            <p>
              Built by <strong>{siteConfig.brandName}</strong> (Google Play developer:{' '}
              <strong>{siteConfig.playDeveloperName}</strong>), Smart Student brings structured Grade 9–12
              courses, notes, textbooks, flashcards, chapter quizzes, model exams, and national entrance
              exam practice into one clean, offline-ready Android app.
            </p>
            <div className="hero-actions">
              <a href="/download" className="btn btn-primary" onClick={(e) => go(e, '/download')}>
                Download Android App
              </a>
              <a href="/courses" className="btn btn-secondary" onClick={(e) => go(e, '/courses')}>
                Explore Courses
              </a>
            </div>
            <div className="hero-highlights">
              <span>✓ 12 Real Curriculum Subjects</span>
              <span>✓ English, Afaan Oromoo &amp; Amharic</span>
              <span>✓ No Ads or Analytics SDKs</span>
            </div>
          </div>

          <div className="hero-visual">
            <div className="hero-card">
              <img
                src="/images/screenshots/screen-quizzes.png"
                alt="Smart Student Android topic-by-topic quizzes screen"
                className="phone-shot"
              />
              <div className="hero-float-pill">
                <img src="/images/logo.png" alt="Smart Student icon" />
                <div>
                  <strong style={{ display: 'block', fontSize: '0.92rem' }}>
                    {siteConfig.appName} v{siteConfig.appVersion}
                  </strong>
                  <span style={{ fontSize: '0.8rem', color: 'var(--slate-600)' }}>
                    {siteConfig.minAndroidVersion}+ • Offline Caching
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      <section className="section section-tinted">
        <div className="container">
          <div className="section-header">
            <span className="eyebrow">Core Capabilities</span>
            <h2>Everything Built Into the App</h2>
            <p>
              Every tool below comes directly from the Smart Student Android application—built to help
              students read, recall, practice, and track progress reliably.
            </p>
          </div>
          <div className="grid-3">
            {REAL_FEATURES.slice(0, 6).map((feat) => (
              <div key={feat.id} className="card">
                <div className="feature-icon" aria-hidden="true">{feat.icon}</div>
                <h3>{feat.title}</h3>
                <p>{feat.description}</p>
              </div>
            ))}
          </div>
          <div style={{ textAlign: 'center', marginTop: '2rem' }}>
            <a href="/features" className="btn btn-secondary" onClick={(e) => go(e, '/features')}>
              View All Features →
            </a>
          </div>
        </div>
      </section>

      <section className="section">
        <div className="container">
          <div className="section-header">
            <span className="eyebrow">Actual Subjects</span>
            <h2>Featured Grade 9–12 Courses</h2>
            <p>
              Organized across General (Grades 9–10), Natural Science, and Social Science (Grades 11–12) streams.
            </p>
          </div>
          <div className="grid-3">
            {REAL_COURSES.slice(0, 6).map((course) => (
              <article key={course.id} className="course-card">
                <img src={course.banner} alt={`${course.subject} banner`} className="course-cover" loading="lazy" />
                <div className="course-body">
                  <h3>{course.subject}</h3>
                  <p style={{ fontSize: '0.9rem', color: 'var(--slate-600)', margin: 0 }}>{course.description}</p>
                  <div className="course-tags">
                    <span className="tag">{course.grades}</span>
                    {course.streams.slice(0, 2).map((s) => (
                      <span key={s} className="tag">{s}</span>
                    ))}
                  </div>
                </div>
              </article>
            ))}
          </div>
          <div style={{ textAlign: 'center', marginTop: '2rem' }}>
            <a href="/courses" className="btn btn-primary" onClick={(e) => go(e, '/courses')}>
              Browse All 12 Subjects
            </a>
          </div>
        </div>
      </section>

      <section className="section section-tinted">
        <div className="container">
          <div className="section-header">
            <span className="eyebrow">Exam Preparation</span>
            <h2>Built for Serious Practice &amp; Honest Progress</h2>
            <p>Practice under timed conditions or study step-by-step with answer explanations and scorecards.</p>
          </div>
          <div className="grid-3">
            {REAL_FEATURES.filter((f) => f.category === 'Exams' || f.id === 'results').map((feat) => (
              <div key={feat.id} className="card">
                <div className="feature-icon" aria-hidden="true">{feat.icon}</div>
                <h3>{feat.title}</h3>
                <p>{feat.description}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      <section className="section">
        <div className="container narrow">
          <div className="section-header">
            <span className="eyebrow">FAQ</span>
            <h2>Frequently Asked Questions</h2>
            <p>Clear answers about supported grades, privacy, offline study, and account management.</p>
          </div>
          <div className="faq-list">
            {HOME_FAQS.map((item, idx) => (
              <div key={item.question} className="faq-item">
                <button
                  type="button"
                  className="faq-trigger"
                  aria-expanded={openFaq === idx}
                  onClick={() => setOpenFaq(openFaq === idx ? null : idx)}
                >
                  <span>{item.question}</span>
                  <span>{openFaq === idx ? '−' : '+'}</span>
                </button>
                {openFaq === idx && <div className="faq-answer">{item.answer}</div>}
              </div>
            ))}
          </div>
        </div>
      </section>

      <section className="section">
        <div className="container">
          <div className="cta-banner">
            <h2>Ready to Start Studying Smarter?</h2>
            <p>
              Get Smart Student on Android and keep your Grade 9–12 lessons, notes, flashcards,
              textbooks, and exam practice organized in one place.
            </p>
            <div style={{ display: 'flex', justifyContent: 'center', flexWrap: 'wrap', gap: '0.85rem' }}>
              <a href="/download" className="btn btn-secondary" onClick={(e) => go(e, '/download')}>
                Go to Download Page
              </a>
              <a href="/contact" className="btn" style={{ background: 'rgba(255,255,255,0.16)', color: '#fff', borderColor: 'rgba(255,255,255,0.35)' }} onClick={(e) => go(e, '/contact')}>
                Contact Support
              </a>
            </div>
          </div>
        </div>
      </section>
    </>
  );
};
