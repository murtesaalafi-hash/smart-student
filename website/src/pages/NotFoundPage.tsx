import React from 'react';

export const NotFoundPage: React.FC<{ onNavigate: (path: string) => void }> = ({ onNavigate }) => (
  <section className="section">
    <div className="container narrow" style={{ textAlign: 'center', padding: '4rem 1rem' }}>
      <span className="eyebrow">404</span>
      <h1 style={{ fontSize: '2.4rem', margin: '0.8rem 0' }}>Page Not Found</h1>
      <p style={{ color: 'var(--slate-600)', marginBottom: '1.75rem' }}>
        The page you requested does not exist. You can return home or visit our Privacy Policy and Account
        Deletion pages below.
      </p>
      <div style={{ display: 'flex', justifyContent: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
        <a href="/" className="btn btn-primary" onClick={(e) => { e.preventDefault(); onNavigate('/'); }}>
          Return Home
        </a>
        <a href="/privacy-policy" className="btn btn-secondary" onClick={(e) => { e.preventDefault(); onNavigate('/privacy-policy'); }}>
          Privacy Policy
        </a>
        <a href="/delete-account" className="btn btn-secondary" onClick={(e) => { e.preventDefault(); onNavigate('/delete-account'); }}>
          Account Deletion
        </a>
      </div>
    </div>
  </section>
);
