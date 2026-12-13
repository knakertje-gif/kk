package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.BooleanSetting;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;

public final class WorldTimeModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical HUD position.", 5, 0, 300, 1));
    public final BooleanSetting showDay = addSetting(
            new BooleanSetting("Show day", "Include the estimated world day.", true));

    public WorldTimeModule() {
        super("WorldTime", "Displays an elapsed-world-time clock and day estimate.", Category.HUD);
    }

    public String hudText(Minecraft client) {
        if (client.level == null) return "";
        long ticks = Math.floorMod(client.level.getGameTime(), 24000L);
        int hours = (int) ((ticks / 1000L + 6L) % 24L);
        int minutes = (int) ((ticks % 1000L) * 60L / 1000L);
        String time = String.format("World %02d:%02d", hours, minutes);
        if (!showDay.get()) return time;
        long day = Math.max(1L, Math.floorDiv(client.level.getGameTime(), 24000L) + 1L);
        return time + "  Day " + day;
    }
}
