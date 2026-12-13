package dev.sixseven.client.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class NumberSetting extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public NumberSetting(String name, String description, double initialValue, double min, double max, double step) {
        super(name, description, initialValue);
        if (!Double.isFinite(min) || !Double.isFinite(max) || min > max || step <= 0) {
            throw new IllegalArgumentException("Invalid number setting bounds");
        }
        this.min = min;
        this.max = max;
        this.step = step;
        set(initialValue);
    }

    public double min() { return min; }
    public double max() { return max; }
    public double step() { return step; }

    @Override protected Double normalize(Double value) {
        double safe = value == null || !Double.isFinite(value) ? min : Math.max(min, Math.min(max, value));
        return min + Math.round((safe - min) / step) * step;
    }

    @Override public JsonElement toJson() { return new JsonPrimitive(get()); }
    @Override public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            set(json.getAsDouble());
        }
    }
}
