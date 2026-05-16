# Kalavidara Balaga — Setup Guide

## Current Status: ✅ Offline-Ready Build

This project is configured to build **completely offline** using only cached Gradle dependencies.

---

## Quick Start

1. **Sync Gradle** — Click "Sync Project with Gradle Files" in Android Studio
2. **Run** — Select an emulator or device (API 24+) and click Run ▶️
3. The app will launch with 6 sample Karnataka folk troupes pre-loaded

---

## What Works Offline

✅ Full UI with StaggeredGrid layout  
✅ Filter by District + Art Form  
✅ Search by name/art form/district  
✅ Troupe detail pages with gallery  
✅ One-tap booking call button  
✅ 6 hardcoded sample troupes (Dollu Kunitha, Pooja Kunitha, Goravara Kunitha, Yakshagana, Veeragase, Kamsale)  
✅ Custom async image loader (replaces Glide)  

---

## What Requires Internet (Currently Disabled)

❌ Firebase Firestore — cloud troupe database  
❌ Glide — faster image loading with caching  

**To enable once internet is available:**

1. Open `app/build.gradle`
2. Uncomment these lines:
   ```gradle
   implementation platform('com.google.firebase:firebase-bom:32.7.0')
   implementation 'com.google.firebase:firebase-firestore'
   implementation 'com.github.bumptech.glide:glide:4.16.0'
   annotationProcessor 'com.github.bumptech.glide:compiler:4.16.0'
   ```
3. In root `build.gradle`, change:
   ```gradle
   plugins {
       id 'com.android.application' version '8.7.0' apply false
       id 'com.google.gms.google-services' version '4.4.2' apply false
   }
   ```
4. In `app/build.gradle`, add after `plugins { id 'com.android.application' }`:
   ```gradle
   id 'com.google.gms.google-services'
   ```
5. Replace `app/google-services.json` with your real Firebase project file
6. Sync Gradle again

---

## Tech Stack

- **Language:** Java
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 35 (Android 15)
- **Gradle:** 9.2.1 (cached locally)
- **AGP:** 8.7.0 (cached locally)
- **Architecture:** MVVM (ViewModel + LiveData + Repository)
- **UI:** Material Components, StaggeredGridLayoutManager, ViewBinding
- **Image Loading:** Custom `ImageLoader` (async + LRU cache)

---

## Project Structure

```
app/src/main/java/com/kalavidara/balaga/
├── MainActivity.java              # Home grid + filters
├── TroupeDetailActivity.java      # Full profile + gallery + booking
├── SearchActivity.java            # Real-time text search
├── SplashActivity.java            # Branded launch screen
├── adapters/
│   ├── TroupeAdapter.java         # StaggeredGrid cards
│   └── GalleryAdapter.java        # Horizontal gallery
├── models/
│   └── Troupe.java                # Data model
├── repository/
│   └── TroupeRepository.java      # Local data source
├── viewmodel/
│   └── TroupeViewModel.java       # LiveData ViewModel
└── utils/
    ├── SampleData.java            # 6 Karnataka troupes
    └── ImageLoader.java           # Async URL image loader
```

---

## Sample Data Included

1. **Shri Veerabhadra Dollu Kunitha** — Mysuru, 20 members
2. **Pooja Kunitha Seva Sangha** — Tumakuru, 15 members
3. **Goravara Kunitha Kala Tanda** — Belagavi, 12 members
4. **Yakshagana Mela Sangha** — Uttara Kannada, 18 members
5. **Veeragase Natya Mandali** — Shivamogga, 10 members
6. **Kamsale Kala Vrinda** — Mandya, 25 members

---

## Known Issues

- **Fonts:** Noto Serif TTF files are not included. The app uses system `serif` font as fallback. To add custom fonts, follow `app/src/main/res/font/README_fonts.txt`
- **Images:** Sample troupe photos use Unsplash URLs. They will load if internet is available, otherwise show placeholder.

---

## Build Commands

```bash
# Windows
gradlew.bat assembleDebug

# Check for errors
gradlew.bat build --stacktrace
```

---

## Success Criteria (from spec)

✅ Artist search filters by District and Art Type  
✅ Troupe profiles load quickly (local data)  
✅ UI uses vibrant traditional textures (saffron + deep red palette)  
✅ Booking inquiry via phone call intent  
✅ Equipment list displayed per troupe  
✅ Service area shown  

---

## Next Steps

1. **Add real Firebase project** — replace `google-services.json`
2. **Seed Firestore** — use `TroupeRepository.seedSampleData()` method
3. **Add more troupes** — expand `SampleData.getTroupes()`
4. **Add authentication** — Firebase Auth for troupe owners to manage profiles
5. **Add booking system** — in-app messaging or booking requests
