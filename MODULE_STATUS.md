# Module status

Status meanings:
- **Not started** — listed, no implementation.
- **In progress** — implementation underway.
- **Implemented** — code exists; not yet build-verified.
- **Build verified** — compiled successfully against the pinned target toolchain.
- **In-game tested** — behavior checked in a running Minecraft client.

## Existing implementations (not build-verified)

| Module | Category | Status |
|---|---|---|
| AutoSprint | Movement | Implemented |
| AutoJump | Movement | Implemented |

The existing movement modules are retained in the bootstrap, but movement is no longer an active development priority. No additional movement modules are planned unless requested.

## Planned feature priorities

### Combat
KillAura, AimAssist, AutoCrystal, AutoTotem, Triggerbot, Velocity, Reach, Hitbox, MaceSwap, ShieldBreaker.

### Render / information
PlayerESP, MobESP, BlockESP, StorageESP, Tracers, Chams, Fullbright, CaveFinder, ChunkFinder, Nametags.

### Player utilities
AutoTool, FastUse, ElytraSwap, InventoryTotem, AutoTpa.

### World tools
RegionMap, SpawnerProtect, SpawnerNametags, DebugHoleESP, SusChunkFinder.

### Essential HUD
Coordinates, ArrayList, ArmorHUD, InventoryHUD, Notifications.

### Core client
ClickGUI, keybinds, typed settings, config save/load, friends list, profiles.

## Explicitly out of scope for now
Additional movement modules and low-value novelty modules. The feature list should stay focused; only add a module when it has a clear use case.
