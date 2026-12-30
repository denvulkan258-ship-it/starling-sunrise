package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuLinksEvent {
    public static final String EVENT_ID = "MenuLinksEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut Vec < [i32 ; 3] >} */
    public Object links;

    public MenuLinksEvent() {}
}
