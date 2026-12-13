package dev.sixseven.client.screen;

import dev.sixseven.client.SixSevenClient;
import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.BooleanSetting;
import dev.sixseven.client.setting.NumberSetting;
import dev.sixseven.client.setting.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClickGuiScreen extends Screen {
    private Category selectedCategory = Category.HUD;
    private Module selectedModule;
    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 430;

    public ClickGuiScreen() {
        super(Component.literal("SixSeven"));
    }

    @Override
    protected void init() {
        rebuildWidgets();
    }

    @Override
    protected void rebuildWidgets() {
        clearWidgets();
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        int tabX = left + 12;
        for (Category category : Category.values()) {
            if (category == Category.MOVEMENT) continue;
            final Category target = category;
            addRenderableWidget(Button.builder(Component.literal(category.displayName()), button -> {
                selectedCategory = target;
                selectedModule = null;
                rebuildWidgets();
            }).bounds(tabX, top + 36, 76, 20).build());
            tabX += 82;
        }

        int rowY = top + 76;
        for (Module module : SixSevenClient.MODULES.inCategory(selectedCategory)) {
            final Module targetModule = module;
            addRenderableWidget(Button.builder(
                    Component.literal((selectedModule == module ? "> " : "") + module.name()),
                    button -> {
                        selectedModule = targetModule;
                        rebuildWidgets();
                    }
            ).bounds(left + 14, rowY, 132, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal(module.isEnabled() ? "ON" : "OFF"),
                    button -> {
                        targetModule.toggle(Minecraft.getInstance());
                        rebuildWidgets();
                    }
            ).bounds(left + 152, rowY, 52, 20).build());
            rowY += 25;
        }

        if (selectedModule != null) {
            int settingY = top + 76;
            for (Setting<?> setting : selectedModule.settings()) {
                String value = settingValue(setting);
                addRenderableWidget(Button.builder(Component.literal(setting.name() + ": " + value), button -> {
                    changeSetting(setting);
                    rebuildWidgets();
                }).bounds(left + 224, settingY, 270, 20).build());
                settingY += 25;
            }
        }

        addRenderableWidget(Button.builder(Component.literal("Load"), button -> {
            try {
                SixSevenClient.CONFIG.load();
                rebuildWidgets();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not load config", exception);
            }
        }).bounds(left + PANEL_WIDTH - 258, top + PANEL_HEIGHT - 30, 78, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Save"), button -> {
            try {
                SixSevenClient.CONFIG.save();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not save config", exception);
            }
        }).bounds(left + PANEL_WIDTH - 172, top + PANEL_HEIGHT - 30, 78, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + PANEL_WIDTH - 88, top + PANEL_HEIGHT - 30, 76, 20).build());
    }

    private static String settingValue(Setting<?> setting) {
        if (setting instanceof BooleanSetting bool) return bool.get() ? "ON" : "OFF";
        if (setting instanceof NumberSetting number) return String.valueOf(number.get());
        return String.valueOf(setting.get());
    }

    private static void changeSetting(Setting<?> setting) {
        if (setting instanceof BooleanSetting bool) {
            bool.toggle();
        } else if (setting instanceof NumberSetting number) {
            double next = number.get() + number.step();
            number.set(next > number.max() ? number.min() : next);
        }
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xD9101420);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFF8A5CFF);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        super.extractRenderState(graphics);
        graphics.text(font, "SIXSEVEN REBUILT", left + 14, top + 12, 0xFFFFFFFF, true);
        graphics.text(font, selectedCategory.displayName() + " modules", left + 14, top + 62, 0xFFB8C0D4, false);
        if (SixSevenClient.MODULES.inCategory(selectedCategory).isEmpty()) {
            graphics.text(font, "No modules implemented in this category yet.", left + 14, top + 92, 0xFF8992A8, false);
        }
        if (selectedModule != null && selectedModule.settings().isEmpty()) {
            graphics.text(font, "No settings for this module.", left + 224, top + 82, 0xFF8992A8, false);
        }
        graphics.text(font, "O = open/close", left + 14, top + PANEL_HEIGHT - 24, 0xFF8992A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
