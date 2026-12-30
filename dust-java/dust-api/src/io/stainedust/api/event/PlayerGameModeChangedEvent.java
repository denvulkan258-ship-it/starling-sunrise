package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerGameModeChangedEvent {
    public static final String EVENT_ID = "PlayerGameModeChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code GameMode} */
    public Object from;
    /** Rust: {@code mut & 'a mut GameMode} */
    public Object to;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerGameModeChangedEvent() {}
}
