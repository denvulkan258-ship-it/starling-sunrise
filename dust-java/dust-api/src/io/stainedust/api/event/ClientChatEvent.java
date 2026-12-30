package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientChatEvent {
    public static final String EVENT_ID = "ClientChatEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int player_id;
    /** Rust: {@code u128} */
    public Object player_uuid;
    /** Rust: {@code & 'a str} */
    public String original_message;
    /** Rust: {@code mut & 'a mut String} */
    public Object message;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ClientChatEvent() {}
}
