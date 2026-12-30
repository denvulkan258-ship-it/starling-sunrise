package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidLevelChangeEvent {
    public static final String EVENT_ID = "FluidLevelChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String fluid;
    /** Rust: {@code i32} */
    public int from;
    /** Rust: {@code i32} */
    public int to;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public FluidLevelChangeEvent() {}
}
