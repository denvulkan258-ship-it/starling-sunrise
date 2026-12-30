package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenMouseMovedPreEvent {
    public static final String EVENT_ID = "ScreenMouseMovedPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code [f32 ; 2]} */
    public Object delta;
    /** Rust: {@code u32} */
    public int modifiers;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenMouseMovedPreEvent() {}
}
