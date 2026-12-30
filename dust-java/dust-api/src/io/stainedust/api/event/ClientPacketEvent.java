package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientPacketEvent {
    public static final String EVENT_ID = "ClientPacketEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ClientPacket < 'a >} */
    public Object packet;

    public ClientPacketEvent() {}
}
