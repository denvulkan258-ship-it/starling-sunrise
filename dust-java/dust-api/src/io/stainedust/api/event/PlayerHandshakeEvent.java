package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerHandshakeEvent {
    public static final String EVENT_ID = "PlayerHandshakeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut String} */
    public Object requested_host;
    /** Rust: {@code u16} */
    public int requested_port;
    /** Rust: {@code i32} */
    public int protocol_version;
    /** Rust: {@code Option < & 'a str >} */
    public Object peer_ip;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object reason;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerHandshakeEvent() {}
}
