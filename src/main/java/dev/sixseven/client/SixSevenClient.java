package dev.sixseven.client;

import dev.sixseven.client.config.ConfigManager;
import dev.sixseven.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public final class SixSevenClient implements ClientModInitializer {
    public static final String MOD_ID = "sixseven";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final ModuleManager MODULES = new ModuleManager();
    public static ConfigManager CONFIG;

    @Override
    public void onInitializeClient() {
        MODULES.registerDefaults();
        CONFIG = new ConfigManager(MODULES);
        try {
            CONFIG.load();
        } catch (IOException exception) {
            LOGGER.error("Could not load SixSeven configuration", exception);
        }
        ClientTickEvents.END_CLIENT_TICK.register(client -> MODULES.tick(client));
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
