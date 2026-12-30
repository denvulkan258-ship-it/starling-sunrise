package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenRenderForegroundEvent {
    public static final String EVENT_ID = "ScreenRenderForegroundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn DrawContext} */
    public Object draw;
    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;

    public ScreenRenderForegroundEvent() {}
}
