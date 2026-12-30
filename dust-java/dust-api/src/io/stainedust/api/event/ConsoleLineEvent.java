package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ConsoleLineEvent {
    public static final String EVENT_ID = "ConsoleLineEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String level;
    /** Rust: {@code & 'a str} */
    public String thread;
    /** Rust: {@code & 'a str} */
    public String message;
    /** Rust: {@code u64} */
    public long dropped;

    public ConsoleLineEvent() {}
}
