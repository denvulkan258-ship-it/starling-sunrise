package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityIdentityBackend (12 methods).
 */
public interface EntityIdentityBackend {
    /** Side: both | Area: entity_identity | Rust: {@code fn entity_name(&self, entity: EntityRef) -> Option<String>;} */
    Object entity_name(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_custom_name(&self, entity: EntityRef) -> Result<Option<Text>, TextFormError>;} */
    Object entity_custom_name(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_custom_name_visible(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_custom_name_visible(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_classification(&self, entity: EntityRef) -> Option<MobCategory>;} */
    Object entity_classification(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_visit_trackers( &self, entity: EntityRef, visit: &mut dyn FnMut(PlayerRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object entity_visit_trackers(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_kind(&self, entity: EntityRef) -> Option<EntityTypeKey>;} */
    Object entity_kind(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_level(&self, entity: EntityRef) -> Option<LevelRef>;} */
    Object entity_level(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_owner(&self, entity: EntityRef) -> Option<EntityRef>;} */
    Object entity_owner(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_is_multipart(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_multipart(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_pick_result(&self, entity: EntityRef) -> Option<ItemStack>;} */
    Object entity_pick_result(Object... args);

    /** Side: both | Area: entity_identity | Rust: {@code fn entity_visit_parts( &self, entity: EntityRef, visit: &mut dyn FnMut(EntityRef) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object entity_visit_parts(Object... args);

    /** Side: server | Area: entity_identity | Rust: {@code fn entity_sound_source(&self, entity: EntityRef) -> Option<SoundSource>;} */
    Object entity_sound_source(Object... args);
}
