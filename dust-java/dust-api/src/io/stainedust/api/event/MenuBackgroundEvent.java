package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuBackgroundEvent {
    public static final String EVENT_ID = "MenuBackgroundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Option < f32 >} */
    public Object radius;

    public MenuBackgroundEvent() {}
}
