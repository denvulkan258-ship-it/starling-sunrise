package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingKnockbackEvent {
    public static final String EVENT_ID = "LivingKnockbackEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code i32} */
    public int attacker;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object attacker_main;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object attacker_off;
    /** Rust: {@code i32} */
    public int kill_credit;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object kill_credit_main;
    /** Rust: {@code f32} */
    public float strength;
    /** Rust: {@code f64} */
    public double x;
    /** Rust: {@code f64} */
    public double z;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingKnockbackEvent() {}
}
