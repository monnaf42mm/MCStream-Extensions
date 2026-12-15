# MCStream Extensions

Community extension catalog and a small Kotlin/JVM provider API sample for MCStream.

> **Status:** This repository currently provides a catalog/specification and sample API only. The current MCStream Android app does not yet load this catalog or execute third-party providers. Adding an entry here does not make it installable in the app.

## Repository files

- `extensions.json` — list of extension entries.
- `repository.json` — repository metadata and catalog location.
- `provider-sample/` — illustrative Kotlin/JVM provider interface and sample implementation.
- `.github/workflows/validate.yml` — validates JSON and compiles the sample with Java 17.

## Catalog format

Each extension entry includes an id, name, version, description, provider type, and status. Keep identifiers unique and use HTTPS URLs for remote resources.

## Provider sample

The sample module demonstrates a minimal provider contract. It is not a runtime, installer, sandbox, or compatibility layer for CloudStream, Stremio, or other plugin formats.

## Before enabling third-party providers in the Android app

The app must implement, at minimum:

1. Catalog fetching and schema/version validation.
2. Signed or otherwise verified provider artifacts and integrity checks.
3. Explicit permission declarations and user consent.
4. A restricted execution model or isolated process; do not execute arbitrary downloaded code in the app process.
5. API compatibility checks, error handling, and provider disable/uninstall controls.

Do not add untrusted provider binaries or claim a provider is safe solely because it appears in this catalog.

## Raw catalog URLs

- https://raw.githubusercontent.com/monnaf42mm/MCStream-Extensions/main/extensions.json
- https://raw.githubusercontent.com/monnaf42mm/MCStream-Extensions/main/repository.json

## Development

The sample uses Kotlin/JVM and Java 17. Open the project with a compatible Gradle installation or run the included GitHub Actions workflow.
