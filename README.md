here# HexTalk (`PUBLIC BETA`)

**100% offline, compatible, privacy-first neon voice-to-text floating pill for Android.**  
**$0 forever.** No accounts. No cloud uploads. Your voice never leaves your phone.

👉 **[Download Latest APK](https://github.com/Ambitious-Reactor/HexTalk/releases/latest)** · **[Website](https://ambitious-reactor.github.io/HexTalk)** · **[Report an Issue](https://github.com/Ambitious-Reactor/HexTalk/issues)**

---

## Why the UI Is Intentionally Minimal (`Compatible` First)
HexTalk was built on older, constrained hardware (**Realme 8**, with final compiling steps and testing on a **Toshiba C640**). While other dictation apps burn **1–2 GB of RAM** just rendering fancy UIs, HexTalk strips away bloat and heavy animations so every megabyte stays free for the local AI engines.

You open the main screen once, tap **Float**, and live inside the lightweight **Floating Pill** over any app.

> **IMPORTANT:** After gathering feedback, both the UI updates and full overhauls (including **100% Custom Themes** — build, load, and use your own UIs from anywhere) plus desktop variants are planned while keeping the same ultra-light footprint.

> **RECOMMENDED:** Test the app by yourself by downloading a model, turning on Airplane Mode / turning off data, and start talking!

---

## Quick Hardware Spec Card
| Spec | Value |
| --- | --- |
| **App Size** | ~50–120 MB unpacked (ARM64 only) |
| **Android** | Android 8.0+ |
| **Engines** | NVIDIA Parakeet-TDT, Moonshine Voice, Vosk |
| **RAM Mode Usage** | **~320 MB–4 GB+ (scales with clip length)** · `10 GB+ device RAM recommended for multitasking` |
| **Disk-Chunk Mode** | 6 GB bare minimum · 8 GB+ smooth (25s chunks on storage) — auto-clears after transcription is done |
| **Desktop Roadmap** | **Linux** (1st) → **Windows** (2nd) → **macOS** (3rd) |
| **Built On** | Realme 8 *(final compiling steps & testing on Toshiba C640)* |
| **Cloud Uploads** | 0 bytes (runs in Airplane Mode) |

---

## Features
- **Local Speech Engines (Swap & Delete Anytime):**
  - **NVIDIA Parakeet-TDT 0.6B v2 `INT8` (Legendary):** ~661 MB download, **~97.5% offline accuracy on Realme 8**, 25s **Disk-Chunk Mode** or **RAM Mode** (10 GB+ device RAM recommended for multitasking).
  - **NVIDIA Parakeet-TDT 0.6B v2 `FP32` (Ultimate):** ~2.4 GB download / ~4–5 GB RAM — targeted at 16–24 GB hardware.
  - **Moonshine Voice (Default EN):** ~245 MB, fast low-RAM real-time English streaming.
  - **Vosk (Multi-Language):** Where HexTalk started. Optional packs for Hindi, Spanish, French, German & Japanese (~39–48 MB each) with upfront accuracy notices.
- **Note on Long Clips (Parakeet):** Short sentences transcribe easily; very long multi-minute clips on 6 GB phones may still cut off or lose data if Android runs low on memory.
- **Floating Pill + Live Waveform + Auto-Paste:** Works over any chat/notes app, shows a live continuous waveform while recording, saves directly to timestamped History, closes in 1 tap via **`×`**, and auto-closes when swiping HexTalk out of Recents.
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
