package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockReceiveGameEvent {
    public static final String EVENT_ID = "BlockReceiveGameEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code & 'a str} */
    public String event;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockReceiveGameEvent() {}
}
