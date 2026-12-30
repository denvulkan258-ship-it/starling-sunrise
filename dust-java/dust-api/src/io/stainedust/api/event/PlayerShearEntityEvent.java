package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerShearEntityEvent {
    public static final String EVENT_ID = "PlayerShearEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code i32} */
    public int entity_id;
    /** Rust: {@code bool} */
    public boolean off_hand;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerShearEntityEvent() {}
}
