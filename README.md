# Kalavidara Balaga 🥁
### Folk Artist Talent Hub — Android App

A professional marketplace connecting traditional Karnataka folk troupes with event managers and planners.

---

## Features

| Feature | Details |
|---|---|
| 🎭 Troupe Profiles | Group photo, lead contact, art form, district |
| 🖼️ Portfolio Gallery | Horizontal scrolling photo gallery per troupe |
| 🔍 Smart Filters | Filter by District AND Art Form simultaneously |
| 📞 Booking Inquiry | One-tap call button using Android Intent |
| 🥁 Equipment List | Each troupe lists their instruments & gear |
| 🗺️ Service Area | Geographic coverage per troupe |
| ☁️ Firebase Backend | Firestore for searchable artist directory |
| 📴 Offline Fallback | Sample data loads when network is unavailable |

---

## Project Structure

```
app/src/main/java/com/kalavidara/balaga/
├── MainActivity.java              # Home screen with filter + grid
├── TroupeDetailActivity.java      # Full troupe profile + booking
├── adapters/
│   ├── TroupeAdapter.java         # StaggeredGrid card adapter
│   └── GalleryAdapter.java        # Horizontal gallery adapter
├── models/
│   └── Troupe.java                # Data model
├── repository/
│   └── TroupeRepository.java      # Firestore + offline fallback
├── viewmodel/
│   └── TroupeViewModel.java       # LiveData ViewModel
└── utils/
    └── SampleData.java            # 6 sample Karnataka troupes
```

---

## Setup Instructions

### 1. Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create a new project named `kalavidara-balaga`
3. Add an Android app with package name `com.kalavidara.balaga`
4. Download `google-services.json` and replace the placeholder at `app/google-services.json`
5. Enable **Firestore Database** in test mode

### 2. Add Fonts
Download from Google Fonts and place in `app/src/main/res/font/`:
- [Noto Serif Regular](https://fonts.google.com/noto/specimen/Noto+Serif) → `noto_serif_regular.ttf`
- [Noto Serif Bold](https://fonts.google.com/noto/specimen/Noto+Serif) → `noto_serif_bold.ttf`

### 3. Build & Run
```bash
./gradlew assembleDebug
```
Or open in **Android Studio** → Sync Gradle → Run on device/emulator (API 24+).

---

## Art Forms Covered

- 🥁 **Dollu Kunitha** — Kuruba community drum dance
- 🪔 **Pooja Kunitha** — Sacred ritual folk dance
- 🐂 **Goravara Kunitha** — Gorava community performance
- 🎭 **Yakshagana** — Classical coastal Karnataka dance-drama
- ⚔️ **Veeragase** — Acrobatic valor dance of Veerabhadra
- 🎵 **Kamsale** — Devotional cymbal dance for Lord Mahadeshwara

---

## Tech Stack

- **Language**: Java
- **UI**: XML layouts, Material Components, StaggeredGridLayoutManager
- **Architecture**: MVVM (ViewModel + LiveData + Repository)
- **Database**: Firebase Firestore
- **Image Loading**: Glide 4.x
- **Min SDK**: 24 (Android 7.0)

---

## Impact Goals

- 🏛️ **Cultural Preservation** — Making folk arts financially viable
- 🌆 **Creative Economy** — Connecting rural talent with urban event market
- 🌟 **Soft Power** — Showcasing Karnataka's diverse performance arts
