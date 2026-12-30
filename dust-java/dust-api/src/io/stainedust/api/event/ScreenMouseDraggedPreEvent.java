package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenMouseDraggedPreEvent {
    public static final String EVENT_ID = "ScreenMouseDraggedPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code i32} */
    public int button;
    /** Rust: {@code [f32 ; 2]} */
    public Object delta;
    /** Rust: {@code u32} */
    public int modifiers;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenMouseDraggedPreEvent() {}
}
