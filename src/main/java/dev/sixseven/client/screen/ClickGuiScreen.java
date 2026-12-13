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

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private Category selectedCategory = Category.HUD;
    private Module selectedModule;
    private int modulePage;
    private static final int MARGIN = 8;
    private static final int PAGE_SIZE = 7;

    public ClickGuiScreen() {
        super(Component.literal("SixSeven Rebuilt 0.3.0"));
    }

    private int panelWidth() {
        return Math.max(240, Math.min(640, width - MARGIN * 2));
    }

    private int panelHeight() {
        return Math.max(220, Math.min(460, height - MARGIN * 2));
    }

    private int left() { return (width - panelWidth()) / 2; }
    private int top() { return (height - panelHeight()) / 2; }

    @Override
    protected void init() {
        rebuildWidgets();
    }

    @Override
    protected void rebuildWidgets() {
        clearWidgets();
        int pw = panelWidth();
        int l = left();
        int t = top();
        int gap = 4;
        int tabWidth = Math.max(54, (pw - 32 - gap * 2) / 3);
        int tabIndex = 0;

        for (Category category : Category.values()) {
            if (category == Category.MOVEMENT) continue;
            final Category target = category;
            int column = tabIndex % 3;
            int row = tabIndex / 3;
            int x = l + 12 + column * (tabWidth + gap);
            int y = t + 39 + row * 24;
            int count = SixSevenClient.MODULES.inCategory(category).size();
            String label = (selectedCategory == category ? "• " : "")
                    + category.displayName() + " (" + count + ")";
            addRenderableWidget(Button.builder(Component.literal(label), button -> {
                selectedCategory = target;
                selectedModule = null;
                modulePage = 0;
                rebuildWidgets();
            }).bounds(x, y, tabWidth, 21).build());
            tabIndex++;
        }

        List<Module> modules = SixSevenClient.MODULES.inCategory(selectedCategory);
        int pageCount = Math.max(1, (modules.size() + PAGE_SIZE - 1) / PAGE_SIZE);
        modulePage = Math.max(0, Math.min(modulePage, pageCount - 1));

        int contentTop = t + 111;
        int split = l + pw / 2;
        int nameWidth = Math.max(60, pw / 2 - 72);
        int rowY = contentTop;
        int start = modulePage * PAGE_SIZE;
        int end = Math.min(modules.size(), start + PAGE_SIZE);

        for (int i = start; i < end; i++) {
            Module module = modules.get(i);
            final Module targetModule = module;
            addRenderableWidget(Button.builder(
                    Component.literal((selectedModule == module ? "> " : "") + module.name()),
                    button -> {
                        selectedModule = targetModule;
                        rebuildWidgets();
                    }
            ).bounds(l + 12, rowY, nameWidth, 20).build());

            addRenderableWidget(Button.builder(
                    Component.literal(module.isEnabled() ? "ON" : "OFF"),
                    button -> {
                        targetModule.toggle(Minecraft.getInstance());
                        rebuildWidgets();
                    }
            ).bounds(l + 18 + nameWidth, rowY, 48, 20).build());
            rowY += 23;
        }

        int navY = t + panelHeight() - 57;
        int navWidth = Math.max(54, (pw - 32) / 3);
        addRenderableWidget(Button.builder(Component.literal("Previous"), button -> {
            modulePage = Math.max(0, modulePage - 1);
            rebuildWidgets();
        }).bounds(l + 12, navY, navWidth, 20).build());
        addRenderableWidget(Button.builder(Component.literal((modulePage + 1) + " / " + pageCount),
                button -> {}).bounds(l + 20 + navWidth, navY, navWidth, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Next"), button -> {
            modulePage = Math.min(pageCount - 1, modulePage + 1);
            rebuildWidgets();
        }).bounds(l + 28 + navWidth * 2, navY, navWidth, 20).build());

        if (selectedModule != null && selectedModule.category() == selectedCategory) {
            int settingY = contentTop;
            int settingX = split + 8;
            int settingWidth = Math.max(72, l + pw - settingX - 12);
            for (Setting<?> setting : selectedModule.settings()) {
                String value = settingValue(setting);
                addRenderableWidget(Button.builder(Component.literal(setting.name() + ": " + value), button -> {
                    changeSetting(setting);
                    rebuildWidgets();
                }).bounds(settingX, settingY, settingWidth, 20).build());
                settingY += 23;
            }
        }

        int footerY = t + panelHeight() - 30;
        int footerWidth = Math.max(54, (pw - 40) / 3);
        addRenderableWidget(Button.builder(Component.literal("Load"), button -> {
            try {
                SixSevenClient.CONFIG.load();
                rebuildWidgets();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not load config", exception);
            }
        }).bounds(l + 12, footerY, footerWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Save"), button -> {
            try {
                SixSevenClient.CONFIG.save();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not save config", exception);
            }
        }).bounds(l + 20 + footerWidth, footerY, footerWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(l + 28 + footerWidth * 2, footerY, footerWidth, 20).build());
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
        int l = left();
        int t = top();
        int pw = panelWidth();
        int ph = panelHeight();
        graphics.fill(l, t, l + pw, t + ph, 0xE6101420);
        graphics.fill(l, t, l + pw, t + 4, 0xFF8A5CFF);
        graphics.fill(l + 12, t + 103, l + pw - 12, t + 105, 0xFF394158);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int l = left();
        int t = top();
        int pw = panelWidth();
        super.extractRenderState(graphics);
        graphics.text(font, "SIXSEVEN REBUILT  |  v0.3.0", l + 12, t + 12, 0xFFFFFFFF, true);
        graphics.text(font, "Select a category, then select a module to edit settings.",
                l + 12, t + 25, 0xFFB8C0D4, false);
        List<Module> modules = SixSevenClient.MODULES.inCategory(selectedCategory);
        graphics.text(font, selectedCategory.displayName() + " modules (" + modules.size() + ")",
                l + 12, t + 91, 0xFFFFFFFF, true);

        if (selectedModule != null && selectedModule.category() == selectedCategory) {
            int sx = l + pw / 2 + 8;
            graphics.text(font, selectedModule.description(), sx, t + 91,
                    0xFFB8C0D4, false);
            if (selectedModule.settings().isEmpty()) {
                graphics.text(font, "No configurable settings.", sx, t + 111,
                        0xFF8992A8, false);
            }
        } else if (modules.isEmpty()) {
            graphics.text(font, "No modules in this category yet.", l + 12, t + 119,
                    0xFF8992A8, false);
        } else {
            graphics.text(font, "Select a module to see its settings and description.",
                    l + pw / 2 + 8, t + 111, 0xFF8992A8, false);
        }
        graphics.text(font, "O = open/close  |  Only enabled modules run",
                l + 12, t + panelHeight() - 20, 0xFF8992A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
