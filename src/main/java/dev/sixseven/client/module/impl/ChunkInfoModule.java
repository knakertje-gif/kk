package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

public final class ChunkInfoModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of chunk information.", 44, 0, 160, 1));

    public ChunkInfoModule() {
        super("ChunkInfo", "Displays chunk and local block coordinates.", Category.HUD);
    }

    public String hudText() {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return "";
        BlockPos pos = client.player.blockPosition();
        int chunkX = pos.getX() >> 4;
        int chunkZ = pos.getZ() >> 4;
        int localX = pos.getX() & 15;
        int localZ = pos.getZ() & 15;
        return String.format("Chunk %d, %d  |  Local %d, %d", chunkX, chunkZ, localX, localZ);
    }
}
