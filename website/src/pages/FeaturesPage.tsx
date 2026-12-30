import React, { useState } from 'react';
import { REAL_FEATURES } from '../data/siteData';

const CATEGORIES = ['All', 'Study', 'Exams', 'Progress', 'Access'] as const;

export const FeaturesPage: React.FC = () => {
  const [selected, setSelected] = useState<(typeof CATEGORIES)[number]>('All');
  const visible = selected === 'All' ? REAL_FEATURES : REAL_FEATURES.filter((f) => f.category === selected);

  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Verified App Capabilities</span>
          <h1>Features Built Into Smart Student</h1>
          <p>
            Every feature listed below reflects functionality implemented in the Smart Student Android
            application—no exaggerated claims or unbuilt mockups.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container">
          <div className="filter-row" role="tablist" aria-label="Filter features by category">
            {CATEGORIES.map((cat) => (
              <button
                key={cat}
                type="button"
                role="tab"
                aria-selected={selected === cat}
                className={`filter-pill${selected === cat ? ' active' : ''}`}
                onClick={() => setSelected(cat)}
              >
                {cat}
              </button>
            ))}
          </div>

          <div className="grid-3">
            {visible.map((feat) => (
              <div key={feat.id} className="card">
                <div className="feature-icon" aria-hidden="true">{feat.icon}</div>
                <span className="tag" style={{ display: 'inline-block', marginBottom: '0.65rem' }}>
                  {feat.category}
                </span>
                <h3>{feat.title}</h3>
                <p>{feat.description}</p>
              </div>
            ))}
          </div>
        </div>
      </section>
    </>
  );
};
