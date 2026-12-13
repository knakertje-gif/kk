package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.MinecraftClient;

public final class AutoJumpModule extends Module {
    public AutoJumpModule() {
        super("AutoJump", "Jumps when grounded and moving.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null || client.currentScreen != null) return;
        if (client.player.isOnGround() && client.player.input.hasForwardMovement()) {
            client.player.jump();
        }
    }
}
