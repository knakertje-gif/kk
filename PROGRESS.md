# Development progress

## 2026-12-13 — Bootstrap
- Confirmed the connected repository is empty and writable.
- Added initial Fabric client project structure.
- Added module base class, category enum, manager, tick dispatch, AutoSprint and AutoJump.
- Added explicit module status tracking.
- No build or in-game verification has been performed yet.

## Next
1. Pin and verify the exact Minecraft 26.4 / Fabric Loom / mappings / loader / API toolchain.
2. Add typed settings and JSON config persistence.
3. Build the ClickGUI and keybind handling.
4. Implement modules in coherent batches; test each batch before marking it verified.


## Scope adjustment
- Movement and novelty/low-value modules are not active priorities.
- Keep the two existing movement modules in the bootstrap for now; do not expand that category.
- Prioritize useful combat, render/information, player, world, essential HUD, and core-client systems.


## HUD foundation
- Added Coordinates and ArrayList HUD modules.
- Added a Fabric HUD overlay registration using the 26.4 extraction API.
- Removed the placeholder movement modules from registration and source.
- Added a basic ClickGUI opened with O; GUI is still being refined.


## ClickGUI and settings
- Added O key mapping to open the GUI.
- Added category tabs, module toggles, settings controls, and a manual Save config button.
- Coordinates has decimal precision and vertical offset settings.
- ArrayList has a configurable maximum entry count.
- Added en_us key mapping translations.
- Build verification is still pending; the GitHub Actions workflow has not reported a run yet.


## Additional HUD modules
- Added ArmorHUD with configurable vertical offset and per-piece durability percentage.
- Added CustomCrosshair with size, gap, and thickness settings.
- Extended the ClickGUI settings editor to change boolean and numeric settings.
- No compile or in-game verification claim yet.


## FPS and notifications
- Added an FPS HUD module.
- Added a lightweight notification queue and module-toggle notifications.
- Added HUD rendering for notifications when enabled.


## Cave inspection
- Added CaveInspect: periodically scans nearby loaded chunks for underground cave-air positions.
- Displays the nearest found positions and approximate distances in the HUD.
- Scan radius and result count are configurable in ClickGUI.
- Scan is bounded to a configurable 4–16 block radius and runs once per second while enabled.


## Spawner finding
- Added SpawnerFinder for nearby mob spawners in already-loaded chunks.
- Results are sorted by distance and displayed with coordinates.
- Scan radius and result count are configurable; scan interval is two seconds.


## Chunk information
- Added ChunkInfo HUD showing chunk coordinates and local block coordinates.
- Added a configurable vertical position.
