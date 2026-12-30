package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExplosionDetonateEvent {
    public static final String EVENT_ID = "ExplosionDetonateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [f64 ; 3]} */
    public Object center;
    /** Rust: {@code mut & 'a mut Vec < EntityRef >} */
    public Object entities;
    /** Rust: {@code mut & 'a mut Vec < [i32 ; 3] >} */
    public Object blocks;

    public ExplosionDetonateEvent() {}
}
