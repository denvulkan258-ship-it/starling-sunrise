package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientBreakProgressEvent {
    public static final String EVENT_ID = "ClientBreakProgressEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int breaker;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code i32} */
    public int progress;

    public ClientBreakProgressEvent() {}
}
