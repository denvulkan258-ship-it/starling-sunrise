package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AnvilDamagedEvent {
    public static final String EVENT_ID = "AnvilDamagedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String from;
    /** Rust: {@code & 'a str} */
    public String to;

    public AnvilDamagedEvent() {}
}
