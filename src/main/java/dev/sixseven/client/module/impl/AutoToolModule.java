package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;

public final class AutoToolModule extends Module {
    private int originalSlot = -1;

    public AutoToolModule() {
        super("AutoTool", "Selects the strongest hotbar tool for the targeted block.", Category.PLAYER);
    }

    @Override
    protected void onEnable(Minecraft client) {
        if (client.player != null) originalSlot = client.player.getInventory().getSelectedSlot();
    }

    @Override
    protected void onTick(Minecraft client) {
        if (client.player == null || client.level == null
                || !(client.hitResult instanceof BlockHitResult hit)) return;

        var state = client.level.getBlockState(hit.getBlockPos());
        float bestSpeed = 1.0F;
        int bestSlot = client.player.getInventory().getSelectedSlot();

        for (int slot = 0; slot < 9; slot++) {
            var stack = client.player.getInventory().getItem(slot);
            float speed = stack.getDestroySpeed(state);
            if (speed > bestSpeed) {
                bestSpeed = speed;
                bestSlot = slot;
            }
        }

        client.player.getInventory().setSelectedSlot(bestSlot);
    }

    @Override
    protected void onDisable(Minecraft client) {
        if (client.player != null && originalSlot >= 0 && originalSlot < 9) {
            client.player.getInventory().setSelectedSlot(originalSlot);
        }
        originalSlot = -1;
    }
}
