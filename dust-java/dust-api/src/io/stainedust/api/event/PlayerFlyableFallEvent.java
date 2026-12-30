package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerFlyableFallEvent {
    public static final String EVENT_ID = "PlayerFlyableFallEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code f64} */
    public double distance;
    /** Rust: {@code f32} */
    public float multiplier;

    public PlayerFlyableFallEvent() {}
}
