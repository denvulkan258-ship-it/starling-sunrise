package io.stainedust.api.host;

/**
 * Sunrise host area interface: LivingHost (1 methods).
 */
public interface LivingHost {
    /** Side: both | Area: living | Rust: {@code fn living(&self, entity: EntityRef) -> Option<LivingRef>;} */
    Object living(Object... args);
}
