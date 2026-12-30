package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenInitPostEvent {
    public static final String EVENT_ID = "ScreenInitPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code mut & 'a mut dyn ScreenWidgets} */
    public Object widgets;

    public ScreenInitPostEvent() {}
}
