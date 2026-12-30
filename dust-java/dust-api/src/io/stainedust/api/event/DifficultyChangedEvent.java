package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DifficultyChangedEvent {
    public static final String EVENT_ID = "DifficultyChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String from;
    /** Rust: {@code & 'a str} */
    public String to;

    public DifficultyChangedEvent() {}
}
