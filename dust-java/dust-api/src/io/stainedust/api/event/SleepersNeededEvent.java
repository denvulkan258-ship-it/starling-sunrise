package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SleepersNeededEvent {
    public static final String EVENT_ID = "SleepersNeededEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int percentage;
    /** Rust: {@code i64} */
    public long active;
    /** Rust: {@code i64} */
    public long needed;

    public SleepersNeededEvent() {}
}
