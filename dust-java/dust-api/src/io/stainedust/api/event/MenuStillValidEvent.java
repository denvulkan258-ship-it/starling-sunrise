package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuStillValidEvent {
    public static final String EVENT_ID = "MenuStillValidEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code [f64 ; 3]} */
    public Object eye;
    /** Rust: {@code Option < MenuOpeningItem >} */
    public Object opening_item;
    /** Rust: {@code bool} */
    public boolean valid;

    public MenuStillValidEvent() {}
}
