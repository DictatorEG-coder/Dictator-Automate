# Dictator Automate — Development Plan

**Document:** PLAN v1.0  
**Status:** Proposed baseline — implementation starts only after SPEC/PLAN approval  
**Method:** SPEC → PLAN → BUILD → TEST → REVIEW → SHIP

## Phase 0 — Repository and engineering foundation
- Establish Android project structure and Gradle configuration.
- Set Kotlin, Compose, Material 3, minimum SDK 26, and a verified target/compile SDK.
- Add version catalog and dependency policy.
- Configure static analysis, formatting, and CI checks.
- Add localization skeleton for Arabic/English and RTL/LTR.
- Add `PROJECT_STATE.md`, architecture, permissions, and security documentation.
- Define app identity, package ID, versioning, and signing strategy with owner before release configuration.

**Exit gate:** project syncs/builds in CI; no secrets committed; documentation and architecture reviewed.

## Phase 1 — Domain model and local data
- Define automation, trigger, condition, action, execution, and log models.
- Add Room database, repositories, migrations, and DataStore settings.
- Add import/export schema version and validation contract.
- Add sample/demo automation data clearly separated from user data.

**Exit gate:** migrations and repository tests pass; data survives process restart.

## Phase 2 — Automation Core (P0)
- Implement typed event bus and trigger registry.
- Implement condition evaluator and bounded logic operations.
- Implement action registry and structured action results.
- Implement execution coordinator, cancellation, timeouts, retry, and duplicate suppression.
- Add emergency stop and execution history.
- Keep Android-specific integrations behind adapters.

**Exit gate:** deterministic unit/integration tests for core paths, errors, cancellation, and repeated events.

## Phase 3 — First usable application experience (P0)
- Build dashboard and automation list.
- Create/edit/duplicate/enable/disable flows.
- Add basic trigger/condition/action editor.
- Add validation, permission explanation, and run history.
- Add settings, language switch, and compatibility status.

**Exit gate:** user can create, validate, run, inspect, and disable a basic automation without data loss.

## Phase 4 — Android adapters (P0/P1)
- Implement supported time, battery, charging, network, and app-internal triggers.
- Add notification access adapter only after explicit user opt-in.
- Handle Doze, reboot, app standby, battery optimization, and OEM limitations honestly.
- Use WorkManager/AlarmManager based on task semantics and OS policy.

**Exit gate:** device tests on API 26 and Android 13+; each adapter has a documented compatibility matrix.

## Phase 5 — Advanced logic and execution controls (P1)
- Add reusable blocks, arrays, dictionaries, functions, and bounded loops.
- Add queue priorities, conflict rules, and dependency graph validation.
- Add smart scheduler and resource safeguards.

**Exit gate:** stress tests demonstrate bounded memory, concurrency, and execution time.

## Phase 6 — Visual Flow Builder (P1)
- Add node-based editor and connection validation.
- Add branches, undo/redo, autosave, and accessible editing alternatives.
- Add versioned flow import/export.

**Exit gate:** complex flows round-trip without losing nodes or connections.

## Phase 7 — Macro Recorder (P1)
- Prototype event capture and Accessibility-backed gesture capabilities separately.
- Explain and request permissions in context.
- Add visible recording state, review/edit steps, replay, and emergency cancellation.
- Test on supported apps and explicitly document unsupported cases.

**Exit gate:** no hidden capture; reliable cancellation; compatibility limitations visible.

## Phase 8 — Script Studio and sandbox (P1)
- Specify DSL grammar and type system.
- Implement parser, validator, interpreter, and approved action bridge.
- Add editor diagnostics, examples, resource limits, and sandbox tests.
- Evaluate optional JavaScript only as a separate future decision.

**Exit gate:** scripts cannot access arbitrary JVM APIs, filesystem, shell, or network outside approved capabilities.

## Phase 9 — Debugger, simulator, and profiles (P1/P2)
- Add step trace, variable inspection, simulated events, and replayable diagnostics.
- Add named profiles and activation rules.

**Exit gate:** simulated execution is visibly distinguished from real device execution.

## Phase 10 — AI and integrations (P2)
- Add local templates/explanations first.
- Add optional cloud provider only after privacy, consent, cost, and key-management review.
- Add HTTP/webhooks and selected local integrations with explicit scopes.

**Exit gate:** AI output is an untrusted draft; no generated workflow activates without user review.

## Phase 11 — Ecosystem (P3)
- QR sharing and safe template import.
- Local API with scoped authentication.
- Plugin SDK and compatibility manifest.
- Marketplace/community distribution.
- Optional cloud sync and multi-device support.

**Exit gate:** threat model, plugin isolation, abuse reporting, and operational costs reviewed before enabling ecosystem features.

## Phase 12 — Quality, release, and maintenance
- Unit, integration, instrumentation, and regression tests.
- API-level compatibility and permission matrix.
- Accessibility, RTL/LTR, and small-screen review.
- Battery, memory, startup, and long-history performance checks.
- Security review of imports, scripts, storage, and network.
- Build signed APK/AAB using owner-approved signing material.
- Generate SHA-256 checksums and release notes.
- Test update/rollback and backup recovery.
- Review and approve release with owner before publishing.

**Exit gate:** all release acceptance criteria in SPEC.md are met and owner explicitly approves SHIP.

## Working rules
- Work in small reviewable increments.
- Keep main branch stable; use feature branches/PRs once repository workflow is established.
- Never overwrite signing keys or request secrets in chat.
- Never commit API keys, tokens, local properties, or keystores.
- No new paid service without explicit approval.
- Update `PROJECT_STATE.md` after each completed milestone.
- Report tests as Passed, Failed, Blocked, or Not Run; never imply a test ran when it did not.
