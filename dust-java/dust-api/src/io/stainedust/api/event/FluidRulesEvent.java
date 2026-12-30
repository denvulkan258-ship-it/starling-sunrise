package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidRulesEvent {
    public static final String EVENT_ID = "FluidRulesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String fluid;
    /** Rust: {@code i32} */
    public int tick_delay;
    /** Rust: {@code i32} */
    public int drop_off;
    /** Rust: {@code i32} */
    public int slope_find_distance;
    /** Rust: {@code bool} */
    public boolean converts_to_source;

    public FluidRulesEvent() {}
}
