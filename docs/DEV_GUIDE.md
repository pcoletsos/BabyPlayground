# BabyPlayground Developer Guide

## Architecture
- **UI**: Jetpack Compose (Single Activity).
- **State**: `DataStore` for settings, `StateFlow` for viewmodels (if needed), `remember` for local UI state.
- **Audio**: Custom `SoundManager` (PCM Synthesis).

## How to Add an Activity
1.  **Create Screen**: Add `NewActivityScreen.kt` in `ui/activities/`.
2.  **Route**: Add entry to `Screen` sealed class in `Navigation.kt`.
3.  **NavHost**: Add `composable(Screen.New.route) { ... }` in `BabyNavigationGraph`.
4.  **Home**: Add `ActivityCard` in `HomeScreen.kt`.

## Design System Rules
- Always use `MaterialTheme.colorScheme` or `BabyPlaygroundTheme.colors`.
- Use `BigButton` for primary actions.
- Wrap content in `BabyScaffold` to get the standard top bar and safe-exit handling.

## Audio Guidelines
- Call `SoundManager.play(SoundType.CHIME)` for feedback.
- Do NOT use `MediaPlayer` for short effects (too heavy).
