package dev.sixseven.client.module;

import dev.sixseven.client.setting.Setting;
import dev.sixseven.client.notification.NotificationManager;
import net.minecraft.client.Minecraft;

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

    public final void setEnabled(boolean enabled, Minecraft client) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(client);
        else onDisable(client);
        NotificationManager.post(name + (enabled ? " enabled" : " disabled"), 3000);
    }

    public final void toggle(Minecraft client) {
        setEnabled(!enabled, client);
    }

    public final void tick(Minecraft client) {
        if (enabled) onTick(client);
    }

    protected void onEnable(Minecraft client) {}
    protected void onDisable(Minecraft client) {}
    protected void onTick(Minecraft client) {}
}
