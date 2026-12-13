package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ShulkerBoxBlock;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class StorageFinderModule extends Module {
    public final NumberSetting radius = addSetting(
            new NumberSetting("Radius", "Search radius in loaded chunks.", 12, 4, 24, 2));
    public final NumberSetting maxResults = addSetting(
            new NumberSetting("Max results", "Maximum containers shown.", 8, 1, 20, 1));

    private List<BlockPos> results = List.of();
    private int ticksUntilScan;

    public StorageFinderModule() {
        super("StorageFinder", "Lists nearby chests, barrels, and shulker boxes.", Category.WORLD);
    }

    @Override
    protected void onTick(Minecraft client) {
        if (client.player == null || client.level == null) return;
        if (--ticksUntilScan > 0) return;
        ticksUntilScan = 40;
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
                    var block = client.level.getBlockState(cursor).getBlock();
                    if (block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST
                            || block == Blocks.BARREL || block == Blocks.SHULKER_BOX
                            || block == Blocks.WHITE_SHULKER_BOX || block == Blocks.ORANGE_SHULKER_BOX
                            || block == Blocks.MAGENTA_SHULKER_BOX || block == Blocks.LIGHT_BLUE_SHULKER_BOX
                            || block == Blocks.YELLOW_SHULKER_BOX || block == Blocks.LIME_SHULKER_BOX
                            || block == Blocks.PINK_SHULKER_BOX || block == Blocks.GRAY_SHULKER_BOX
                            || block == Blocks.LIGHT_GRAY_SHULKER_BOX || block == Blocks.CYAN_SHULKER_BOX
                            || block == Blocks.PURPLE_SHULKER_BOX || block == Blocks.BLUE_SHULKER_BOX
                            || block == Blocks.BROWN_SHULKER_BOX || block == Blocks.GREEN_SHULKER_BOX
                            || block == Blocks.RED_SHULKER_BOX || block == Blocks.BLACK_SHULKER_BOX) {
                        found.add(cursor.immutable());
                    }
                }
            }
        }

        found.sort(Comparator.comparingLong(center::distSqr));
        int limit = maxResults.get().intValue();
        results = List.copyOf(found.subList(0, Math.min(limit, found.size())));
    }

    public List<BlockPos> results() {
        return results;
    }
}
