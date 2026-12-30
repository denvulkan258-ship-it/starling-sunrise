package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RaidStateChangeEvent {
    public static final String EVENT_ID = "RaidStateChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: RaidRef} */
    public Object raid;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String state;

    public RaidStateChangeEvent() {}
}
