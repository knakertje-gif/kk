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

    public PlayerRadarModule() {
        super("PlayerRadar", "Lists nearby players and their distance.", Category.RENDER);
    }

    public List<String> visiblePlayers(Minecraft client) {
        if (client.player == null || client.level == null) return List.of();
        double maxDistance = radius.get();
        int limit = maxPlayers.get().intValue();
        return client.level.players().stream()
                .filter(player -> !player.getUUID().equals(client.player.getUUID()))
                .map(player -> new PlayerDistance(player.getName().getString(),
                        client.player.distanceTo(player)))
                .filter(entry -> entry.distance() <= maxDistance)
                .sorted(Comparator.comparingDouble(PlayerDistance::distance))
                .limit(limit)
                .map(entry -> entry.name() + "  " + Math.round(entry.distance()) + "m")
                .toList();
    }

    private record PlayerDistance(String name, float distance) {}
}
