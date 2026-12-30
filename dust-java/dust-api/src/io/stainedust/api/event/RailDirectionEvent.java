package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RailDirectionEvent {
    public static final String EVENT_ID = "RailDirectionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code Option < EntityRef >} */
    public Object cart;
    /** Rust: {@code mut & 'a mut RailShape} */
    public Object shape;

    public RailDirectionEvent() {}
}
