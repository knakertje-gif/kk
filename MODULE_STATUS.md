# Module status

Status meanings:
- **Implemented** — source is present.
- **Build verified** — compiled successfully in GitHub Actions for the recorded commit.
- **In-game tested** — behavior checked in a running Minecraft client.

## Build verified — in-game testing pending

All 20 modules below passed the corrected GitHub Actions build (run #167, Java 25 / Gradle 9.8.0).

| Module | Category | Description |
|---|---|---|
| Coordinates | HUD | Player XYZ coordinates with decimal toggle |
| ChunkInfo | HUD | Chunk and local block coordinates |
| DirectionHUD | HUD | Cardinal direction |
| LightLevel | HUD | Block and sky light levels |
| ArrayList | HUD | Enabled module list |
| ArmorHUD | HUD | Equipped armor durability percentages |
| FPS | HUD | Frame rate |
| Notifications | HUD | Module toggle notifications |
| BlockInfo | HUD | Targeted block name and coordinates |
| InventoryHUD | HUD | Hotbar item names and counts |
| PotionHUD | HUD | Active effect names and timers |
| WorldTime | HUD | Elapsed world-tick clock and estimated day count |
| HeldItem | HUD | Selected hotbar item, stack count and durability |
| PlayerRadar | Render | Nearby player names and distances |
| MobRadar | Render | Nearby mob names and distances |
| Fullbright | Render | Temporarily raises client gamma |
| AutoTool | Player | Selects the best hotbar tool for the targeted block |
| CaveInspect | World | Nearby underground cave-air positions |
| SpawnerFinder | World | Nearby spawner locations |
| StorageFinder | World | Nearby chests, barrels, and shulker boxes |

**Verification:** GitHub Actions run #167 completed successfully at commit `ccae30b`. The compiled JAR and sources JAR were uploaded as workflow artifacts. No in-game testing has been performed.

## Next priorities
- Render: PlayerESP, MobESP, BlockESP, Tracers, CaveFinder, ChunkFinder, Nametags.
- Player: FastUse, ElytraSwap, InventoryTotem.
- World: RegionMap, DebugHoleESP, SusChunkFinder.
- Core: keybind editor, named config profiles, friends list.

## Excluded
- Additional movement and novelty modules.
- Automated attack / weapon-use modules.
