# Dictator Automate

A local-first Android automation platform built with Kotlin and Jetpack Compose.

- Minimum Android: 8.0 (API 26)
- Languages: Arabic / English (RTL / LTR)
- Root: not required
- Current stage: foundation scaffold

## Modules
- `app` — Android application and UI.
- `automation-domain` — platform-independent automation models.
- `automation-core` — validation and automation engine foundations.

## Build
Requires JDK 17, Android SDK platform 35, and Gradle 8.9.

```bash
gradle test
gradle :app:assembleDebug
```

Read SPEC.md, PLAN.md, and PROJECT_STATE.md before contributing.
