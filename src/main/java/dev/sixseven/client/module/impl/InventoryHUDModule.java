package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class InventoryHUDModule extends Module {
    public final NumberSetting maxSlots = addSetting(
            new NumberSetting("Slots", "Number of hotbar slots to show.", 9, 1, 9, 1));
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position above the hotbar.", 38, 0, 120, 1));

    public InventoryHUDModule() {
        super("InventoryHUD", "Shows item names and counts in your hotbar.", Category.HUD);
    }
}
