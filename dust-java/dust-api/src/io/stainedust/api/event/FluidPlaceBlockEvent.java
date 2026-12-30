package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidPlaceBlockEvent {
    public static final String EVENT_ID = "FluidPlaceBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockPos} */
    public Object liquid_pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code mut & 'a mut BlockState} */
    public Object new_state;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public FluidPlaceBlockEvent() {}
}
