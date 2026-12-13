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
    private static final int MARGIN = 8;

    public ClickGuiScreen() {
        super(Component.literal("SixSeven Rebuilt 0.2.1"));
    }

    private int panelWidth() {
        return Math.max(240, Math.min(640, width - MARGIN * 2));
    }

    private int panelHeight() {
        return Math.max(220, Math.min(460, height - MARGIN * 2));
    }

    private int left() {
        return (width - panelWidth()) / 2;
    }

    private int top() {
        return (height - panelHeight()) / 2;
    }

    @Override
    protected void init() {
        rebuildWidgets();
    }

    @Override
    protected void rebuildWidgets() {
        clearWidgets();
        int panelWidth = panelWidth();
        int left = left();
        int top = top();
        int tabGap = 4;
        int tabWidth = (panelWidth - 32 - tabGap * 2) / 3;
        int tabIndex = 0;

        for (Category category : Category.values()) {
            if (category == Category.MOVEMENT) continue;
            final Category target = category;
            int column = tabIndex % 3;
            int row = tabIndex / 3;
            int tabX = left + 12 + column * (tabWidth + tabGap);
            int tabY = top + 38 + row * 25;
            String label = (selectedCategory == category ? "* " : "") + category.displayName();
            addRenderableWidget(Button.builder(Component.literal(label), button -> {
                selectedCategory = target;
                selectedModule = null;
                rebuildWidgets();
            }).bounds(tabX, tabY, tabWidth, 21).build());
            tabIndex++;
        }

        int contentTop = top + 100;
        int split = left + panelWidth / 2;
        int nameWidth = Math.max(90, panelWidth / 2 - 42);
        int rowY = contentTop;
        for (Module module : SixSevenClient.MODULES.inCategory(selectedCategory)) {
            final Module targetModule = module;
            addRenderableWidget(Button.builder(
                    Component.literal((selectedModule == module ? "> " : "") + module.name()),
                    button -> {
                        selectedModule = targetModule;
                        rebuildWidgets();
                    }
            ).bounds(left + 12, rowY, nameWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal(module.isEnabled() ? "ON" : "OFF"),
                    button -> {
                        targetModule.toggle(Minecraft.getInstance());
                        rebuildWidgets();
                    }
            ).bounds(left + 18 + nameWidth, rowY, 54, 20).build());
            rowY += 23;
        }

        if (selectedModule != null) {
            int settingY = contentTop;
            int settingX = split + 8;
            int settingWidth = Math.max(80, left + panelWidth - settingX - 12);
            for (Setting<?> setting : selectedModule.settings()) {
                String value = settingValue(setting);
                addRenderableWidget(Button.builder(Component.literal(setting.name() + ": " + value), button -> {
                    changeSetting(setting);
                    rebuildWidgets();
                }).bounds(settingX, settingY, settingWidth, 20).build());
                settingY += 23;
            }
        }

        int footerY = top + panelHeight() - 30;
        int footerWidth = Math.max(55, (panelWidth - 40) / 3);
        addRenderableWidget(Button.builder(Component.literal("Load"), button -> {
            try {
                SixSevenClient.CONFIG.load();
                rebuildWidgets();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not load config", exception);
            }
        }).bounds(left + 12, footerY, footerWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Save"), button -> {
            try {
                SixSevenClient.CONFIG.save();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not save config", exception);
            }
        }).bounds(left + 20 + footerWidth, footerY, footerWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + 28 + footerWidth * 2, footerY, footerWidth, 20).build());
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
        int left = left();
        int top = top();
        int panelWidth = panelWidth();
        int panelHeight = panelHeight();
        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xE6101420);
        graphics.fill(left, top, left + panelWidth, top + 4, 0xFF8A5CFF);
        graphics.fill(left + 12, top + 91, left + panelWidth - 12, top + 93, 0xFF394158);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int left = left();
        int top = top();
        int panelWidth = panelWidth();
        super.extractRenderState(graphics);
        graphics.text(font, "SIXSEVEN REBUILT  |  v0.2.1", left + 12, top + 12, 0xFFFFFFFF, true);
        graphics.text(font, "CATEGORIES  -  choose a tab", left + 12, top + 25, 0xFFB8C0D4, false);
        graphics.text(font, selectedCategory.displayName() + " modules ("
                + SixSevenClient.MODULES.inCategory(selectedCategory).size() + ")",
                left + 12, top + 79, 0xFFFFFFFF, true);
        if (selectedModule != null && selectedModule.settings().isEmpty()) {
            graphics.text(font, "No settings for this module.", left + panelWidth / 2 + 8,
                    top + 104, 0xFF8992A8, false);
        }
        graphics.text(font, "O = open/close  |  Select a module to view settings",
                left + 12, top + panelHeight() - 20, 0xFF8992A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
