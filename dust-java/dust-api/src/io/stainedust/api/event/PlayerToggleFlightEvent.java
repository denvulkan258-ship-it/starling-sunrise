package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerToggleFlightEvent {
    public static final String EVENT_ID = "PlayerToggleFlightEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code bool} */
    public boolean flying;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerToggleFlightEvent() {}
}
