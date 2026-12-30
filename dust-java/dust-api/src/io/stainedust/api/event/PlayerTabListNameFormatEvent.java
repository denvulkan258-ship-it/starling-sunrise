package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerTabListNameFormatEvent {
    public static final String EVENT_ID = "PlayerTabListNameFormatEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object display_name;

    public PlayerTabListNameFormatEvent() {}
}
