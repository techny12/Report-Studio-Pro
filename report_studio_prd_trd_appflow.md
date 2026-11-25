# Report Studio (v6–v17) — Planning, Architecture, PRD, Flowchart, TRD, UI Design Chart, Backend Schema & Implementation Plan

**Product:** Custom Report Generator — Report Studio v6

**Architecture Base:** Single-file HTML5 Web & Mobile Application (`version 5.html` → `report_studio_v6.html`)

**Design Fusion:** Microsoft Word (Ribbon Simplicity) + Adobe Photoshop (Desktop Workspace & Layers) + Canva (Fonts, Effects, Gradients & Top-Right Export) + Picsart (Photo Filters, Blending & Background Removal) + CapCut (Mobile Sliding Ribbon & Bottom Tool Kit)

## Part 1: Product Requirements Document (PRD)

### 1.1 Problem Statement (Gaps in v5)

In `version 5.html`, Report Studio had four core usability and feature gaps:

1. **Incomplete Home Tab:** Switching to the `Home` tab only displayed Format Painter, Center X, and Snap — missing essential typography controls (Font Family, Font Size, Bold, Italic, Underline, Alignment, Color, Text Effects).

2. **Space-Heavy Bottom Footer:** A fixed bottom bar with four large buttons (`Preview`, `Save`, `Vector PDF`, `PNG`) consumed valuable vertical viewport space on both desktop and mobile.

3. **Missing Visual & Photo Editing Tools:** No gradient fills, no 3D text styles, no layer blending modes, no photo filter adjustments, and no background removal tool for uploaded logos/images.

4. **Static Toolbar Behavior:** Switching top tabs or selecting/double-clicking elements (Text, Image, Table, Shape) did not dynamically adapt toolbars cleanly across Desktop (Photoshop-style) and Mobile (CapCut-style) layouts.

### 1.2 Product Goals

* Deliver a **minimalistic, clutter-free UI** that combines Microsoft Word's tab clarity, Photoshop's desktop side panels, Canva's effortless styling, Picsart's photo editing, and CapCut's mobile ergonomics.

* Reclaim vertical canvas space by moving **Save**, **Preview**, **Import**, and **Export** (`Vector PDF`, `PNG`, `WhatsApp`, `JSON`) into the **top bar**.

* Provide full **contextual intelligence**: top ribbon tabs and side/bottom controls adapt automatically based on the active tab and selected canvas object.

* Preserve 100% backward compatibility with Custom Form Builder, Data Entry, Report History, `localStorage`, and `IndexedDB` persistence.

### 1.3 Combined Feature Matrix (4-App Fusion)

| Tool Category | Inspiration | Included Capabilities in Report Studio v6 | 
| ----- | ----- | ----- | 
| **Top Ribbon & Quick Access** | Microsoft Word + Canva | Dynamic tabs (`Home`, `Insert`, `Design`, `Layout`, `Data`, `View`) + Contextual tabs (`Text Format`, `Image / Picsart`, `Table Tools`); Top-right `Save`, `Preview`, `Import`, and `Export` dropdown (PDF, PNG, WA, JSON). | 
| **Typography & 3D Text** | Word + Canva | 12+ Font Families (Inter, Roboto, Poppins, Playfair Display, Montserrat, Oswald, Merriweather, Courier Prime, Georgia, etc.), Font Size (`8–96px`), Bold, Italic, Underline, Strikethrough, Text Align (Left/Center/Right), Letter Spacing, Line Height, Solid/Gradient Text Box Fill, **Text Effects / 3D Look** (`None`, `3D Extrude`, `Soft Shadow`, `Neon Glow`, `Outline`, `Retro Lift`). | 
| **Color & Gradient Engine** | Canva + Photoshop | Solid Fill + **Linear Gradient Fill** (Color Stop 1, Color Stop 2, Angle `0°–360°`, 6 one-click presets) for shapes, banners, text containers, and page backgrounds; Eyedropper/Accent sync; Transparency/Opacity (`0–100%`). | 
| **Photo Editing & BG Remover** | Picsart + Photoshop | **Client-Side Background Remover** (auto edge-color sampling or custom key color + Tolerance slider `5–120` + Restore Original), **Photo Adjustments** (Brightness, Contrast, Saturation, Blur, Grayscale, Sepia), **1-Click Presets** (`Original`, `Vivid`, `Warm`, `Cool`, `B&W`, `Vintage`, `Dramatic`), **Mask Shapes** (Rectangle, Rounded, Circle), Frame Border. | 
| **Blending & Layering** | Photoshop + Picsart | **Blend Modes** (`Normal`, `Multiply`, `Screen`, `Overlay`, `Darken`, `Lighten`, `Color Dodge`, `Difference`, `Luminosity`), Drag-to-Reorder Layers, Show/Hide Eye toggle, Lock/Unlock toggle, Bring Forward / Send Backward. | 
| **Insert & Elements** | Word + Canva | Text Box, Heading Banner, Data Table, Live Chart (Bar/Line/Pie), Shapes (Rectangle, Rounded Card, Circle, Pill, Divider Line), Lucide Icon Library (searchable), Image/Logo Upload, QR Code, Page Number (`{{Page}}`), Signature Block. | 
| **Data Binding & Selection** | Report Studio Core | Switch active Form Source & Saved Entry live, 1-click **Insert Whole Form Table**, **Insert KPI Card** (`{{COUNT(*)}}`, `{{AVG(...)}}`, `{{SUM(...)}}`), Drag-and-drop individual form fields onto canvas, **Batch Generate All Entries** (1 page per entry). | 

### 1.4 Responsive Layout Specification

#### Desktop Layout (`>= 1024px` or Full-Screen Mode — Photoshop Style)

* **Top Row 1 (Quick Access Header):** Studio title, Undo/Redo, Template Name input, Workspace Preset (`Essentials`, `Table Work`, `Layout/Print`, `Minimal`), Find Tool search, Canvas/WA switcher, **Preview**, **Save**, **Import**, and **Export Menu** (Vector PDF, PNG, WhatsApp, JSON).

* **Top Row 2 (Contextual Ribbon):** Tab strip (`Home`, `Insert`, `Design`, `Layout`, `Data`, `View` + auto-appearing `Text Format`, `Image / Picsart`, `Table Tools`) paired with a single-line compact control strip that updates immediately per tab.

* **Left Dock (Tool Kit):** Vertical Photoshop-style toolbar (`Select`, `Pan`, `Text`, `Box`, `Circle`, `Line`, `Photo`, `BG Remove`, `Icon`, `Table`, `Chart`) with dock-cycle/float/collapse controls.

* **Center Viewport:** High-contrast dark-slate canvas stage with zoom, grid/dot/stripe page background, margin/padding guides, 8-point resize handles, and rotation stem.

* **Right Dock (Access / Inspector Bar):** 5-tab inspector (`Props`, `Layers`, `Data`, `Hist`, `Page`) covering exact X/Y/W/H, typography, gradients, 3D effects, blend modes, photo filters, and layer stacking.

* **Bottom Strip (Slim Status Bar):** Multi-page selector (`P1`, `+ Page`, `Dup`, `Del`), cursor `X/Y`, selected element `W×H`, and Zoom `- / % / + / Fit`. Zero bulky export buttons.

#### Mobile Layout (`< 1024px` or Phone Mode — CapCut Style)

* **Top Row 1 (Compact Action Bar):** Template name, Undo/Redo, **Preview**, **Save**, and **Export** dropdown.

* **Top Row 2 (Single-Line Sliding Ribbon):** Horizontally scrollable single-line tab & tool ribbon (`overflow-x: auto`, `white-space: nowrap`, no wrapping) so every tab tool is reachable with a thumb swipe.

* **Center Viewport:** Maximized touch-friendly canvas area with pinch/button zoom and tap-to-select handles.

* **Bottom Dock (CapCut-Style Horizontal Tool Kit):** Fixed compact single-line horizontally scrollable bottom bar (`Select`, `Text`, `Font/3D`, `Photo`, `BG Remove`, `Blend`, `Fill/Grad`, `Shapes`, `Icons`, `Data`, `Layers`, `Page`). Tapping an inspector tool opens a collapsible **Slide-Up Sheet** (45% / 80% height toggle) that dismisses cleanly back to the canvas.

## Part 2: Technical Requirements Document (TRD)

### 2.1 System Architecture

* **Delivery Format:** Self-contained single-file HTML5 (`report_studio_v6.html`) using Tailwind CSS 3.4, Lucide Icons 0.460, Chart.js 4.4, jsPDF 2.5, and math.js 13.0.

* **Persistence Layer:**

  * `localStorage`: Forms (`crg_forms_v1`), Report History (`crg_history_v1`), Studio Templates (`crg_custom_reports_v4`), Drafts (`crg_entry_drafts_v1`, `crg_builder_draft_v1`, `crg_studio_draft_v1`).

  * `IndexedDB` (`crg_media_db`): Binary-safe DataURL storage for uploaded photos, original unedited photo backups (for BG Remover restore), and signature canvases.

* **Modular JS Structure (In-File Namespaces):**

  * `Store`: State persistence, IndexedDB media cache, auto-save drafts.

  * `Engine`: Formula evaluation (`math.js`), placeholder interpolation (`{{Field}}`, `{{Date}}`, `{{Page}}`, `{{SUM()}}`, `{{AVG()}}`, `{{COUNT(*)}}`), table dataset binding.

  * `PhotoFX`: Client-side pixel manipulation engine for Background Removal and CSS/Canvas filter synthesis.

  * `Renderer`: Virtual-to-DOM canvas rendering, contextual ribbon synchronization, right-panel/mobile-sheet inspector sync, Undo/Redo snapshot stack (max 30 states).

  * `Export`: High-DPI 2x HTML5 Canvas PNG renderer (supporting gradients, 3D text shadows, blend modes, and image filters) + jsPDF Vector PDF exporter + WhatsApp formatter + JSON serializer.

### 2.2 Upgraded Canvas Item Data Schema (v6)

Each canvas object in `state.designer.pages[idx].items[]` extends the v5 schema with backward-compatible defaults:

```
{
  "id": "id_...",
  "kind": "text | shape | field | table | chart | image | icon | qr",
  "shapeType": "text | banner | rect | circle | line | table | chart | qr | icon | pagenum | signature",
  "name": "Headline",
  "text": "Quarterly Report",
  "x": 40, "y": 40, "w": 360, "h": 56,
  "fontFamily": "Inter, sans-serif",
  "fontSize": 22,
  "textAlign": "center",
  "letterSpacing": 0,
  "lineHeight": 1.25,
  "bold": true, "italic": false, "underline": false, "strike": false,
  "textEffect": "none | 3d | shadow | neon | outline | lift",
  "color": "#0f172a",
  "bgColor": "#ffffff",
  "fillType": "solid | gradient",
  "gradStart": "#4f46e5",
  "gradEnd": "#06b6d4",
  "gradAngle": 135,
  "borderColor": "#cbd5e1",
  "borderWidth": 1,
  "borderRadius": 10,
  "opacity": 100,
  "rotation": 0,
  "blendMode": "normal",
  "mediaId": "id_media_...",
  "originalMediaId": "id_orig_...",
  "imgMask": "rect | rounded | circle",
  "imgFilter": {
    "preset": "none",
    "brightness": 100,
    "contrast": 100,
    "saturate": 100,
    "blur": 0,
    "grayscale": 0,
    "sepia": 0
  },
  "bgRemove": {
    "enabled": false,
    "tolerance": 38,
    "keyColor": "auto"
  },
  "visible": true,
  "locked": false
}


```

### 2.3 Client-Side Background Removal Algorithm (`PhotoFX.removeBackground`)

Because the app runs 100% offline/client-side without external API keys:

1. Load `originalMediaId` (preserving the untouched original image in `Store.mediaCache`) onto an offscreen `<canvas>`.

2. Sample target background RGB:

   * **`auto` mode:** Average the 4 corner pixels `(0,0)`, `(w-1,0)`, `(0,h-1)`, `(w-1,h-1)` (or detect dominant corner cluster).

   * **Custom color mode:** Parse the user-selected hex key color.

3. Run a fast **BFS Flood-Fill** from all 4 image edges (so interior subject pixels matching the background color are protected!) comparing Euclidean RGB distance `sqrt((r-tr)^2 + (g-tg)^2 + (b-tb)^2)` against `tolerance * 2.2`.

4. Apply **soft edge feathering** (`alpha = Math.round(((dist - inner) / feather) * 255)`) for pixels in the boundary band to avoid harsh jagged cutouts.

5. Export the processed canvas as `image/png`, save under a new `mediaId` in `Store.mediaCache` + IndexedDB, push an Undo snapshot, and re-render.

### 2.4 Rendering Parity (Live DOM vs. PNG Export vs. Vector PDF)

* **Live Canvas (DOM):** Uses CSS `linear-gradient(...)`, `mix-blend-mode`, `filter: brightness(...) contrast(...) saturate(...) blur(...) grayscale(...) sepia(...)`, `text-shadow` / `-webkit-text-stroke` for 3D & outline effects, and `clip-path` / `border-radius` for image masks.

* **High-Res PNG Export (2x Canvas):** Applies `ctx.createLinearGradient()` from `gradAngle`, `ctx.globalCompositeOperation` mapped from `blendMode`, `ctx.filter` for photo adjustments, multi-pass offset shadow rendering for `3d` text extrude, and `ctx.clip()` for rounded/circle image masks.

* **Vector PDF Export (jsPDF):** Preserves crisp vector text, tables, borders, solid/gradient-approximated fills, and embeds processed transparent/filtered images cleanly at exact `pdfW / dims.w` scale ratios.

### 2.5 Keyboard Shortcut Safety Guard

A global `keydown` listener is active only when `state.currentScreen === 'designer'` and checks:
`if (e.target.closest('input, textarea, select') || e.target.isContentEditable) return;`
Exception: `Escape` exits inline text editing (`blur()`) or deselects the active object.

## Part 3: App Flow & Interaction Matrix

### 3.1 End-to-End Application Flow

| Stage | Trigger / User Action | Resulting Screen / State Change | 
| ----- | ----- | ----- | 
| **1. Entry** | Launch App → Splash (3s or Skip) | Opens Dashboard (`Custom Form` or `Custom Report` Studio tab). | 
| **2. Form Setup** | Create/Edit Custom Form → Click **Create Report** (or `+` in Custom Report tab) | Opens **Pro Studio Report Setup Modal** (pick Form Source, Auto-Layout Style, Paper Size, Orientation, or CSV/JSON Import) → Launches **Report Studio v6**. | 
| **3. Top Bar** | Click **Preview** / **Save** / **Export ▾** / **Import** | `Preview` opens multi-page rendered preview modal; `Save` persists template to `customReports` + toast; `Export ▾` opens compact menu (`Vector PDF`, `High-Res PNG`, `WhatsApp Share`, `Export JSON`); `Import` loads template JSON. | 
| **4. Desktop vs Mobile** | Toggle Full Screen / Phone Mode (or resize `< 1024px`) | Desktop renders Left Tool Kit + Top 2-Row Ribbon + Right Access Bar. Mobile renders Top Single-Line Sliding Ribbon + Bottom CapCut Horizontal Tool Kit + Collapsible Inspector Sheet. | 

### 3.2 Click-by-Click Toolbar & Contextual Flow Matrix

| User Action / Click Target | Active Top Ribbon Tab & Controls Opened | Side Toolbar / Inspector Panel Response | 
| ----- | ----- | ----- | 
| **Click `Home` Tab** | Opens **Home Ribbon**: Font Family, Font Size (`-`/`#`/`+`), `B` `I` `U` `S`, Align (`L`/`C`/`R`), Text Color, Fill/Gradient toggle, Opacity slider, Format Painter, Center X, Snap toggle. | Desktop: Left Tool Kit stays visible; Right Inspector stays on `Props`. Mobile: Bottom CapCut kit stays visible. | 
| **Click `Insert` Tab** | Opens **Insert Ribbon**: `+ Text`, `+ Heading`, `+ Data Table`, `+ Chart`, `+ Photo`, `+ Icon`, `+ Box`, `+ Circle`, `+ Line`, `+ QR`, `+ Page #`, `+ Signature`. | Inserting any element auto-selects it on canvas and switches Right Inspector to `Props`. | 
| **Click `Design` Tab** | Opens **Design Ribbon**: 6 Color Themes, Solid vs Gradient Page Background, Page Pattern (`Plain`, `Dots`, `Grid`, `Top Accent`), Page Border toggle & style. | Desktop: Switches Right Panel to `Page` tab for fine margin/padding/border tweaks. | 
| **Click `Layout` Tab** | Opens **Layout Ribbon**: Portrait / Landscape toggle, Paper Size (`A4`, `A5`, `Letter`, `WA Square`), Align Selected (Left, Center X, Right, Middle Y), Bring Front / Send Back. | Syncs canvas dimensions immediately and recalculates Fit zoom. | 
| **Click `Data` Tab** | Opens **Data Ribbon**: Form Source selector, Entry selector (`Sample` or saved history rows), `+ Whole Form Table`, `+ KPI Card`, `Batch All Entries`. | Desktop: Switches Right Panel to `Data` tab showing draggable form field chips. | 
| **Click `View` Tab** | Opens **View Ribbon**: Toggle Left Tool Kit, Toggle Right Inspector, Zoom `-` / `Fit` / `+`, Show/Hide Padding Guides, Snap Grid toggle, Keyboard Shortcuts (`?`). | Toggles panels without losing selection or canvas state. | 
| **Single-Click on Text Element** | Auto-reveals & highlights contextual **`Text Format`** tab: Font Family, Size, `B`/`I`/`U`/`S`, Align, **3D / Text Effect** (`None`, `3D Extrude`, `Shadow`, `Neon`, `Outline`, `Lift`), Letter Spacing, Text Color, Fill/Gradient. | Shows 8 resize handles + rotation handle on canvas; Right Inspector opens `Props` with Typography, Gradient, Blend Mode & Position (`X/Y/W/H`). | 
| **Double-Click on Text Element** | Enters **Inline Text Edit Mode** (`contentEditable="true"` with dashed indigo cursor border); keeps `Home` / `Text Format` controls usable so user can style while editing. | Disables drag movement so user can select/type text naturally; on blur or `Escape`, saves snapshot to Undo/History stack and syncs `Props` text input. | 
| **Single-Click on Image / Logo** | Auto-reveals & activates contextual **`Image / Picsart`** tab: **Auto Remove BG** button, Tolerance slider, **Restore Original**, Filter Preset dropdown (`Vivid`, `Warm`, `Cool`, `B&W`, `Vintage`, `Dramatic`), Brightness/Contrast sliders, Blend Mode dropdown, Mask Shape (`Rect`/`Rounded`/`Circle`), Frame Border. | Right Inspector opens `Props` showing full Picsart Photo Studio controls (Brightness, Contrast, Saturation, Blur, Blend Mode, Opacity, BG Remover). | 
| **Single-Click on Data Table** | Auto-reveals & activates contextual **`Table Tools`** tab: Toggle Zebra Stripes, Header Accent Color, Refresh Bound Data, Font Size. | Right Inspector shows Table dimensions, Opacity, Border, and Blend Mode. | 
| **Single-Click on Shape / Icon** | Keeps `Home` active and enables Solid/Gradient Fill controls, Border Width/Color, Corner Radius, Blend Mode, and Opacity. | Right Inspector opens `Props` with Gradient color stops, Angle slider, Radius, and Blend Mode. | 
| **Right-Click on Any Canvas Object** | Opens floating Context Menu at cursor: `Duplicate`, `Copy Style`, `Lock / Unlock`, `Bring to Front`, `Send to Back`, `Delete`. | Executes action immediately with Undo support. | 
| **Mobile: Tap Bottom CapCut Tool** | Tapping `Text`/`Photo`/`Shapes`/`Icons` inserts or triggers tool immediately; tapping `Font/3D`, `BG Remove`, `Fill/Grad`, `Blend`, `Layers`, `Data`, or `Page` opens the **Slide-Up Inspector Sheet** directly to that section. | Sheet includes a drag/tap handle (`Expand` / `Close`) so canvas stays unobstructed. | 

### 3.3 Desktop Keyboard Shortcuts Reference

| Shortcut | Action | Category | 
| ----- | ----- | ----- | 
| `Ctrl + Z` | Undo last canvas action | History | 
| `Ctrl + Y` or `Ctrl + Shift + Z` | Redo undone action | History | 
| `Ctrl + S` | Save current Studio template (prevents browser Save dialog) | File | 
| `Ctrl + D` | Duplicate selected element (+20px offset) | Edit | 
| `Delete` or `Backspace` | Delete selected element (with Undo toast) | Edit | 
| `Arrow Keys` | Nudge selected element by `1px` | Position | 
| `Shift + Arrow Keys` | Nudge selected element by `10px` | Position | 
| `Ctrl + B` | Toggle **Bold** on selected text/field | Typography | 
| `Ctrl + I` | Toggle *Italic* on selected text/field | Typography | 
| `Ctrl + U` | Toggle Underline on selected text/field | Typography | 
| `V` | Switch to Select / Move tool | Tool Kit | 
| `H` | Switch to Hand / Pan tool | Tool Kit | 
| `T` | Insert new Text box | Tool Kit | 
| `R` | Insert new Rectangle box | Tool Kit | 
| `C` | Insert new Circle shape | Tool Kit | 
| `L` | Insert new Divider line | Tool Kit | 
| `Double-Click` (on Text) | Enter inline text editing mode | Typography | 
| `Escape` | Exit inline text edit OR deselect active element | Navigation | 
| `+` / `-` | Zoom In / Zoom Out canvas | View | 
| `0` | Fit canvas to viewport | View | 
| `?` | Open Keyboard Shortcuts overlay | Help | 

## Part 4: UI & UX Design Specification

### 4.1 Design Philosophy & Visual Tokens

* **Minimalistic Hybrid Chrome:** Dark slate studio chrome (`#020617` top bar, `#0f172a` ribbon & tool kit, `#1e293b` dotted canvas viewport) paired with a crisp white page canvas (`#ffffff`) and clean light-mode right inspector (`#ffffff` / `#f8fafc`), keeping focus squarely on the report being designed.

* **Primary Accent & Contextual Signals:**

  * Primary Action / Selection: Indigo (`#4f46e5`)

  * Save / Positive Action: Emerald (`#059669`)

  * Text Format Contextual Tab: Indigo Tint (`rgba(99,102,241,0.25)`)

  * Image / Picsart Contextual Tab: Pink Tint (`rgba(236,72,153,0.25)`)

  * Table Tools Contextual Tab: Amber Tint (`rgba(245,158,11,0.25)`)

* **Typography Scale:** UI controls use `Inter` (`11px–13px`, `font-weight: 600–800`); canvas elements support 9 built-in web fonts (`Inter`, `Poppins`, `Montserrat`, `Roboto`, `Playfair Display`, `Merriweather`, `Oswald`, `Courier Prime`, `Georgia`) from `8px` to `96px`.

### 4.2 Layout Blueprints (Desktop vs. Mobile)

| Zone | Desktop (`>= 1024px`, Photoshop-Style) | Mobile (`< 1024px`, CapCut-Style) | 
| ----- | ----- | ----- | 
| **Top Row 1** | Quick Access Bar: Undo/Redo, Template Name, Workspace Preset, Find Tool, Canvas/WA toggle + Top-Right `Preview`, `Save`, `Import`, `Export ▾` | Compact Single-Line Action Bar: Undo/Redo, Template Name, `Preview`, `Save`, `Export ▾` | 
| **Top Row 2** | Single-Line Contextual Ribbon (`Home`, `Insert`, `Design`, `Layout`, `Data`, `View` + auto contextual tabs) | Single-Line Horizontally Sliding Ribbon (`overflow-x: auto`, swipeable with thumb) | 
| **Left Zone** | Vertical 96px Tool Kit (`Select`, `Pan`, `Text`, `Box`, `Circle`, `Line`, `Photo`, `BG Rem`, `Icon`, `Table`, `Chart`) with Float/Dock toggle | Hidden (replaced by Bottom CapCut Tool Kit to maximize canvas width) | 
| **Center Zone** | High-contrast dotted viewport with live A4/A5/Letter/WA page, 8-point resize handles, rotation stem, and slim status bar (`Pages`, `X/Y`, `W×H`, `Zoom`, `Fit`) | Full-width touch canvas + slim status bar directly above the bottom tool kit | 
| **Right / Sheet Zone** | Fixed 320px Access Bar (`Props`, `Layers`, `Data`, `Hist`, `Page`) | Collapsible Slide-Up Inspector Sheet (52% / 80% height toggle + Close button), hidden by default | 
| **Bottom Zone** | Zero bulky footer (only 28px slim status bar) | Fixed 56px CapCut-style single-line horizontal Tool Kit (`Select`, `Text`, `Font/3D`, `Photo`, `BG Rem`, `Fill/Grad`, `Shape`, `Icon`, `Data`, `Layers`, `Page`) | 

## Part 5: Backend Architecture & Database Schema

Report Studio v6 runs **offline-first** in the browser (`localStorage` + `IndexedDB`) and is structured to sync seamlessly with a REST/PostgreSQL backend when deployed multi-user.

### 5.1 Relational Database Schema (PostgreSQL / SQLite Ready)

| Table | Primary Key | Key Columns & Types | Purpose | 
| ----- | ----- | ----- | ----- | 
| `users` | `id (UUID)` | `email (VARCHAR UNIQUE)`, `full_name (VARCHAR)`, `theme_pref (VARCHAR)`, `created_at (TIMESTAMP)` | User accounts and UI preferences (Dark/Light, Desktop/Mobile default). | 
| `custom_forms` | `id (UUID)` | `user_id (FK -> users.id)`, `name (VARCHAR)`, `fields_json (JSONB)`, `version (INT)`, `updated_at (TIMESTAMP)` | Stores Custom Form definitions (Identity, Type, Options, Formula, Prefix, Suffix, Required). | 
| `form_entries` | `id (UUID)` | `form_id (FK -> custom_forms.id)`, `report_no (VARCHAR)`, `entries_json (JSONB)`, `created_at (TIMESTAMP)` | Stores submitted form records used for Report History, CSV export, and Studio data binding. | 
| `studio_templates` | `id (UUID)` | `user_id (FK -> users.id)`, `form_id (FK NULLABLE)`, `title (VARCHAR)`, `paper_base (VARCHAR)`, `orientation (VARCHAR)`, `page_settings_json (JSONB)`, `pages_json (JSONB)`, `updated_at (TIMESTAMP)` | Stores Report Studio v6 multi-page layouts, layers, gradients, 3D text styles, blend modes, and photo FX. | 
| `media_assets` | `id (UUID)` | `user_id (FK -> users.id)`, `original_asset_id (FK NULLABLE)`, `mime_type (VARCHAR)`, `storage_url (TEXT)`, `bg_removed (BOOLEAN)`, `created_at (TIMESTAMP)` | Stores uploaded logos/photos, signature PNGs, and background-removed cutouts (mirrors IndexedDB `images` store). | 

### 5.2 REST API Endpoints (Optional Cloud Sync)

| Method | Endpoint | Request / Response Summary | 
| ----- | ----- | ----- | 
| `GET` / `POST` | `/api/v1/forms` | List user's custom forms or create a new form definition (`fields_json`). | 
| `GET` / `POST` | `/api/v1/forms/:formId/entries` | Fetch saved report entries for a form or submit a new entry (`report_no` auto-generated). | 
| `GET` / `POST` / `PUT` | `/api/v1/studio/templates/:id?` | Load, create, or auto-save Report Studio v6 templates (`pages_json`, `page_settings_json`). | 
| `POST` | `/api/v1/media/upload` | Upload image/signature binary; returns `media_id` and CDN URL (with optional server-side AI BG removal hook). | 
| `GET` / `POST` | `/api/v1/backup/export` & `/import` | Full JSON workspace dump/restore compatible with the client-side `Backup` and `Restore` buttons. | 

## Part 6: 6-App Reverse-Engineered UX Redesign (v6.5 — Desktop, Web & Mobile Combo)

To eliminate ribbon crowding and make **Report Studio** genuinely intuitive across **Windows 11 Desktop**, **Web Browser**, and **Mobile**, v6.5 integrates two additional mobile-first creative powerhouses (**PixelLab** and **Whiteboard / Teaching Board**) alongside Word, Photoshop, Canva, and PicsArt.

### 6.1 Six-App Reverse-Engineering Matrix

| Reference App | Core UX Pattern Reverse-Engineered | Implementation in Report Studio v6.5 | 
| ----- | ----- | ----- | 
| **1. Adobe Photoshop** | Slim icon-first Left Tool Rail (`56px`), Right Dock Inspector (`Props`, `Layers`, `Data`, `Hist`, `Page`), Blend Modes, Dark Canvas Stage | Decluttered 56px vertical icon rail with keyboard tooltips (`V`, `H`, `T`, `P`, `M`, `E`, `R`, `C`) giving maximum canvas area on Windows 11 & Web. | 
| **2. Microsoft Office Word** | Clean **2-Tier Ribbon** (Row 1 = clean Tab Strip, Row 2 = spacious grouped Tool Strip) + Quick Access Top Bar | Eliminated single-line crowding by separating Ribbon Tabs from Tool Controls; `Preview`, `Save`, `Import`, and `Export ▾` live cleanly in the top-right bar. | 
| **3. Canva** | **Floating Quick-Action Pill** right above the selected canvas object + effortless gradients & top-right Export | Selecting any element reveals a floating pill (`Edit`, `Dup`, `↑ Front`, `↓ Back`, `Lock`, `Del`) directly above the bounding box — works on both mouse and touch. | 
| **4. PixelLab** | **9-Point Relative Position Grid**, Text Stroke/Outline Width & Color, 3D Extrude Depth, Text Case (`AA`/`aa`/`Aa`), Letter Spacing | Added 3×3 one-tap alignment grid (`↖ ↑ ↗ / ← • → / ↙ ↓ ↘`) plus dedicated PixelLab Text controls (`strokeWidth`, `strokeColor`, `depth3d`, `textCase`). | 
| **5. PicsArt** | One-tap Auto Background Remover + Tolerance + Restore, 7 Photo Filter Presets, Brightness/Contrast/Saturation/Blur, Mask Shapes | Contextual `PicsArt Photo` tab auto-activates when any image is selected, powered by client-side BFS corner-flood BG removal + Canvas filter pipeline. | 
| **6. Whiteboard / Teaching Board** | **Freehand Pen**, **Translucent Highlighter**, **Stroke Eraser**, **Sticky Notes**, and Dot/Grid Boards | Added dedicated `Draw` ribbon tab & SVG freehand drawing overlay per page (`page.strokes[]`) with Pen, Highlighter, Eraser, Undo Stroke, Clear Board, and Sticky Note presets — exported cleanly to HD PNG & Vector PDF. | 

### 6.2 Extended Schema Additions (v6.5)

```
{
  "page": {
    "id": "p1",
    "name": "Page 1",
    "items": [
      {
        "strokeWidth": 0,
        "strokeColor": "#0f172a",
        "depth3d": 4,
        "textCase": "none | upper | lower | title"
      }
    ],
    "strokes": [
      {
        "id": "st_...",
        "tool": "pen | highlighter",
        "color": "#ef4444",
        "size": 4,
        "opacity": 1,
        "points": [[120, 240], [124, 245]]
      }
    ]
  }
}

```

## Part 7: Tool-to-Ribbon Classification & Modal Flow (PixelLab + Whiteboard Review)

Based on the reviewed PixelLab and Whiteboard UI screenshots, every tool is classified cleanly so the **Top Ribbon** stays single-row, the **Canvas** stays fixed full-to-page (only 2-finger pinch zooms/pans), and the **Bottom Toolbar** (`72px`, large icon + label) reflects the active Ribbon tab alongside default quick tools.

### 7.1 Complete Ribbon Tab Classification

| Top Ribbon Tab | Tools Reflected in Bottom Toolbar | What Opens / Happens on Click | 
| ----- | ----- | ----- | 
| **Home** | Categorized Fonts (25+ Official/Simple/Heading/Stylish/Mono), Font Size (`-`/`#`/`+`), `B`/`I`/`U`/`S`, Align, 3D/Emboss FX, Text Padding, Text Color, Fill Color, `⊘ Transparent`, `Gradient`, Format Painter, Center X, Snap | Immediately styles the selected text, shape, or field on the fixed canvas without shifting the page. | 
| **Insert** | `+ Text`, `+ Shapes (2D/3D/Math)`, `+ Math Formula (Σ)`, `+ Data Table`, `+ Chart`, `+ Photo`, `+ Icon`, `+ QR`, `+ Draw Sign`, `+ Sticky Note`, `+ Page #` | `+ Shapes` opens the **2D / 3D / Math Shapes Picker** (with **Fill Shape ON/OFF** transparent toggle); `+ Formula` opens the **Math Formula Builder** (`√x, x², Σ, ∫, π, θ, ±`); `+ Draw Sign` opens the **Signature Pad** modal. | 
| **Draw** | `Select`, `Brushes` (`Pen`, `Brush`, `Marker`, `Highlight`, `Calligraphy`), `Eraser`, Quick Ink Swatches, `Undo Ink`, `Clear Ink` | Clicking **Brushes** opens the **Brushes Modal** (live stroke preview, 5 brush types, color swatches, quick sizes `4/8/12/24/48` + slider). Clicking **Eraser** opens the **Eraser Size Modal** (`10/20/40/60/80` + slider). Canvas locks so 1-finger drawing never scrolls the page. | 
| **Design** | 6 Official Color Themes, Board Pattern (`Plain`, `Dots`, `Grid`, `Ruled Notebook`, `Top Accent`), `Page Gradient`, `Page Border` | Updates the board background and accent palette live across the page. | 
| **Layout** | `Portrait` / `Landscape`, Paper Size (`A4`, `A5`, `Letter`, `WA Square`), Align (`Left`/`Center`/`Right`), Layer Order (`Front`/`Back`) | Recalculates full-to-page auto-fit scale immediately so the page stays centered and fixed. | 
| **Data** | Form Source selector, Entry selector, `+ Form Table`, `+ KPI Card`, `Batch All Entries` | Dynamically binds live form submissions to tables, KPI cards, and field chips. | 
| **View** | `Layers Drawer`, `Properties Inspector`, `Fit Page`, `Shortcuts (?)` | Opens/closes overlays without altering canvas zoom or element positions. | 
| **Text Style** *(Contextual)* | `Flat`, `3D Extrude`, `Emboss`, `Shadow`, `Neon`, `Outline`, Letter Spacing, Stroke Width & Color, Case (`AA`/`Aa`/`aa`), `Edit Text` | Auto-activates when any Text/Heading/Formula element is selected. | 
| **Image Tools** *(Contextual)* | `Remove BG`, Tolerance, `Restore`, Photo Filter Presets, `Hue`, `Vignette`, `Brightness`, `Contrast`, `Blend Mode`, `Mask`, `Border` | Auto-activates when any Photo/Logo/Signature image is selected (combining PicsArt BG Removal + PixelLab photo adjustments). | 
| **Table Tools** *(Contextual)* | `Toggle Zebra`, `Change Data Source` | Auto-activates when a bound Data Table is selected. | 

### 7.2 Layers Panel Behavior (PixelLab-Style Flow)

Clicking the **Layers** icon in the Top Ribbon (or Inspector `Layers` tab) opens the Layer Manager showing every canvas object stacked top-to-bottom:

* **Drag Handle (`⋮⋮`)**: Drag any card up/down to change visual z-order immediately.

* **Tap Layer Name**: Selects that element on the canvas (even if buried behind another object).

* **Lock (`🔒`)**: Freezes element position/resize/delete so accidental touches cannot move it.

* **Edit (`✎`)**: Jumps directly to `Props` (or inline text edit) for that layer.

* **Eye (`👁`)**: Hides/shows the layer on canvas and exports without deleting it.

* **Trash (`🗑`)**: Deletes the layer with a 4-second **Undo** toast.

### 7.3 Fixed Full-to-Page Canvas & Two-Finger Pinch-Zoom Rules

* **Default State:** On load, resize, or paper-size change, the canvas automatically scales (`fitToViewport()`) to fill the available viewport (`full-to-page`) and centers cleanly with `overflow: hidden` — **single-finger touch or mouse drag never scrolls or wobbles the page**.

* **Two-Finger Pinch-to-Zoom:** When 2 touch pointers are detected simultaneously on `#studio-scroll-area`, distance ratio smoothly scales `state.designer.zoom` (`0.3x` to `2.5x`) and 2-finger midpoint pans the viewport. Lifting back to 0–1 fingers immediately re-locks the board for precision editing/drawing.


---

## Part 8: Report Studio v7 — Final Dictated Architecture & Feature Spec

### 8.1 Two-Section Top Bar & Side-by-Side Inspection
- **Top Section 1 (Quick Action Toolbar):** Back, Template Title, Undo/Redo, Save, **Render** (re-evaluates bound data & canvas), **Review** (audits page count, element count, and broken form links), Preview, Layout switcher, Board/WA toggle, Import, **Share / Export ▾**, **Layers** (opens Right Panel), and **Props** (opens Properties Drawer).
- **Top Section 2 (Ribbon Tabs):** `Home` | `Insert` | `Drawing` | `Design` | `Layout` | `Data` | `View` + auto-contextual `Text Style`, `Image Tools`, `Table Tools`. Selecting any tab dynamically reflects its tools inside the unified `72px` Bottom Toolbar.

### 8.2 Floating Essentials Pill & Smart Tools
- A floating **`⚡` Essentials** button on the top-left of the canvas expands a quick pill for **Select**, **Lasso Select**, **Select All**, **Pan**, **Pen**, **Laser Pointer** (glowing fading red trail), and **Smart Auto-Shape** (auto-converts rough hand-drawn shapes into clean lines, arrows, rectangles, or circles).

### 8.3 Ribbon Additions Implemented in v7
- **Home:** **Direct Type Mode** (click anywhere on canvas to type immediately like MS Word), `+ Header`, `+ Footer`, `+ Page #`, `+ Date/Time`, categorized fonts, padding, 3D/Emboss effects, and Transparent/Gradient fills.
- **Insert:** Photo, 2D/3D/Math Shapes (with Fill/Transparent toggle), Line, Text Box, Math Formula (`Σ`), Icon, Table, Heading, Charts, Sticky Note, QR, and Draw Signature Pad.
- **Drawing:** Brushes (5 styles), Marker, Highlighter, Eraser (with size picker), Smart Auto-Shape, Laser Pointer, Formula, Undo Ink, Clear Ink.
- **Design:** **Board Color & Texture Modal** (White, Cream, Chalkboard, Dark Slate, Navy, Light Blue + Plain, Grid, Dots, Lines, Notebook, Isometric), **Watermark Studio** (Text or Image watermark with opacity & rotation), Page Border & Gradient/Transparent BG.
- **Layout:** Page Size (`A4`, `A5`, `Letter`, `WA Square`, `Post 4:5`, `Story 9:16`), Orientation, Margins, **Column Guides (`1 / 2 / 3 Cols`)**, Align & Layer Order.
- **Data:** Form Source & Entry selectors, `+ Form Table`, `+ Pie Chart`, `+ KPI Card`, `Batch Pages`, and **Report-to-Form Generator** (place linked `Identity + Value + Prefix` blocks with custom sizes, auto-generate a Form in the Forms tab, and choose between **1. Separate PDF/Image per Entry** or **2. Combined Multi-Page PDF**).
- **View:** **Page Overview** (thumbnail grid switcher), **Rulers & Scale** (`X`/`Y` pixel rulers), **Guides**, **Dual-Finger Zoom Lock**, and **Customize Toolbar** (toggle switches to enable/disable tools + Reset).
---

## Part 9: Planning & System Architecture (v17 Dual-Platform Workstation)

### 9.1 Dual-Build Separation Strategy
Instead of forcing one responsive layout to compromise between mouse-driven desktop precision and thumb-driven mobile ergonomics, Report Studio is compiled into **two dedicated standalone HTML5 applications** sharing a unified data & rendering engine:
1. **Desktop Edition (`report_studio_desktop.html`) — MS Word + Adobe Photoshop Workstation**
   - **Top Quick Access Toolbar (`36px`)**: Back, Title, Undo, Redo, Save, Render, Review, Preview, Board/WA Toggle, Import, Share/Export, Layers, Properties, Customize.
   - **Top Ribbon Tabs (`30px`)**: `Home`, `Insert`, `Drawing`, `Design`, `Layout`, `Data`, `View` + contextual `Text Style`, `Picture Tools`, `Table Tools`.
   - **Top MS Word Ribbon Command Bar (`62px`)**: Moved above the canvas with compact `48px` tall controls and vertical section dividers.
   - **Photoshop Vertical Left Tool Rail (`48px`)**: `Select`, `Lasso`, `Select All`, `Pan`, `Direct Text`, `Box Text`, `Shapes`, `Icons`, `Photo`, `Formula`, `Pen`, `Brushes`, `Eraser`, `Smart Auto-Shape`, `Laser Pointer`.
   - **Right Docked Properties & Layers Panel (`288px`)**: Houses all element properties (`Direct/Box Text`, `RGB/Gradient Color Studio`, `Text/Box Padding`, `Text Border/Stroke`, `Move/Align`, `3D Look & Flip`, `Motion/Animation`, `Photo FX`, `Layers`, `Data`, `History`, `Page`).
   - **Slim Bottom Status Bar (`32px`)**: Pages (`P1`, `+ Page`, `Dup`, `Del`), Cursor (`X/Y`), Selection Size, Canvas Size Pill (`📐 A4`), Zoom (`−`, `%`, `+`, `Fit`), and Zoom Lock icon.
2. **Mobile Edition (`report_studio_mobile.html`) — CapCut / Canva Touch Studio**
   - **Top Quick Action + Ribbon Tabs**: Fixed above the canvas with `--locked-vh` height lock so opening the virtual keyboard never shrinks or shakes the canvas.
   - **Unified Top Canvas Utility Strip**: Quick Essentials (`Select`, `Lasso`, `All`, `Pan`, `Pen`, `Laser`, `Smart`), Page Strip, `📐 Size` pill, Zoom, and semi-transparent Lock/Unlock icon.
   - **Single-Replacement Bottom Toolbar**: Selecting an element replaces the `88px` Main Bottom Toolbar with the `84px` `1:1` Square Element Contextual Bar (`← Back`, `Edit`, `Resize`, `Move/Align`, `3D & Style`, `Padding`, `Highlight`, `Border`, `Motion`, `Photo FX`, `Layer`), with a sleek `50px` 60fps zero-lag sub-tool bar opening directly above it.

### 9.2 End-to-End Architecture Diagram (Mermaid Flowchart)
```mermaid
flowchart TD
    A[Launch App] --> B{Choose Mode}
    B -->|Custom Form| C[Form Builder: Rows, Units, Formulas]
    B -->|Data Entry| D[Entry Table + Signature Pad]
    B -->|Report Studio| E[Setup Modal: Source, 75+ Sizes / Custom Unit]
    E --> F[Initialize Plain A4 or Selected Canvas]
    F --> G{Active Tool in Left Rail / Essentials}
    G -->|Select| H[Tap Element -> Show Handles + Replace/Sync Props]
    H --> I{Interaction}
    I -->|Drag Body| J[Scale-Accurate Move + Snap to Grid]
    I -->|Drag Corner Handle| K[Proportional Resize + Live Text Font Scaling]
    I -->|Double-Tap Text| L[openInlineTextEdit + Mobile Keyboard Lock]
    I -->|Property Sliders| M[60fps Direct DOM Patch -> Save on Release]
    G -->|Pen / Brush / Laser / Smart| N[SVG Live Polyline Capture]
    N -->|Smart| O[Auto-Convert Rough Stroke to Line/Rect/Circle/Arrow]
    N -->|Lasso| P[Bounding-Box Element Hit Test]
    G -->|Pan| Q[Scroll Viewport Drag]
    F --> R[Export Pipeline: Vector PDF / HD PNG / WhatsApp / JSON]
```

---

## Part 10: UI Design Chart & Option Selection Matrix

### 10.1 Desktop vs. Mobile UI Zone Allocation Chart
| UI Zone | Desktop Workstation (`report_studio_desktop.html`) | Mobile Touch Studio (`report_studio_mobile.html`) |
| :--- | :--- | :--- |
| **Quick Access Bar** | Top `36px` (`28×28px` icon buttons) | Top `56px` (`44×44px` touch buttons) |
| **Ribbon Tabs** | Top `30px` Office tabs | Top `56px` scrollable pill tabs |
| **Ribbon Tools** | Top `62px` multi-section Word Ribbon (always visible) | Bottom `88px` `1:1` square tiles (`72×72px`) |
| **Essentials / Draw** | Left `48px` Photoshop Vertical Rail | Top Canvas Utility Strip (`⚡` pill) |
| **Element Properties** | Right Docked Panel (`Props` / `Layers` / `Data` / `Hist` / `Page`) | Bottom `84px` Contextual Bar + `50px` Sub-Tool Bar |
| **Page, Zoom & Lock** | Bottom `32px` Status Bar | Top Canvas Utility Strip (`📐 Size`, `−/%/+`, `Fit`, `🔒`) |

### 10.2 Complete Option Selection Matrix (Every User Control)
| Feature Domain | Available Options & Controls |
| :--- | :--- |
| **Text Modes** | **Direct Text** (tight bounds, inner span padding/border/highlight, corner drag scales font size) vs. **Box Text** (outer container + independent inner text padding/border/stroke) |
| **Typography (49 Fonts)** | MS Word (`Calibri`, `Arial`, `Times New Roman`, `Cambria`, `Georgia`, `Verdana`, `Garamond`, `Courier New`), Display (`Playfair`, `Cinzel`, `Bebas`, `Anton`, `Lobster`, `Pacifico`), **Odia** (`Baloo Bhaina 2`, `Anek Odia`, `Tiro Oriya`, `Noto Sans/Serif Oriya`), **Hindi** (`Rozha One`, `Yatra One`, `Kalam`, `Amita`, `Tillana`, `Modak`, `Tiro Devanagari`) |
| **Color & Gradient Studio** | 2D Saturation/Value canvas, Rainbow Hue slider, R/G/B sliders, HEX input, 24 swatches, 2-stop Linear Gradient + Angle + 8 presets, Transparent mode, Target selector (`Text`, `Text Highlight`, `Selected Words`, `Box Fill`, `Box Border`, `Text Border`, `Text Stroke`) |
| **75+ Canvas Sizes & Custom** | MS Word/Excel (`A0–A7`, `B4–B6`, `Letter`, `Legal`, `Tabloid`, `Ledger`, `Executive`, `Folio`, `Envelopes #9/#10/DL/C5/C6/Monarch`), Logo (`500–2048px`, `Badge`, `App Icon`, `Favicon`), YouTube (`Thumbnail`, `Banner`, `Shorts`, `End Screen`), Instagram (`Square`, `Portrait`, `Landscape`, `Story`, `Reel`), Facebook (`Post`, `Cover`, `Event`, `Story`, `Ad`), Posters/Photo (`4R–8R`, `Passport`, `Standee`, `Business Card`, `ID Card`), **Custom Size Modal** (`px`, `in`, `cm`, `mm`, `ft`, `m`, `%` + Swap W/H) |
| **3D Look & Motion** | 3D (`Flat`, `Extrude`, `Float`, `Emboss`, `Tilt L/R`, `Soft Shadow`, `Neon`, `Hard 3D`), Flip H/V, Motion (`Fade In`, `Slide Up`, `Slide Left`, `Zoom In`, `Pulse`, `Bounce`, `Float`, `Spin Slow`), Speed (`Fast 0.6s`, `Normal 1.2s`, `Slow 2.2s`), Loop toggle, `▶ Play` & `▶ All` |

---

## Part 11: Updated Backend & Database Schema (v17)

### 11.1 Client-Side Persistence (`localStorage` + `IndexedDB`)
- `crg_forms_v1`: Array of Form definitions (fields, units, math formulas, validation rules).
- `crg_history_v1`: Submitted entry records & timestamps.
- `crg_custom_reports_v4`: Saved Report Studio templates (multi-page JSON, custom canvas dimensions, layers, strokes).
- `crg_media_db` (`IndexedDB`): Binary/DataURL storage for uploaded photos, signatures, and watermarks.

### 11.2 Extended Canvas Item JSON Schema (v17)
```json
{
  "id": "uid_string",
  "kind": "text | shape | svgshape | image | icon | table | chart | qr | field",
  "textMode": "direct | box",
  "x": 40, "y": 140, "w": 150, "h": 48,
  "text": "Sample Text",
  "richHtml": "<span>...</span>",
  "fontFamily": "'Inter', sans-serif",
  "fontSize": 28,
  "color": "#0f172a",
  "textBgColor": "transparent",
  "textFillType": "solid | gradient | transparent",
  "textPadding": 6,
  "boxPadding": 10,
  "textBorderWidth": 0,
  "textBorderColor": "transparent",
  "strokeWidth": 0,
  "strokeColor": "#0f172a",
  "bgColor": "#ffffff",
  "fillType": "solid | gradient | transparent",
  "gradStart": "#4f46e5",
  "gradEnd": "#06b6d4",
  "gradAngle": 135,
  "borderWidth": 0,
  "borderStyle": "solid | dashed | dotted | double",
  "borderColor": "transparent",
  "borderRadius": 10,
  "look3d": "none | extrude | float | emboss | tilt-l | tilt-r | soft-shadow | neon | hard-shadow",
  "motion": { "type": "none | fade | slideUp | slideLeft | zoom | pulse | bounce | float | spin", "speed": 1.2, "loop": false },
  "imgMask": "rect | rounded | circle",
  "imgFilter": { "preset": "none", "brightness": 100, "contrast": 100, "saturate": 100 },
  "bgRemove": { "enabled": false, "tolerance": 38 },
  "opacity": 100, "rotation": 0, "flipH": false, "flipV": false,
  "visible": true, "locked": false
}
```

### 11.3 Optional Cloud Backend Relational Schema (PostgreSQL)
| Table | Primary Key | Key Columns |
| :--- | :--- | :--- |
| `users` | `id (UUID)` | `email`, `display_name`, `plan_tier`, `created_at` |
| `forms` | `id (UUID)` | `user_id (FK)`, `title`, `fields_json (JSONB)`, `updated_at` |
| `form_entries` | `id (UUID)` | `form_id (FK)`, `values_json (JSONB)`, `signature_url`, `created_at` |
| `studio_templates` | `id (UUID)` | `user_id (FK)`, `form_id (FK nullable)`, `title`, `paper_base`, `custom_size_json (JSONB)`, `pages_json (JSONB)`, `platform_target` |
| `media_assets` | `id (UUID)` | `user_id (FK)`, `template_id (FK)`, `storage_url`, `mime_type`, `size_bytes` |

---

## Part 12: Phased Implementation Plan

| Phase | Scope & Deliverables | Status |
| :--- | :--- | :--- |
| **Phase 1: Core Engine & Dual Builds** | Separate `report_studio_desktop.html` & `report_studio_mobile.html`, Form Builder, Data Entry, Math.js formulas, Vector PDF & PNG export | Completed |
| **Phase 2: Canvas & Interaction Stability** | Scale-accurate drag/resize/rotate, `20px` handles, TDZ fix, `--locked-vh` mobile keyboard lock, Dual-Finger Zoom Lock | Completed |
| **Phase 3: Typography, Sizes & Color Studio** | 49 Google Fonts (MS Word, Design, Odia, Hindi), 75+ Canvas Presets, Custom Dimension Modal (`px/in/cm/mm/ft/m/%`), 2D RGB & Gradient Studio | Completed |
| **Phase 4: Dual Text Modes & 60fps Sliders** | Direct Text vs. Box Text, live proportional corner font scaling, 60fps direct-DOM sliders, slim mobile Padding bar | Completed |
| **Phase 5: Desktop Workstation (v17)** | MS Word compact top Ribbon (`36px` QA + `30px` Tabs + `62px` Bar), Photoshop `48px` Left Tool Rail, Docked Right Properties & Layers, `32px` Status Bar | Completed |
| **Phase 6: Optional Cloud Sync & Collaboration** | REST/PostgreSQL sync for `studio_templates` & `media_assets`, multi-user share links, and server-side batch PDF rendering | Planned |
