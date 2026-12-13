package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;

public final class BlockInfoModule extends Module {
    public BlockInfoModule() {
        super("BlockInfo", "Shows the name and coordinates of the block you're looking at.", Category.HUD);
    }

    public String hudText() {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || !(client.hitResult instanceof BlockHitResult hit)) return "";
        var state = client.level.getBlockState(hit.getBlockPos());
        String name = state.getBlock().getName().getString();
        var pos = hit.getBlockPos();
        return name + "  " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
    }
}
