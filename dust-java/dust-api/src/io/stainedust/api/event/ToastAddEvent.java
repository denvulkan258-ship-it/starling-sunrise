package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ToastAddEvent {
    public static final String EVENT_ID = "ToastAddEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ToastKind} */
    public Object kind;
    /** Rust: {@code mut & 'a mut Text} */
    public Object title;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object description;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ToastAddEvent() {}
}
