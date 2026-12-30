import React from 'react';
import { siteConfig } from '../config/siteConfig';
import { APP_SCREENSHOTS } from '../data/siteData';

export const DownloadPage: React.FC = () => {
  const hasPlayUrl = Boolean(siteConfig.playStoreUrl);

  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Android Application</span>
          <h1>Download {siteConfig.appName}</h1>
          <p>
            Official Android build details verified directly from the project configuration.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container grid-2" style={{ alignItems: 'start' }}>
          <div className="card">
            <div style={{ display: 'flex', alignItems: 'center', gap: '1rem', marginBottom: '1.25rem' }}>
              <img
                src="/images/logo.png"
                alt="Smart Student app icon"
                style={{ width: 68, height: 68, borderRadius: 16, boxShadow: 'var(--shadow-sm)' }}
              />
              <div>
                <h2 style={{ margin: 0, fontSize: '1.4rem' }}>{siteConfig.appName}</h2>
                <p style={{ margin: 0, color: 'var(--slate-600)', fontSize: '0.92rem' }}>
                  {siteConfig.brandName} • Developer: {siteConfig.playDeveloperName}
                </p>
              </div>
            </div>

            {hasPlayUrl ? (
              <a
                href={siteConfig.playStoreUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ width: '100%', marginBottom: '1rem' }}
              >
                Get It on Google Play
              </a>
            ) : (
              <div className="notice-box" style={{ marginBottom: '1rem' }}>
                <strong>Google Play Link Pending Configuration:</strong> No public Play Store URL has
                been added yet. Set <code>playStoreUrl</code> in{' '}
                <code>website/src/config/siteConfig.ts</code> once your listing is live.
              </div>
            )}

            <p style={{ fontSize: '0.9rem', color: 'var(--slate-600)', margin: 0 }}>
              Need help installing or accessing your account? Reach support on Telegram (
              <a href={siteConfig.telegramSupportUrl} target="_blank" rel="noopener noreferrer">
                {siteConfig.telegramSupportHandle}
              </a>
              ) or email <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a>.
            </p>
          </div>

          <div className="card">
            <h3 style={{ marginBottom: '0.75rem' }}>Verified Application Information</h3>
            <table className="spec-table">
              <tbody>
                <tr>
                  <th>Application Name</th>
                  <td>{siteConfig.appName}</td>
                </tr>
                <tr>
                  <th>Package Name</th>
                  <td><code>{siteConfig.packageName}</code></td>
                </tr>
                <tr>
                  <th>Version</th>
                  <td>{siteConfig.appVersion} (build {siteConfig.versionCode})</td>
                </tr>
                <tr>
                  <th>Minimum Android</th>
                  <td>{siteConfig.minAndroidVersion}</td>
                </tr>
                <tr>
                  <th>Target SDK</th>
                  <td>{siteConfig.targetAndroidSdk}</td>
                </tr>
                <tr>
                  <th>Languages</th>
                  <td>English, Afaan Oromoo, Amharic</td>
                </tr>
                <tr>
                  <th>Ads &amp; Analytics</th>
                  <td>None included</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </section>

      <section className="section section-tinted">
        <div className="container">
          <div className="section-header">
            <span className="eyebrow">App Previews</span>
            <h2>Inside {siteConfig.appName}</h2>
            <p>Actual screenshots from the Smart Student learning experience.</p>
          </div>
          <div className="screenshot-grid">
            {APP_SCREENSHOTS.map((shot) => (
              <figure key={shot.src} className="screenshot-card" style={{ margin: 0 }}>
                <img src={shot.src} alt={shot.title} loading="lazy" />
                <figcaption>
                  <h4>{shot.title}</h4>
                  <p>{shot.caption}</p>
                </figcaption>
              </figure>
            ))}
          </div>
        </div>
      </section>
    </>
  );
};
