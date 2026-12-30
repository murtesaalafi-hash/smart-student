import React, { useEffect, useState } from 'react';
import { Layout } from './components/Layout';
import { siteConfig } from './config/siteConfig';
import { AboutPage } from './pages/AboutPage';
import { ContactPage } from './pages/ContactPage';
import { CoursesPage } from './pages/CoursesPage';
import { DeleteAccountPage } from './pages/DeleteAccountPage';
import { DownloadPage } from './pages/DownloadPage';
import { FeaturesPage } from './pages/FeaturesPage';
import { HomePage } from './pages/HomePage';
import { NotFoundPage } from './pages/NotFoundPage';
import { PrivacyPolicyPage } from './pages/PrivacyPolicyPage';
import { TermsPage } from './pages/TermsPage';

interface RouteMeta {
  title: string;
  description: string;
}

const ROUTE_META: Record<string, RouteMeta> = {
  '/': {
    title: `${siteConfig.appName} by ${siteConfig.brandName} — ${siteConfig.tagline}`,
    description:
      'Grade 9–12 educational Android app with structured courses, textbooks, notes, flashcards, quizzes, model exams, and entrance exam practice.',
  },
  '/about': {
    title: `About Us — ${siteConfig.appName} by ${siteConfig.brandName}`,
    description: `Learn about ${siteConfig.appName}, its educational mission, Android/Firebase architecture, and ${siteConfig.brandName}.`,
  },
  '/features': {
    title: `Features — ${siteConfig.appName}`,
    description: 'Explore every verified study, exam, progress tracking, and offline feature inside the Smart Student Android app.',
  },
  '/courses': {
    title: `Courses — ${siteConfig.appName}`,
    description: 'Browse all 12 Grade 9–12 subjects across General, Natural Science, and Social Science streams.',
  },
  '/download': {
    title: `Download Android App — ${siteConfig.appName}`,
    description: `Version ${siteConfig.appVersion} Android compatibility specs, screenshots, and official download information.`,
  },
  '/privacy-policy': {
    title: `Privacy Policy — ${siteConfig.appName} (${siteConfig.playDeveloperName})`,
    description: `Public Google Play Privacy Policy for ${siteConfig.appName} (${siteConfig.packageName}), detailing Firebase usage, data collection, security, and deletion.`,
  },
  '/delete-account': {
    title: `Account Deletion — ${siteConfig.appName}`,
    description: `Instructions and email request builder to permanently delete your ${siteConfig.appName} account and personal data.`,
  },
  '/contact': {
    title: `Contact & Support — ${siteConfig.appName}`,
    description: `Get help, privacy support, and technical assistance for ${siteConfig.appName} by ${siteConfig.brandName}.`,
  },
  '/terms': {
    title: `Terms and Conditions — ${siteConfig.appName}`,
    description: `Terms and Conditions for using the ${siteConfig.appName} Android application and official website.`,
  },
};

function normalizePath(pathname: string): string {
  if (!pathname || pathname === '/') return '/';
  return pathname.endsWith('/') ? pathname.slice(0, -1) : pathname;
}

export const App: React.FC = () => {
  const [currentPath, setCurrentPath] = useState<string>(() => normalizePath(window.location.pathname));

  useEffect(() => {
    const onPopState = () => setCurrentPath(normalizePath(window.location.pathname));
    window.addEventListener('popstate', onPopState);
    return () => window.removeEventListener('popstate', onPopState);
  }, []);

  useEffect(() => {
    const meta = ROUTE_META[currentPath] ?? {
      title: `Page Not Found — ${siteConfig.appName}`,
      description: 'Requested page could not be found.',
    };
    document.title = meta.title;
    const descTag = document.querySelector('meta[name="description"]');
    if (descTag) {
      descTag.setAttribute('content', meta.description);
    }
  }, [currentPath]);

  const navigate = (path: string) => {
    const next = normalizePath(path);
    if (next !== currentPath) {
      window.history.pushState({}, '', next);
      setCurrentPath(next);
    }
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const renderPage = () => {
    switch (currentPath) {
      case '/':
        return <HomePage onNavigate={navigate} />;
      case '/about':
        return <AboutPage />;
      case '/features':
        return <FeaturesPage />;
      case '/courses':
        return <CoursesPage />;
      case '/download':
        return <DownloadPage />;
      case '/privacy-policy':
        return <PrivacyPolicyPage onNavigate={navigate} />;
      case '/delete-account':
        return <DeleteAccountPage onNavigate={navigate} />;
      case '/contact':
        return <ContactPage />;
      case '/terms':
        return <TermsPage onNavigate={navigate} />;
      default:
        return <NotFoundPage onNavigate={navigate} />;
    }
  };

  return (
    <Layout currentPath={currentPath} onNavigate={navigate}>
      {renderPage()}
    </Layout>
  );
};

export default App;
