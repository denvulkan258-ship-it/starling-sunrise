package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class StepOnEvent {
    public static final String EVENT_ID = "StepOnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean stepping_carefully;
    /** Rust: {@code [[f64 ; 3] ; 2]} */
    public Object bounds;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object movement;

    public StepOnEvent() {}
}
