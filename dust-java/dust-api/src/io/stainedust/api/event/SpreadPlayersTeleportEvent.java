package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SpreadPlayersTeleportEvent {
    public static final String EVENT_ID = "SpreadPlayersTeleportEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code [f64 ; 3]} */
    public Object from;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object target;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public SpreadPlayersTeleportEvent() {}
}
