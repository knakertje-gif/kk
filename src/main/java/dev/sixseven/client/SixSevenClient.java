package dev.sixseven.client;

import dev.sixseven.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SixSevenClient implements ClientModInitializer {
    public static final String MOD_ID = "sixseven";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final ModuleManager MODULES = new ModuleManager();

    @Override
    public void onInitializeClient() {
        MODULES.registerDefaults();
        ClientTickEvents.END_CLIENT_TICK.register(client -> MODULES.tick(client));
        LOGGER.info("SixSeven Rebuilt initialized (development build)");
    }
}
