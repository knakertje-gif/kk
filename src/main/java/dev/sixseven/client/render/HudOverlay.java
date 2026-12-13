package dev.sixseven.client.render;

import dev.sixseven.client.SixSevenClient;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.module.impl.ArrayListModule;
import dev.sixseven.client.module.impl.ArmorHUDModule;
import dev.sixseven.client.module.impl.CoordinatesModule;
import dev.sixseven.client.module.impl.ChunkInfoModule;
import dev.sixseven.client.module.impl.DirectionHUDModule;
import dev.sixseven.client.module.impl.CaveInspectModule;
import dev.sixseven.client.module.impl.FPSModule;
import dev.sixseven.client.module.impl.InventoryHUDModule;
import dev.sixseven.client.module.impl.LightLevelModule;
import dev.sixseven.client.module.impl.NotificationsModule;
import dev.sixseven.client.module.impl.PotionHUDModule;
import dev.sixseven.client.module.impl.PlayerRadarModule;
import dev.sixseven.client.module.impl.MobRadarModule;
import dev.sixseven.client.module.impl.SpawnerFinderModule;
import dev.sixseven.client.module.impl.StorageFinderModule;
import dev.sixseven.client.module.impl.BlockInfoModule;
import dev.sixseven.client.module.impl.WorldTimeModule;
import dev.sixseven.client.module.impl.HeldItemModule;
import dev.sixseven.client.notification.NotificationManager;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.resources.Identifier;

import java.util.Comparator;
import java.util.List;

public final class HudOverlay {
    private HudOverlay() {}

    public static void register() {
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(SixSevenClient.MOD_ID, "client_hud"),
                graphics -> {
                    Minecraft client = Minecraft.getInstance();
                    if (client.player == null || client.gui.hud.isHidden()) return;

                    int[] radarY = {5};

                    SixSevenClient.MODULES.find("PlayerRadar")
                            .filter(PlayerRadarModule.class::isInstance)
                            .map(PlayerRadarModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = radarY[0];
                                for (String line : module.visiblePlayers()) {
                                    int x = graphics.guiWidth() - client.font.width(line) - 5;
                                    graphics.text(client.font, line, x, y, 0xFFFFA6C9, true);
                                    y += client.font.lineHeight + 2;
                                }
                                radarY[0] = y;
                            });

                    SixSevenClient.MODULES.find("MobRadar")
                            .filter(MobRadarModule.class::isInstance)
                            .map(MobRadarModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = radarY[0];
                                for (String line : module.visibleMobs()) {
                                    int x = graphics.guiWidth() - client.font.width(line) - 5;
                                    graphics.text(client.font, line, x, y, 0xFF9FE0A8, true);
                                    y += client.font.lineHeight + 2;
                                }
                                radarY[0] = y;
                            });

                    SixSevenClient.MODULES.find("Coordinates")
                            .filter(CoordinatesModule.class::isInstance)
                            .map(CoordinatesModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, module.hudText(),
                                    5, module.yOffset.get().intValue(), 0xFFFFFFFF, true));

                    SixSevenClient.MODULES.find("BlockInfo")
                            .filter(BlockInfoModule.class::isInstance)
                            .map(BlockInfoModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                String text = module.hudText();
                                if (!text.isEmpty()) graphics.text(client.font, text,
                                        5, graphics.guiHeight() - 52,
                                        0xFFFFFFFF, true);
                            });

                    SixSevenClient.MODULES.find("ChunkInfo")
                            .filter(ChunkInfoModule.class::isInstance)
                            .map(ChunkInfoModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, module.hudText(),
                                    5, module.yOffset.get().intValue(), 0xFFB8C0D4, true));

                    SixSevenClient.MODULES.find("DirectionHUD")
                            .filter(DirectionHUDModule.class::isInstance)
                            .map(DirectionHUDModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, module.direction(client),
                                    5, module.yOffset.get().intValue(), 0xFFE6D58A, true));

                    SixSevenClient.MODULES.find("LightLevel")
                            .filter(LightLevelModule.class::isInstance)
                            .map(LightLevelModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, module.hudText(client),
                                    5, module.yOffset.get().intValue(), 0xFFE6D58A, true));

                    SixSevenClient.MODULES.find("FPS")
                            .filter(FPSModule.class::isInstance)
                            .map(FPSModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, client.getFps() + " FPS",
                                    5, module.yOffset.get().intValue(), 0xFFFFFFFF, true));

                    SixSevenClient.MODULES.find("InventoryHUD")
                            .filter(InventoryHUDModule.class::isInstance)
                            .map(InventoryHUDModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int slots = module.maxSlots.get().intValue();
                                int y = graphics.guiHeight() - module.yOffset.get().intValue();
                                int x = Math.max(5, (graphics.guiWidth() - 360) / 2);
                                for (int i = 0; i < slots; i++) {
                                    ItemStack stack = client.player.getInventory().getItem(i);
                                    if (stack.isEmpty()) continue;
                                    String label = stack.getHoverName().getString()
                                            + (stack.getCount() > 1 ? " x" + stack.getCount() : "");
                                    graphics.text(client.font, label, x, y,
                                            0xFFE7EAF2, true);
                                    x += client.font.width(label) + 12;
                                }
                            });

                    SixSevenClient.MODULES.find("WorldTime")
                            .filter(WorldTimeModule.class::isInstance)
                            .map(WorldTimeModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                String text = module.hudText(client);
                                if (!text.isEmpty()) graphics.text(client.font, text,
                                        5, module.yOffset.get().intValue(), 0xFFE6D58A, true);
                            });

                    SixSevenClient.MODULES.find("HeldItem")
                            .filter(HeldItemModule.class::isInstance)
                            .map(HeldItemModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                String text = module.hudText(client);
                                if (!text.isEmpty()) graphics.text(client.font, text,
                                        5, graphics.guiHeight() - module.yOffset.get().intValue(),
                                        0xFFFFFFFF, true);
                            });

                    SixSevenClient.MODULES.find("PotionHUD")
                            .filter(PotionHUDModule.class::isInstance)
                            .map(PotionHUDModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = module.yOffset.get().intValue();
                                for (String line : module.effectLines(client)) {
                                    graphics.text(client.font, line, 5, y, 0xFFB8A7FF, true);
                                    y += client.font.lineHeight + 2;
                                }
                            });

                    SixSevenClient.MODULES.find("ArmorHUD")
                            .filter(ArmorHUDModule.class::isInstance)
                            .map(ArmorHUDModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = module.yOffset.get().intValue();
                                int index = 0;
                                for (ItemStack stack : List.of(
                                        client.player.getItemBySlot(EquipmentSlot.HEAD),
                                        client.player.getItemBySlot(EquipmentSlot.CHEST),
                                        client.player.getItemBySlot(EquipmentSlot.LEGS),
                                        client.player.getItemBySlot(EquipmentSlot.FEET))) {
                                    if (!stack.isEmpty()) {
                                        int max = stack.getMaxDamage();
                                        int remaining = max <= 0 ? 100 :
                                                Math.max(0, 100 - (stack.getDamageValue() * 100 / max));
                                        graphics.text(client.font, "Armor " + (++index) + ": " + remaining + "%",
                                                5, y, remaining <= 20 ? 0xFFFF7777 : 0xFFFFFFFF, true);
                                        y += client.font.lineHeight + 2;
                                    }
                                }
                            });

                    int[] worldInfoY = {graphics.guiHeight() - 12};

                    SixSevenClient.MODULES.find("CaveInspect")
                            .filter(CaveInspectModule.class::isInstance)
                            .map(CaveInspectModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = worldInfoY[0];
                                for (var pos : module.results()) {
                                    double distance = Math.sqrt(pos.distSqr(client.player.blockPosition()));
                                    String line = String.format("Cave %.0f m  %d %d %d",
                                            distance, pos.getX(), pos.getY(), pos.getZ());
                                    y -= client.font.lineHeight + 2;
                                    graphics.text(client.font, line, 5, y, 0xFF8FE3B0, true);
                                }
                                worldInfoY[0] = y;
                            });

                    SixSevenClient.MODULES.find("StorageFinder")
                            .filter(StorageFinderModule.class::isInstance)
                            .map(StorageFinderModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = worldInfoY[0];
                                for (var pos : module.results()) {
                                    double distance = Math.sqrt(pos.distSqr(client.player.blockPosition()));
                                    String line = String.format("Storage %.0f m  %d %d %d",
                                            distance, pos.getX(), pos.getY(), pos.getZ());
                                    y -= client.font.lineHeight + 2;
                                    graphics.text(client.font, line, 5, y, 0xFF91C9FF, true);
                                }
                                worldInfoY[0] = y;
                            });

                    SixSevenClient.MODULES.find("SpawnerFinder")
                            .filter(SpawnerFinderModule.class::isInstance)
                            .map(SpawnerFinderModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> {
                                int y = worldInfoY[0];
                                for (var pos : module.results()) {
                                    double distance = Math.sqrt(pos.distSqr(client.player.blockPosition()));
                                    String line = String.format("Spawner %.0f m  %d %d %d",
                                            distance, pos.getX(), pos.getY(), pos.getZ());
                                    y -= client.font.lineHeight + 2;
                                    graphics.text(client.font, line, 5, y, 0xFFFFC46B, true);
                                }
                                worldInfoY[0] = y;
                            });

                    ArrayListModule arrayList = SixSevenClient.MODULES.find("ArrayList")
                            .filter(ArrayListModule.class::isInstance)
                            .map(ArrayListModule.class::cast)
                            .orElse(null);
                    if (arrayList != null && arrayList.isEnabled()) {
                        List<Module> enabled = SixSevenClient.MODULES.all().stream()
                                .filter(Module::isEnabled)
                                .sorted(Comparator.comparingInt((Module module) ->
                                        client.font.width(module.name())).reversed())
                                .limit(arrayList.maxEntries.get().longValue())
                                .toList();

                        int y = radarY[0];
                        for (Module module : enabled) {
                            String label = module.name();
                            int x = graphics.guiWidth() - client.font.width(label) - 5;
                            graphics.text(client.font, label, x, y, 0xFFB99BFF, true);
                            y += client.font.lineHeight + 2;
                        }
                    }

                    boolean notificationsEnabled = SixSevenClient.MODULES.find("Notifications")
                            .filter(NotificationsModule.class::isInstance)
                            .map(Module::isEnabled).orElse(false);
                    if (notificationsEnabled) {
                        int y = graphics.guiHeight() - 12;
                        List<NotificationManager.Entry> notifications = NotificationManager.active();
                        for (int i = notifications.size() - 1; i >= 0; i--) {
                            String message = notifications.get(i).message();
                            y -= client.font.lineHeight + 4;
                            int x = graphics.guiWidth() - client.font.width(message) - 8;
                            graphics.fill(x - 4, y - 2, graphics.guiWidth() - 4,
                                    y + client.font.lineHeight + 2, 0xB0101420);
                            graphics.text(client.font, message, x, y, 0xFFFFFFFF, true);
                        }
                    }
                }
        );
    }
}
