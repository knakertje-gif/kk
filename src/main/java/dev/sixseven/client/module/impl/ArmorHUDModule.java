package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class ArmorHUDModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of the armor readout.", 30, 0, 180, 1));

    public ArmorHUDModule() {
        super("ArmorHUD", "Shows remaining durability for equipped armor.", Category.HUD);
    }
}
