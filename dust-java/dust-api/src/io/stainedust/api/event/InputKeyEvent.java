package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class InputKeyEvent {
    public static final String EVENT_ID = "InputKeyEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String key;
    /** Rust: {@code Option < & 'a str >} */
    public Object layout_key;
    /** Rust: {@code u32} */
    public int raw_code;
    /** Rust: {@code mod_api :: KeyAction} */
    public Object action;
    /** Rust: {@code u32} */
    public int modifiers;

    public InputKeyEvent() {}
}
