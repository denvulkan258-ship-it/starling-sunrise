package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenCharTypedPostEvent {
    public static final String EVENT_ID = "ScreenCharTypedPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code char} */
    public Object c;
    /** Rust: {@code u32} */
    public int modifiers;

    public ScreenCharTypedPostEvent() {}
}
