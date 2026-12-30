package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerStartTrackingEvent {
    public static final String EVENT_ID = "PlayerStartTrackingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code u128} */
    public Object uuid;
    /** Rust: {@code & 'a str} */
    public String kind;

    public PlayerStartTrackingEvent() {}
}
