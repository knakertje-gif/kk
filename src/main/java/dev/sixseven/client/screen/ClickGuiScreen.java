package dev.sixseven.client.screen;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.module.ModuleManager;
import dev.sixseven.client.SixSevenClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClickGuiScreen extends Screen {
    private Category selectedCategory = Category.COMBAT;
    private static final int PANEL_WIDTH = 430;
    private static final int PANEL_HEIGHT = 280;

    public ClickGuiScreen() {
        super(Component.literal("SixSeven"));
    }

    @Override
    protected void init() {
        rebuildWidgets();
    }

    private void rebuildWidgets() {
        clearWidgets();
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        int tabX = left + 12;
        for (Category category : Category.values()) {
            if (category == Category.MOVEMENT) continue;
            final Category target = category;
            addRenderableWidget(Button.builder(Component.literal(category.displayName()), button -> {
                selectedCategory = target;
                rebuildWidgets();
            }).bounds(tabX, top + 36, 76, 20).build());
            tabX += 79;
        }

        int rowY = top + 68;
        for (Module module : SixSevenClient.MODULES.inCategory(selectedCategory)) {
            addRenderableWidget(Button.builder(
                    Component.literal((module.isEnabled() ? "ON  " : "OFF  ") + module.name()),
                    button -> {
                        module.toggle(Minecraft.getInstance());
                        rebuildWidgets();
                    }
            ).bounds(left + 14, rowY, 190, 20).build());
            rowY += 24;
            if (rowY > top + PANEL_HEIGHT - 36) break;
        }

        addRenderableWidget(Button.builder(Component.literal("Save config"), button -> {
            try {
                SixSevenClient.CONFIG.save();
            } catch (java.io.IOException exception) {
                SixSevenClient.LOGGER.error("Could not save config", exception);
            }
        }).bounds(left + PANEL_WIDTH - 172, top + PANEL_HEIGHT - 30, 78, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + PANEL_WIDTH - 88, top + PANEL_HEIGHT - 30, 76, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xEE10141D);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFF8A5CFF);
        graphics.text(font, "SIXSEVEN REBUILT", left + 14, top + 12, 0xFFFFFFFF, true);
        graphics.text(font, selectedCategory.displayName() + " modules", left + 14, top + 62, 0xFFB8C0D4, false);
        if (SixSevenClient.MODULES.inCategory(selectedCategory).isEmpty()) {
            graphics.text(font, "No modules implemented in this category yet.", left + 14, top + 92, 0xFF8992A8, false);
        }
        graphics.text(font, "O = open/close  |  Click a module to toggle", left + 14, top + PANEL_HEIGHT - 24, 0xFF8992A8, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
