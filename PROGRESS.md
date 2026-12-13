# Development progress

## 2026-12-13

### Project foundation
- Created the Fabric client project and pinned its target toolchain.
- Added module lifecycle, category registry, tick dispatch, typed settings, JSON config persistence, ClickGUI and key mapping.
- Added HUD overlay and manual/automatic config save/load.

### Implemented modules
- Coordinates, ChunkInfo, ArrayList, ArmorHUD, FPS and Notifications.
- BlockInfo for the block under the crosshair.
- CaveInspect, SpawnerFinder and StorageFinder for nearby world information.

### Verification
- GitHub Actions build succeeded at commit `ab68042`.
- StorageFinder and BlockInfo were added after that passing build and need a new CI run.
- No in-game testing has been performed yet.

### Scope
- Prioritize useful render, information, player, world and HUD tools.
- Do not add more movement or novelty modules.
- Keep module status honest: source implementation is not the same as build or in-game verification.


### Inventory HUD
- Added InventoryHUD with configurable hotbar slot count and vertical offset.
- Displays non-empty hotbar slots with item names and stack counts.
- Added it to the module registry and HUD renderer.


### Player radar
- Added PlayerRadar to list other currently loaded players by distance.
- Added configurable maximum distance and result count.
- Uses the client-side player list; it does not request or fetch remote server data.


### Fullbright
- Added a gamma-based Fullbright module.
- Captures the previous gamma on enable and restores it on disable.
- Gamma override is maintained while the module remains enabled.


### Direction HUD
- Added a cardinal direction readout based on the player's yaw.
- Added configurable vertical positioning.


### Light level HUD
- Added LightLevel to show block and sky light at the player's current block position.
- Added configurable vertical positioning.


### Mob radar
- Added MobRadar to list nearby loaded mobs and their distances.
- Added configurable search radius and maximum result count.


### AutoTool
- Added AutoTool to select the strongest available hotbar tool for the block under the crosshair.
- Saves the original selected slot when enabled and restores it when disabled.


### Radar performance
- PlayerRadar and MobRadar now refresh their cached results every 10 client ticks rather than querying entity lists every rendered frame.
- Cached results are cleared when the module is disabled.


### Configuration reliability
- Config saves now write to a temporary file and replace the active JSON file atomically where supported.
- Malformed JSON is reported as an IOException instead of escaping as an unchecked parse failure.
- Invalid enabled values are ignored rather than crashing config loading.


### Build verification
- GitHub Actions run #122 passed at commit `5e36417`.
- The passing build includes the current source for all 17 registered modules, the ClickGUI and configuration updates.
- No in-game testing has been performed; runtime behavior still needs a client-side test.


### Potion HUD
- Added PotionHUD with active effect names, amplifier levels and remaining durations.
- Added configurable maximum effect count and vertical position.


### Latest build verification
- GitHub Actions run #134 completed successfully at commit `9ecb0f1`.
- The build includes all 18 currently registered modules, including PotionHUD.
- This confirms compilation only; in-game behavior has not yet been tested.


### Additional HUD utilities
- Added WorldTime to display the in-game clock and world day.
- Added HeldItem to display the selected hotbar item, stack count and remaining durability.
- Registered both modules and connected them to the HUD overlay.
- A later review found the CI shell pipeline could mask Gradle failures. Corrected the workflow to use `pipefail` and changed the Gradle repository mode for Fabric Loom; true build verification is pending.


### Corrected build verification
- Corrected the Gradle workflow so `pipefail` preserves the Gradle process exit code.
- Updated Fabric Loom setup for the non-obfuscated Minecraft 26.4 toolchain and fixed the reported 26.4 API mismatches.
- GitHub Actions run #167 passed at commit `ccae30b` using Java 25 / Gradle 9.8.0.
- The workflow successfully uploaded the production JAR and sources JAR.
- In-game testing remains outstanding.
