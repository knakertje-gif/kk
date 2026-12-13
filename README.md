# SixSeven Rebuilt

An independent Fabric client project targeting Minecraft 26.4.

> Development status: early functional foundation. The GUI, typed settings, JSON configuration, HUD overlays, and CaveInspect are implemented in source. The project has **not yet been build-verified or tested in-game**.

## Scope
- Useful render, information, world-inspection, and HUD utilities.
- Modular client architecture with explicit lifecycle and typed settings.
- Clean ClickGUI, module toggles, settings editor, and configuration persistence.
- Features are tracked honestly in [MODULE_STATUS.md](MODULE_STATUS.md).

Automated attack and weapon-use features, additional movement modules, and novelty toggles are outside the current scope.

## Toolchain
- Minecraft 26.4
- Java 25
- Fabric Loader 0.20.1
- Fabric API 0.169.4+26.4
- Fabric Loom 1.19.7
- Gradle 9.8.0

## Build
Install JDK 25 and Gradle 9.8.0, then run:

```sh
gradle wrapper --gradle-version 9.8.0
./gradlew build
```

The repository contains the wrapper distribution properties. Generate the platform wrapper scripts and wrapper JAR locally with the command above.

## Controls
- **O** — open ClickGUI (rebindable in Minecraft Controls).
- Click a module to toggle it.
- Select a module to edit its settings.
- Use **Load** and **Save** to manage the default config.

## Current status
See [MODULE_STATUS.md](MODULE_STATUS.md) and [PROGRESS.md](PROGRESS.md).
