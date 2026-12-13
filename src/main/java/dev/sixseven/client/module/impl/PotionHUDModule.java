package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.List;

public final class PotionHUDModule extends Module {
    public final NumberSetting maxEffects = addSetting(
            new NumberSetting("Max effects", "Maximum active effects shown.", 8, 1, 20, 1));
    public final NumberSetting yOffset = addSetting(
            new NumberSetting("Y offset", "Vertical position of the effect list.", 90, 0, 200, 1));

    public PotionHUDModule() {
        super("PotionHUD", "Shows active potion and status effect timers.", Category.HUD);
    }

    public List<String> effectLines(Minecraft client) {
        if (client.player == null) return List.of();
        List<String> lines = new ArrayList<>();
        client.player.getActiveEffects().stream()
                .limit(maxEffects.get().intValue())
                .forEach(effect -> {
                    String name = effect.getEffect().value().getDisplayName().getString();
                    int seconds = effect.getDuration() < 0 ? -1 : effect.getDuration() / 20;
                    String time = seconds < 0 ? "∞" :
                            String.format("%d:%02d", seconds / 60, seconds % 60);
                    String level = effect.getAmplifier() > 0
                            ? " " + (effect.getAmplifier() + 1) : "";
                    lines.add(name + level + "  " + time);
                });
        return List.copyOf(lines);
    }
}
