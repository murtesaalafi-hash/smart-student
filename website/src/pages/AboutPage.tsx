import React from 'react';
import { siteConfig } from '../config/siteConfig';

export const AboutPage: React.FC = () => {
  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">About {siteConfig.appName}</span>
          <h1>Supporting High School Learners With Clarity &amp; Structure</h1>
          <p>
            Smart Student is an educational Android application created under the{' '}
            <strong>{siteConfig.brandName}</strong> brand and published by{' '}
            <strong>{siteConfig.playDeveloperName}</strong>.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container grid-2" style={{ alignItems: 'center' }}>
          <div>
            <h2>What Smart Student Is</h2>
            <p style={{ color: 'var(--slate-600)' }}>
              Smart Student brings together core high school learning resources for Grades 9, 10, 11,
              and 12 in a single organized mobile application. Students can study across General,
              Natural Science, and Social Science streams without jumping between scattered PDFs and
              messaging channels.
            </p>
            <h2 style={{ marginTop: '1.5rem' }}>Our Educational Mission</h2>
            <p style={{ color: 'var(--slate-600)' }}>
              Our mission is to make structured study materials, concise revision notes, active-recall
              flashcards, offline-cached textbooks, and realistic exam practice straightforward and
              accessible on everyday Android devices.
            </p>
          </div>
          <div className="card" style={{ padding: '1rem' }}>
            <img
              src="/images/about-books.webp"
              alt="Smart Student educational books illustration"
              style={{ borderRadius: '12px', width: '100%', objectFit: 'cover' }}
            />
          </div>
        </div>
      </section>

      <section className="section section-tinted">
        <div className="container grid-3">
          <div className="card">
            <div className="feature-icon" aria-hidden="true">🎯</div>
            <h3>Our Learning Approach</h3>
            <p>
              Read unit lessons and textbooks, reinforce concepts with concise notes and flashcards,
              then verify readiness with chapter quizzes, model exams, and past entrance papers.
            </p>
          </div>
          <div className="card">
            <div className="feature-icon" aria-hidden="true">🛠️</div>
            <h3>Our Technology</h3>
            <p>
              Built natively for Android using Kotlin and Jetpack Compose, with Google Firebase
              (Authentication, Cloud Firestore, and Cloud Functions) powering accounts, syncing, and
              access controls, plus private on-device caching for offline study.
            </p>
          </div>
          <div className="card">
            <div className="feature-icon" aria-hidden="true">🛡️</div>
            <h3>Relationship With {siteConfig.brandName}</h3>
            <p>
              Smart Student is designed and supported by {siteConfig.brandName} and distributed on
              Google Play under developer name {siteConfig.playDeveloperName}. Inquiries can always
              be directed to <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a>.
            </p>
          </div>
        </div>
      </section>
    </>
  );
};
