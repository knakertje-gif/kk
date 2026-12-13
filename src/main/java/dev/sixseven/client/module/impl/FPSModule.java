package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class FPSModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of the FPS counter.", 18, 0, 120, 1));

    public FPSModule() {
        super("FPS", "Displays the current frame rate.", Category.HUD);
    }
}
