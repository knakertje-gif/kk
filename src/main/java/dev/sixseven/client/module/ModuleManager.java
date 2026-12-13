package dev.sixseven.client.module;

import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void registerDefaults() {
        // Feature modules are registered here as they are implemented and tested.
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

    public void tick(Minecraft client) {
        for (Module module : modules) module.tick(client);
    }
}
