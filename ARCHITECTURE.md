# Dictator Automate — Architecture

**Status:** Proposed; subject to SPEC/PLAN approval.

## Architectural principles
- Local-first and offline-capable core.
- UI-independent automation engine.
- Android APIs isolated behind adapters.
- Typed contracts for triggers, conditions, actions, and execution results.
- Least privilege and explicit user consent.
- Bounded resource use and cooperative cancellation.
- Modules communicate through stable interfaces, not hidden cross-layer dependencies.

## Proposed module map

```text
app/
  navigation/
  localization/
  ui/
    dashboard/
    automation-editor/
    flow-builder/
    script-studio/
    recorder/
    debugger/
    settings/

automation-domain/
  model/
  contracts/
  validation/

automation-core/
  event-bus/
  triggers/
  conditions/
  actions/
  logic/
  execution/
  scheduler/
  recovery/

android-bridge/
  system/
  accessibility/
  notifications/
  sensors/
  connectivity/
  background/

data/
  database/
  datastore/
  repositories/
  migrations/
  backup/

scripting/
  grammar/
  parser/
  validator/
  interpreter/
  sandbox/

integrations/
  api/
  webhooks/
  local-connectors/

docs/
  SPEC.md
  PLAN.md
  ARCHITECTURE.md
  PERMISSIONS.md
  SECURITY.md
  PROJECT_STATE.md
```

Optional future modules: `plugins-sdk/`, `marketplace/`, and cloud synchronization adapters. They are not dependencies of the first release.

## Execution pipeline

1. Android adapter or app-internal source emits a typed event.
2. Event bus normalizes and dispatches the event.
3. Trigger registry selects matching automations.
4. Validator checks enabled state, compatibility, permissions, and run limits.
5. Condition evaluator produces a deterministic result.
6. Execution coordinator schedules approved actions.
7. Each action returns a typed result with duration and failure category.
8. Execution history stores bounded diagnostic data.
9. Recovery manager resumes only work explicitly designed to be resumable.

## Contracts
- Trigger: metadata, configuration schema, required permissions, API constraints, event matcher.
- Condition: typed operands, operator, validation, deterministic evaluator.
- Action: input schema, output schema, permission declaration, compatibility, timeout, cancellation, executor.
- Execution: run ID, automation ID, state, timestamps, trace, cancellation token.
- Result: success/failure/skipped/cancelled, structured output, safe diagnostic message.

## Data ownership
Room is the source of truth for automations and execution metadata. DataStore holds lightweight preferences. Repositories mediate all access. Schema migrations are mandatory for persisted format changes.

## Background execution
Use the Android scheduling primitive that matches the work:
- WorkManager for deferrable, guaranteed eventual work subject to system constraints.
- AlarmManager only for justified timing use cases and applicable permission/policy.
- Foreground service only for ongoing user-visible work that meets Android requirements.
No busy polling or promise of exact execution when the OS can defer it.

## Scripting boundary
The DSL interpreter operates on a constrained instruction model. It can call only registered actions and approved data functions. It has explicit instruction, recursion, memory, and wall-clock budgets. No arbitrary JVM execution.

## Dependency policy
Prefer AndroidX/Jetpack and maintained libraries with clear licenses and modest footprint. Pin versions centrally. New dependencies require a reason, license check, maintenance check, and build/test validation.
