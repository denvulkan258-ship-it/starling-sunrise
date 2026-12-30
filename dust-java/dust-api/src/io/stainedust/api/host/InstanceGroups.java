package io.stainedust.api.host;

/**
 * Sunrise host area interface: InstanceGroups (1 methods).
 */
public interface InstanceGroups {
    /** Side: server | Area: services | Rust: {@code fn create_group(&self, model: ModelRef, capacity: u32) -> Result<InstanceGroupRef, GroupError>;} */
    Object create_group(Object... args);
}
