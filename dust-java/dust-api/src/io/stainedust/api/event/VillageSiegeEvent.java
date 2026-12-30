package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class VillageSiegeEvent {
    public static final String EVENT_ID = "VillageSiegeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code [f64 ; 3]} */
    public Object attempted_pos;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public VillageSiegeEvent() {}
}
