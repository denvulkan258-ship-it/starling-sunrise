package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenOpeningEvent {
    public static final String EVENT_ID = "ScreenOpeningEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object current;
    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object new_;

    public ScreenOpeningEvent() {}
}
