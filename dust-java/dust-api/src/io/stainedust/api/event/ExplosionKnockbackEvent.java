package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExplosionKnockbackEvent {
    public static final String EVENT_ID = "ExplosionKnockbackEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [f64 ; 3]} */
    public Object center;
    /** Rust: {@code & 'a [[i32 ; 3]]} */
    public Object blocks;
    /** Rust: {@code Option < u32 >} */
    public Object entity;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object knockback_velocity;

    public ExplosionKnockbackEvent() {}
}
