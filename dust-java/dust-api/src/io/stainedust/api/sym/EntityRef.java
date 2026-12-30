package io.stainedust.api.sym;

/**
 * Opaque handle wrapper for a Sunrise Entity backed by `handles.rs`.
 */
public record EntityRef(String handle) {
    public boolean isValid() {
        return handle != null && !handle.isEmpty();
    }

    public String toJson() {
        return "{\"entity\":\"" + (handle == null ? "" : handle) + "\"}";
    }

    @Override
    public String toString() {
        return handle == null ? "" : handle;
    }
}
