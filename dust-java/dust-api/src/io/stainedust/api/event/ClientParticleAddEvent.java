package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientParticleAddEvent {
    public static final String EVENT_ID = "ClientParticleAddEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ParticleOptions} */
    public Object options;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object velocity;
    /** Rust: {@code bool} */
    public boolean override_limiter;
    /** Rust: {@code bool} */
    public boolean always_show;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ClientParticleAddEvent() {}
}
