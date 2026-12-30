package io.stainedust.api.host;

/**
 * Sunrise host area interface: MinecartsBackend (12 methods).
 */
public interface MinecartsBackend {
    /** Side: server | Area: minecarts | Rust: {@code fn minecart_push(&self, cart: MinecartRef) -> Option<[f64; 3]>; /// Side: server. /// Which `AbstractMinecart` subclass the cart is. fn minecart_kind(&self, cart: MinecartRef) -> Option<MinecartKind>;} */
    Object minecart_push(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_max_speed(&self, cart: MinecartRef) -> Option<f64>;} */
    Object minecart_max_speed(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_is_on_rails(&self, cart: MinecartRef) -> Option<bool>;} */
    Object minecart_is_on_rails(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_flipped(&self, cart: MinecartRef) -> Option<bool>;} */
    Object minecart_flipped(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_damage(&self, cart: MinecartRef) -> Option<f32>;} */
    Object minecart_damage(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_hurt_time(&self, cart: MinecartRef) -> Option<i32>;} */
    Object minecart_hurt_time(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_custom_display_block(&self, cart: MinecartRef) -> Option<Option<BlockState>>;} */
    Object minecart_custom_display_block(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_display_offset(&self, cart: MinecartRef) -> Option<i32>;} */
    Object minecart_display_offset(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_fuel(&self, cart: MinecartRef) -> Option<i32>;} */
    Object minecart_fuel(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_fuse(&self, cart: MinecartRef) -> Option<i32>;} */
    Object minecart_fuse(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_hopper_enabled(&self, cart: MinecartRef) -> Option<bool>;} */
    Object minecart_hopper_enabled(Object... args);

    /** Side: server | Area: minecarts | Rust: {@code fn minecart_command(&self, cart: MinecartRef) -> Option<String>;} */
    Object minecart_command(Object... args);
}
