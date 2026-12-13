package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

public final class HeldItemModule extends Module {
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical HUD position from the bottom.", 32, 0, 300, 1));

    public HeldItemModule() {
        super("HeldItem", "Displays the selected hotbar item and its durability.", Category.HUD);
    }

    public String hudText(Minecraft client) {
        if (client.player == null) return "";
        ItemStack stack = client.player.getMainHandItem();
        if (stack.isEmpty()) return "Held: Empty";

        StringBuilder text = new StringBuilder("Held: ")
                .append(stack.getHoverName().getString());
        if (stack.getCount() > 1) text.append(" x").append(stack.getCount());
        if (stack.isDamageableItem()) {
            int remaining = Math.max(0, stack.getMaxDamage() - stack.getDamageValue());
            text.append("  ").append(remaining).append("/").append(stack.getMaxDamage());
        }
        return text.toString();
    }
}
