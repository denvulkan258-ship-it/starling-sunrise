package io.stainedust.api.sym;

/**
 * Opaque handle wrapper for a Sunrise Level/World backed by `handles.rs`.
 */
public record LevelRef(String handle) {
    public boolean isValid() {
        return handle != null && !handle.isEmpty();
    }

    @Override
    public String toString() {
        return handle == null ? "" : handle;
    }
}
