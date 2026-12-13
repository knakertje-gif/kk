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
    private static final int PANEL_WIDTH = 640;
    private static final int PANEL_HEIGHT = 460;
    private static final int TAB_WIDTH = 96;

    public ClickGuiScreen() {
        super(Component.literal("SixSeven Rebuilt 0.2.0"));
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
            addRenderableWidget(Button.builder(Component.literal(
                    (selectedCategory == category ? "[ " : "") + category.displayName()
                            + (selectedCategory == category ? " ]" : "")), button -> {
                selectedCategory = target;
                selectedModule = null;
                rebuildWidgets();
            }).bounds(tabX, top + 38, TAB_WIDTH, 22).build());
            tabX += TAB_WIDTH + 5;
        }

        int rowY = top + 94;
        for (Module module : SixSevenClient.MODULES.inCategory(selectedCategory)) {
            final Module targetModule = module;
            addRenderableWidget(Button.builder(
                    Component.literal((selectedModule == module ? "> " : "") + module.name()),
                    button -> {
                        selectedModule = targetModule;
                        rebuildWidgets();
                    }
            ).bounds(left + 16, rowY, 190, 22).build());

            addRenderableWidget(Button.builder(
                    Component.literal(module.isEnabled() ? "ON" : "OFF"),
                    button -> {
                        targetModule.toggle(Minecraft.getInstance());
                        rebuildWidgets();
                    }
            ).bounds(left + 212, rowY, 64, 22).build());
            rowY += 27;
        }

        if (selectedModule != null) {
            int settingY = top + 94;
            for (Setting<?> setting : selectedModule.settings()) {
                String value = settingValue(setting);
                addRenderableWidget(Button.builder(Component.literal(setting.name() + ": " + value), button -> {
                    changeSetting(setting);
                    rebuildWidgets();
                }).bounds(left + 310, settingY, 310, 22).build());
                settingY += 27;
            }
        }

        addRenderableWidget(Button.builder(Component.literal("Load config"), button -> {
            try {
                SixSevenClient.CONFIG.load();
                rebuildWidgets();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not load config", exception);
            }
        }).bounds(left + PANEL_WIDTH - 310, top + PANEL_HEIGHT - 34, 96, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Save config"), button -> {
            try {
                SixSevenClient.CONFIG.save();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not save config", exception);
            }
        }).bounds(left + PANEL_WIDTH - 208, top + PANEL_HEIGHT - 34, 96, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + PANEL_WIDTH - 106, top + PANEL_HEIGHT - 34, 94, 22).build());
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
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xE6101420);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 4, 0xFF8A5CFF);
        graphics.fill(left + 12, top + 68, left + PANEL_WIDTH - 12, top + 70, 0xFF394158);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        super.extractRenderState(graphics);
        graphics.text(font, "SIXSEVEN REBUILT  |  v0.2.0", left + 16, top + 14, 0xFFFFFFFF, true);
        graphics.text(font, "CATEGORIES", left + 16, top + 27, 0xFFB8C0D4, false);
        graphics.text(font, selectedCategory.displayName() + " modules  ("
                + SixSevenClient.MODULES.inCategory(selectedCategory).size() + ")",
                left + 16, top + 78, 0xFFFFFFFF, true);
        graphics.text(font, "Select a category above to view its modules.", left + 310, top + 80,
                0xFF8992A8, false);
        if (SixSevenClient.MODULES.inCategory(selectedCategory).isEmpty()) {
            graphics.text(font, "No modules in this category.", left + 16, top + 110, 0xFF8992A8, false);
        }
        if (selectedModule != null && selectedModule.settings().isEmpty()) {
            graphics.text(font, "No settings for this module.", left + 310, top + 110, 0xFF8992A8, false);
        }
        graphics.text(font, "O = open/close    |    Click a module name to inspect settings",
                left + 16, top + PANEL_HEIGHT - 22, 0xFF8992A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
