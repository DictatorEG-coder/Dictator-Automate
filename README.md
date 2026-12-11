# Dictator Automate

A local-first Android automation platform built with Kotlin and Jetpack Compose.

**Current stage:** Foundation scaffold  
**Minimum Android:** 8.0 (API 26)  
**Languages:** Arabic / English (RTL / LTR planned)  
**Root:** Not required

## Modules
- `app` — Android application and UI.
- `automation-domain` — platform-independent automation models.
- `automation-core` — validation and automation engine foundations.

## Build
Requires JDK 17, Android SDK (platform 35), and Gradle 8.9.

```bash
gradle test
gradle :app:assembleDebug
```

## Project rules
See [SPEC.md](SPEC.md), [PLAN.md](PLAN.md), and [PROJECT_STATE.md](PROJECT_STATE.md).

All features are subject to Android version, device, permission, and background-execution constraints. No Root is required.
