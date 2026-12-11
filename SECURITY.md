# Dictator Automate — Security Baseline

## Threat model
Treat automation imports, scripts, templates, plugin packages, network responses, and AI-generated output as untrusted. Protect user-created automations, logs, credentials, and device capabilities from unintended access or execution.

## Required controls
- Least-privilege Android permissions, requested just in time.
- No secrets, tokens, signing files, or local configuration committed to Git.
- No sensitive values in logs, crash reports, or analytics.
- Validate imported data against a versioned schema and size limits.
- Preview imported automations and required capabilities before saving.
- Never silently overwrite existing automations.
- DSL interpreter with allowlisted operations and strict execution budgets.
- Bounded queues, loops, concurrency, payload sizes, and log retention.
- Network requests require explicit configuration, TLS, timeouts, and safe response limits.
- Cloud AI remains disabled until the user configures and consents to a provider.
- AI-generated automations are drafts and require user review before activation.
- Safe Mode can disable scripts and future third-party extensions.
- Emergency Stop cancels active work as promptly as the current execution model permits.

## Data handling
- Store only data needed for the feature.
- Keep automation data local by default.
- Make export destinations explicit.
- Offer integrity checks and optional encryption for exported sensitive data.
- Avoid collecting notification contents or location history unless the user explicitly enables the relevant trigger.

## Release security
- Use owner-approved signing material only.
- Never generate or replace production signing keys without explicit owner direction.
- Verify build provenance and SHA-256 of release artifacts.
- Review dependency licenses, known vulnerabilities, and update policy before release.
- Do not publish a release without owner approval.
