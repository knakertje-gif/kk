package dev.sixseven.client.module;

import net.minecraft.client.MinecraftClient;

public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private boolean enabled;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public final String name() { return name; }
    public final String description() { return description; }
    public final Category category() { return category; }
    public final boolean isEnabled() { return enabled; }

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
