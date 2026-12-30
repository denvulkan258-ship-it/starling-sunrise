package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BroadcastMessageEvent {
    public static final String EVENT_ID = "BroadcastMessageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Text} */
    public Object line;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BroadcastMessageEvent() {}
}
