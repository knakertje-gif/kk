package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class CustomCrosshairModule extends Module {
    public final NumberSetting size = addSetting(
            new NumberSetting("Size", "Crosshair arm length.", 4, 1, 12, 1));
    public final NumberSetting gap = addSetting(
            new NumberSetting("Gap", "Space around the center.", 3, 0, 10, 1));
    public final NumberSetting thickness = addSetting(
            new NumberSetting("Thickness", "Crosshair line thickness.", 1, 1, 4, 1));

    public CustomCrosshairModule() {
        super("CustomCrosshair", "Draws a compact configurable crosshair.", Category.HUD);
    }
}
