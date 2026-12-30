package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ChatRecipientEvent {
    public static final String EVENT_ID = "ChatRecipientEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object sender;
    /** Rust: {@code & 'a str} */
    public String sender_name;
    /** Rust: {@code & 'a str} */
    public String message;
    /** Rust: {@code u128} */
    public Object recipient;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ChatRecipientEvent() {}
}
