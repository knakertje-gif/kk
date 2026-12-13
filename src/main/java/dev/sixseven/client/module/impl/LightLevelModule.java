package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LightLayer;

public final class LightLevelModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of the light readout.", 72, 0, 180, 1));

    public LightLevelModule() {
        super("LightLevel", "Displays block and sky light at your position.", Category.HUD);
    }

    public String hudText(Minecraft client) {
        if (client.player == null || client.level == null) return "";
        var pos = client.player.blockPosition();
        int block = client.level.getBrightness(LightLayer.BLOCK, pos);
        int sky = client.level.getBrightness(LightLayer.SKY, pos);
        return "Light  Block " + block + "  Sky " + sky;
    }
}
