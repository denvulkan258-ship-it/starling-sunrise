package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AddClientReloadListenersEvent {
    public static final String EVENT_ID = "AddClientReloadListenersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn ClientReloadListeners} */
    public Object listeners;

    public AddClientReloadListenersEvent() {}
}
