package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidPassageEvent {
    public static final String EVENT_ID = "FluidPassageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code & 'a str} */
    public String fluid;
    /** Rust: {@code BlockPos} */
    public Object from;
    /** Rust: {@code BlockState} */
    public Object from_state;
    /** Rust: {@code Direction} */
    public Object direction;
    /** Rust: {@code BlockPos} */
    public Object to;
    /** Rust: {@code BlockState} */
    public Object to_state;
    /** Rust: {@code bool} */
    public boolean passes;

    public FluidPassageEvent() {}
}
