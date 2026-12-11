# Dictator Automate — Permissions and Compatibility

**Status:** Baseline policy; exact manifest entries are decided during implementation.

## Principles
- Request permissions only when a user enables a feature that needs them.
- Explain the purpose before opening Android's permission/settings screen.
- Support denial, revocation, and one-time grants without crashing.
- Never imply a permission guarantees background execution.
- Do not request broad permissions as a shortcut.

## Capability groups

| Capability | User control / permission | Important limitation |
|---|---|---|
| Notifications created by app | Notification permission where required | User may deny notifications |
| Read notifications as triggers | Notification access settings | Explicit special access; sensitive content |
| Accessibility interactions | Accessibility settings | Explicit enablement; app-specific restrictions; policy-sensitive |
| Location triggers | Foreground/background location as required | Background limits, battery use, user choice |
| Bluetooth | Version-dependent Bluetooth permissions | API/OEM differences |
| Wi-Fi/network state | Version-dependent public APIs and permissions | SSID/BSSID access is restricted on newer Android |
| Exact schedules | Exact alarm access where required | OS and policy restrictions; use only when justified |
| Files | Storage Access Framework or scoped storage | No unrestricted storage access by default |
| Sensors | Per-sensor availability and runtime permission where applicable | Hardware may be absent; background limits |
| Camera/microphone | Not part of baseline automation permissions | Request only if a separately approved feature requires it |

## Compatibility states
Every trigger/action must show one of:
- **Supported** — verified on this device/API.
- **Limited** — works with documented restrictions.
- **Requires permission** — user action is needed.
- **Unavailable** — OS, device, policy, or hardware does not support it.

## Version policy
Minimum OS is API 26. Feature implementations must gate API-specific calls and provide fallback or an explicit unavailable state. Maintain a tested compatibility matrix rather than assuming all Android releases behave alike.

## Accessibility safeguards
- Explain exactly what the service can observe or perform.
- Keep recording/replay state visible.
- Let the user stop playback immediately.
- Do not collect passwords, payment details, or protected content.
- Never bypass secure windows, app protections, or Android consent dialogs.
