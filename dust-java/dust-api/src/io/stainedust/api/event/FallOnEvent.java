package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FallOnEvent {
    public static final String EVENT_ID = "FallOnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code f64} */
    public double distance;
    /** Rust: {@code mut & 'a mut Vec < LandingWrite >} */
    public Object writes;
    /** Rust: {@code f32} */
    public float damage_multiplier;

    public FallOnEvent() {}
}
