package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Mob;

import java.util.Comparator;
import java.util.List;

public final class MobRadarModule extends Module {
    public final NumberSetting radius = addSetting(
            new NumberSetting("Radius", "Maximum distance for listed mobs.", 48, 8, 128, 8));
    public final NumberSetting maxMobs = addSetting(
            new NumberSetting("Max mobs", "Maximum number of mobs shown.", 8, 1, 20, 1));

    private List<String> cachedMobs = List.of();
    private int ticksUntilRefresh;

    public MobRadarModule() {
        super("MobRadar", "Lists nearby loaded mobs and their distance.", Category.RENDER);
    }

    @Override
    protected void onTick(Minecraft client) {
        if (--ticksUntilRefresh > 0) return;
        ticksUntilRefresh = 10;
        if (client.player == null || client.level == null) {
            cachedMobs = List.of();
            return;
        }

        double maxDistance = radius.get();
        cachedMobs = client.level.getEntitiesOfClass(Mob.class,
                        client.player.getBoundingBox().inflate(maxDistance))
                .stream()
                .map(mob -> new MobDistance(mob.getName().getString(),
                        client.player.distanceTo(mob)))
                .filter(entry -> entry.distance() <= maxDistance)
                .sorted(Comparator.comparingDouble(MobDistance::distance))
                .limit(maxMobs.get().intValue())
                .map(entry -> entry.name() + "  " + Math.round(entry.distance()) + "m")
                .toList();
    }

    public List<String> visibleMobs() {
        return cachedMobs;
    }

    @Override
    protected void onDisable(Minecraft client) {
        cachedMobs = List.of();
    }

    private record MobDistance(String name, float distance) {}
}
