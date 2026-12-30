package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityLeashBackendMut (3 methods).
 */
public interface EntityLeashBackendMut {
    /** Side: server | Area: entity_leash | Rust: {@code fn entity_leash_to(&mut self, entity: EntityRef, holder: EntityRef) -> bool;} */
    Object entity_leash_to(Object... args);

    /** Side: server | Area: entity_leash | Rust: {@code fn entity_leash_to_knot(&mut self, entity: EntityRef, pos: [i32; 3]) -> bool;} */
    Object entity_leash_to_knot(Object... args);

    /** Side: server | Area: entity_leash | Rust: {@code fn entity_detach_leash(&mut self, entity: EntityRef, drop_lead: bool) -> bool;} */
    Object entity_detach_leash(Object... args);
}
