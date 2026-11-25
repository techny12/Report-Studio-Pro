# Report Studio v6 — PRD, TRD & App Flow Specification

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
