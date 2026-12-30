package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class UseItemOnBlockEvent {
    public static final String EVENT_ID = "UseItemOnBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a BlockClick < 'a >} */
    public Object click;
    /** Rust: {@code UsePhase} */
    public Object phase;
    /** Rust: {@code mut & 'a mut mod_api :: InteractionResult} */
    public Object cancellation_result;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public UseItemOnBlockEvent() {}
}
