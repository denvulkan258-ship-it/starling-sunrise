package io.stainedust.api.host;

/**
 * Sunrise host area interface: LivingBackend (37 methods).
 */
public interface LivingBackend {
    /** Side: both | Area: living | Rust: {@code fn living_effect(&self, living: LivingRef, effect: EffectKey) -> Option<ActiveEffect>;} */
    Object living_effect(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_visit_effects( &self, living: LivingRef, visit: &mut dyn FnMut(ActiveEffect) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object living_visit_effects(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_potion_affected(&self, living: LivingRef, effect: EffectKey) -> bool;} */
    Object living_potion_affected(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_gliding_ticks(&self, living: LivingRef) -> Option<i32>;} */
    Object living_gliding_ticks(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_is_gliding(&self, living: LivingRef) -> Option<bool>;} */
    Object living_is_gliding(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_is_sleeping(&self, living: LivingRef) -> Option<bool>;} */
    Object living_is_sleeping(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_sleeping_pos(&self, living: LivingRef) -> Option<[i32; 3]>; /// Side: both. /// Whether the entity jumps (`LivingEntity.isJumping`; Paper's /// `LivingEntity#isJumping`): the player in place answers from their /// own jump state. The guests' jump is their client's, and a mob has no /// jump controller in the game's own AI, so both read false. None for /// an armor stand or the dragon. fn living_is_jumping(&self, living: LivingRef) -> Option<bool>;} */
    Object living_sleeping_pos(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_no_jump_delay(&self, living: LivingRef) -> Option<i32>;} */
    Object living_no_jump_delay(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_is_climbing(&self, living: LivingRef) -> Option<bool>;} */
    Object living_is_climbing(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_baby(&self, living: LivingRef) -> Option<bool>;} */
    Object living_baby(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_health(&self, living: LivingRef) -> Option<f32>;} */
    Object living_health(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_absorption(&self, living: LivingRef) -> Option<f32>;} */
    Object living_absorption(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_max_health(&self, living: LivingRef) -> Option<f32>;} */
    Object living_max_health(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_alive(&self, living: LivingRef) -> Option<bool>;} */
    Object living_alive(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_kill_credit(&self, living: LivingRef) -> Option<EntityRef>;} */
    Object living_kill_credit(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_last_attacker(&self, living: LivingRef) -> Option<EntityRef>;} */
    Object living_last_attacker(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_last_hurt_mob(&self, living: LivingRef) -> Option<(EntityRef, i32)>;} */
    Object living_last_hurt_mob(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_has_line_of_sight(&self, living: LivingRef, target: EntityRef) -> Option<bool>;} */
    Object living_has_line_of_sight(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_attribute_value(&self, living: LivingRef, id: &str) -> Option<f64>;} */
    Object living_attribute_value(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_attribute_base(&self, living: LivingRef, id: &str) -> Option<f64>;} */
    Object living_attribute_base(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_visit_attributes( &self, living: LivingRef, visit: &mut dyn for<'a> FnMut(&'a str) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object living_visit_attributes(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_visit_attribute_modifiers( &self, living: LivingRef, id: &str, visit: &mut dyn for<'a> FnMut(AttributeModifierView<'a>) -> core::ops::ControlFlow<()>, ) -> Result<core::ops::ControlFlow<()>, EntityReadError>;} */
    Object living_visit_attribute_modifiers(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_equipment( &self, living: LivingRef, slot: EquipmentSlot, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object living_equipment(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_hand_item( &self, living: LivingRef, hand: Hand, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object living_hand_item(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_weapon_item( &self, living: LivingRef, read: &mut dyn for<'a> FnMut(ItemStackView<'a>), ) -> Option<()>;} */
    Object living_weapon_item(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_equipment_drop_chance(&self, living: LivingRef, slot: EquipmentSlot) -> Option<f32>;} */
    Object living_equipment_drop_chance(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_is_tamed(&self, living: LivingRef) -> Option<bool>;} */
    Object living_is_tamed(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_player(&self, living: LivingRef) -> Option<PlayerRef>;} */
    Object living_player(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_owner(&self, living: LivingRef) -> Option<u128>;} */
    Object living_owner(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_item_use_remaining(&self, living: LivingRef) -> Option<i32>;} */
    Object living_item_use_remaining(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_used_item_hand(&self, living: LivingRef) -> Option<Hand>;} */
    Object living_used_item_hand(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_is_blocking(&self, living: LivingRef) -> Option<bool>;} */
    Object living_is_blocking(Object... args);

    /** Side: both | Area: living | Rust: {@code fn living_dimensions_for_pose(&self, living: LivingRef, pose: Pose) -> Option<[f64; 3]>; /// Side: server. /// `Entity.canUsePortal`: the engine's one gate for a player, /// `player_can_use_portal` (`Entity.canUsePortal(false)`: alive, nobody's /// passenger — and not asleep, vanilla `LivingEntity.canUsePortal`'s /// `isSleeping` half; a parity fix: the client's portal entry used to /// skip it), a guest's the same rule over their body and vehicle, a /// mob's walk gate (`mob_can_use_portal`, 's read: not a boss that /// never travels, not a creaking bound to its heart, not asleep in its /// bed, and riding nothing). None for /// a stale handle, an armor stand or the dragon: the portal walk /// carries neither as its own traveller. fn living_can_use_portal(&self, living: LivingRef) -> Option<bool>;} */
    Object living_dimensions_for_pose(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_in_melee_range(&self, living: LivingRef, target: EntityRef) -> Option<bool>;} */
    Object living_in_melee_range(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_can_freeze(&self, living: LivingRef) -> Option<bool>;} */
    Object living_can_freeze(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_can_breathe_underwater(&self, living: LivingRef) -> Option<bool>;} */
    Object living_can_breathe_underwater(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_bed_orientation(&self, living: LivingRef) -> Option<Direction>;} */
    Object living_bed_orientation(Object... args);
}
