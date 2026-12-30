import React, { useState } from 'react';
import { siteConfig } from '../config/siteConfig';

interface LayoutProps {
  currentPath: string;
  onNavigate: (path: string) => void;
  children: React.ReactNode;
}

const NAV_ITEMS = [
  { label: 'Home', path: '/' },
  { label: 'Features', path: '/features' },
  { label: 'Courses', path: '/courses' },
  { label: 'About', path: '/about' },
  { label: 'Contact', path: '/contact' },
];

export const Layout: React.FC<LayoutProps> = ({ currentPath, onNavigate, children }) => {
  const [menuOpen, setMenuOpen] = useState(false);

  const go = (e: React.MouseEvent, path: string) => {
    e.preventDefault();
    setMenuOpen(false);
    onNavigate(path);
  };

  return (
    <>
      <header className="site-header">
        <div className="container header-inner">
          <a href="/" className="brand-link" onClick={(e) => go(e, '/')}>
            <img src="/images/logo.png" alt="Smart Student logo" />
            <span className="brand-meta">
              <span>{siteConfig.appName}</span>
              <small>by {siteConfig.brandName}</small>
            </span>
          </a>

          <nav className="desktop-nav" aria-label="Primary navigation">
            {NAV_ITEMS.map((item) => (
              <a
                key={item.path}
                href={item.path}
                className={`nav-link${currentPath === item.path ? ' active' : ''}`}
                onClick={(e) => go(e, item.path)}
              >
                {item.label}
              </a>
            ))}
          </nav>

          <div className="header-cta">
            <a
              href="/download"
              className="btn btn-primary btn-sm"
              onClick={(e) => go(e, '/download')}
            >
              Download App
            </a>
          </div>

          <button
            type="button"
            className="mobile-menu-btn"
            aria-label={menuOpen ? 'Close navigation menu' : 'Open navigation menu'}
            aria-expanded={menuOpen}
            onClick={() => setMenuOpen((prev) => !prev)}
          >
            {menuOpen ? '✕' : '☰'}
          </button>
        </div>

        <nav className={`mobile-drawer${menuOpen ? ' open' : ''}`} aria-label="Mobile navigation">
          {NAV_ITEMS.map((item) => (
            <a
              key={item.path}
              href={item.path}
              className={`nav-link${currentPath === item.path ? ' active' : ''}`}
              onClick={(e) => go(e, item.path)}
            >
              {item.label}
            </a>
          ))}
          <a
            href="/download"
            className="btn btn-primary btn-sm"
            style={{ marginTop: '0.4rem' }}
            onClick={(e) => go(e, '/download')}
          >
            Download Android App
          </a>
        </nav>
      </header>

      <main>{children}</main>

      <footer className="site-footer">
        <div className="container">
          <div className="footer-grid">
            <div className="footer-col">
              <div className="brand-link" style={{ color: '#fff', marginBottom: '0.8rem' }}>
                <img src="/images/logo.png" alt="Smart Student logo" />
                <span className="brand-meta">
                  <span>{siteConfig.appName}</span>
                  <small style={{ color: '#6ee7b7' }}>by {siteConfig.brandName}</small>
                </span>
              </div>
              <p style={{ margin: '0 0 0.75rem', fontSize: '0.9rem', maxWidth: 320 }}>
                {siteConfig.tagline} Educational courses, notes, textbooks, flashcards, and exam preparation for Grade 9–12 students.
              </p>
              <p style={{ margin: 0, fontSize: '0.82rem', color: 'rgba(255,255,255,0.62)' }}>
                Google Play Developer: {siteConfig.playDeveloperName}
              </p>
            </div>

            <div className="footer-col">
              <h4>Explore</h4>
              <a href="/" onClick={(e) => go(e, '/')}>Home</a>
              <a href="/about" onClick={(e) => go(e, '/about')}>About Us</a>
              <a href="/features" onClick={(e) => go(e, '/features')}>Features</a>
              <a href="/courses" onClick={(e) => go(e, '/courses')}>Courses</a>
              <a href="/download" onClick={(e) => go(e, '/download')}>Download App</a>
            </div>

            <div className="footer-col">
              <h4>Legal &amp; Safety</h4>
              <a href="/privacy-policy" onClick={(e) => go(e, '/privacy-policy')}>Privacy Policy</a>
              <a href="/delete-account" onClick={(e) => go(e, '/delete-account')}>Account Deletion</a>
              <a href="/terms" onClick={(e) => go(e, '/terms')}>Terms &amp; Conditions</a>
            </div>

            <div className="footer-col">
              <h4>Support</h4>
              <a href="/contact" onClick={(e) => go(e, '/contact')}>Contact &amp; Help</a>
              <a href={`mailto:${siteConfig.activeContactEmail}`}>{siteConfig.activeContactEmail}</a>
              <a href={siteConfig.telegramSupportUrl} target="_blank" rel="noopener noreferrer">
                Telegram: {siteConfig.telegramSupportHandle}
              </a>
              <a href={siteConfig.telegramChannelUrl} target="_blank" rel="noopener noreferrer">
                Channel: {siteConfig.telegramChannelHandle}
              </a>
            </div>
          </div>

          <div className="footer-bottom">
            <span>© {new Date().getFullYear()} {siteConfig.appName} by {siteConfig.brandName}. Developer: {siteConfig.playDeveloperName}.</span>
            <span>Android Package: {siteConfig.packageName} • v{siteConfig.appVersion}</span>
          </div>
        </div>
      </footer>
    </>
  );
};
