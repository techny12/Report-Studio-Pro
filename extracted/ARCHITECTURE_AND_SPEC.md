# Custom Report Generator — Complete Architecture, Feature Guide & Mobile App Plan

यह डॉक्यूमेंट आपके **Custom Report Generator** प्रोजेक्ट का पूरा ब्लूप्रिंट है — इसमें हर स्क्रीन, हर ऑप्शन का काम, पूरा डेटा मॉडल, सॉफ्टवेयर आर्किटेक्चर, और इस HTML5 वेब ऐप को **Mobile Application (Android APK / PWA via Capacitor)** में कन्वर्ट करने की स्टेप-बाय-स्टेप प्लानिंग दी गई है। इसे आप सीधे **Claude** या अपने डेस्कटॉप प्रोजेक्ट में इस्तेमाल कर सकते हैं।

---

## 1. System Architecture (मॉड्यूलर आर्किटेक्चर)

ऐप को 5 मुख्य लेयर्स में बाँटा गया है ताकि इसे बाद में Capacitor (Android/iOS) या Electron (Desktop) में आसानी से पोर्ट किया जा सके:

```text
Custom Report Generator (index.html)
├── 1. Store Module (Persistence Layer)
│   ├── localStorage: Forms, History Records, Studio Templates, Drafts, Dark Mode
│   └── IndexedDB (crg_media_db v2): Images/Logos, Signatures, KV Mirror Backup
├── 2. Engine Module (Calculation & Data Binding)
│   ├── math.js Formula Evaluator: =SUM, =AVG, =MIN, =MAX, =COUNT, =ROUND, =SQRT, =IF
│   ├── Placeholder Resolver: {{FieldName}}, {{Date}}, {{Page}}, {{COUNT(*)}}, {{SUM/AVG/MIN/MAX(Field)}}
│   └── Multi-Row Table Data Mapper (Form Fields -> History Entries)
├── 3. UI & Navigation Layer
│   ├── 3-Second Splash Screen (with Skip button)
│   ├── Mobile App Frame (430px centered bezel on desktop, edge-to-edge on phone) + Wide Mode toggle
│   ├── Bottom Navigation: [Custom Form] | [Custom Report] + Floating (+) FAB
│   └── Card-Based 3-Step Form Builder & Single-Column Multi-Page Fill Screen
├── 4. Renderer Module (Pro Report Studio)
│   ├── Photoshop-Style Contextual Ribbon (Home, Insert, Design, Layout, Data, View, Table Tools, Picture Tools)
│   ├── Dockable / Floating / Rotatable Toolbox Panel
│   ├── 794×1123 px (96-DPI A4) Zoomable Canvas with 8 Resize Handles + Rotate + Double-Click Inline Edit
│   └── Right Inspector Panel (Props, Layers, Data, Hist, Page) + Mobile Slide-Up Handle
└── 5. Export Module
    ├── Vector PDF (jsPDF — Selectable Text, Multi-Page, Page Breaks, Section Dividers)
    ├── 2x High-Res PNG Renderer (Matches Canvas Borders, Margins, Patterns, Charts)
    ├── WhatsApp Formatted Text Share (`https://wa.me/?text=...`)
    └── CSV History Export + Full JSON Backup/Restore
```

---

## 2. Data Model Schemas (डेटा संरचना)

### A. Form Object (`crg_forms_v1`)
```json
{
  "id": "id_xxx",
  "name": "Daily Quality Check",
  "createdAt": 1763800000000,
  "fields": [
    {
      "id": "id_f1",
      "identity": "Full Name",
      "type": "name",
      "prefix": "",
      "suffix": "",
      "required": true,
      "optionsList": [],
      "allowMultiple": false,
      "formula": "",
      "showInReport": true
    }
  ]
}
```

### B. Saved Record / History Entry (`crg_history_v1`)
```json
{
  "id": "id_r1",
  "reportNo": "RPT-2026-0001",
  "formId": "id_xxx",
  "formName": "Daily Quality Check",
  "createdAt": 1763801000000,
  "entries": [
    {
      "fieldId": "id_f1",
      "identity": "Full Name",
      "type": "name",
      "raw": "Rohan Das",
      "displayValue": "Rohan Das"
    }
  ]
}
```

### C. Studio Report Template (`crg_custom_reports_v4`)
```json
{
  "id": "id_t1",
  "title": "Daily Quality Report",
  "formId": "id_xxx",
  "entryId": "sample",
  "paperBase": "a4",
  "orientation": "portrait",
  "zoom": 0.6,
  "showBorders": true,
  "borderSize": 4,
  "borderStyle": "solid",
  "pageMargin": 16,
  "pagePadding": 24,
  "bgPattern": "plain",
  "bgColor": "#ffffff",
  "accentColor": "#4f46e5",
  "pages": [
    {
      "id": "p1",
      "name": "Page 1",
      "items": [
        {
          "id": "id_o1",
          "kind": "field",
          "fieldId": "id_f1",
          "x": 40, "y": 140, "w": 360, "h": 48,
          "fontSize": 16, "color": "#0f172a", "bgColor": "#f8fafc",
          "borderColor": "#cbd5e1", "borderWidth": 1, "borderRadius": 10,
          "bold": false, "italic": false, "opacity": 100, "rotation": 0,
          "visible": true, "locked": false
        }
      ]
    }
  ]
}
```

---

## 3. Complete Feature & Option Guide (कौन-सा Option क्या काम करता है)

### A. Top Header & Dashboard
| Option / Button | काम (Function) |
| :--- | :--- |
| **Backup (Download Icon)** | सभी Forms, History, Studio Templates और Drafts को एक `.json` फाइल में डाउनलोड करता है। |
| **Restore (Upload Icon)** | पहले से डाउनलोड की गई Backup `.json` फाइल से पूरा डेटा वापस लोड करता है। |
| **Phone / Wide Mode Toggle** | 430px Mobile App Frame और Full-Screen Desktop Web Layout के बीच स्विच करता है। |
| **Dark Mode (Moon Icon)** | Light और Dark थीम के बीच टॉगल करता है और इसे `localStorage` में सेव रखता है। |
| **Grid / List Toggle** | Forms को 2-column Grid कार्ड्स या Compact List व्यू में दिखाता है। |
| **Quick Form Gallery** | 1-टैप में रेडीमेड फॉर्म्स (Daily Inspection, Lab Reading, Attendance, Sales Visit) जोड़ता है। |
| **Bottom Nav: Custom Form** | `Your Forms` और `Report History` (Search + CSV Export + Edit + Generate) दिखाता है। |
| **Bottom Nav: Custom Report** | Starter Report Templates और सेव किए गए Pro Studio Templates दिखाता है। |
| **Floating `+` Button (FAB)** | `Custom Form` टैब में नया Form Builder खोलता है; `Custom Report` टैब में Studio Setup पॉपअप खोलता है। |

### B. Card-Based 3-Step Form Builder (New Mobile Design)
| Option / Feature | काम (Function) |
| :--- | :--- |
| **3 Steps (`1. Name → 2. Fields → 3. Preview`)** | बिना हॉरिज़ॉन्टल स्क्रॉल के स्टेप-बाय-स्टेप फॉर्म डिज़ाइन फ्लो। |
| **Field Card + Drag Handle (`⋮⋮`)** | हर फील्ड एक कार्ड है जिसे ऊपर-नीचे खींचकर (Drag & Drop) रीऑर्डर कर सकते हैं। |
| **Card Tap → Field Editor Bottom Sheet** | कार्ड पर टैप करने पर नीचे से शीट खुलती है जहाँ **Identity**, **Value Type**, **Prefix**, **Suffix**, **Required**, **Options (`+`)**, और **Formula (`=`)** सेट करते हैं। |
| **Name (`Max 20`)** | 20 अक्षरों की सीमा (`maxlength="20"`) और लाइव `0/20` काउंटर। |
| **Address** | मल्टी-लाइन एड्रेस टेक्स्टएरिया। |
| **Mobile (`10 Digit`)** | केवल 10 अंकों का न्यूमेरिक इनपुट, ऑटो नॉन-डिजिट फ़िल्टर, `0/10` काउंटर और सेव पर 10-डिजिट वैलिडेशन। |
| **Gender** | 3-बटन सिलेक्टर: **Male / Female / Other**। |
| **Percentage (`4 Decimal`)** | 0 से 100 तक `85.3700%` फॉर्मेट में 4 डेसीमल स्टोर करता है। |
| **Formula (`=`)** | `math.js` इंजन: `=(R3-R2)/2`, `=SUM(R1,R2)`, `=AVG(R1,R2)`, `=MIN()`, `=MAX()`, `=ROUND()`, `=IF()`। |
| **Dropdown & Multiple Choice** | `+` बटन से जितने चाहें उतने विकल्प जोड़ें; Dropdown में Single या Multi-select टॉगल उपलब्ध है। |
| **Photo / Signature / Rating / Slider / GPS / Auto-Number** | कैमरा/फोटो (IndexedDB में सेव), टच सिग्नेचर पैड, 1–5 स्टार रेटिंग, 0–100 स्लाइडर। |
| **Line Break (`Section`)** | उसी पेज पर सेक्शन डिवाइडर लाइन जोड़ता है; वैकल्पिक Heading और **"Show heading/break in Report"** टिक मार्क। |
| **Page Break (`Next Page`)** | लंबे फॉर्म को **Page 1, Page 2, Page 3...** में बाँटता है (Data Entry में Prev/Next और PDF में नया पेज)। |
| **Builder Draft Autosave** | फॉर्म बनाते समय हर बदलाव ऑटो-सेव होता है ताकि डेटा न खोए। |

### C. Single-Column Card Data Entry (Fill Screen)
- **Progress Bar**: ऊपर दिखाता है कि कितने फील्ड्स भर चुके हैं (`3 / 8 fields • 38%`).
- **Multi-Page Pagination**: अगर फॉर्म में **Page Break** है, तो `← Prev` और `Next →` बटन से पेज बदलते हैं।
- **Draft Autosave**: हर कीस्ट्रोक, स्लाइडर, टिक, जेंडर या रेटिंग क्लिक तुरंत `localStorage` + `IndexedDB` में ड्राफ्ट के रूप में सेव होता है।
- **Preview / Save / Save & Gen**:
  - **Preview**: जनरेट करने से पहले Structured Report का लाइव प्रिव्यू दिखाता है।
  - **Save**: रिकॉर्ड को `Report History` में सेव करता है (ऑटो रिपोर्ट नंबर जैसे `RPT-2026-0001` के साथ)।
  - **Save & Gen**: सेव करके सीधे Export Modal (Template Style + 6 Color Themes + Vector PDF / PNG / WhatsApp) खोलता है।

### D. Pro Report Studio (Old Theme + Photoshop Ribbon UI)
| Section / Tool | काम (Function) |
| :--- | :--- |
| **Setup Popup (`+` in Custom Report)** | Empty Form या Existing Custom Form चुनें, **Auto-Generate Style** (`Header + Data Table`, `KPI + Table + Chart`, `Field Cards`, `Blank`), Paper Size (`A4`, `A5`, `Letter`, `WA Square`), Orientation (`Portrait`/`Landscape`), या सीधे **CSV/JSON फाइल इम्पोर्ट** करके ऑटो-रिपोर्ट बनाएँ। |
| **Quick Access Bar** | Undo (`Ctrl+Z`), Redo (`Ctrl+Y`), Template Name, **Workspace Presets** (`Essentials`, `Table Work`, `Layout/Print`, `Minimal`), **Find Tool**, Reset Dock, Canvas/WhatsApp स्विचर। |
| **Contextual Ribbon Tabs** | **Home** (Format Painter, Center Align, Snap), **Insert** (Text, Heading, Table, Chart, QR, Page #, Signature), **Design** (6 One-Tap Themes), **Layout** (Portrait/Landscape, Paper Size), **Data** (Entry Source, Insert Whole Form Table, KPI Card, **Batch All Entries**), **View** (Toggle Toolbox/Right Panel), **Table Tools** (Zebra toggle), **Picture Tools** (Border toggle)। |
| **Dockable Toolbox** | Select, Pan, Text, Box, Circle, Line, Logo Upload (IndexedDB), Searchable Lucide Icon Picker — **Rotate** (Horizontal/Vertical) और **Dock/Float** टॉगल के साथ। |
| **Canvas (794×1123 A4)** | Drag-to-move, **8 Resize Handles + Rotate Handle**, **Double-Click Inline Text Edit**, **Right-Click Context Menu** (Duplicate, Lock, Bring Front, Delete), Multi-Page Strip (`+ Page`, `Dup`, `Del`), Zoom (`25%–250%`, Fit Width), और Live Status Bar (`X:Y`, Selected Size)। |
| **Right Panel (5 Tabs)** | **Props** (X/Y/W/H, Font, Rotate, Radius, Border, Opacity, Chart Type, Colors, Bold/Italic, Layer Front/Back), **Layers** (Eye, Lock, Drag-to-Reorder), **Data** (Drag-and-Drop Fields onto Canvas + Broken Link `⚠` warning), **Hist** (Click any past action to jump back), **Page** (Border Size/Style, Margin, Padding, Dotted/Grid/Accent Pattern, JSON Export)। |
| **Studio Footer** | **Preview** (Multi-Page PNG Preview Modal), **Save**, **Vector PDF** (Selectable Text for All Pages), **PNG** (2x High-Res)। |

---

## 4. Mobile App Conversion Plan (Desktop Project → Android / iOS App)

इस सिंगल-फाइल वेब ऐप को एक असली **Mobile Application (APK / Play Store)** में बदलने के लिए सबसे तेज़ और प्रोडक्शन-रेडी रास्ता **Capacitor (Ionic)** है:

### Phase 1: Desktop Project Setup (Vite + Capacitor)
```bash
mkdir custom-report-generator-mobile && cd custom-report-generator-mobile
npm init -y
npm install @capacitor/core @capacitor/cli @capacitor/android
npx cap init "Custom Report Generator" "com.customreport.generator" --web-dir=www
```
1. अपनी `index.html` फाइल को `www/index.html` में रखें।
2. **Offline Support (Zero CDN Dependency)**:
   - Tailwind CSS, Lucide Icons, Chart.js, jsPDF और math.js को `npm install` करके लोकल `www/vendor/` फोल्डर में बंडल करें ताकि ऐप बिना इंटरनेट के भी 100% चले।

### Phase 2: Native Mobile Plugins (Capacitor)
- `@capacitor/filesystem` + `@capacitor/share`: PDF और PNG फाइलों को सीधे Android के `Documents/` में सेव करने और WhatsApp पर फाइल अटैचमेंट के रूप में शेयर करने के लिए।
- `@capacitor/camera`: Photo फील्ड से सीधे फोन का कैमरा खोलने के लिए।
- `@capacitor/geolocation`: GPS Location फील्ड में असली Latitude/Longitude भरने के लिए।
- `@capacitor/status-bar` & `@capacitor/splash-screen`: नेटिव एंड्रॉइड स्टेटस बार और स्प्लैश स्क्रीन के लिए।

### Phase 3: Build Android APK
```bash
npx cap add android
npx cap copy android
npx cap open android
```
Android Studio में खुलने के बाद **Build → Build Bundle(s) / APK(s) → Build APK(s)** से इंस्टॉलेबल APK तैयार हो जाएगा।

---

## 5. Ready-to-Use Prompt for Claude (Desktop Project Handoff)

आप नीचे दिया गया प्रॉम्प्ट और `index.html` सीधे Claude को दे सकते हैं:

> "I am attaching my working single-file HTML5 app (`index.html`) and its architecture spec (`ARCHITECTURE_AND_SPEC.md`) for **Custom Report Generator**. Help me convert this into a modular, offline-ready **Capacitor Android Mobile Application** in my desktop project:
> 1. Split `index.html` into clean ES modules (`src/store.js`, `src/engine.js`, `src/builder.js`, `src/entry.js`, `src/studio.js`, `src/export.js`) without breaking any existing feature or UI theme.
> 2. Replace CDN links (Tailwind, Lucide, Chart.js, jsPDF, math.js) with local bundled Vite packages so it works 100% offline.
> 3. Integrate Capacitor plugins (`@capacitor/filesystem`, `@capacitor/share`, `@capacitor/camera`) so PDF/PNG exports and WhatsApp sharing work natively on Android."
