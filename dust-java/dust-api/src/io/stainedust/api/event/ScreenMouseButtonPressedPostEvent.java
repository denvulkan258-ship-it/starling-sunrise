package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenMouseButtonPressedPostEvent {
    public static final String EVENT_ID = "ScreenMouseButtonPressedPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code i32} */
    public int button;
    /** Rust: {@code u32} */
    public int modifiers;
    /** Rust: {@code bool} */
    public boolean double_click;
    /** Rust: {@code bool} */
    public boolean was_click_handled;
    /** Rust: {@code mut & 'a mut TriState} */
    public Object result;

    public ScreenMouseButtonPressedPostEvent() {}
}
