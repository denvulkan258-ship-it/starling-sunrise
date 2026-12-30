package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EffectParticleModificationEvent {
    public static final String EVENT_ID = "EffectParticleModificationEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LivingRef} */
    public Object entity;
    /** Rust: {@code & 'a ActiveEffect} */
    public Object effect;
    /** Rust: {@code & 'a ParticleOptions} */
    public Object original_particle;
    /** Rust: {@code mut & 'a mut Option < ParticleOptions >} */
    public Object particle;
    /** Rust: {@code bool} */
    public boolean visible;

    public EffectParticleModificationEvent() {}
}
