package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SleepFinishedTimeEvent {
    public static final String EVENT_ID = "SleepFinishedTimeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i64} */
    public long current;
    /** Rust: {@code i64} */
    public long new_time;
    /** Rust: {@code mut & 'a mut ClockAdjustment} */
    public Object adjustment;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public SleepFinishedTimeEvent() {}
}
