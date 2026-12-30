package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnEntitySwingEvent {
    public static final String EVENT_ID = "OnEntitySwingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code Hand} */
    public Object hand;

    public OnEntitySwingEvent() {}
}
