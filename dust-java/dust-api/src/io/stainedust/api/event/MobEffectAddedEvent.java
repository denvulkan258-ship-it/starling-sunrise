package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MobEffectAddedEvent {
    public static final String EVENT_ID = "MobEffectAddedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LivingRef} */
    public Object entity;
    /** Rust: {@code Option < & 'a ActiveEffect >} */
    public Object old_effect;
    /** Rust: {@code & 'a ActiveEffect} */
    public Object new_effect;
    /** Rust: {@code Option < EntityRef >} */
    public Object source;

    public MobEffectAddedEvent() {}
}
