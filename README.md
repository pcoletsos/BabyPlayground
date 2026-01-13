# BabyPlayground for Android

Welcome to BabyPlayground! This repository is an Android application containing a collection of interactive activities aimed at young children and babies.

## Overview

This project is a native Android application built with **Kotlin** and **Jetpack Compose**. It is designed to be:
- **Offline-first**: No internet required.
- **Tracking-free**: No analytics or data collection.
- **Baby-friendly**: Large touch targets, simple navigation, and "Parent Gate" protection.

## Features

- **Activity Grid**: Easy to navigate home screen with large icons.
- **Parent Gate**: Simple math challenge to prevent accidental exit or settings changes.
- **Settings**: Customizable experience (Sound, High Contrast, Calm Mode).
- **Placeholder Activities**: Foundation for future interactive experiments.

## Building and Running

### Prerequisites
- Android Studio Iguana or newer (recommended).
- JDK 17.

### Steps
1.  Open the project in Android Studio.
2.  Sync Gradle (it should happen automatically).
3.  Select the `app` configuration.
4.  Run on an Emulator or Physical Device.

## Project Structure

- `app/src/main/java/com/babyplayground/app/`
  - `ui/home/`: Home screen and activity grid.
  - `ui/settings/`: Settings screen with DataStore integration.
  - `ui/activities/`: Placeholder screens for all planned activities.
  - `ui/components/`: Reusable UI components (BigButton, ActivityCard, ParentGate).
  - `ui/theme/`: Jetpack Compose design system.
  - `data/`: DataStore repository.

## Contribution

See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines on how to add new activities.

## Legacy Web Version

The original HTML/JS experiments have been moved to the `web-legacy/` directory. The Android app is now the primary focus of this repository.

## License

This project is licensed under the MIT License - see the `LICENSE` file for details.
