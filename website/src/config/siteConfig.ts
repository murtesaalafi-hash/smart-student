/**
 * Central configuration for the Smart Student official website.
 * Update SITE_BASE_URL, PLAY_STORE_URL, and optional domain emails once deployed.
 */
export const siteConfig = {
  appName: 'Smart Student',
  brandName: 'Basirah Infinity',
  playDeveloperName: 'Darbi Tech',
  tagline: 'Learn Smarter. Achieve More.',
  packageName: 'com.smartstudent.app',
  appVersion: '3.4',
  versionCode: 15,
  minAndroidVersion: 'Android 7.0 (API 24)',
  targetAndroidSdk: 'Android 16 (API 36)',
  lastUpdatedLegal: 'December 29, 2026',

  /** Replace with your deployed HTTPS website domain (no trailing slash). */
  siteBaseUrl: 'https://YOUR-DOMAIN.com',

  /** Replace with your official Google Play Store listing URL once published. Empty string shows coming-soon state. */
  playStoreUrl: '',

  /** Active contact email verified in the Android app source code. */
  activeContactEmail: 'basirahinfinity@gmail.com',

  /** Configurable custom-domain email placeholders (update once configured on your domain). */
  supportEmailPlaceholder: 'support@YOUR-DOMAIN.com',
  privacyEmailPlaceholder: 'privacy@YOUR-DOMAIN.com',

  /** Verified Telegram links from the Android app source code. */
  telegramSupportHandle: '@basirah_infinity',
  telegramSupportUrl: 'https://t.me/basirah_infinity',
  telegramChannelHandle: '@Smart_Student_channel',
  telegramChannelUrl: 'https://t.me/Smart_Student_channel',

  firebaseProjectId: 'smart-studente',
  firebaseRegion: 'us-central1',
} as const;
