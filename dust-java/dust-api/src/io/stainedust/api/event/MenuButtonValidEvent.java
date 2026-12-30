package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuButtonValidEvent {
    public static final String EVENT_ID = "MenuButtonValidEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code Option < & 'a str >} */
    public Object block;
    /** Rust: {@code i32} */
    public int id;

    public MenuButtonValidEvent() {}
}
