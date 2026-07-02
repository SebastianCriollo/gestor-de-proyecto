---
name: Gestor Monster
description: Scare Floor ops panel for Monstruos S.A. — a precise, playful internal HR and project management CRUD tool
colors:
  energy-green: "#7de8a0"
  monster-indigo: "#4e3ac8"
  canopy-deep: "#1e7a50"
  night-rift: "#0b1220"
  void-core: "#0a0f1e"
  deep-slate: "#131929"
  ghost-white: "#e8f0fe"
  scare-alarm: "#f4a0a0"
  hazard-yellow: "#f5d06a"
typography:
  display:
    fontFamily: "'Nunito', sans-serif"
    fontSize: "20px"
    fontWeight: 900
    lineHeight: 1.2
    letterSpacing: "normal"
  title:
    fontFamily: "'Nunito', sans-serif"
    fontSize: "18px"
    fontWeight: 900
    lineHeight: 1.2
    letterSpacing: "normal"
  body:
    fontFamily: "'Nunito', sans-serif"
    fontSize: "14px"
    fontWeight: 700
    lineHeight: 1.5
    letterSpacing: "normal"
  label:
    fontFamily: "'Nunito', sans-serif"
    fontSize: "10px"
    fontWeight: 800
    lineHeight: 1
    letterSpacing: "2px"
  button:
    fontFamily: "'Nunito', sans-serif"
    fontSize: "13px"
    fontWeight: 900
    lineHeight: 1
    letterSpacing: "1px"
rounded:
  xs: "6px"
  sm: "8px"
  md: "10px"
  lg: "16px"
  xl: "24px"
  pill: "20px"
spacing:
  xs: "6px"
  sm: "12px"
  md: "20px"
  lg: "28px"
components:
  button-primary:
    backgroundColor: "linear-gradient(135deg, #4e3ac8, #1e7a50)"
    textColor: "{colors.ghost-white}"
    rounded: "{rounded.md}"
    padding: "12px 24px"
  button-primary-hover:
    backgroundColor: "linear-gradient(135deg, #5a47d4, #247d55)"
    textColor: "{colors.ghost-white}"
    rounded: "{rounded.md}"
    padding: "12px 24px"
  button-filter:
    backgroundColor: "rgba(125,232,160,0.15)"
    textColor: "{colors.energy-green}"
    rounded: "{rounded.md}"
    padding: "11px 22px"
  button-ghost:
    backgroundColor: "transparent"
    textColor: "rgba(255,255,255,0.40)"
    rounded: "{rounded.md}"
    padding: "11px 20px"
  button-danger:
    backgroundColor: "rgba(224,85,85,0.18)"
    textColor: "{colors.scare-alarm}"
    rounded: "{rounded.sm}"
    padding: "6px 14px"
  button-edit:
    backgroundColor: "rgba(78,58,200,0.25)"
    textColor: "#a89cf7"
    rounded: "{rounded.sm}"
    padding: "6px 14px"
  input-default:
    backgroundColor: "rgba(255,255,255,0.06)"
    textColor: "{colors.ghost-white}"
    rounded: "{rounded.md}"
    padding: "11px 14px"
  input-focus:
    backgroundColor: "rgba(125,232,160,0.07)"
    textColor: "{colors.ghost-white}"
    rounded: "{rounded.md}"
    padding: "11px 14px"
  card:
    backgroundColor: "rgba(255,255,255,0.04)"
    textColor: "{colors.ghost-white}"
    rounded: "{rounded.lg}"
    padding: "20px 24px"
  badge-code:
    backgroundColor: "rgba(125,232,160,0.10)"
    textColor: "{colors.energy-green}"
    rounded: "{rounded.xs}"
    padding: "3px 10px"
  badge-status-active:
    backgroundColor: "rgba(125,232,160,0.12)"
    textColor: "{colors.energy-green}"
    rounded: "{rounded.pill}"
    padding: "3px 10px"
  badge-status-inactive:
    backgroundColor: "rgba(224,85,85,0.12)"
    textColor: "{colors.scare-alarm}"
    rounded: "{rounded.pill}"
    padding: "3px 10px"
---

# Design System: Gestor Monster

## 1. Overview

**Creative North Star: "The Scare Floor Control Room"**

This is a high-tech operations center staffed by monsters. The screens are dark because the room runs 24/7 and eye strain is real. Data glows. Important actions read like instrument panels — immediate, unambiguous, zero guesswork. The Energy Meter Green isn't decorative: it tells you where to look and what's live, the same way a readout needle tells you when the tank is full. The indigo-to-green gradient on primary buttons is the color of a successful scare — the exact moment energy transfers.

Personality breaks through deliberately and sparingly: the blinking eyes on the login screen, the monster emoji in the sidebar, the "Puerta #8080" footer copy. These earn their place because they reinforce the world without getting in the way of the task. A monster clicking through this system is managing real HR data. They expect the tool to be fast, readable, and trustworthy — the theme is the context, not the content.

This system explicitly rejects: generic Bootstrap CRUD panels with navy headers and no soul; over-designed dark dashboards that sacrifice readability for atmosphere; pastel "fun" themes that feel too toy-like for an admin tool; SaaS landing-page patterns (hero metrics, gradient text, identical icon-card grids).

**Key Characteristics:**
- Deep navy field with translucent tonal layering — no opaque fills on surfaces
- Single-family type (Nunito) taken to extremes of weight — 900 for headings and buttons, 700 for data
- Energy Meter Green used exclusively for active state, primary labels, and positive feedback
- Tinted action buttons (indigo/green/red/gold) that speak their intent through color family
- Labels are always uppercase, tracked, small — they read as instrument annotations
- Transitions are short (0.15–0.3s) and ease-out — immediate, not animated

---

## 2. Colors: The Scare Floor Palette

A restrained dark system with one primary readout color. The background stays deep; surfaces lift slightly via transparency. The accent is rare and functional.

### Primary
- **Energy Meter Green** (`#7de8a0`): The singular readout color. Used on active sidebar items, all form labels, primary text labels in table headers, success toasts, positive status badges, and the focus ring on inputs. It appears on every screen but never dominates any surface. Its rarity is its signal strength.

### Secondary
- **Monster Indigo** (`#4e3ac8`): The left anchor of the primary CTA gradient. Also used as the tinted background of Edit action buttons (`rgba(78,58,200,0.25)`). Represents structured, intentional action.
- **Canopy Deep** (`#1e7a50`): The right anchor of the primary CTA gradient. A darker, more grounded green — not the bright readout green, but the forest behind the factory. Appears only within gradients.

### Tertiary
- **Scare Alarm** (`#f4a0a0`): Error state, delete action tint, network failure messages. The danger signal. Used at low opacity for backgrounds, at full value for text.
- **Hazard Yellow** (`#f5d06a`): Credential management actions. Warning-adjacent — handle with care.
- **Lilac Echo** (`#a89cf7`): Edit button label color. A desaturated violet that's legible on the indigo-tinted button surface without competing with Energy Green.

### Neutral
- **Night Rift** (`#0b1220`): The absolute base. Body background, the canvas everything sits on.
- **Void Core** (`#0a0f1e`): Sidebar background. Slightly darker than Night Rift — depth through imperceptible difference.
- **Deep Slate** (`#131929`): Elevated surfaces — modal backgrounds, where the world lifts one layer above the body.
- **Ghost White** (`#e8f0fe`): Primary text, input values, body data. Cool-tinted white, not pure — it reads as system output, not a printed page.
- **Mist** (`rgba(255,255,255,0.35)`): Muted text — sidebar nav items at rest, placeholder text, secondary metadata.
- **Frost Border** (`rgba(255,255,255,0.09)`): Card and panel borders. Almost invisible; just enough to define the edge without imposing.
- **Surface Lift** (`rgba(255,255,255,0.04)`): Card and panel backgrounds. A whisper of surface above the body.

### Named Rules
**The One Readout Rule.** Energy Meter Green is used on ≤10% of any surface. If it appears on a new element, something else must lose it. Its signal strength is inversely proportional to how often it appears.

**The No-Color Surface Rule.** Panel and card backgrounds are never a solid named color — always a translucent white overlay on the night base. This preserves visual depth across the whole system.

---

## 3. Typography

**Display / Body Font:** Nunito (400, 600, 700, 800, 900 weights via Google Fonts)
**No secondary font family.** This system uses one typeface taken to weight extremes instead of a paired system.

**Character:** Nunito is rounded and friendly at body weight; at 800–900 with uppercase and letter-spacing, it becomes commanding. The same family does both jobs — the personality shift comes from weight and case, not a font swap. This is deliberate: in a tool used daily, font-switching creates visual noise; weight variation creates rhythm.

### Hierarchy
- **Display** (weight 900, 20px, line-height 1.2): Brand name in login and sidebar logo. Appears once per layout.
- **Title** (weight 900, 18px, line-height 1.2): Page name in topbar. The primary wayfinding heading per screen.
- **Body** (weight 700, 14px, line-height 1.5): All table cell data, input values, modal body text, description copy. The workhorse size.
- **Label** (weight 800, 10px, letter-spacing 2px, ALL-CAPS): Section headers, form field labels, table column headers, table card titles, badge text. Reads as instrument annotation — a readout, not a heading.
- **Button** (weight 900, 13–15px, letter-spacing 1–1.5px, ALL-CAPS): All action button text. Maximum weight, tracked, uppercased. Buttons shout their function.

### Named Rules
**The All-Caps Annotation Rule.** Uppercase text with ≥2px letter-spacing is reserved for labels, column headers, section eyebrows, and button text. Never use it on data or body copy. It is the instrument face; data is the reading.

**The Weight Ceiling Rule.** Nunito 900 is used only on display text, titles, and buttons. Body data at 900 reads as screaming. 700 is the floor for any rendered data; 400–600 is reserved for placeholder and disabled states.

---

## 4. Elevation

This system is flat by default and tonal in depth. No surface uses a box-shadow at rest. Depth is communicated through opacity stacking: Night Rift → Surface Lift overlay → Deep Slate for modals. The stacking order is perceptible without being theatrical.

Shadows appear in two contexts only: the login card entrance (ambient, diffuse, dark) and the toast notification (structural, lifted, directional). Both are dark-ambient — never colored, never light-source dramatic.

The topbar uses `backdrop-filter: blur(8px)` with a dark semi-transparent background to achieve a sticky glass effect. This is purposeful, not decorative: it anchors the navigation bar above scrolling content while maintaining visual continuity with the dark bg beneath.

### Shadow Vocabulary
- **Card Ambient** (`0 8px 32px rgba(0,0,0,0.4)`): Used on the login card and toast notification. Diffuse, dark, receding. Not used on content cards or data panels — those are flush with the surface.
- **Button Hover Glow** (`0 8px 24px rgba(61,47,168,0.4)`): Applied on primary button hover. An indigo-tinted ambient glow — the CTA lifts off the surface on hover.
- **Input Focus Ring** (`0 0 0 3px rgba(125,232,160,0.1)`): The Energy Meter Green halo on focused inputs. Not a shadow — a glow halo. Tracks the focus state across all interactive form elements.

### Named Rules
**The Flat-By-Default Rule.** Content cards, table panels, filter cards, and form cards have no shadow at rest. Elevation is conveyed by the surface opacity stack, not by shadow depth. Shadows appear only on transient overlays (toast, modal, login card) and on interaction state (hover lift).

---

## 5. Components

### Buttons
The button system is tinted-by-intent: every action button communicates its consequence through its color family before the label is read.

- **Shape:** Gently rounded (10px / `{rounded.md}`) for standard buttons; 8px for compact table-action buttons
- **Primary (Save / New / Submit):** `linear-gradient(135deg, #4e3ac8, #1e7a50)` background, Ghost White text, uppercase, weight 900, 1px letter-spacing. Padding 12–14px vertical / 24px horizontal. On hover: `opacity: 0.88`, `translateY(-1px)`, indigo glow shadow. On active: `scale(0.985)`.
- **Filter:** Energy Green tinted background (`rgba(125,232,160,0.15)`), Energy Green text. No border. Used for search/filter confirmation actions.
- **Ghost / Cancel:** Transparent background, Frost Border (`1px solid rgba(255,255,255,0.09)`), Mist text. On hover: Ghost White text, brighter border.
- **Edit (table action):** Indigo-tinted background (`rgba(78,58,200,0.25)`), Lilac Echo text. On hover: deeper indigo tint (`.45` opacity).
- **Delete (table action):** Red-tinted background (`rgba(224,85,85,0.18)`), Scare Alarm text. On hover: deeper red tint (`.35` opacity).
- **Credentials (table action):** Gold-tinted background (`rgba(212,160,32,0.18)`), Hazard Yellow text. On hover: deeper gold tint (`.35` opacity).

### Cards / Containers
The primary panel component. Used for data tables, filter forms, create/edit forms, and the login card.

- **Corner Style:** Gently curved (16px / `{rounded.lg}`) for content panels; 24px (`{rounded.xl}`) for the login modal card
- **Background:** Surface Lift overlay (`rgba(255,255,255,0.04)`) on Night Rift — never a solid fill
- **Shadow Strategy:** None at rest (see Flat-By-Default Rule). 40%-opacity ambient dark shadow on the login card only.
- **Border:** Frost Border (`1px solid rgba(255,255,255,0.09)`). Always present. Defines the panel edge without imposing.
- **Internal Padding:** 20px vertical / 24px horizontal (`{spacing.md}` + 4px). Table rows use their own internal padding (14px/20px).

### Inputs / Fields
Form fields used in filter panels, create/edit forms, and the login screen.

- **Style:** Translucent dark background (`rgba(255,255,255,0.06)`), Frost Border (`1px solid rgba(255,255,255,0.09)`), 10px radius. Icon prefix (emoji) at 13px left, 16px offset, 40% opacity.
- **Placeholder:** Mist (`rgba(255,255,255,0.35)`) — must maintain ≥4.5:1 contrast on the field background.
- **Focus:** Border shifts to Energy Green at 60% opacity (`rgba(125,232,160,0.6)`); background shifts to green-tinted (`rgba(125,232,160,0.07)`); Energy Green focus ring halo (`0 0 0 3px rgba(125,232,160,0.1)`). All three change together in a single transition (0.2s).
- **Disabled:** 50% opacity, `cursor: not-allowed`.
- **Labels:** Always uppercase, 10px, weight 800, 2px letter-spacing, Energy Green color. 7–8px gap below label before the field.

### Navigation (Sidebar)
A three-level tree: Module (top-level, collapsed/expanded) → Group (section within a module) → Item (individual page link). Fixed-width (260px), fixed-height sidebar.

- **Default:** Void Core background. Frost Border right edge. Module buttons: Ghost White text, weight 900, uppercase, 1.5px letter-spacing, 12px. Transparent background at rest; Hover Lift overlay on hover.
- **Expanded module:** Energy Green text color.
- **Group buttons:** Mist color at rest; Ghost White on hover; Energy Green when open. Weight 800, 10px, uppercase, 2px letter-spacing.
- **Page items (level 3):** Mist color at rest; Ghost White on hover with Hover Lift background; on `.active`: Energy Green text, green-tinted background (`rgba(125,232,160,0.12)`), 2px Energy Green left border (the only permitted border-left in the system — this is structural, not decorative, as it marks the active route).
- **Footer:** Logout button — Mist text at rest; red-tinted background + Scare Alarm text on hover. Sits below a Frost Border divider.

### Badges / Tags
Inline indicators attached to table cells and sidebar nav items.

- **Code Badge:** Monospace, Energy Green tinted background (`rgba(125,232,160,0.10)`), Energy Green text, 6px radius, 3px/10px padding. Used for IDs and short reference codes (employee codes, department codes).
- **Status Active:** Pill (20px radius), green tint background, Energy Green text.
- **Status Inactive:** Pill (20px radius), red tint background, Scare Alarm text.
- **Nav Item Badge:** 9px, 1px letter-spacing, uppercase, faint ghost background, Mist text. Used for "NUEVO" / "BETA" labels.

### Toast Notification
Transient overlay feedback, top-right, fixed position, z-index 9999.

- **Success:** Energy Green tinted background/border/text. The positive readout.
- **Error:** Scare Alarm tinted background/border/text. The system alarm.
- **Animation:** `toastIn` — 0.3s, fade-up from -10px with slight scale (0.96 → 1). No bounce.

### Confirmation Modal
Full-screen overlay with blurred backdrop (`backdrop-filter: blur(4px)`), centered Deep Slate card (20px radius, 400px max-width).

- **Background overlay:** `rgba(0,0,0,0.7)` — deep, not translucent
- **Card:** Deep Slate background (`#131929`), Frost Border, 32px internal padding
- **Actions:** Ghost Cancel button + filled red Confirm button side by side
- **Confirm button:** `linear-gradient(135deg, #c0392b, #e74c3c)` — a danger-specific gradient, the only place red appears as a button fill

### Signature Component: The Blinking Eyes (Login)
Two white circles (34px) with centered dark pupils (16px). They blink on a 5s cycle (scale-Y collapses to 0.07 at 93% of cycle, offset by 0.1s between eyes for natural stagger). The pupils track the mouse cursor position via JS — the angle from cursor to eye center determines a 4px offset on the pupil transform. This component is decorative and should never be replicated on internal pages. It belongs to the login screen's brand moment only.

---

## 6. Do's and Don'ts

### Do:
- **Do** use Energy Meter Green (`#7de8a0`) exclusively for active states, positive feedback, and field labels. It is the readout color — its rarity is its signal strength.
- **Do** keep all card and panel backgrounds translucent (`rgba(255,255,255,0.04)`) over Night Rift. Never use a flat solid fill on interior surfaces.
- **Do** use weight 900 for all button text and 800 for all label text. Nunito reads weak at lower weights for UI elements at small sizes.
- **Do** mark every form label uppercase with ≥2px letter-spacing. It is the instrument annotation style; without it, the system loses its language.
- **Do** keep button transitions at 0.15–0.2s ease-out. This system is smooth and immediate — not snappy, not slow.
- **Do** use the tinted-button color vocabulary: indigo for edit, red for delete, gold for credentials, green for filter. The color family communicates consequence before the label is read.
- **Do** include a `@media (prefers-reduced-motion: reduce)` alternative for every animation — the fur-spot floats, the card entrance, the blink, and the toast slide-in all need instant/crossfade fallbacks.
- **Do** verify ≥4.5:1 contrast for all body text and placeholders against their immediate background. Ghost White on Night Rift passes comfortably; check Mist text carefully in new contexts.
- **Do** keep the sidebar-item active state `border-left: 2px solid #7de8a0` as the sole structural left-border in the system. It is a route marker, not a stripe decoration.

### Don't:
- **Don't** use `border-left` wider than 1px as a colored accent stripe on any card, callout, or list item. The sidebar active item's 2px left border is a route marker — it is the only exception. Every other border-left accent is forbidden.
- **Don't** use gradient text (`background-clip: text`). Never. The system uses solid Ghost White and Energy Green for emphasis — weight and size carry hierarchy, not color effects.
- **Don't** introduce a second font family. Nunito at varied weights does the full job. A serif addition or display script is a personality mismatch with the control-room aesthetic.
- **Don't** build identical icon-card grids (icon + heading + text, repeated). This is the SaaS scaffold pattern the system explicitly rejects. If a summary view is needed, use a data table or a differentiated layout.
- **Don't** use uppercase tracked eyebrows on every new section. The label style is an instrument annotation — it belongs on form labels and table headers, not as a structural scaffolding pattern for every section of every page.
- **Don't** add decorative glassmorphism panels. The topbar blur is structural (sticky layer separation). Glass effects elsewhere are off-brand — the system conveys depth through opacity stacking, not blur.
- **Don't** render shadow on content cards or data panels at rest. The Flat-By-Default Rule is absolute. Shadows appear only on transient overlays (toast, modal, login card) and on hover state (CTA lift).
- **Don't** use the blinking eyes component anywhere except the login screen. It is a brand moment, not a pattern.
- **Don't** let the monster theme slip into toy territory — no pastel backgrounds, no cartoonish illustrations on data screens, no oversized emoji as structural elements. The theme lives in the color palette, the copy voice, and the login experience.
- **Don't** build screens that look like generic Bootstrap CRUD panels (white/navy, default table styles, no personality). The system has a design language; every new screen should use it.
