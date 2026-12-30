package io.stainedust.api.sym;

/**
 * Opaque handle wrapper for a Sunrise ItemStack backed by `handles.rs`.
 */
public record ItemStackRef(String handle) {
    public boolean isValid() {
        return handle != null && !handle.isEmpty();
    }

    @Override
    public String toString() {
        return handle == null ? "" : handle;
    }
}
