package io.stainedust.api.sym;

/**
 * Opaque handle wrapper for a Sunrise BlockState backed by `handles.rs`.
 */
public record BlockStateRef(String handle) {
    public boolean isValid() {
        return handle != null && !handle.isEmpty();
    }

    @Override
    public String toString() {
        return handle == null ? "" : handle;
    }
}
