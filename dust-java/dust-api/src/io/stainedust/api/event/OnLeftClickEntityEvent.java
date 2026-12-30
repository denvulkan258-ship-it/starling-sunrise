package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnLeftClickEntityEvent {
    public static final String EVENT_ID = "OnLeftClickEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code mod_api :: ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;

    public OnLeftClickEntityEvent() {}
}
