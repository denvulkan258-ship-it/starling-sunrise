package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerLoginProfileEvent {
    public static final String EVENT_ID = "PlayerLoginProfileEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mut & 'a mut Vec < mod_api :: AccountProfileProperty >} */
    public Object properties;

    public PlayerLoginProfileEvent() {}
}
