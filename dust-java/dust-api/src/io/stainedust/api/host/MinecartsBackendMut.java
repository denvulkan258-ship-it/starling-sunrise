package io.stainedust.api.host;

/**
 * Sunrise host area interface: MinecartsBackendMut (10 methods).
 */
public interface MinecartsBackendMut {
    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_push(&mut self, cart: MinecartRef, push: [f64; 3]) -> bool;} */
    Object minecart_set_push(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_flipped(&mut self, cart: MinecartRef, flipped: bool) -> bool;} */
    Object minecart_set_flipped(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_damage(&mut self, cart: MinecartRef, damage: f32) -> bool;} */
    Object minecart_set_damage(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_hurt_time(&mut self, cart: MinecartRef, ticks: i32) -> bool;} */
    Object minecart_set_hurt_time(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_custom_display_block( &mut self, cart: MinecartRef, state: Option<BlockState>, ) -> bool;} */
    Object minecart_set_custom_display_block(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_display_offset(&mut self, cart: MinecartRef, offset: i32) -> bool;} */
    Object minecart_set_display_offset(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_fuel(&mut self, cart: MinecartRef, fuel: i32) -> bool;} */
    Object minecart_set_fuel(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_prime_fuse(&mut self, cart: MinecartRef) -> bool;} */
    Object minecart_prime_fuse(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_hopper_enabled(&mut self, cart: MinecartRef, enabled: bool) -> bool;} */
    Object minecart_set_hopper_enabled(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_set_command(&mut self, cart: MinecartRef, command: &str) -> bool;} */
    Object minecart_set_command(Object... args);
}
