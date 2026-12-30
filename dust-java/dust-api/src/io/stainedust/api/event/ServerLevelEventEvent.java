package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ServerLevelEventEvent {
    public static final String EVENT_ID = "ServerLevelEventEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int id;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code i32} */
    public int data;
    /** Rust: {@code bool} */
    public boolean global;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ServerLevelEventEvent() {}
}
