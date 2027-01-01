# AMLL Lyrics Extension for Echo Compose

<p align="center">
  <img src="assets/icon.png" width="96" height="96" alt="AMLL Logo" />
</p>

<p align="center">
  A AMLL lyrics extension for <b>Echo Compose</b> (multiplatform Wasm/WASI <code>.ewasm</code>), powered by <a href="https://github.com/brahmkshatriya/echo"><b>Echo</b></a>.
</p>

<p align="center">
  <a href="https://github.com/ram22002/Echo-Lyrics-AMLL/releases/latest"><img src="https://img.shields.io/github/v/release/ram22002/Echo-Lyrics-AMLL?color=red&label=Release" alt="Latest Release"></a>
  <a href="https://github.com/ram22002/Echo-Lyrics-AMLL/actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/ram22002/Echo-Lyrics-AMLL/build.yml?branch=main&label=Build" alt="Build Status"></a>
  <a href="https://github.com/brahmkshatriya/echo"><img src="https://img.shields.io/badge/Echo-Compose%20Wasm-blue" alt="Echo Compose Extension"></a>
</p>

---

## ✨ Features

- **🎤 AMLL Lyrics**: Apple Music Like Lyrics database (AMLL DB) TTML.
- **⏱️ Lyrics Format**: Word-synced, line-synced, and plain lyrics, with lyric type shown directly in the candidate subtitle.
- **🔒 Sandboxed Wasm/WASI**: Runs across Android, Desktop, iOS, and Web with allowlisted HTTP hosts (`api.amll.dev`).

---

## 📥 Installation

### Option 1: Install from Release

1. Install **Echo Compose** (minimum extension version `0.1.0`).
2. Go to the **[Latest Release](https://github.com/ram22002/Echo-Lyrics-AMLL/releases/latest)** page.
3. Download the `.ewasm` package (`echo_lyrics_amll-<version>.ewasm`).
4. Open or import the downloaded `.ewasm` file in **Echo Compose**.

### Option 2: Auto-Update Store URL

Add the lyrics extension store in **Echo Compose → Settings → Extensions → Add extension**:

```text
https://raw.githubusercontent.com/ram22002/echo-extensions/main/echo_extensions.json
```

---

## ⚙️ Settings

Inside Echo Compose's extension settings for **AMLL**:

| Setting | Description | Default |
|---|---|---|
| **API endpoint** | Leave blank for https://api.amll.dev/v1/lyrics | `Empty` |

---

## 🙏 Credits & Acknowledgments

- **[Echo](https://github.com/brahmkshatriya/echo)** by [Brahmkshatriya](https://github.com/brahmkshatriya)
- **AMLL** upstream lyrics service (not affiliated).
- Licensed under **GPL-3.0** (see `LICENSE` and `NOTICE`).
