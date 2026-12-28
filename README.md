# HexTalk (`PUBLIC BETA`)

**100% offline, compatible, privacy-first neon voice-to-text floating pill for Android.**  
**$0 forever.** No accounts. No cloud uploads. Your voice never leaves your phone.

👉 **[Download Latest APK](https://github.com/Ambitious-Reactor/HexTalk/releases/latest)** · **[Website](https://ambitious-reactor.github.io/HexTalk)** · **[Report an Issue](https://github.com/Ambitious-Reactor/HexTalk/issues)**

---

## Why the UI Is Intentionally Minimal (`Compatible` First)
HexTalk was built on older, constrained hardware (**Toshiba C640 & Realme 8 (97.5 percent On Realme 8)**). While other dictation apps burn **1–2 GB of RAM** just rendering fancy UIs, HexTalk strips away bloat and heavy animations so every megabyte stays free for the local AI engines.

You open the main screen once, tap **Float**, and live inside the lightweight **Floating Pill** over any app.

> **Core Features Frozen (Public Beta):** Core engines and floating auto-paste are live and stable.  
> **Coming Next Update:** **100% Custom Themes** — build, load, and use your own custom themes from anywhere while keeping the same ultra-light footprint.

IMPORTANT: After I get the Feedback from the community and the Users I will implement these- 
Both The Ui updates and Custom HUDs and Uis (Community made Uis too!!!)
And Desktop Variants 
And Overhauls and A HECK TON of Features
---

## Quick Hardware Spec Card
| Spec | Value |
| --- | --- |
| **App Size** | ~50–120 MB unpacked (ARM64 only) |
| **Android** | Android 8.0+ |
| **Engines** | NVIDIA Parakeet-TDT, Moonshine Voice, Vosk |
| **RAM Mode Usage** | **~2.4 GB RAM used** (`10 GB+ device RAM recommended for multitasking`) |
| **Disk-Chunk Mode** | 6 GB bare minimum · 8 GB+ smooth (25s chunks on storage) Auto-clears after transcription is done |
| **Desktop Roadmap** | **Linux** (1st) → **Windows** (2nd) → **macOS** (3rd) |
| **Built On** | Realme 8 (Last Compiling Steps and Testing on Toshiba C640)|
| **Cloud Uploads** | 0 bytes (runs in Airplane Mode) |

RECOMMENDED: Test the app By yourself by downloading a model, Turning on Airplane mode/Turning off Data and Start Talking!

---
9
## Features
- **Local Speech Engines (Swap & Delete Anytime):**
  - **NVIDIA Parakeet-TDT 0.6B v2 `INT8` (Legendary):** ~661 MB download, 95–97% offline accuracy, 25s **Disk-Chunk Mode** or **RAM Mode** (~2.4 GB used; 10 GB+ device RAM recommended for multitasking).
  - **NVIDIA Parakeet-TDT 0.6B v2 `FP32` (Ultimate):** ~2.4 GB download / ~4–5 GB RAM — targeted at 16–24 GB hardware.
  - **Moonshine Voice (Default EN):** ~245 MB, fast low-RAM real-time English streaming.
  - **Vosk (Multi-Language):** Where HexTalk started. Optional packs for Hindi, Spanish, French, German & Japanese (~39–48 MB each) with upfront accuracy notices.
- **Note on Long Clips (Parakeet):** Short sentences transcribe easily; very long multi-minute clips on 6 GB phones may still cut off or lose data if Android runs low on memory.
- **Floating Pill + Auto-Paste:** Works over any chat/notes app, saves directly to timestamped History, closes in 1 tap via **`×`**, and auto-closes when swiping HexTalk out of Recents.
- **Smart Local Cleanup:** 479k English spell-fixer, toggleable **Tech / Author / Engineering** domain packs, custom voice macros, spoken punctuation (`comma`, `period`, `question mark`, `new line`), `backspace`, `undo last`, and `.txt` log export.
- **Manual Update Check:** Zero silent pings — checks GitHub Releases only when you tap `☰ → Check for Updates` (or track automatically via **Obtainium**).

---

## Desktop Support Roadmap
1. **Linux** *(first — tested on lightweight distros like antiX on the Toshiba C640)*
2. **Windows** *(second)*
3. **macOS** *(third)*

---

## Android 13+ Setup (One-Time)
1. Install the APK from [GitHub Releases](https://github.com/Ambitious-Reactor/HexTalk/releases/latest) (or track updates in **Obtainium**).
2. Open **`☰ Menu → Setup → App Info`** → tap **`⋮`** (top right) → **Allow restricted settings**.
3. Go back → enable **HexTalk** under **Accessibility Settings** (auto-paste) and **Display over other apps** (floating pill).

---

## License & Third-Party Credits
- **HexTalk original code:** Automatically copyrighted upon creation by **Ambitious-Reactor** and distributed as **Source-Available** (NOT OSI open source) under **[`HNCSL v1.3`](LICENSE)** — free to audit (including AI-assisted security reviews), compile, use personally, and make private unpublished tweaks; no commercial use or redistribution.
- **Third-Party Engines & Assets:** Free to use under their respective upstream licenses — see **[`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md)**:
  - NVIDIA Parakeet-TDT 0.6B v2 (`CC-BY-4.0`)
  - Sherpa-ONNX v2.0.3 (`Apache-2.0`)
  - Moonshine Voice v0.1.6 (`MIT`)
  - Vosk Android v0.3.75 & small acoustic models (`Apache-2.0`)
  - `dwyl/english-words` wordlist (`The Unlicense`)
