package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class TimeSkipEvent {
    public static final String EVENT_ID = "TimeSkipEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i64} */
    public long from;
    /** Rust: {@code i64} */
    public long to;
    /** Rust: {@code & 'a str} */
    public String cause;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public TimeSkipEvent() {}
}
