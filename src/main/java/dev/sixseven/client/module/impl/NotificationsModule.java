package dev.sixseven.client.module.impl;

import dev.sixseven.client.module.Category;
import dev.sixseven.client.module.Module;
import dev.sixseven.client.setting.NumberSetting;

public final class NotificationsModule extends Module {
    public final NumberSetting duration = addSetting(
            new NumberSetting("Duration", "Notification lifetime in seconds.", 3, 1, 10, 1));

    public NotificationsModule() {
        super("Notifications", "Shows brief notifications when modules change state.", Category.HUD);
    }
}
