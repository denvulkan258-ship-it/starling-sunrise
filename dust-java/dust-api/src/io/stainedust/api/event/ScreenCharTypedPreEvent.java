package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenCharTypedPreEvent {
    public static final String EVENT_ID = "ScreenCharTypedPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code char} */
    public Object c;
    /** Rust: {@code u32} */
    public int modifiers;
    /** Rust: {@code mut & 'a mut Option < mod_api :: client :: widgets :: TextEdit >} */
    public Object field;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ScreenCharTypedPreEvent() {}
}
