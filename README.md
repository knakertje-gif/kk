# SixSeven Rebuilt

An independent Fabric client project targeting Minecraft 26.4.

## Current state
The project currently registers 20 useful modules across HUD, render, player and world-information categories, alongside the modular client framework, ClickGUI, typed settings and JSON configuration. The complete current 20-module source passed GitHub Actions run #167 on Java 25 / Gradle 9.8.0. The workflow publishes the runnable Fabric JAR and sources JAR as separate artifacts. In-game testing is still pending.

## Implemented features
- ClickGUI with separate module selection and enable/disable controls.
- Boolean and numeric setting editor.
- Automatic config load/save plus manual Load and Save buttons.
- HUD: Coordinates, ChunkInfo, DirectionHUD, LightLevel, ArrayList, ArmorHUD, FPS, Notifications, BlockInfo, InventoryHUD, PotionHUD, WorldTime, HeldItem.
- Render information: PlayerRadar, MobRadar and Fullbright.
- Player utility: AutoTool.
- World tools: CaveInspect, SpawnerFinder, StorageFinder.

See [MODULE_STATUS.md](MODULE_STATUS.md) for per-module verification status and [PROGRESS.md](PROGRESS.md) for the development log.

## Scope
Prioritize useful render, information, player, world and HUD tools. Additional movement and novelty modules are not required. Automated attack and weapon-use modules are not part of this project.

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

The repository includes the Gradle wrapper distribution properties; generate the platform wrapper scripts and wrapper JAR locally if needed. Successful GitHub Actions builds publish the runnable mod as `sixseven-fabric-client` and the separate source archive as `sixseven-fabric-client-sources` (both retained for 14 days). Only install the runnable `sixseven-rebuilt-0.1.0.jar`; do not install the `-sources.jar`.

## Install
1. Install Fabric Loader for Minecraft 26.4.
2. Put `sixseven-rebuilt-0.1.0.jar` in your Minecraft `mods` folder.
3. Launch the Fabric 26.4 profile. This is a client-only mod.

## Controls
- **O** — open ClickGUI (rebindable in Minecraft Controls).
- Click a module name to select it and show its settings.
- Use the adjacent **ON/OFF** button to toggle it.
- Use **Load** and **Save** to manage the default config.
