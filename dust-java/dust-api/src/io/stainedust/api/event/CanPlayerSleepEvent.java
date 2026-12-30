package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanPlayerSleepEvent {
    public static final String EVENT_ID = "CanPlayerSleepEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut Option < String >} */
    public Object problem;

    public CanPlayerSleepEvent() {}
}
