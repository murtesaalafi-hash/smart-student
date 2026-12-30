import React, { useState } from 'react';
import { REAL_COURSES } from '../data/siteData';

const STREAMS = ['All', 'General', 'Natural Science', 'Social Science'] as const;

export const CoursesPage: React.FC = () => {
  const [stream, setStream] = useState<(typeof STREAMS)[number]>('All');
  const filtered =
    stream === 'All' ? REAL_COURSES : REAL_COURSES.filter((c) => c.streams.includes(stream));

  return (
    <>
      <section className="page-hero">
        <div className="container">
          <span className="eyebrow">Grade 9–12 Curriculum</span>
          <h1>Available Subjects &amp; Courses</h1>
          <p>
            Smart Student includes structured study content across all 12 subjects present in the
            Android app, organized by grade level and academic stream.
          </p>
        </div>
      </section>

      <section className="section">
        <div className="container">
          <div className="filter-row" role="tablist" aria-label="Filter courses by academic stream">
            {STREAMS.map((s) => (
              <button
                key={s}
                type="button"
                role="tab"
                aria-selected={stream === s}
                className={`filter-pill${stream === s ? ' active' : ''}`}
                onClick={() => setStream(s)}
              >
                {s}
              </button>
            ))}
          </div>

          <div className="grid-3">
            {filtered.map((course) => (
              <article key={course.id} className="course-card">
                <img src={course.banner} alt={`${course.subject} course banner`} className="course-cover" loading="lazy" />
                <div className="course-body">
                  <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', gap: '0.5rem' }}>
                    <h3 style={{ margin: 0 }}>{course.subject}</h3>
                    <span className="tag">{course.grades}</span>
                  </div>
                  <p style={{ margin: 0, color: 'var(--slate-600)', fontSize: '0.92rem' }}>{course.description}</p>
                  <div className="course-tags">
                    {course.highlights.map((h) => (
                      <span key={h} className="tag">{h}</span>
                    ))}
                  </div>
                </div>
              </article>
            ))}
          </div>
        </div>
      </section>
    </>
  );
};
