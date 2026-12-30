package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class KeyMappingPreEvent {
    public static final String EVENT_ID = "KeyMappingPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String mapping;
    /** Rust: {@code bool} */
    public boolean pressed;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public KeyMappingPreEvent() {}
}
