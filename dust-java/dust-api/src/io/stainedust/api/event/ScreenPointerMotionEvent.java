package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenPointerMotionEvent {
    public static final String EVENT_ID = "ScreenPointerMotionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code [f64 ; 2]} */
    public Object delta;

    public ScreenPointerMotionEvent() {}
}
