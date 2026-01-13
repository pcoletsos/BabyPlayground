# Contributing to BabyPlayground

We welcome contributions to make this app even better for babies and parents!

## Getting Started

1.  Fork the repository.
2.  Clone your fork locally.
3.  Open the project in Android Studio and ensure it builds.

## How to Add a New Activity

1.  **Pick an Idea**: Check [PROJECT_IDEAS.md](PROJECT_IDEAS.md) for "Planned" but "Not Started" activities.
2.  **Create a Screen**:
    - Add a new Composable in `app/src/main/java/com/babyplayground/app/ui/activities/`.
    - Use the existing `PlaceholderActivityScreen` as a reference, or implement the interactive logic.
    - EXTEND the `Screen` sealed class in `ui/navigation/Navigation.kt` if needed (most are already defined).
3.  **Update Navigation**:
    - Add your screen to the `BabyNavigationGraph` in `ui/navigation/Navigation.kt`.
    - If you are implementing a placeholder that already exists, just replace `PlaceholderActivityScreen` with your new Composable in the graph.
4.  **Test**:
    - Ensure the back button works.
    - Ensure the activity works in landscape and portrait (or lock it if needed).
    - Ensure it is baby-proof (no easy way to crash or exit without intent).

## Code Style

- Use **Jetpack Compose** for all UI.
- Follow standard Kotlin coding conventions.
- Keep UI components simple and large (min 48dp touch targets, preferably 80dp+).
- Use the defined Theme colors (`BabyBlue`, `BabyPink`, etc.) in `Color.kt`.

## Pull Requests

- Submit a PR with a clear description of the activity or fix.
- Include screenshots if you added UI changes.
