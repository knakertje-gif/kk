package dev.sixseven.client.notification;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class NotificationManager {
    public record Entry(String message, long expiresAt) {}

    private static final Deque<Entry> ENTRIES = new ArrayDeque<>();

    private NotificationManager() {}

    public static void post(String message, long durationMillis) {
        long now = System.currentTimeMillis();
        ENTRIES.addLast(new Entry(message, now + Math.max(250, durationMillis)));
        while (ENTRIES.size() > 8) ENTRIES.removeFirst();
    }

    public static List<Entry> active() {
        long now = System.currentTimeMillis();
        ENTRIES.removeIf(entry -> entry.expiresAt() <= now);
        return new ArrayList<>(ENTRIES);
    }
}
