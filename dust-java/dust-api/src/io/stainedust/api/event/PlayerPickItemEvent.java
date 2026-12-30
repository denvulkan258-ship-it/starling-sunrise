package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerPickItemEvent {
    public static final String EVENT_ID = "PlayerPickItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code bool} */
    public boolean from_entity;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code i32} */
    public int entity_id;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerPickItemEvent() {}
}
