package dev.sixseven.client;

import dev.sixseven.client.config.ConfigManager;
import dev.sixseven.client.module.ModuleManager;
import dev.sixseven.client.screen.ClickGuiScreen;
import dev.sixseven.client.render.HudOverlay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public final class SixSevenClient implements ClientModInitializer {
    public static final String MOD_ID = "sixseven";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final ModuleManager MODULES = new ModuleManager();
    public static ConfigManager CONFIG;
    private static KeyMapping openClickGui;

    @Override
    public void onInitializeClient() {
        MODULES.registerDefaults();
        HudOverlay.register();
        CONFIG = new ConfigManager(MODULES);

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );
        openClickGui = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.sixseven.click_gui",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_O,
                category
        ));

        try {
            CONFIG.load();
        } catch (IOException exception) {
            LOGGER.error("Could not load SixSeven configuration", exception);
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            MODULES.tick(client);
            while (openClickGui.consumeClick()) {
                if (client.gui.screen() == null) {
                    client.gui.setScreen(new ClickGuiScreen());
                }
            }
        });

        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            try {
                CONFIG.save();
            } catch (IOException exception) {
                LOGGER.error("Could not save SixSeven configuration", exception);
            }
        });
        LOGGER.info("SixSeven Rebuilt initialized (development build)");
    }
}
