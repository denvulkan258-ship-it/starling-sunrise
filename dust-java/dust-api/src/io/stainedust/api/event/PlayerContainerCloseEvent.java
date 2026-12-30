package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerContainerCloseEvent {
    public static final String EVENT_ID = "PlayerContainerCloseEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String menu_type;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code Option < mod_api :: MenuRef >} */
    public Object menu;

    public PlayerContainerCloseEvent() {}
}
