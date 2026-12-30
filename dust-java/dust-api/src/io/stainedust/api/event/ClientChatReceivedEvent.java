package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientChatReceivedEvent {
    public static final String EVENT_ID = "ClientChatReceivedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code bool} */
    public boolean system;
    /** Rust: {@code bool} */
    public boolean overlay;
    /** Rust: {@code u128} */
    public Object sender;
    /** Rust: {@code Option < & 'a str >} */
    public Object chat_type;
    /** Rust: {@code Option < & 'a PlayerChatInfo >} */
    public Object player_message;
    /** Rust: {@code mut & 'a mut Text} */
    public Object message;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ClientChatReceivedEvent() {}
}
