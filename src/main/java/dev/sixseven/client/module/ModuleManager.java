package dev.sixseven.client.module;

import dev.sixseven.client.module.impl.AutoJumpModule;
import dev.sixseven.client.module.impl.AutoSprintModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    private final Set<Integer> heldKeybinds = new HashSet<>();

    public void registerDefaults() {
        register(new AutoSprintModule());
        register(new AutoJumpModule());
    }

    public void register(Module module) {
        if (find(module.name()).isPresent()) {
            throw new IllegalArgumentException("Duplicate module: " + module.name());
        }
        modules.add(module);
    }

    public Optional<Module> find(String name) {
        return modules.stream().filter(m -> m.name().equalsIgnoreCase(name)).findFirst();
    }

    public List<Module> all() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> inCategory(Category category) {
        return modules.stream().filter(m -> m.category() == category).toList();
    }

    public void tick(MinecraftClient client) {
        pollKeybinds(client);
        for (Module module : modules) module.tick(client);
    }

    private void pollKeybinds(MinecraftClient client) {
        if (client.getWindow() == null) return;
        long handle = client.getWindow().getHandle();
        Set<Integer> currentlyHeld = new HashSet<>();
        if (client.currentScreen == null) {
            for (Module module : modules) {
                int key = module.keybind();
                if (key < 0) continue;
                if (InputUtil.isKeyPressed(handle, key)) {
                    currentlyHeld.add(key);
                    if (!heldKeybinds.contains(key)) module.toggle(client);
                }
            }
        }
        heldKeybinds.clear();
        heldKeybinds.addAll(currentlyHeld);
    }
}
