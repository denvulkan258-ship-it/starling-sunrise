package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientLevelLoadEvent {
    public static final String EVENT_ID = "ClientLevelLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;

    public ClientLevelLoadEvent() {}
}
