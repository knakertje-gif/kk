package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class ArrayListModule extends Module {
    public final NumberSetting maxEntries = addSetting(
            new NumberSetting("Max entries", "Maximum visible enabled modules.", 8, 1, 30, 1));

    public ArrayListModule() {
        super("ArrayList", "Displays enabled client modules on the HUD.", Category.HUD);
    }
}
