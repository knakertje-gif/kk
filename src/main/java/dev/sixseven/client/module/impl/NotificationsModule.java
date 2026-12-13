package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;

public final class NotificationsModule extends Module {
    public NotificationsModule() {
        super("Notifications", "Shows brief notifications when modules change state.", Category.HUD);
    }
}
