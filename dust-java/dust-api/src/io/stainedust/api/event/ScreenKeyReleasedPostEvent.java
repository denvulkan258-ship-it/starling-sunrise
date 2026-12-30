package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenKeyReleasedPostEvent {
    public static final String EVENT_ID = "ScreenKeyReleasedPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code & 'a str} */
    public String key;
    /** Rust: {@code u32} */
    public int modifiers;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenKeyReleasedPostEvent() {}
}
