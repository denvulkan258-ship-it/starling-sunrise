package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerStatAwardEvent {
    public static final String EVENT_ID = "PlayerStatAwardEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code mut & 'a mut String} */
    public Object stat_type;
    /** Rust: {@code mut & 'a mut String} */
    public Object stat;
    /** Rust: {@code i32} */
    public int value;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerStatAwardEvent() {}
}
