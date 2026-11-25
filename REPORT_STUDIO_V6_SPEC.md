# Report Studio v6 — PRD, TRD & App Flow Specification

**Product:** Custom Report Generator — Report Studio v6
**Architecture Base:** Single-file HTML5 Web & Mobile Application (`report_studio_v6.html`)
**Design Fusion:** Microsoft Word (Ribbon Simplicity) + Adobe Photoshop (Desktop Workspace & Layers) + Canva (Fonts, Effects, Gradients & Top-Right Export) + Picsart (Photo Filters, Blending & Background Removal) + CapCut (Mobile Sliding Ribbon & Bottom Tool Kit)

---

## Part 1: Product Requirements Document (PRD)

### 1.1 Problem Statement (Gaps in v5)
1. **Incomplete Home Tab:** Switching to Home tab only displayed Format Painter, Center X, and Snap — missing typography controls.
2. **Space-Heavy Bottom Footer:** Fixed bottom bar consumed valuable vertical viewport space.
3. **Missing Visual & Photo Editing Tools:** No gradient fills, 3D text styles, blend modes, photo filter adjustments, or background removal.
4. **Static Toolbar Behavior:** Toolbars did not dynamically adapt across Desktop and Mobile layouts.

### 1.2 Product Goals
* Deliver a minimalistic, clutter-free UI combining Word, Photoshop, Canva, Picsart, and CapCut.
* Reclaim vertical canvas space by moving Save, Preview, Import, and Export to the top bar.
* Provide full contextual intelligence: top ribbon and side/bottom controls adapt automatically per selected element.
* 100% backward compatibility with Custom Form Builder, Data Entry, Report History, localStorage, and IndexedDB.

### 1.3 Feature Matrix (5-App Fusion)
* **Top Ribbon & Quick Access (Word + Canva):** Dynamic tabs + Contextual tabs (Text Format, Image/Picsart, Table Tools) + Top-right Save, Preview, Import, Export Menu (PDF, PNG, WA, JSON).
* **Typography & 3D Text (Word + Canva):** 9 Web Fonts (Inter, Roboto, Poppins, Playfair Display, Montserrat, Oswald, Merriweather, Courier Prime, Georgia), Size (8–96px), B/I/U/S, Align, Letter Spacing, Text Effects (None, 3D Extrude, Soft Shadow, Neon Glow, Outline, Retro Lift).
* **Color & Gradient Engine (Canva + Photoshop):** Solid + Linear Gradients (Angle 0°–360°, color stops, 6 one-click presets) + Transparency/Opacity (10–100%).
* **Photo Editing & BG Remover (Picsart + Photoshop):** Client-Side BFS Flood-Fill Background Remover + Tolerance slider + Restore Original; Photo Adjustments (Brightness, Contrast, Saturation, Blur); 1-Click Presets (Vivid, Warm, Cool, B&W, Vintage, Dramatic); Masks (Rect, Rounded, Circle).
* **Blending & Layering (Photoshop + Picsart):** Blend Modes (Normal, Multiply, Screen, Overlay, Darken, Lighten, Color Dodge, Difference, Luminosity); Drag-to-Reorder layers, eye toggle, lock toggle.
* **Insert & Elements (Word + Canva):** Text Box, Heading Banner, Data Table, Live Chart, Shapes, Icons, Photo Upload, QR, Page Number, Signature.
* **Data Binding (Report Studio Core):** Switch Form Source & Saved Entry live, Insert Whole Form Table, KPI Cards, Drag-and-drop fields, Batch Generate All Entries.

### 1.4 Responsive Layout Specification
* **Desktop (>= 1024px, Photoshop Style):** Top Row 1 (Quick Access + Top-right Export/Save/Preview), Top Row 2 (Contextual Ribbon), Left Tool Kit (96px vertical dock), Center Canvas Viewport with Slim Status Bar, Right Access Bar (5-tab Inspector).
* **Mobile (< 1024px, CapCut Style):** Top Action Bar, Single-Line Horizontally Sliding Ribbon, Full-width Touch Canvas, Fixed 56px CapCut Bottom Horizontal Tool Kit, Collapsible Slide-Up Inspector Sheet (52%/80% toggle).
