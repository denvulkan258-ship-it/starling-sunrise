package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ApplyEffectTickEvent {
    public static final String EVENT_ID = "ApplyEffectTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EffectKey} */
    public Object effect;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code i32} */
    public int amplifier;
    /** Rust: {@code LivingRef} */
    public Object holder;
    /** Rust: {@code f32} */
    public float health;
    /** Rust: {@code f32} */
    public float max_health;
    /** Rust: {@code Option < PlayerFood >} */
    public Object food;
    /** Rust: {@code & 'a [EffectKey]} */
    public Object active_effects;
    /** Rust: {@code bool} */
    public boolean keep;

    public ApplyEffectTickEvent() {}
}
