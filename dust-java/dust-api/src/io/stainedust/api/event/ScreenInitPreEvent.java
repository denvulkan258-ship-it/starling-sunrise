package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenInitPreEvent {
    public static final String EVENT_ID = "ScreenInitPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code mut & 'a mut dyn ScreenWidgets} */
    public Object widgets;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenInitPreEvent() {}
}
