package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ClientChunkUnloadEvent {
    public static final String EVENT_ID = "ClientChunkUnloadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 2]} */
    public Object chunk;

    public ClientChunkUnloadEvent() {}
}
