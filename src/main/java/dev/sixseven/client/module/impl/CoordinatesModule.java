package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import net.minecraft.client.Minecraft;

public final class CoordinatesModule extends Module {
    public CoordinatesModule() {
        super("Coordinates", "Displays your current position on the HUD.", Category.HUD);
    }

    public String hudText() {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return "";
        return String.format("XYZ %.1f / %.1f / %.1f",
                client.player.getX(), client.player.getY(), client.player.getZ());
    }
}
