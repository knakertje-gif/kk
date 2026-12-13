package dev.sixseven.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.module.ModuleManager;
import dev.sixseven.client.setting.Setting;
import net.minecraft.client.Minecraft;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final ModuleManager modules;
    private final Path configFile;

    public ConfigManager(ModuleManager modules) {
        this.modules = modules;
        this.configFile = Minecraft.getInstance().gameDirectory.toPath()
                .resolve("config").resolve("sixseven").resolve("modules.json");
    }

    public void save() throws IOException {
        JsonObject root = new JsonObject();
        for (Module module : modules.all()) {
            JsonObject entry = new JsonObject();
            entry.addProperty("enabled", module.isEnabled());
            JsonObject settings = new JsonObject();
            for (Setting<?> setting : module.settings()) settings.add(setting.name(), setting.toJson());
            entry.add("settings", settings);
            root.add(module.name(), entry);
        }

        Files.createDirectories(configFile.getParent());
        Path temporaryFile = configFile.resolveSibling(configFile.getFileName() + ".tmp");
        Files.writeString(temporaryFile, GSON.toJson(root));
        try {
            Files.move(temporaryFile, configFile,
                    StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException atomicMoveUnavailable) {
            Files.move(temporaryFile, configFile, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public void load() throws IOException {
        if (!Files.isRegularFile(configFile)) return;

        JsonElement parsed;
        try {
            parsed = GSON.fromJson(Files.readString(configFile), JsonElement.class);
        } catch (JsonParseException exception) {
            throw new IOException("Invalid SixSeven config: " + configFile, exception);
        }
        if (parsed == null || !parsed.isJsonObject()) return;

        JsonObject root = parsed.getAsJsonObject();
        for (Module module : modules.all()) {
            JsonElement raw = root.get(module.name());
            if (raw == null || !raw.isJsonObject()) continue;
            JsonObject entry = raw.getAsJsonObject();

            JsonElement settingsRaw = entry.get("settings");
            if (settingsRaw != null && settingsRaw.isJsonObject()) {
                JsonObject settings = settingsRaw.getAsJsonObject();
                for (Setting<?> setting : module.settings()) {
                    setting.fromJson(settings.get(setting.name()));
                }
            }

            JsonElement enabledRaw = entry.get("enabled");
            if (enabledRaw != null && enabledRaw.isJsonPrimitive()) {
                JsonPrimitive primitive = enabledRaw.getAsJsonPrimitive();
                if (primitive.isBoolean()) {
                    module.setEnabled(primitive.getAsBoolean(), Minecraft.getInstance());
                }
            }
        }
    }
}
