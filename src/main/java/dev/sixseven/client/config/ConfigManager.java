package dev.sixseven.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.module.ModuleManager;
import dev.sixseven.client.setting.Setting;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final ModuleManager modules;
    private final Path configFile;

    public ConfigManager(ModuleManager modules) {
        this.modules = modules;
        this.configFile = MinecraftClient.getInstance().runDirectory.toPath()
                .resolve("config").resolve("sixseven").resolve("modules.json");
    }

    public void save() throws IOException {
        JsonObject root = new JsonObject();
        for (Module module : modules.all()) {
            JsonObject entry = new JsonObject();
            entry.addProperty("enabled", module.isEnabled());
            entry.addProperty("keybind", module.keybind());
            JsonObject settings = new JsonObject();
            for (Setting<?> setting : module.settings()) settings.add(setting.name(), setting.toJson());
            entry.add("settings", settings);
            root.add(module.name(), entry);
        }
        Files.createDirectories(configFile.getParent());
        Files.writeString(configFile, GSON.toJson(root));
    }

    public void load() throws IOException {
        if (!Files.isRegularFile(configFile)) return;
        JsonElement parsed = GSON.fromJson(Files.readString(configFile), JsonElement.class);
        if (parsed == null || !parsed.isJsonObject()) return;
        JsonObject root = parsed.getAsJsonObject();
        for (Module module : modules.all()) {
            JsonElement raw = root.get(module.name());
            if (raw == null || !raw.isJsonObject()) continue;
            JsonObject entry = raw.getAsJsonObject();
            if (entry.has("keybind") && entry.get("keybind").isJsonPrimitive()) {
                module.setKeybind(entry.get("keybind").getAsInt());
            }
            JsonElement settingsRaw = entry.get("settings");
            if (settingsRaw != null && settingsRaw.isJsonObject()) {
                JsonObject settings = settingsRaw.getAsJsonObject();
                for (Setting<?> setting : module.settings()) setting.fromJson(settings.get(setting.name()));
            }
            if (entry.has("enabled")) {
                module.setEnabled(entry.get("enabled").getAsBoolean(), MinecraftClient.getInstance());
            }
        }
    }
}
