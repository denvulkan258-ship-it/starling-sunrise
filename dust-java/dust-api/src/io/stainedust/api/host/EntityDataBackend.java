package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityDataBackend (1 methods).
 */
public interface EntityDataBackend {
    /** Side: server | Area: entity_data | Rust: {@code fn entity_tags(&self, entity: EntityRef) -> Option<EntityTags<'_>>;} */
    Object entity_tags(Object... args);
}
