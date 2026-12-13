# Module status

Status meanings:
- **Implemented** — source is present.
- **Build verified** — compiled successfully in GitHub Actions for the recorded commit.
- **In-game tested** — behavior checked in a running Minecraft client.

## Implemented — pending in-game testing

| Module | Category | Description |
|---|---|---|
| Coordinates | HUD | Player XYZ coordinates with decimal toggle |
| ChunkInfo | HUD | Chunk and local block coordinates |
| ArrayList | HUD | Enabled module list |
| ArmorHUD | HUD | Equipped armor durability percentages |
| FPS | HUD | Frame rate |
| Notifications | HUD | Module toggle notifications |
| BlockInfo | HUD | Targeted block name and coordinates |\n| InventoryHUD | HUD | Hotbar item names and counts |\n| PlayerRadar | Render | Nearby player names and distances |
| CaveInspect | World | Nearby underground cave-air positions |
| SpawnerFinder | World | Nearby spawner locations |
| StorageFinder | World | Nearby chests, barrels, and shulker boxes |

The project build passed in GitHub Actions at commit `ab68042` before the latest information-module additions. The latest changes require a fresh CI run before they can be marked build-verified.

## Next priorities
- Render: PlayerESP, MobESP, BlockESP, Tracers, Fullbright, CaveFinder, ChunkFinder, Nametags.
- Player: FastUse, ElytraSwap, InventoryTotem.
- World: RegionMap, DebugHoleESP, SusChunkFinder.
- HUD: InventoryHUD.
- Core: keybind editor, named config profiles, friends list.

## Excluded
- Additional movement and novelty modules.
- Automated attack / weapon-use modules.
