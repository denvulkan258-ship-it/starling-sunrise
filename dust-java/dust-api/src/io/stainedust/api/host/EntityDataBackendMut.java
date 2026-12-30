package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityDataBackendMut (4 methods).
 */
public interface EntityDataBackendMut {
    /** Side: server | Area: entity_data | Rust: {@code fn entity_nbt(&mut self, entity: EntityRef) -> Option<Compound>;} */
    Object entity_nbt(Object... args);

    /** Side: server | Area: entity_data | Rust: {@code fn entity_merge_nbt(&mut self, entity: EntityRef, nbt: Compound) -> bool;} */
    Object entity_merge_nbt(Object... args);

    /** Side: server | Area: entity_data | Rust: {@code fn entity_add_tag(&mut self, entity: EntityRef, tag: &str) -> bool;} */
    Object entity_add_tag(Object... args);

    /** Side: server | Area: entity_data | Rust: {@code fn entity_remove_tag(&mut self, entity: EntityRef, tag: &str) -> bool;} */
    Object entity_remove_tag(Object... args);
}
