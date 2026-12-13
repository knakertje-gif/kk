package dev.sixseven.client.render;

import dev.sixseven.client.SixSevenClient;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.module.impl.ArrayListModule;
import dev.sixseven.client.module.impl.CoordinatesModule;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

import java.util.Comparator;
import java.util.List;

public final class HudOverlay {
    private HudOverlay() {}

    public static void register() {
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(SixSevenClient.MOD_ID, "client_hud"),
                (graphics, deltaTracker) -> {
                    Minecraft client = Minecraft.getInstance();
                    if (client.player == null || client.gui.hud.isHidden()) return;

                    SixSevenClient.MODULES.find("Coordinates")
                            .filter(CoordinatesModule.class::isInstance)
                            .map(CoordinatesModule.class::cast)
                            .filter(Module::isEnabled)
                            .ifPresent(module -> graphics.text(client.font, module.hudText(),
                                    5, module.yOffset.get().intValue(), 0xFFFFFFFF, true));

                    ArrayListModule arrayList = SixSevenClient.MODULES.find("ArrayList")
                            .filter(ArrayListModule.class::isInstance)
                            .map(ArrayListModule.class::cast)
                            .orElse(null);
                    if (arrayList == null || !arrayList.isEnabled()) return;

                    List<Module> enabled = SixSevenClient.MODULES.all().stream()
                            .filter(Module::isEnabled)
                            .sorted(Comparator.comparingInt((Module module) ->
                                    client.font.width(module.name())).reversed())
                            .limit(arrayList.maxEntries.get().longValue())
                            .toList();

                    int y = 5;
                    for (Module module : enabled) {
                        String label = module.name();
                        int x = graphics.guiWidth() - client.font.width(label) - 5;
                        graphics.text(client.font, label, x, y, 0xFFB99BFF, true);
                        y += client.font.lineHeight + 2;
                    }
                }
        );
    }
}
