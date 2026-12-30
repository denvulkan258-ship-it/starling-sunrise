package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDamagePreEvent {
    public static final String EVENT_ID = "LivingDamagePreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code mod_api :: DamageContainer < 'a >} */
    public Object container;

    public LivingDamagePreEvent() {}
}
