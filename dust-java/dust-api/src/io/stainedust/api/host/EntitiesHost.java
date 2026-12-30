package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntitiesHost (2 methods).
 */
public interface EntitiesHost {
    /** Side: both | Area: entities | Rust: {@code fn entity(&self, id: u32) -> Option<EntityRef>;} */
    Object entity(Object... args);

    /** Side: both | Area: entities | Rust: {@code fn level(&self, dimension: &str) -> Option<LevelRef>;} */
    Object level(Object... args);
}
