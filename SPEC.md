# Dictator Automate — Product Specification

**Document:** SPEC v1.0  
**Status:** Proposed baseline — awaiting owner approval before application code  
**Product:** Dictator Automate  
**Platform:** Native Android  
**Minimum OS:** Android 8.0 (API 26)  
**Languages:** Arabic (RTL) and English (LTR)  
**Root:** Not required; no Root-dependent feature is part of the product contract  
**Design direction:** Light Premium

## 1. Product vision

Dictator Automate is a local-first Android automation platform for creating, testing, running, inspecting, and sharing personal automations. It combines approachable visual automation with advanced logic, a macro recorder, and a safe scripting studio.

The product must be powerful without pretending Android exposes capabilities that it does not. Every trigger and action must declare its API requirements, permissions, background restrictions, and device compatibility.

## 2. Dictator development constants

All work follows:

1. **SPEC** — define behavior and acceptance criteria.
2. **PLAN** — define architecture, milestones, and verification.
3. **BUILD** — implement only approved scope.
4. **TEST** — run reproducible automated and device tests.
5. **REVIEW** — inspect correctness, security, performance, and regressions.
6. **SHIP** — package and publish only after explicit release approval.

Project rules:
- Keep `PROJECT_STATE.md` current at meaningful milestones.
- Never remove an existing feature or change an approved behavior without approval.
- Never add paid services, subscriptions, or infrastructure without approval.
- Do not claim a feature works unless it has been tested on its declared support range.
- Prefer modular, maintainable code and clear interfaces over shortcuts.
- Optimize for modest Android devices and constrained memory/battery.
- Preserve user data through migrations, backups, and safe failure handling.
- Keep secrets out of source control and logs.
- No release, publication, or signing-key replacement without explicit approval.

## 3. Product decisions

| Decision | Baseline |
|---|---|
| Minimum Android | Android 8.0 / API 26 |
| Application architecture | Native Kotlin, modular |
| UI | Jetpack Compose + Material 3, customized Light Premium |
| Localization | Arabic/English, complete RTL/LTR |
| Automation storage | Local database |
| Root | Never required |
| Macro Recorder | Event and gesture workflows, subject to OS/accessibility limits |
| Script Studio | Safe app-specific DSL first; optional isolated JavaScript later |
| AI | Local-first capabilities; optional cloud providers later |
| Cloud Sync | Optional future capability; never required for core use |
| Monetization | No paid dependency in the baseline |

## 4. Priority definitions

- **P0 — Foundation:** required for a safe, usable first release.
- **P1 — Core experience:** high-value capabilities for the first major release.
- **P2 — Advanced:** planned after the core is reliable.
- **P3 — Ecosystem/future:** optional expansion, not a launch dependency.

## 5. Functional scope

### 5.1 Automation Core — P0
A UI-independent engine responsible for:
- Receiving and normalizing events.
- Trigger matching and condition evaluation.
- Action execution and result reporting.
- Sequential execution, cancellation, and bounded concurrency.
- Execution state persistence where Android permits it.
- Error classification, retry policies, timeouts, and duplicate suppression.
- Structured logs and execution history.
- Internal event bus with typed events.
- Recovery of eligible work after process/device restart.

The engine must not promise uninterrupted background execution where Android may stop or defer work.

### 5.2 Triggers — P0
Initial trigger families:
- Manual and app-internal events.
- Time and calendar-based schedules.
- Battery and charging state.
- Network connectivity and supported Wi-Fi state.
- Bluetooth state where accessible.
- Screen/device state where APIs permit.
- App lifecycle/foreground observations where permitted.
- Notifications, only after the user grants notification access.
- Sensors and location as later opt-in adapters, with explicit permission and battery impact disclosure.

Advanced trigger capabilities — P1:
- Multiple triggers and trigger groups.
- Debounce/throttle and event filtering.
- Trigger history and diagnostics.
- Schedule windows, selected weekdays, and timezone handling.

NFC, media events, and other specialized sources are compatibility-gated; they must not be advertised as universal.

### 5.3 Actions — P0
Initial safe action families:
- App-internal automation control.
- Notifications created by the app.
- Sound/vibration within platform limits.
- Text, variables, and data transformation.
- Delays and flow control.
- Open supported app screens/intents where allowed.
- File operations only within permitted storage access.
- Network requests only with clear user configuration and safe timeouts.

Later action adapters — P1/P2:
- Additional device settings where public Android APIs permit.
- Media controls, communication intents, and integrations.
- HTTP/webhooks and local integrations.
- Accessibility-backed interactions only when explicitly enabled and compliant with platform policy.

Each action defines inputs, outputs, permission requirements, API/device compatibility, timeout, cancellation behavior, and user-visible failure reasons. The app must not bypass Android security controls.

### 5.4 Conditions and logic — P0
- IF / ELSE.
- AND / OR / NOT.
- Comparisons and nested groups.
- Variables and typed values.
- Basic text, numeric, and date/time operations.
- Delays, counters, and bounded repeat operations.
- Explicit limits for loops, nesting, execution time, and memory.

Reusable blocks, arrays, dictionaries, and functions — P1.

### 5.5 Automation management — P0
- Create, edit, duplicate, enable, disable, and delete automations.
- Clear enabled/disabled state and last-run status.
- Validation before activation.
- Search/filter and categorized organization.
- Execution logs and failure explanations.
- Import/export with schema versioning and validation.

### 5.6 Visual Flow Builder — P1
- Node/block-based flow editing.
- Triggers, conditions, actions, branches, and connections.
- Undo/redo, autosave, validation, and readable error locations.
- Import/export of versioned automation definitions.
- Accessible non-drag alternatives for editing on small screens.

### 5.7 Macro Recorder — P1
- Explicit start/stop controls and a persistent recording indicator.
- Capture only events that Android APIs and user-granted Accessibility capabilities expose.
- Event-based recording and gesture-based playback as separate modes.
- Review, reorder, edit, delay, and remove recorded steps before saving.
- Replay with cancellation and clear foreground status.
- Explain that coordinates and UI structure can change, and some apps block automation.
- No hidden recording, credential capture, stealth operation, or security-control bypass.

### 5.8 Script Studio — P1
- Visual script composition plus text editor.
- A small, documented Dictator Automation DSL.
- Syntax highlighting, validation, autocomplete, examples, and diagnostics.
- Typed inputs/outputs and calls to approved app actions.
- Sandboxed execution with resource, recursion, and time limits.
- No arbitrary Kotlin/JVM execution, reflection, shell access, or unrestricted filesystem/network access.
- Optional JavaScript runtime is deferred until its isolation, licensing, footprint, and security model are reviewed.

### 5.9 Debugger and simulator — P1
- Validate without running.
- Simulate supported trigger payloads.
- Step-by-step execution trace.
- Condition outcomes and variable inspection.
- Timing, cancellation, and failure diagnostics.
- Clearly label simulated results; never present simulation as a real device test.

### 5.10 Scheduling and execution management — P1
- WorkManager for deferrable work and AlarmManager only where exact timing is justified and permitted.
- Bounded queue, priorities, cancellation, and conflict policies.
- Prevent accidental duplicate runs.
- Battery-aware scheduling and transparent limits.
- Foreground services only for user-noticeable ongoing work when legally and technically appropriate.

### 5.11 Data, backup, and recovery — P0/P1
- Local Room database and DataStore for settings.
- Versioned schema migrations.
- Export/import with validation and preview.
- Backup/restore with integrity checks.
- Optional encryption for exported sensitive data.
- Never silently overwrite user automations during import or migration.

### 5.12 Smart assistant and AI — P2
- Local rule/template suggestions and explanations where feasible.
- Optional cloud AI provider integration, disabled until configured by the user.
- AI-generated automations remain drafts until reviewed and explicitly enabled.
- AI has no independent device permissions and cannot bypass action authorization.
- Never upload automation contents, logs, or personal data without clear user consent.

### 5.13 Profiles, integrations, and ecosystem — P2/P3
- Profiles/routines such as Study, Sleep, Work, and Travel — P2.
- QR sharing with preview and permission summary — P2.
- Local automation API with authentication, scoped tokens, rate limits, and no listening network server by default — P2.
- Plugin SDK, community templates/marketplace, multi-device coordination, and optional cloud sync — P3.
- Third-party plugins must declare permissions, compatibility, provenance, and version.

### 5.14 Safety and quality controls — P0/P1
- Emergency Stop for active automations.
- Safe Mode to disable external scripts/plugins after a fault.
- Import validator and untrusted-content warning.
- Permission and feature compatibility checker.
- Battery/resource impact indicators based on measured or clearly labeled estimated data.
- Per-automation run limits and global execution safeguards.

## 6. Non-functional requirements

### Performance
- Responsive UI on entry-level devices.
- Avoid unbounded queues, busy polling, and unnecessary wakeups.
- Paginate long histories and load additional records on demand.
- Keep expensive work off the main thread.
- Bound logs, caches, script execution, and concurrent actions.

### Reliability
- Every execution has a traceable status and reason.
- Cancellation is cooperative and checked between steps.
- Failed migrations must not destroy the previous user database.
- Repeated events must not cause uncontrolled duplicate execution.

### Security and privacy
- Least-privilege permissions.
- No secrets in logs or repository.
- Explicit consent for Accessibility, notification access, location, and other sensitive capabilities.
- Validate all imported files and scripts.
- Treat network responses and third-party templates as untrusted input.
- No stealth capture or security bypass.

### Accessibility and localization
- Arabic and English strings are externalized.
- Correct RTL/LTR layouts, numbers, dates, and text direction.
- Dynamic text sizing and TalkBack labels for primary controls.
- Usable layouts on small screens.

## 7. Android platform constraints

- Android version, OEM battery management, permission state, and app-specific restrictions can change trigger reliability.
- Exact alarms, background starts, foreground-service types, notification access, and Accessibility are subject to OS-version-specific rules and policy.
- Some system settings cannot be changed by ordinary apps; use supported settings panels/intents where needed.
- Gesture playback depends on Accessibility APIs and user consent; it is not guaranteed to work in every app.
- Location and sensor triggers are opt-in and may be delayed or unavailable in the background.
- Every feature must expose a compatibility state: Supported, Limited, Requires permission, or Unavailable.

## 8. Release acceptance criteria

A release candidate is not acceptable until:
1. P0 workflows pass unit and integration tests.
2. Supported actions return structured success/failure results.
3. Permission denial and revocation are handled safely.
4. No known critical data-loss or security issue remains.
5. Migrations and import/export are tested.
6. Arabic RTL and English LTR are checked on-device.
7. Performance and battery behavior are measured on a modest device.
8. Android 8 baseline compatibility and a current Android version are tested.
9. Android 13 behavior is explicitly tested on the project owner's Infinix Smart 8 test device when available.
10. Release artifacts, signing, and SHA-256 verification are documented.
11. Owner explicitly approves the release; no automatic publication to a public release channel.

## 9. Out of scope for baseline
- Root access or root-only actions.
- Guaranteed automation of every third-party app.
- Bypassing Android permission dialogs, app security, or platform restrictions.
- Arbitrary code execution.
- Mandatory cloud accounts or paid infrastructure.
- Silent monitoring or hidden recording.
