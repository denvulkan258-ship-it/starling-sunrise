package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SignChangedEvent {
    public static final String EVENT_ID = "SignChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean front;
    /** Rust: {@code mut & 'a mut Vec < String >} */
    public Object lines;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public SignChangedEvent() {}
}
