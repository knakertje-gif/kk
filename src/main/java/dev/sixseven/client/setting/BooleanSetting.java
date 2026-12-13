package dev.sixseven.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, String description, boolean initialValue) {
        super(name, description, initialValue);
    }

    @Override protected Boolean normalize(Boolean value) { return value != null && value; }
    @Override public JsonElement toJson() { return new JsonPrimitive(get()); }
    @Override public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isBoolean()) {
            set(json.getAsBoolean());
        }
    }

    public void toggle() { set(!get()); }
}
