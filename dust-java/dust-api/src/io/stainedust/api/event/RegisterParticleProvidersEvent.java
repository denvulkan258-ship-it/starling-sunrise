package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterParticleProvidersEvent {
    public static final String EVENT_ID = "RegisterParticleProvidersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn ParticleProviders} */
    public Object providers;

    public RegisterParticleProvidersEvent() {}
}
