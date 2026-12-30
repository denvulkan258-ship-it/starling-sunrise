package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerLoginEvent {
    public static final String EVENT_ID = "PlayerLoginEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object reason;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerLoginEvent() {}
}
