<div align="center">
  <img src="docs/images/logo_superpatch_s.svg" width="96" alt="SuperPatch Studio Logo" />
  <h1>SuperPatch Studio</h1>
  <p><strong>Transform 4 Meta Android Apps into a True Tablet &amp; Foldable Workspace</strong></p>

  <p>
    <a href="README.md"><img src="https://img.shields.io/badge/🇻🇳_Tiếng_Việt-Đọc_bản_Tiếng_Việt-1E2636?style=for-the-badge" alt="Tiếng Việt" /></a>
    <a href="README.en.md"><img src="https://img.shields.io/badge/🇬🇧_English-Active-1877F2?style=for-the-badge" alt="English" /></a>
  </p>

  <p>
    <a href="https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest">
      <img src="https://img.shields.io/badge/Version-v2.0.28-1877F2?style=flat-square&logo=android&logoColor=white" alt="Version v2.0.28" />
    </a>
    <img src="https://img.shields.io/badge/Android-8.0%2B_(API_26%2B)-22C55E?style=flat-square" alt="Android 8.0+" />
    <img src="https://img.shields.io/badge/UI-Kotlin_%2B_Jetpack_Compose-7C3AED?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin + Jetpack Compose" />
    <img src="https://img.shields.io/badge/Targets-4_Meta_Apps-EC4899?style=flat-square" alt="4 Meta Apps" />
    <a href="LICENSE">
      <img src="https://img.shields.io/badge/License-MIT_(Public_Code)-64748B?style=flat-square" alt="MIT License" />
    </a>
  </p>

  <p>
    <a href="https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest">
      <img src="https://img.shields.io/badge/⬇️_DOWNLOAD_OFFICIAL_v2.0.28_APK-1877F2?style=for-the-badge" alt="Download SuperPatch Studio v2.0.28 APK" />
    </a>
  </p>

  <br />
  <img src="docs/images/hero_banner.jpg" width="100%" alt="SuperPatch Studio — 4 Meta Apps Tablet Experience Banner" />
</div>

---

## ✨ What's New in v2.0.28

> [!IMPORTANT]
> **Layout Store, Custom Panel &amp; Icon Shapes, OS-Synced Enhanced Dark Mode &amp; Universal Comments / Messenger Side-Sheet Color Sync:**
> - **Layout Store (1-Tap Theme Gallery)**: Ships **8 curated layout &amp; color packs** with high-res previews (*Obsidian Nebula Pro, Midnight Cyan Studio, Emerald Forest Zen, Warm Paper Reading, Velvet Rose Fold, Espresso Amber Mini, Frost Blue Classic, Graphite Monochrome Flat*), supporting **1-Tap Apply / Patch &amp; Install** and custom saved themes.
> - **Custom Panel Shapes &amp; Chrome Icon Styling**: Customize **Messenger Side-Sheet** geometry (*Docked*, *Floating Island*, *Glass Rim*, *Sharp*), resize handle styles (*Pill Handle*, *Floating FAB*, *Flat Edge*), popup corner radii, and 4 chrome icon styles (**Native**, **Circle**, **Pill Glow**, **Rounded Square**) with live wireframe preview.
> - **OS-Synced Enhanced Dark Mode &amp; Universal Litho Surface Color Sync**: Seamlessly synchronizes background &amp; card tones across the **Feed**, **Messenger Side-Sheet** (zero black/gray scroll flicker), **all Litho comment rows**, the **"Most relevant ▾"** ordering header, and every dialog/bottom sheet in both Dark and custom Light themes (such as *Warm Paper*).
> - **Background Patch Sheet Recovery &amp; Full v2.0.19 Foundation**: Re-open active patching progress sheets anytime; retains rock-solid Android 13–16 installs (Honor MagicOS / ColorOS 16), multi-threaded DEX patching, hardware **`Enter` to Send**, and **Public Zero-Token Auto-Updater** (`SHA-256` verified).

---

## 🎨 Tablet &amp; Foldable Experience Across 4 Meta Apps

<div align="center">
  <img src="docs/images/tablet_4apps_showcase.jpg" width="100%" alt="4 Meta Apps Tablet Showcase — Facebook, Messenger, Instagram, Threads" />
  <p><em>Side-by-side adaptive tablet layouts crafted by SuperPatch Studio for Facebook, Messenger, Instagram, and Threads.</em></p>
</div>

| App | Package ID | Key Layout &amp; Usability Enhancements |
| :--- | :--- | :--- |
| **Facebook Tablet** | `com.facebook.katana` | • Unlocks full tablet UI with left Navigation Rail &amp; centered Feed column.<br>• **Docked Messenger Side-Sheet** with a smooth draggable resize handle and no forced external Messenger install prompt.<br>• **Full-span Wide Stories Tray** + **Borderless Newpost Bar**.<br>• **Flat Teardrop Share Popover**, compact Search modal, compact Composer (no missing Post button), and compact Post Viewer.<br>• Hardware **`Enter` to Send** inside Messenger Side-Sheet (`Shift + Enter` for newline). |
| **Messenger 2-Pane** | `com.facebook.orca` | • **Master-Detail 2-Pane Split (35% / 65%)**: Chats list on the left alongside the active thread on the right.<br>• Active thread highlight, full orientation rotation unlock, and **Smart Split-Pane IME Inset**.<br>• Long-press the bottom tab bar for **550ms** to adjust split ratio and DPI live inside Messenger.<br>• Multi-layer **`Enter` to Send** compatible with Gboard, Laban Key, Samsung, and ColorOS IMEs. |
| **Instagram Tablet** | `com.instagram.android` | • Enables **Left Navigation Rail**, refined DPI scaling, and multi-column Explore grid (**5× landscape / 4× portrait**).<br>• **Docked Right Direct Chat Panel** (`>= 840dp`) and balanced **9:16 Reels &amp; Stories framing**.<br>• Hardware **`Enter` to Send** directly inside Direct chats. |
| **Threads Tablet** | `com.instagram.barcelona` | • Unlocks left Navigation Rail and centered Threads Feed column.<br>• **Compact Sheets** cap reply/search/share overlays neatly instead of stretching edge-to-edge.<br>• Direct **`AndroidComposeView` Pre-IME Enter-to-Send** support for Threads DM. |

---

## 🛠️ Adaptive Material 3 Studio Workspace

<div align="center">
  <img src="docs/images/studio_workspace_preview.jpg" width="100%" alt="SuperPatch Studio Material 3 Workspace & Live Wireframe Preview" />
  <p><em>SuperPatch Studio featuring Obsidian Dark Material 3 surfaces, 1-Tap Presets, and real-time Live Wireframe Preview.</em></p>
</div>

- **Interactive Live Wireframe Preview**: Adjust Feed widths (`420–900dp`), Side-Sheet dimensions (`260–520dp`), split ratios, or share bubble sizes and watch the tablet blueprint update smoothly in real time.
- **1-Tap Quick Presets**: Instantly switch between **Tablet Optimal**, **Compact Flat**, **Galaxy Z Fold7**, or **Custom** tuning.
- **Device Spoof Profiles**: Choose **Galaxy Tab S10 Ultra**, **Galaxy Z Fold7**, or **Keep Original**.
- **Built-in Utilities**: Integrated **Find App Sources** mini browser (prioritizing `arm64-v8a` / Universal bundles), **PKCS#12 Keystore Manager** (Export/Import `.p12` to preserve update signatures), **VI / EN** switcher, and **Dark / Light / System** themes.

---

## ⌨️ Hardware Keyboard &amp; 4 Flexible Install Modes

<div align="center">
  <img src="docs/images/enter_to_send_and_modes.jpg" width="100%" alt="Hardware Keyboard Enter-to-Send & Dynamic DEX Scanning with 4 Install Modes" />
  <p><em>Left: Instant hardware Enter-to-Send • Right: Dynamic DEX Scanner powering 4 clean packaging &amp; install modes.</em></p>
</div>

### 1. Hardware Keyboard Input Behavior

| Key Input | Chat / Direct / Side-Sheet Fields | Post Composer / Comments / Search |
| :--- | :--- | :--- |
| **`Enter`** | 🚀 **Sends message immediately** (200ms double-send guard) | ↩️ Standard newline / search submit |
| **`Shift + Enter`** | ↩️ **Inserts newline** | ↩️ Inserts newline |
| Soft / On-Screen Keyboard Only | ↩️ Keeps native app behavior | ↩️ Keeps native app behavior |

### 2. Packaging &amp; Installation Modes

| Mode | Output Artifact | Best For |
| :--- | :--- | :--- |
| **Standalone APK** | Single merged &amp; signed `.apk` | Direct installation on any non-rooted Android device. |
| **Split `.xapk`** | Signed split APKs + `manifest.json` | Fast install via SAI / XAPK / APKM Installer. |
| **Split `.apks`** | Signed `.apks` split bundle | Standard Android Split Installer / AntiSplit workflows. |
| **Root Mount (`su`)** | Live Magisk / KernelSU bind mount | Rooted devices — **keeps original Play Store signature** &amp; existing app data intact. |

---

## 🔄 High-Level Workflow

```mermaid
flowchart LR
    A["1. Select Source<br/>Installed App / APK / XAPK / APKS"] --> B["2. Configure in Studio<br/>1-Tap Presets &amp; Live Wireframe"]
    B --> C["3. Dynamic DEX Scan<br/>(Version-resilient discovery)"]
    C --> D["4. Pack or Mount<br/>APK • XAPK • APKS • Root"]
    D --> E["5. Tablet Workspace<br/>2-Pane • Side-Sheet • Enter-to-Send"]
```

---

## 📥 Download &amp; Quick Start (v2.0.28)

### Step 1 — Download Official Release
Download **`SuperPatchStudio_v2.0.28.apk`** directly from GitHub Releases:

👉 **[GitHub Releases — SuperPatch Studio v2.0.28](https://github.com/hocsinhchuyentoank14-lang/SuperPatchStudio/releases/latest)**

Verify integrity with **SHA-256**:

```bash
sha256sum -c SuperPatchStudio_v2.0.28.apk.sha256
# Expected digest:
# dbcad86740d0fe18d3efbaa1b6cfb14904d613d7d2b2e1df5e2e296b510b49cc  SuperPatchStudio_v2.0.28.apk
```

### Step 2 — Patch in 4 Simple Steps
1. Install and launch **SuperPatch Studio** (Android 8.0+ / API 26+).
2. Pick your target app (**Facebook**, **Messenger**, **Instagram**, or **Threads**), and select either the **Installed App** or a local **`.apk` / `.xapk` / `.apks`** bundle (`arm64-v8a` or `Universal` recommended).
3. Choose a **1-Tap Preset** (**Tablet Optimal**, **Mini Tablet (8–9")**, **Compact Flat**, or **Z Fold**) or pick a curated theme from **Layout Store**, and fine-tune sliders while watching **Live Wireframe Preview**.
4. Tap **START PATCHING**, then choose **Install Now** (or **Root Mount** on rooted devices).

---

## 🧩 Simple Public Code Explorer (`public` branch)

This public repository/branch provides curated documentation, JSON layout presets, clean Jetpack Compose reference UI samples, and a zero-dependency bundle inspection CLI:

```text
SuperPatchStudio/
├── README.md                           # Main showcase (Vietnamese)
├── README.en.md                        # English showcase
├── LICENSE                             # MIT License for public code & samples
├── docs/
│   ├── ARCHITECTURE.md                 # High-level conceptual architecture & UX specs
│   └── images/                         # Showcase visuals & SVG vector brand mark
├── presets/                            # Official v2.0.28 JSON presets for 4 apps
│   ├── facebook_tablet_optimal.json
│   ├── messenger_two_pane.json
│   ├── instagram_large_screen.json
│   └── threads_tablet.json
├── samples/android-compose/            # Standalone Jetpack Compose UI & config samples
│   ├── README.md
│   ├── PatchConfigModels.kt
│   ├── StudioThemeSample.kt
│   └── TabletWireframePreview.kt
└── tools/                              # Zero-dependency Python 3 APK/XAPK/APKS inspector
    ├── apk_inspector.py
    └── test_apk_inspector.py
```

### Try the Bundle Inspector CLI

[`tools/apk_inspector.py`](tools/apk_inspector.py) uses only the Python standard library:

```bash
# Inspect an .apk, .xapk, or .apks package (format, SHA-256, ABIs, DEX count, ZIP integrity)
python3 tools/apk_inspector.py path/to/app_bundle.xapk

# Output JSON for scripts/CI
python3 tools/apk_inspector.py --json SuperPatchStudio_v2.0.28.apk

# Validate all preset JSON configs under presets/
python3 tools/apk_inspector.py --validate-presets presets/

# Run unit tests
python3 -m unittest discover -s tools -v
```

> [!NOTE]
> **Public Scope Transparency:** This public branch hosts the official showcase, verified APK releases, preset schemas, Jetpack Compose UI sample components, and bundle inspection tools. Core bytecode scanning and binary patching internals remain private to protect release integrity and maintainability.
