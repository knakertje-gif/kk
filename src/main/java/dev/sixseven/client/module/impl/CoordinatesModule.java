package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.BooleanSetting;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;

public final class CoordinatesModule extends Module {
    public final BooleanSetting decimals = addSetting(
            new BooleanSetting("Decimals", "Show fractional coordinates.", true));
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical HUD position.", 5, 0, 100, 1));

    public CoordinatesModule() {
        super("Coordinates", "Displays your current position on the HUD.", Category.HUD);
    }

    public String hudText() {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return "";
        if (decimals.get()) {
            return String.format("XYZ %.1f / %.1f / %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
        }
        return String.format("XYZ %d / %d / %d",
                client.player.blockPosition().getX(),
                client.player.blockPosition().getY(),
                client.player.blockPosition().getZ());
    }
}
