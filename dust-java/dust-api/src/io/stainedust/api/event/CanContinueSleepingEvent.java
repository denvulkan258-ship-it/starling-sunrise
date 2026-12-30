package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanContinueSleepingEvent {
    public static final String EVENT_ID = "CanContinueSleepingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code Option < SleepProblem >} */
    public Object problem;

    public CanContinueSleepingEvent() {}
}
