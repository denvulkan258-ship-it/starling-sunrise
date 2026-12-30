package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuExtraDataEvent {
    public static final String EVENT_ID = "MenuExtraDataEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;

    public MenuExtraDataEvent() {}
}
