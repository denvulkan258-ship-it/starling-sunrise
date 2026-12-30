package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ServerTickEvent {
    public static final String EVENT_ID = "ServerTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a LifecycleContext} */
    public Object context;
    /** Rust: {@code ServerTickPhase} */
    public Object phase;

    public ServerTickEvent() {}
}
