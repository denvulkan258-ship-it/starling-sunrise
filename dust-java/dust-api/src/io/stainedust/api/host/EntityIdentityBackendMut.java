package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityIdentityBackendMut (3 methods).
 */
public interface EntityIdentityBackendMut {
    /** Side: server | Area: entity_identity | Rust: {@code fn entity_set_custom_name( &mut self, entity: EntityRef, name: Option<Text>, ) -> Result<bool, TextFormError>;} */
    Object entity_set_custom_name(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_set_custom_name_visible(&mut self, entity: EntityRef, visible: bool) -> bool;} */
    Object entity_set_custom_name_visible(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_uuid(&mut self, entity: EntityRef) -> Option<u128>;} */
    Object entity_uuid(Object... args);
}
