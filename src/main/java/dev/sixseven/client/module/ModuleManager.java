package dev.sixseven.client.module;

import dev.sixseven.client.module.impl.ArrayListModule;
import dev.sixseven.client.module.impl.AutoToolModule;
import dev.sixseven.client.module.impl.ArmorHUDModule;
import dev.sixseven.client.module.impl.CoordinatesModule;
import dev.sixseven.client.module.impl.ChunkInfoModule;
import dev.sixseven.client.module.impl.DirectionHUDModule;
import dev.sixseven.client.module.impl.CaveInspectModule;
import dev.sixseven.client.module.impl.FPSModule;
import dev.sixseven.client.module.impl.FullbrightModule;
import dev.sixseven.client.module.impl.InventoryHUDModule;
import dev.sixseven.client.module.impl.LightLevelModule;
import dev.sixseven.client.module.impl.WorldTimeModule;
import dev.sixseven.client.module.impl.HeldItemModule;
import dev.sixseven.client.module.impl.NotificationsModule;
import dev.sixseven.client.module.impl.PotionHUDModule;
import dev.sixseven.client.module.impl.PlayerRadarModule;
import dev.sixseven.client.module.impl.MobRadarModule;
import dev.sixseven.client.module.impl.SpawnerFinderModule;
import dev.sixseven.client.module.impl.StorageFinderModule;
import dev.sixseven.client.module.impl.BlockInfoModule;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void registerDefaults() {
        register(new CoordinatesModule());
        register(new ArrayListModule());
        register(new ArmorHUDModule());
        register(new FPSModule());
        register(new NotificationsModule());
        register(new CaveInspectModule());
        register(new SpawnerFinderModule());
        register(new ChunkInfoModule());
        register(new StorageFinderModule());
        register(new BlockInfoModule());
        register(new InventoryHUDModule());
        register(new PlayerRadarModule());
        register(new FullbrightModule());
        register(new DirectionHUDModule());
        register(new PotionHUDModule());
        register(new MobRadarModule());
        register(new AutoToolModule());
        register(new LightLevelModule());
        register(new WorldTimeModule());
        register(new HeldItemModule());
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
