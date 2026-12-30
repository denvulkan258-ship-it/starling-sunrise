package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PistonPreEvent {
    public static final String EVENT_ID = "PistonPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object piston;
    /** Rust: {@code [i32 ; 3]} */
    public Object direction;
    /** Rust: {@code bool} */
    public boolean extending;
    /** Rust: {@code & 'a [BlockPos]} */
    public Object push;
    /** Rust: {@code & 'a [BlockPos]} */
    public Object destroy;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PistonPreEvent() {}
}
