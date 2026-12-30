# Smart Student — Official Website (by Basirah Infinity)

Separate production React + TypeScript + Vite website for **Smart Student** (`com.smartstudent.app`, Google Play Developer: **Darbi Tech**).

## Pages Included
- `/` — Home
- `/about` — About Us
- `/features` — Verified Android App Features
- `/courses` — All 12 Grade 9–12 Subjects
- `/download` — App Version Info, Compatibility & Real Screenshots
- `/privacy-policy` — Complete 17-section Google Play Privacy Policy
- `/delete-account` — Public Account & Data Deletion Guide + Prefilled Email Request Builder
- `/terms` — Terms and Conditions
- `/contact` — Support, Privacy & Telegram Contact Page

## Before Deploying
1. Open `src/config/siteConfig.ts` and replace:
   - `siteBaseUrl` (`https://YOUR-DOMAIN.com` → your live HTTPS domain)
   - `playStoreUrl` (your published Google Play Store listing URL)
   - Optional domain email placeholders (`support@YOUR-DOMAIN.com`, `privacy@YOUR-DOMAIN.com`)
2. Replace `https://YOUR-DOMAIN.com` in `public/sitemap.xml` and `public/robots.txt`.
3. Update `WEBSITE_BASE_URL` in the Android app file `app/src/main/java/com/example/util/ContactLinks.kt` to the exact same domain.

## Deploy to Vercel
```bash
cd website
npm install
npm run build
npx vercel --prod
```
(`vercel.json` is preconfigured with SPA rewrites and security headers.)

## Deploy to Firebase Hosting
```bash
cd website
npm install
npm run build
firebase deploy --only hosting
```
(`firebase.json` is preconfigured to serve `dist/` with SPA rewrites.)

## Notes
- No hardcoded secrets, admin passwords, or fake API submissions exist anywhere in this website.
- All courses, features, permissions, Firebase disclosures, and version info match the Android app source code.
