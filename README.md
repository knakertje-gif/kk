# SixSeven Rebuilt

An independent Fabric client project targeting Minecraft 26.4.

> Development status: bootstrap only. Nothing is marked build-verified until it has actually been compiled and tested against the target toolchain.

## Goals
- Modular client architecture with explicit lifecycle and typed settings.
- Clean, searchable ClickGUI and reliable configuration persistence.
- Features implemented as real behavior, not placeholder toggles.
- Per-feature status tracking and reproducible build checks.

## Build
Requires the JDK version required by the selected Minecraft/Fabric toolchain and Gradle wrapper (to be added once the exact toolchain is pinned).

```sh
gradle build
```

## Current status
See [MODULE_STATUS.md](MODULE_STATUS.md) and [PROGRESS.md](PROGRESS.md).
