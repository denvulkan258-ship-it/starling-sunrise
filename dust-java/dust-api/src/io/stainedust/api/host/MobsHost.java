package io.stainedust.api.host;

/**
 * Sunrise host area interface: MobsHost (1 methods).
 */
public interface MobsHost {
    /** Side: both | Area: mobs | Rust: {@code fn mob(&self, entity: EntityRef) -> Option<MobRef>;} */
    Object mob(Object... args);
}
