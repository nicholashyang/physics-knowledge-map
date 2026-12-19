---
name: "Physics Knowledge Map — Nothing Hardware"
description: "Space-Age Retro-Futuristic Hardware x Nothing OS Minimalist Dot-Matrix design system (graphic-first, minimal-text) for theoretical physics knowledge calibration and AI doctoral oral examination."
---

## Overview

**Physics Knowledge Map（理论物理知识边界与 AI 博士口试系统）** pairs native Android Material 3 / Jetpack Compose structural clarity with a **Space-Age Retro-Futuristic Hardware × Nothing OS Minimalist Dot-Matrix** aesthetic (Nothing OS dot-matrix numerals, monochrome restraint, micro-dot textures, pin-point red LED indicator dots × Teenage Engineering OP-1 matte cool light-grey molded chassis + recessed pitch-black OLED display bays × NASA Apollo instrumentation).

- **Light Chassis + Recessed Pitch-Black OLED Bays (Screens 1–5):** Matte cool light-grey molded hardware casing (`#F2F3F5` / `#E8EAEE`) with subtle micro-dot grid textures, `1px` hairline grooves (`#C9CDD4`), capsule switches, and inset pitch-black OLED windows (`#0B0C0E`) for telemetry, 1-hop schematics, and active oral-exam signal rails.
- **Full Nothing Dark (Screen 6 & Dark Mode):** Full matte pitch-black anodized hardware chassis (`#090A0C`) with dark graphite modular bays (`#121317` / `#191B20`), crisp white dot-matrix display numerals, subtle micro-dot grids, and glowing Signal Red LED dots (`#FF3B30`).
- **Global Graphic-Over-Text Rule:** Eliminate explanatory sentences, helper subtitles, and verbose prose across every screen. Communicate progress, hierarchy, status, priority, security, and links using custom SVG geometric / dot-matrix pictograms, segmented LED dot bars, visual spectrum gauges, circuit/blueprint diagrams, and compact code badges (`F1.4`, `L0–L4`, `P0`, `340`). Keep only concise Chinese labels/titles, mathematical formulas, and essential identifiers/CTAs.
- **Strict Domain Equality Rule:** All 7 physics domains (`数学与基础物理 Foundations`, `场论与 QCD hep-ph`, `电弱与 BSM`, `形式理论 hep-th`, `引力与宇宙学`, `凝聚态物理`, `量子物理与前沿`) carry strictly equal visual weight, grid geometry, and typographic hierarchy. No domain may ever be marked as primary, anchored, or featured with a star badge.

## Colors

Strictly **monochrome hardware dominant** (cool off-white `#F2F3F5`, matte light grey `#E8EAEE`, graphite `#3A3D45`, pitch black `#0B0C0E`) paired with a **single iconic Signal Red / International Orange LED accent** (`#D92D20` light / `#FF3B30` dark) for active LED dots, primary CTAs, active stage indicators, `P0` alerts, and `伪熟练` alerts. Mastery levels (`待测`, `L0`–`L4`) are conveyed via dot-matrix/monospace codes, filled segmented LED dot bars, and monochrome-to-signal contrast rather than rainbow palettes.

```yaml
colors:
  mastery-untested: "#6E737D"
  mastery-l0: "#4A4E57"
  mastery-l1: "#D92D20"
  mastery-l2: "#2C3038"
  mastery-l3: "#111315"
  mastery-l4: "#0B0C0E"
  p0-gap: "#D92D20"
  false-known: "#C23B1A"
  light:
    primary: "#111315"
    on-primary: "#FFFFFF"
    primary-container: "#E8EAEE"
    on-primary-container: "#111315"
    secondary: "#4A4E57"
    on-secondary: "#FFFFFF"
    secondary-container: "#DFE2E7"
    on-secondary-container: "#111315"
    tertiary: "#D92D20"
    on-tertiary: "#FFFFFF"
    tertiary-container: "#FDE8E6"
    on-tertiary-container: "#6E140D"
    error: "#C0261A"
    on-error: "#FFFFFF"
    error-container: "#FDE8E6"
    on-error-container: "#6E140D"
    background: "#F2F3F5"
    on-background: "#111315"
    surface: "#F2F3F5"
    surface-dim: "#DFE2E7"
    surface-bright: "#FFFFFF"
    surface-container-lowest: "#FFFFFF"
    surface-container-low: "#E8EAEE"
    surface-container: "#DFE2E7"
    surface-container-high: "#D4D8DF"
    surface-container-highest: "#C9CDD4"
    on-surface: "#111315"
    surface-variant: "#DFE2E7"
    on-surface-variant: "#4A4E57"
    outline: "#6E737D"
    outline-variant: "#C9CDD4"
    inverse-surface: "#0B0C0E"
    inverse-on-surface: "#F4F5F7"
    inverse-primary: "#F4F5F7"
    shadow: "#000000"
    scrim: "#000000"
    warning: "#C23B1A"
    on-warning: "#FFFFFF"
    warning-container: "#FCECE6"
    on-warning-container: "#5C1B0A"
    success: "#111315"
    on-success: "#FFFFFF"
    success-container: "#E8EAEE"
    on-success-container: "#111315"
    info: "#111315"
    on-info: "#FFFFFF"
    info-container: "#E8EAEE"
    on-info-container: "#111315"
    phosphor: "#D92D20"
    on-phosphor: "#FFFFFF"
    phosphor-container: "#FDE8E6"
    on-phosphor-container: "#6E140D"
    amber: "#C23B1A"
    on-amber: "#FFFFFF"
    amber-container: "#FCECE6"
    on-amber-container: "#5C1B0A"
  dark:
    primary: "#F4F5F7"
    on-primary: "#0B0C0E"
    primary-container: "#23262D"
    on-primary-container: "#F4F5F7"
    secondary: "#A6AAB3"
    on-secondary: "#121317"
    secondary-container: "#1E2026"
    on-secondary-container: "#F4F5F7"
    tertiary: "#FF3B30"
    on-tertiary: "#212121"
    tertiary-container: "#3D1210"
    on-tertiary-container: "#FFD6D3"
    error: "#FF6961"
    on-error: "#450B08"
    error-container: "#3D1210"
    on-error-container: "#FFD6D3"
    background: "#090A0C"
    on-background: "#F4F5F7"
    surface: "#090A0C"
    surface-dim: "#050506"
    surface-bright: "#1E2026"
    surface-container-lowest: "#050506"
    surface-container-low: "#121317"
    surface-container: "#191B20"
    surface-container-high: "#23262D"
    surface-container-highest: "#2E323B"
    on-surface: "#F4F5F7"
    surface-variant: "#23262D"
    on-surface-variant: "#A6AAB3"
    outline: "#787C85"
    outline-variant: "#2B2E36"
    inverse-surface: "#F2F3F5"
    inverse-on-surface: "#111315"
    inverse-primary: "#111315"
    shadow: "#000000"
    scrim: "#000000"
    warning: "#FF6B4A"
    on-warning: "#3D1108"
    warning-container: "#38160E"
    on-warning-container: "#FFDAD1"
    success: "#F4F5F7"
    on-success: "#0B0C0E"
    success-container: "#23262D"
    on-success-container: "#F4F5F7"
    info: "#F4F5F7"
    on-info: "#0B0C0E"
    info-container: "#23262D"
    on-info-container: "#F4F5F7"
    phosphor: "#FF3B30"
    on-phosphor: "#212121"
    phosphor-container: "#3D1210"
    on-phosphor-container: "#FFD6D3"
    amber: "#FF6B4A"
    on-amber: "#3D1108"
    amber-container: "#38160E"
    on-amber-container: "#FFDAD1"
```

## Typography

**Doto** provides iconic Nothing OS dot-matrix LED numerals (`00 / 340`, `F1.4`, `03`, `05`) inside recessed pitch-black OLED bays and oversized hardware readouts; **Noto Sans SC** anchors crisp Chinese titles and compact Material 3 labels; **Source Code Pro** renders catalog IDs, model identifiers (`gemini-4-hydrogen`), and formula/telemetry metrics with strict `tabular-nums`.

```yaml
typography:
  display-lg:
    fontFamily: "Doto"
    fontSize: 40px
    fontWeight: 700
    lineHeight: 44px
    letterSpacing: 0.5px
  display-lg-mobile:
    fontFamily: "Doto"
    fontSize: 32px
    fontWeight: 700
    lineHeight: 36px
    letterSpacing: 0.25px
  headline-lg:
    fontFamily: "Noto Sans SC"
    fontSize: 22px
    fontWeight: 700
    lineHeight: 28px
    letterSpacing: -0.25px
  headline-md:
    fontFamily: "Noto Sans SC"
    fontSize: 18px
    fontWeight: 700
    lineHeight: 24px
    letterSpacing: 0px
  headline-sm:
    fontFamily: "Noto Sans SC"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  title-lg:
    fontFamily: "Noto Sans SC"
    fontSize: 15px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  title-md:
    fontFamily: "Noto Sans SC"
    fontSize: 14px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0.1px
  title-sm:
    fontFamily: "Noto Sans SC"
    fontSize: 13px
    fontWeight: 600
    lineHeight: 18px
    letterSpacing: 0.1px
  body-lg:
    fontFamily: "Noto Sans SC"
    fontSize: 15px
    fontWeight: 400
    lineHeight: 24px
    letterSpacing: 0.1px
  body-md:
    fontFamily: "Noto Sans SC"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 22px
    letterSpacing: 0.1px
  body-sm:
    fontFamily: "Noto Sans SC"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 18px
    letterSpacing: 0.15px
  label-lg:
    fontFamily: "Noto Sans SC"
    fontSize: 14px
    fontWeight: 500
    lineHeight: 20px
    letterSpacing: 0.1px
  label-md:
    fontFamily: "Noto Sans SC"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.25px
  label-sm:
    fontFamily: "Noto Sans SC"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 14px
    letterSpacing: 0.3px
  mono-md:
    fontFamily: "Source Code Pro"
    fontSize: 13px
    fontWeight: 600
    lineHeight: 18px
    letterSpacing: 0px
  mono-sm:
    fontFamily: "Source Code Pro"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.2px
```

## Layout & Spacing

Mobile-first `390x884` modular hardware chassis with `16px` horizontal margins, crisp `1px` `outline-variant` hairline grooves dividing molded bays, subtle micro-dot grid textures, and `12px`–`16px` internal padding. Gauges use discrete LED dot matrices (`10`–`16` dots) and segmented proportional bars rather than consumer progress bars.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 12px
  gutter-lg: 16px
  gutter-xl: 24px
  section: 24px
  page-margin: 16px
```

## Elevation & Depth

Zero soft drop shadows. Depth is achieved exclusively through **stark light-chassis vs. recessed pitch-black OLED contrast** (`#F2F3F5` / `#E8EAEE` vs. `#090A0C` / `#050506`), **1px machined hairline borders** (`outline-variant`), subtle **micro-dot grid textures**, and **pin-point Signal Red LED indicators**.

## Shapes

OP-1 / Nothing machined hardware geometry: `2px` (`sm`) for LED dot-matrix cells and micro-tags, `4px` (`DEFAULT`) for hardware keycaps and recessed slots, `8px` (`lg`) for modular instrument bays, `12px` (`xl`) for primary recessed OLED windows, and `9999px` (`full`) for capsule switches, LED indicator dots, and circular hardware buttons.

```yaml
rounded:
  sm: 2px
  DEFAULT: 4px
  md: 6px
  lg: 8px
  xl: 12px
  full: 9999px
```

## Motion & Micro-interaction

Tactile mechanical switch response: `100ms` crisp LED and capsule state transitions, `250ms` decelerating entrance for grading telemetry cards, zero decorative motion.

```yaml
motion:
  state-change:
    duration: 100ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 250ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 150ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
```

## Voice & Content Strategy

- **Graphic-Over-Text:** Never write explanatory sentences, helper paragraphs, or verbose descriptions. Let custom SVG physics glyphs, segmented LED bars, signal rails, and mathematical formulas carry the meaning.
- **Domain Equality:** All 7 physics domains share identical tile dimensions, custom geometric/dot-matrix SVG emblem slots, segmented LED bars, and `0/N` readouts.
- **Metrics:** Always `tabular-nums` (`048 / 340`, `176 · 130 · 34`, `F1.4`).

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Chip** → `@components/chip.html` — `chip-action`, `chip-input`, `chip-with-icon`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Typography** → `@components/typography.html` — `typography-display`, `typography-body`, `typography-label`
