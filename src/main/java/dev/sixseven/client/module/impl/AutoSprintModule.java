package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.MinecraftClient;

public final class AutoSprintModule extends Module {
    public AutoSprintModule() {
        super("AutoSprint", "Automatically sprint while moving forward.", Category.MOVEMENT);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player == null || client.currentScreen != null) return;
        boolean movingForward = client.player.input.hasForwardMovement();
        client.player.setSprinting(movingForward && !client.player.isSneaking());
    }
}
