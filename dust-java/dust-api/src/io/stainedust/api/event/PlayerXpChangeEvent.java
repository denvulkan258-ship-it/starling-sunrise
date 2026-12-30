package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerXpChangeEvent {
    public static final String EVENT_ID = "PlayerXpChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code i32} */
    public int amount;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerXpChangeEvent() {}
}
