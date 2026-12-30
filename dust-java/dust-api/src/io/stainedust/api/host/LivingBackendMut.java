package io.stainedust.api.host;

/**
 * Sunrise host area interface: LivingBackendMut (37 methods).
 */
public interface LivingBackendMut {
    /** Side: server | Area: living | Rust: {@code fn living_knockback(&mut self, living: LivingRef, strength: f64, direction: [f64; 2]) -> bool;} */
    Object living_knockback(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_apply_consume_effect( &mut self, living: LivingRef, stack: &ItemStack, index: usize, ) -> Result<Option<bool>, StackWriteError>;} */
    Object living_apply_consume_effect(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_add_effect(&mut self, living: LivingRef, effect: &ActiveEffect) -> bool;} */
    Object living_add_effect(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_remove_effect(&mut self, living: LivingRef, effect: EffectKey) -> bool;} */
    Object living_remove_effect(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_remove_all_effects(&mut self, living: LivingRef) -> bool;} */
    Object living_remove_all_effects(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_start_gliding(&mut self, living: LivingRef) -> bool;} */
    Object living_start_gliding(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_stop_gliding(&mut self, living: LivingRef) -> bool;} */
    Object living_stop_gliding(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_start_sleeping(&mut self, living: LivingRef, pos: [i32; 3]) -> bool;} */
    Object living_start_sleeping(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_stop_sleeping(&mut self, living: LivingRef) -> bool;} */
    Object living_stop_sleeping(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_sleeping_pos(&mut self, living: LivingRef, pos: [i32; 3]) -> bool;} */
    Object living_set_sleeping_pos(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_clear_sleeping_pos(&mut self, living: LivingRef) -> bool;} */
    Object living_clear_sleeping_pos(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_is_jumping(&mut self, living: LivingRef, jumping: bool) -> bool;} */
    Object living_set_is_jumping(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_health(&mut self, living: LivingRef, health: f32) -> bool;} */
    Object living_set_health(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_absorption(&mut self, living: LivingRef, amount: f32) -> bool;} */
    Object living_set_absorption(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_heal(&mut self, living: LivingRef, amount: f32) -> bool;} */
    Object living_heal(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_random_teleport( &mut self, living: LivingRef, at: [f64; 3], avoid: Option<&str>, ) -> bool;} */
    Object living_random_teleport(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_add_attribute_modifier( &mut self, living: LivingRef, attribute: &str, modifier: AttributeModifier, lifetime: ModifierLifetime, ) -> bool;} */
    Object living_add_attribute_modifier(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_replace_attribute_modifier( &mut self, living: LivingRef, attribute: &str, modifier: AttributeModifier, lifetime: ModifierLifetime, ) -> bool;} */
    Object living_replace_attribute_modifier(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_remove_attribute_modifier( &mut self, living: LivingRef, attribute: &str, id: &Identifier, ) -> bool;} */
    Object living_remove_attribute_modifier(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_attribute_base(&mut self, living: LivingRef, attribute: &str, base: f64) -> bool;} */
    Object living_set_attribute_base(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_equipment( &mut self, living: LivingRef, slot: EquipmentSlot, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;} */
    Object living_set_equipment(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_hand_item( &mut self, living: LivingRef, hand: Hand, stack: Option<ItemStack>, ) -> Result<bool, StackWriteError>;} */
    Object living_set_hand_item(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_hurt_and_break( &mut self, living: LivingRef, slot: EquipmentSlot, amount: i32, ) -> Option<ItemStack>;} */
    Object living_hurt_and_break(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_drop( &mut self, living: LivingRef, stack: ItemStack, throw_randomly: bool, include_thrower_name: bool, ) -> Result<Option<EntityRef>, StackWriteError>;} */
    Object living_drop(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_swing(&mut self, living: LivingRef, hand: Hand, send_to_self: bool) -> bool;} */
    Object living_swing(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_arrow_count(&mut self, living: LivingRef) -> Option<i32>;} */
    Object living_arrow_count(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_arrow_count(&mut self, living: LivingRef, count: i32) -> bool;} */
    Object living_set_arrow_count(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_stinger_count(&mut self, living: LivingRef) -> Option<i32>;} */
    Object living_stinger_count(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_stinger_count(&mut self, living: LivingRef, count: i32) -> bool;} */
    Object living_set_stinger_count(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_arrow_removal_ticks(&mut self, living: LivingRef, ticks: i32) -> bool;} */
    Object living_set_arrow_removal_ticks(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_stinger_removal_ticks(&mut self, living: LivingRef, ticks: i32) -> bool;} */
    Object living_set_stinger_removal_ticks(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_item_use_remaining(&mut self, living: LivingRef, ticks: i32) -> bool;} */
    Object living_set_item_use_remaining(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_start_using_item(&mut self, living: LivingRef, hand: Hand) -> bool;} */
    Object living_start_using_item(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_release_using_item(&mut self, living: LivingRef) -> bool;} */
    Object living_release_using_item(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_waypoint_style(&mut self, living: LivingRef, style: &Identifier) -> bool;} */
    Object living_set_waypoint_style(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_waypoint_color(&mut self, living: LivingRef, rgb: Option<u32>) -> bool;} */
    Object living_set_waypoint_color(Object... args);

    /** Side: server | Area: living | Rust: {@code fn living_set_riptiding( &mut self, living: LivingRef, ticks: i32, damage: f32, stack: Option<&ItemStack>, ) -> bool;} */
    Object living_set_riptiding(Object... args);
}
