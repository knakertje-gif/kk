# SixSeven Rebuilt

An independent Fabric client project targeting Minecraft 26.4.

> Development status: bootstrap only. Nothing is marked build-verified until it has actually been compiled and tested against the target toolchain.

## Goals
- Modular client architecture with explicit lifecycle and typed settings.
- Clean, searchable ClickGUI and reliable configuration persistence.
- Features implemented as real behavior, not placeholder toggles.
- Per-feature status tracking and reproducible build checks.

## Build
Requires Java 25 and Gradle 9.8.0. Minecraft 26.4 is unobfuscated, so this project uses the non-remapping Loom plugin and does not declare Yarn mappings.

```sh
gradle wrapper
gradle build
```

The repository currently includes the pinned wrapper distribution properties; generate the wrapper scripts and JAR locally with `gradle wrapper` before using `./gradlew build`.

## Current status
See [MODULE_STATUS.md](MODULE_STATUS.md) and [PROGRESS.md](PROGRESS.md).
