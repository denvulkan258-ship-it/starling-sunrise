package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class VanillaGameEventEvent {
    public static final String EVENT_ID = "VanillaGameEventEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String event;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code Option < u32 >} */
    public Object cause;
    /** Rust: {@code Option < BlockState >} */
    public Object affected_state;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public VanillaGameEventEvent() {}
}
