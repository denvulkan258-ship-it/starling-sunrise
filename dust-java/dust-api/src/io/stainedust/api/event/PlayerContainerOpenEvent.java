package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerContainerOpenEvent {
    public static final String EVENT_ID = "PlayerContainerOpenEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String menu_type;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code Option < mod_api :: MenuRef >} */
    public Object menu;

    public PlayerContainerOpenEvent() {}
}
