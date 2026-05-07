# TicTac Kids — Android App

## Project overview
Kids tic-tac-toe game. Kotlin + Jetpack Compose. Single-activity. MVVM architecture.

## Package / SDK
- Package: `nl.tictackids.app`
- compileSdk: 36 (android-36 is the only platform installed)
- targetSdk: 35, minSdk: 26
- AGP: 8.7.0, Kotlin: 2.1.0, Gradle: 8.9
- Compose BOM: 2024.12.01

## Key architecture decisions
- **GameViewModel** is activity-scoped (passed from AppNavigation down to all screens)
- **Font**: Nunito via Compose downloadable fonts API (`ui-text-google-fonts`) — loads from Google Play Services at runtime, no TTF bundled
- **Navigation**: Home → Game → Result. Game pops itself when navigating to Result. "Play Again" creates a new Game entry, keeping scores via shared ViewModel
- **Sound**: `SoundManager` singleton using `SoundPool`. WAV files in `res/raw/` (tap.wav 880Hz, win.wav 523Hz, draw.wav 392Hz)
- **Icons**: Adaptive icons (XML vector, no raster PNG needed since minSdk=26)

## Build notes
- Android Studio is on I:\ (may not always be mounted). Open project in Android Studio to build.
- gradle-wrapper.jar was downloaded from GitHub (v8.9.0)
- Java system version is 1.8 but Android Studio has bundled JDK 17+ — use that

## File structure
```
app/src/main/java/nl/tictackids/app/
├── MainActivity.kt
├── navigation/AppNavigation.kt
├── ui/
│   ├── theme/  Color.kt  Theme.kt  Type.kt
│   ├── screens/  HomeScreen.kt  GameScreen.kt  ResultScreen.kt
│   └── components/  GameBoard.kt  GameCell.kt  PlayerIndicator.kt
├── viewmodel/GameViewModel.kt
└── model/  GameState.kt  SoundManager.kt
```

## Progress — see MEMORY.md
