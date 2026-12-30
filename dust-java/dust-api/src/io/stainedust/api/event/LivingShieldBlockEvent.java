package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingShieldBlockEvent {
    public static final String EVENT_ID = "LivingShieldBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code f32} */
    public float damage;
    /** Rust: {@code bool} */
    public boolean original_blocked;
    /** Rust: {@code mut & 'a mut ShieldBlock} */
    public Object block;

    public LivingShieldBlockEvent() {}
}
