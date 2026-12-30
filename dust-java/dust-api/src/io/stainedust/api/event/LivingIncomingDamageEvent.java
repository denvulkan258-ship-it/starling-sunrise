package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingIncomingDamageEvent {
    public static final String EVENT_ID = "LivingIncomingDamageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code & 'a Victim} */
    public Object victim;
    /** Rust: {@code Option < & 'a ItemStackView < 'a > >} */
    public Object weapon;
    /** Rust: {@code Option < & 'a ItemStackView < 'a > >} */
    public Object causing_weapon;
    /** Rust: {@code mod_api :: DamageContainer < 'a >} */
    public Object container;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingIncomingDamageEvent() {}
}
