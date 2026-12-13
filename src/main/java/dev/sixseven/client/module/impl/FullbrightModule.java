package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.Minecraft;

public final class FullbrightModule extends Module {
    private double previousGamma = 1.0;

    public FullbrightModule() {
        super("Fullbright", "Raises the client gamma while enabled.", Category.RENDER);
    }

    @Override
    protected void onEnable(Minecraft client) {
        if (client.options == null) return;
        previousGamma = client.options.gamma().get();
        client.options.gamma().set(16.0);
    }

    @Override
    protected void onTick(Minecraft client) {
        if (client.options != null && client.options.gamma().get() < 15.9) {
            client.options.gamma().set(16.0);
        }
    }

    @Override
    protected void onDisable(Minecraft client) {
        if (client.options != null) {
            client.options.gamma().set(previousGamma);
        }
    }
}
