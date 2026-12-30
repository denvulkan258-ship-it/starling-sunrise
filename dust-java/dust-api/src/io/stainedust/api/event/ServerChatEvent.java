package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ServerChatEvent {
    public static final String EVENT_ID = "ServerChatEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int player_id;
    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String username;
    /** Rust: {@code & 'a str} */
    public String raw_text;
    /** Rust: {@code mut & 'a mut Text} */
    public Object message;
    /** Rust: {@code mut & 'a mut Vec < Text >} */
    public Object replies;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ServerChatEvent() {}
}
