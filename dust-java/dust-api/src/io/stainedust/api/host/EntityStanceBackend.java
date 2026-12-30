package io.stainedust.api.host;

/**
 * Sunrise host area interface: EntityStanceBackend (10 methods).
 */
public interface EntityStanceBackend {
    /** Side: both | Area: entity_stance | Rust: {@code fn entity_spectator(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_spectator(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_is_shift_key_down(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_shift_key_down(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_is_crouching(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_crouching(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_is_sprinting(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_sprinting(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_is_swimming(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_swimming(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_armor_stand_pose(&self, entity: EntityRef) -> Option<ArmorStandPose>;} */
    Object entity_armor_stand_pose(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_armor_stand_flags(&self, entity: EntityRef) -> Option<ArmorStandFlags>;} */
    Object entity_armor_stand_flags(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_pose(&self, entity: EntityRef) -> Option<&'static str>;} */
    Object entity_pose(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_main_arm(&self, entity: EntityRef) -> Option<MainHand>;} */
    Object entity_main_arm(Object... args);

    /** Side: both | Area: entity_stance | Rust: {@code fn entity_is_sitting(&self, entity: EntityRef) -> Option<bool>;} */
    Object entity_is_sitting(Object... args);
}
