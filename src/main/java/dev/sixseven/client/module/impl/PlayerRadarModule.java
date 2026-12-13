package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;

import java.util.Comparator;
import java.util.List;

public final class PlayerRadarModule extends Module {
    public final NumberSetting radius = addSetting(
            new NumberSetting("Radius", "Maximum distance for listed players.", 128, 16, 512, 16));
    public final NumberSetting maxPlayers = addSetting(
            new NumberSetting("Max players", "Maximum number of players shown.", 8, 1, 20, 1));

    private List<String> cachedPlayers = List.of();
    private int ticksUntilRefresh;

    public PlayerRadarModule() {
        super("PlayerRadar", "Lists nearby loaded players and their distance.", Category.RENDER);
    }

    @Override
    protected void onTick(Minecraft client) {
        if (--ticksUntilRefresh > 0) return;
        ticksUntilRefresh = 10;
        if (client.player == null || client.level == null) {
            cachedPlayers = List.of();
            return;
        }

        double maxDistance = radius.get();
        cachedPlayers = client.level.players().stream()
                .filter(player -> !player.getUUID().equals(client.player.getUUID()))
                .map(player -> new PlayerDistance(player.getName().getString(),
                        client.player.distanceTo(player)))
                .filter(entry -> entry.distance() <= maxDistance)
                .sorted(Comparator.comparingDouble(PlayerDistance::distance))
                .limit(maxPlayers.get().intValue())
                .map(entry -> entry.name() + "  " + Math.round(entry.distance()) + "m")
                .toList();
    }

    public List<String> visiblePlayers() {
        return cachedPlayers;
    }

    @Override
    protected void onDisable(Minecraft client) {
        cachedPlayers = List.of();
    }

    private record PlayerDistance(String name, float distance) {}
}
