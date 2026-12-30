package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenTransparentBackgroundEvent {
    public static final String EVENT_ID = "ScreenTransparentBackgroundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String screen;
    /** Rust: {@code mut & 'a mut dyn DrawContext} */
    public Object batch;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenTransparentBackgroundEvent() {}
}
