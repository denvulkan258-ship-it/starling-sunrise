package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuClickedEvent {
    public static final String EVENT_ID = "MenuClickedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code u128} */
    public Object uuid;
    /** Rust: {@code i32} */
    public int window;
    /** Rust: {@code i32} */
    public int slot;
    /** Rust: {@code i32} */
    public int button;
    /** Rust: {@code i32} */
    public int mode;

    public MenuClickedEvent() {}
}
