package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LightningStrikeEvent {
    public static final String EVENT_ID = "LightningStrikeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String cause;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LightningStrikeEvent() {}
}
