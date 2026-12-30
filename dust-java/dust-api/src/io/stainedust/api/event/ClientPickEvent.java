package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientPickEvent {
    public static final String EVENT_ID = "ClientPickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code f32} */
    public float partial_tick;
    /** Rust: {@code [f64 ; 3]} */
    public Object origin;
    /** Rust: {@code Option < CrosshairTarget >} */
    public Object original;
    /** Rust: {@code Option < CrosshairTarget >} */
    public Object block_candidate;
    /** Rust: {@code Option < CrosshairTarget >} */
    public Object entity_candidate;
    /** Rust: {@code mut & 'a mut Option < CrosshairTarget >} */
    public Object result;

    public ClientPickEvent() {}
}
