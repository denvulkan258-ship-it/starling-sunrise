package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenshotEvent {
    public static final String EVENT_ID = "ScreenshotEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut ScreenshotImage} */
    public Object image;
    /** Rust: {@code mut & 'a mut String} */
    public Object file_name;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object message;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenshotEvent() {}
}
