# Report Studio Pro

**Offline-first Custom Form Builder & Vector Report Studio** for **Android (Kotlin + Capacitor)**, **Desktop (Electron)**, and **Web**.

Powered by **AmoSchools.com** (`com.customreport.generator`).

---

## Features

- **Custom Form Builder:** Build structured forms with 17+ field types (text, numbers, dates, dropdowns, ratings, signatures, images, formulas) and quick starter templates.
- **Report History & CSV/JSON Export:** Record entries offline, search past submissions, and export tabular data to CSV or full backups to JSON.
- **Report Studio Canvas:** Design multi-page reports with tables, KPI cards, charts, shapes, watermarks, and custom backgrounds.
- **50+ Paper & Media Presets + Custom Dimensions:** Supports A0–A7, Letter, Legal, social banners, photo prints, or custom dimensions (`px`, `in`, `cm`, `mm`, `ft`, `m`).
- **Print-Ready Exports:** Export finished reports directly to **PDF** or **PNG**.
- **Native Kotlin Android Settings & Play Store Pages:** Includes native Kotlin `SettingsActivity` with Language selection, Backup & Restore, How to Use, User Guide, Security, Data Security, Privacy Policy, Terms of Service, App Ownership, About Us, Rating, Contact Us, and Feedback pages.

---

## Tech Stack

- **Android:** Kotlin, AndroidX, Capacitor 8 (`com.customreport.generator`)
- **Frontend:** HTML5, Tailwind CSS, JavaScript, Lucide Icons, Chart.js, jsPDF, Math.js
- **Desktop:** Electron
- **Testing:** Playwright E2E (`chromium` & `mobile-chrome`)

---

## Getting Started

### Prerequisites
- Node.js 18+
- JDK 17 (for Android Gradle builds)
- Android SDK (for building/installing APK)

### Install & Run Web / Desktop
```bash
npm install
npm run dev       # Start local Vite dev server
npm run desktop   # Launch Electron desktop workstation
```

### Run End-to-End Tests
```bash
npm test
```

### Build & Install Android APK
```bash
npx cap copy android
build_and_install.bat
```

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.
