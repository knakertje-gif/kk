package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;

public final class DirectionHUDModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of the compass readout.", 58, 0, 180, 1));

    private static final String[] DIRECTIONS = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};

    public DirectionHUDModule() {
        super("DirectionHUD", "Shows the cardinal direction you're facing.", Category.HUD);
    }

    public String direction(Minecraft client) {
        if (client.player == null) return "";
        int index = Math.floorMod((int) Math.floor(client.player.getYRot() / 45.0 + 0.5), 8);
        return "Facing " + DIRECTIONS[index];
    }
}
