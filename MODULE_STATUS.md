# Module status

Status meanings:
- **Implemented** — source is present.
- **Build verified** — compiled successfully in GitHub Actions for the recorded commit.
- **In-game tested** — behavior checked in a running Minecraft client.

## Implemented — pending fresh build / in-game testing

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
| PlayerRadar | Render | Nearby player names and distances |
| MobRadar | Render | Nearby mob names and distances |
| AutoTool | Player | Selects the best hotbar tool for the targeted block |
| MobRadar | Render | Nearby mob names and distances |\n| Fullbright | Render | Temporarily raises client gamma |
| CaveInspect | World | Nearby underground cave-air positions |
| SpawnerFinder | World | Nearby spawner locations |
| StorageFinder | World | Nearby chests, barrels, and shulker boxes |

The baseline build passed in GitHub Actions at commit `ab68042`. The later additions and GUI changes have not yet been included in a confirmed passing build. No in-game testing has been performed.

## Next priorities
- Render: PlayerESP, MobESP, BlockESP, Tracers, CaveFinder, ChunkFinder, Nametags.
- Player: FastUse, ElytraSwap, InventoryTotem.
- World: RegionMap, DebugHoleESP, SusChunkFinder.
- Core: keybind editor, named config profiles, friends list.

## Excluded
- Additional movement and novelty modules.
- Automated attack / weapon-use modules.
