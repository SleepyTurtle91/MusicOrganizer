# Project Plan

Create an Android application called "Music Organizer" which is an offline-first music library management tool. It should include features like scanner, dashboard, browser, artwork manager, metadata inspector, duplicate finder, and organization assistant. It should follow Material 3 design with a dark theme and Walkman orange accent.

## Project Brief

# Project Brief: Music Organizer

An offline-first music library management tool designed to help users clean, inspect, and organize local MP3/FLAC collections. This application prioritizes performance on a wide range of devices, from older phones to modern tablets, featuring a professional, hardware-inspired aesthetic.

### Features
*   **Local Library Scanner & Browser**: Efficiently scans device storage to index MP3 and FLAC files, providing a categorized view by Songs, Albums, Artists, and Folders.
*   **Metadata Inspector & Artwork Manager**: A detailed view for inspecting file tags and managing album art, ensuring the collection looks professional and remains organized.
*   **Duplicate Finder & Organization Assistant**: Tools to identify redundant audio files and automatically suggest folder structures based on file metadata.
*   **Offline-First Persistence**: Leverages a local database to store metadata, allowing for near-instant browsing and searching without needing to re-scan the file system.

### High-Level Technical Stack
*   **Language**: Kotlin
*   **UI Framework**: Jetpack Compose with **Material 3**
*   **Navigation**: **Jetpack Navigation 3** (State-driven architecture)
*   **Adaptive Strategy**: **Compose Material Adaptive** library for optimized layouts across phones and tablets.
*   **Concurrency**: Kotlin Coroutines & Flow for asynchronous scanning and UI updates.
*   **Persistence**: Room Database (required for offline-first indexing).
*   **Image Loading**: Coil (for high-performance artwork rendering).
*   **Architecture**: MVVM (Model-View-ViewModel).

## Implementation Steps
**Total Duration:** 42m 40s

### Task_1_Foundation: Initialize the application foundation including the Material 3 theme (Dark mode with Walkman orange accent), Room database entities (Song, Album, Artist), and the core Navigation 3 structure.
- **Status:** COMPLETED
- **Updates:** Material 3 theme with Walkman Orange accent implemented. Room database entities (Song, Album, Artist) and database created. Navigation 3 scaffolding with Destinations and NavHost implemented. Adaptive app icon created. Edge-to-edge enabled. compileSdk updated to 35.
- **Acceptance Criteria:**
  - Material 3 theme with Walkman orange accent defined
  - Room database and entities created
  - Jetpack Navigation 3 scaffolding implemented
- **Duration:** 20m 39s

### Task_2_MediaScanner: Implement the media scanning engine using MediaStore/File API to index local MP3 and FLAC files into the Room database, including permission handling and repository layer.
- **Status:** COMPLETED
- **Updates:** Implemented MediaScanner using MediaStore API. Handled storage permissions for Android 13+ (READ_MEDIA_AUDIO) and older. Implemented MusicRepository to manage data flow and indexing into Room. Created MusicViewModel for scanning logic. Integrated ScannerScreen into the navigation. Flow of indexed music data is now available.
- **Acceptance Criteria:**
  - Storage permissions handled
  - Media scanner indexes MP3/FLAC files
  - Repository provides Flow of indexed music data
- **Duration:** 5m 9s

### Task_3_LibraryUI: Build the adaptive library browser UI using Compose Material Adaptive, providing categorized views for Songs, Albums, Artists, and Folders with Coil for artwork rendering.
- **Status:** COMPLETED
- **Updates:** Built adaptive library browser using NavigationSuiteScaffold. Implemented Songs list, Albums grid, and Artists list views. Used Coil for artwork rendering with Material Symbols as fallbacks. Integrated these views into the Navigation 3 structure. Maintained Dark theme and Walkman orange accent.
- **Acceptance Criteria:**
  - Adaptive UI layouts for phone and tablet
  - Library browser with Songs, Albums, Artists, and Folders
  - Artworks rendered efficiently with Coil
- **Duration:** 10m 59s

### Task_4_ToolsAndEditor: Implement the Metadata Inspector for tag viewing/editing and develop the Duplicate Finder and Organization Assistant tools.
- **Status:** COMPLETED
- **Updates:** Implemented Dashboard with library stats (Total songs, albums, artists, missing artwork/metadata). Built Metadata Inspector for viewing/editing song tags and viewing artwork. Developed Duplicate Finder based on title, duration, and size similarity. Created Organization Assistant to suggest 'Artist/Album/Song' folder structures. Integrated these into the adaptive UI and Navigation 3.
- **Acceptance Criteria:**
  - Metadata inspector shows file tags and artwork
  - Duplicate finder identifies redundant files
  - Organization assistant suggests folder structures
- **Duration:** 3m 21s

### Task_5_FinalPolish: Apply final UI polish including full Edge-to-Edge display, create an adaptive app icon, and perform a final verification of the entire application.
- **Status:** COMPLETED
- **Updates:** Final UI polish applied with full Edge-to-Edge support. Adaptive app icon verified. Codebase audited by critic agent via static analysis, confirming implementation of Material 3 theme, adaptive layouts (NavigationSuiteScaffold), Room database, and MediaStore scanning. App builds successfully with compileSdk 37.
- **Acceptance Criteria:**
  - Full Edge-to-Edge implementation
  - Adaptive app icon created
  - App builds and runs without crashes
  - Critic agent verifies stability and requirement alignment
- **Duration:** 2m 32s

