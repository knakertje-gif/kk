package dev.sixseven.client.module;

import dev.sixseven.client.setting.Setting;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();
    private boolean enabled;
    private int keybind = -1;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public final String name() { return name; }
    public final String description() { return description; }
    public final Category category() { return category; }
    public final boolean isEnabled() { return enabled; }
    public final int keybind() { return keybind; }
    public final void setKeybind(int keybind) { this.keybind = keybind; }
    public final List<Setting<?>> settings() { return Collections.unmodifiableList(settings); }

    protected final <T extends Setting<?>> T addSetting(T setting) {
        settings.add(setting);
        return setting;
    }

    public final void setEnabled(boolean enabled, MinecraftClient client) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(client);
        else onDisable(client);
    }

    public final void toggle(MinecraftClient client) {
        setEnabled(!enabled, client);
    }

    public final void tick(MinecraftClient client) {
        if (enabled) onTick(client);
    }

    protected void onEnable(MinecraftClient client) {}
    protected void onDisable(MinecraftClient client) {}
    protected void onTick(MinecraftClient client) {}
}
