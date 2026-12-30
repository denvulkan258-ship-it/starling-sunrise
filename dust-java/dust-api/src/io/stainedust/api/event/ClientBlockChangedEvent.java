package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientBlockChangedEvent {
    public static final String EVENT_ID = "ClientBlockChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object old;
    /** Rust: {@code BlockState} */
    public Object new_;
    /** Rust: {@code bool} */
    public boolean predicted;

    public ClientBlockChangedEvent() {}
}
