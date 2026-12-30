package io.stainedust.api.sym;

/**
 * Opaque handle wrapper for a Sunrise Player backed by `handles.rs`.
 */
public record PlayerRef(String handle) {
    public boolean isValid() {
        return handle != null && !handle.isEmpty();
    }

    public EntityRef asEntity() {
        return new EntityRef(handle);
    }

    @Override
    public String toString() {
        return handle == null ? "" : handle;
    }
}
