# BabyPlayground Quality Checklist

Use this checklist to ensure every activity meets the "Elite" standard.

## 1. Visuals & Motion
- [ ] **No Harsh Colors**: All colors must be from the `BabyTheme` pastel palette. No pure `#FF0000` red.
- [ ] **Easing**: No linear animations for UI elements (use `FastOutSlowIn` or `Spring`).
- [ ] **Frame Rate**: Animations must run at 60fps. No object allocation in `onDraw`.
- [ ] **Strobe Safety**: No full-screen flashing faster than 3Hz.
- [ ] **Calm Mode**: If enabled, all speeds reduced by 50%.

## 2. Audio
- [ ] **Gentle Tones**: No `ToneGenerator` DTMF sounds. Use `Synthesizer` or assets.
- [ ] **No Clicks**: Audio must have attack/release envelopes.
- [ ] **Volume Cap**: Sounds must not exceed uncomfortable peak levels (controlled via code limiter).
- [ ] **Feedback**: Every interactive tap must have immediate audible feedback (unless muted).

## 3. Interaction & Safety
- [ ] **Touch Targets**: All interactive elements must be >48dp (preferably >64dp).
- [ ] **Multi-touch**: Activities should handle multi-touch gracefully (or ignore extra pointers if needed) without crashing.
- [ ] **Safe Exit**: Back button or "Exit" gesture must be guarded (require double tap or long press) to keep baby in app.
- [ ] **Permissions**: Runtime permissions (Camera/Mic) must explain *why* in toddler-friendly terms (or parent-gate terms) before requesting.

## 4. Code Health
- [ ] **State**: Use `remember` and `derivedStateOf` correctly.
- [ ] **Resources**: No hardcoded strings (use `strings.xml`).
- [ ] **Performance**: Profile `Canvas` drawing. Reuse `Path` and `Paint` objects.
