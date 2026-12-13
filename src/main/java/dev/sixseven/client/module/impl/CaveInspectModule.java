package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class CaveInspectModule extends Module {
    public final NumberSetting radius = addSetting(
            new NumberSetting("Radius", "Horizontal and vertical scan radius.", 8, 4, 16, 2));
    public final NumberSetting maxResults = addSetting(
            new NumberSetting("Max results", "Maximum cave-air positions displayed.", 5, 1, 10, 1));

    private List<BlockPos> results = List.of();
    private int ticksUntilScan;

    public CaveInspectModule() {
        super("CaveInspect", "Finds nearby underground cave-air positions.", Category.WORLD);
    }

    @Override
    protected void onTick(Minecraft client) {
        if (client.player == null || client.level == null) return;
        if (--ticksUntilScan > 0) return;
        ticksUntilScan = 20;
        scan(client);
    }

    private void scan(Minecraft client) {
        BlockPos center = client.player.blockPosition();
        int r = radius.get().intValue();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        List<BlockPos> found = new ArrayList<>();

        for (int x = -r; x <= r; x++) {
            for (int y = -r; y <= r; y++) {
                for (int z = -r; z <= r; z++) {
                    cursor.set(center.getX() + x, center.getY() + y, center.getZ() + z);
                    if (!client.level.hasChunkAt(cursor)) continue;
                    if (client.level.getBlockState(cursor).is(Blocks.CAVE_AIR)
                            && !client.level.canSeeSky(cursor)) {
                        found.add(cursor.immutable());
                    }
                }
            }
        }

        found.sort(Comparator.comparingDouble(center::distSqr));
        int limit = maxResults.get().intValue();
        results = List.copyOf(found.subList(0, Math.min(limit, found.size())));
    }

    public List<BlockPos> results() {
        return results;
    }
}
