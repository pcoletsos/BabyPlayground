# Project Ideas

This file tracks the status of planned activities and their mapping to the code.

## Status Legend
- [ ] Planned / Not Started
- [/] In Progress
- [x] Completed / Implemented

## Activities

### VISUAL + TOUCH/CLICK EXPERIMENTS
- [x] **Big Shape Popper**: Tap/click to spawn giant circles/stars/hearts.
  - Route: `Screen.BigShapePopper`
  - File: `ui/activities/BigShapePopper.kt`
- [x] **Rainbow Paint Mode**: Drag to paint thick colorful trails.
  - Route: `Screen.RainbowPaint`
  - File: `ui/activities/RainbowPaint.kt`
- [x] **Floating Bubbles**: Bubbles float upward; tap to pop.
  - Route: `Screen.FloatingBubbles`
  - File: `ui/activities/FloatingBubbles.kt`
- [x] **Animal Peek-a-Boo**: Tap to show a random animal.
  - Route: `Screen.AnimalPeekABoo`
  - File: `ui/activities/AnimalPeekABoo.kt`
- [x] **Mirror Mode**: Webcam/Camera mirror with effects.
  - Route: `Screen.MirrorMode`
  - File: `ui/activities/MirrorMode.kt`

### SOUND + CAUSE-AND-EFFECT
- [x] **Musical Pads**: Grid of large pads with notes.
  - Route: `Screen.MusicalPads`
  - File: `ui/activities/SoundActivities.kt`
- [x] **Baby Beatbox Buttons**: Giant buttons for clap, kick, shaker.
  - Route: `Screen.BabyBeatbox`
  - File: `ui/activities/SoundActivities.kt`
- [x] **Animal Sounds Board**: Tap animal to play sound.
  - Route: `Screen.AnimalSounds`
  - File: `ui/activities/SoundActivities.kt`

### LEARNING / EARLY DEVELOPMENT
- [x] **Color Naming Mode**: Fullscreen color with label.
  - Route: `Screen.ColorNaming`
  - File: `ui/activities/ColorNaming.kt`
- [x] **Big Letters & Phonics**: Tap to show giant letter.
  - Route: `Screen.BigLetters`
  - File: `ui/activities/LearningActivities.kt`
- [x] **Numbers Tap Counter**: Tap to count.
  - Route: `Screen.NumbersTap`
  - File: `ui/activities/LearningActivities.kt`
- [x] **Match the Shape**: Simple drag and drop.
  - Route: `Screen.MatchShape`
  - File: `ui/activities/MatchShape.kt`

### SENSORY / CALM MODES
- [x] **Calm Lava Lamp**: Slow moving blobs.
  - Route: `Screen.CalmLavaLamp`
  - File: `ui/activities/SensoryActivities.kt`
- [x] **Twinkling Stars**: Night mode with stars.
  - Route: `Screen.TwinklingStars`
  - File: `ui/activities/SensoryActivities.kt`
- [x] **Snow / Confetti**: Tap for particles.
  - Route: `Screen.SnowConfetti`
  - File: `ui/activities/SensoryActivities.kt`

### MOTION / DEVICE FEATURES
- [x] **Tilt Playground**: Roll a ball with physics.
  - Route: `Screen.TiltPlayground`
  - File: `ui/activities/MotionActivities.kt`
- [x] **Shake to Surprise**: Shake for random effect.
  - Route: `Screen.ShakeSurprise`
  - File: `ui/activities/MotionActivities.kt`

## Parent Tools (Implemented)
- [x] **Safe Mode / Lock Mode** (Parent Gate implemented)
- [x] **Settings Panel** (Sound, Contrast, Calm Mode stored in DataStore)