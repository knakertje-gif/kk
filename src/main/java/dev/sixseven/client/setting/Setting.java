package dev.sixseven.client.setting;

import com.google.gson.JsonElement;

public abstract class Setting<T> {
    private final String name;
    private final String description;
    private T value;

    protected Setting(String name, String description, T initialValue) {
        this.name = name;
        this.description = description;
        this.value = initialValue;
    }

    public final String name() { return name; }
    public final String description() { return description; }
    public final T get() { return value; }

    public final void set(T value) {
        this.value = normalize(value);
    }

    protected abstract T normalize(T value);
    public abstract JsonElement toJson();
    public abstract void fromJson(JsonElement json);
}
