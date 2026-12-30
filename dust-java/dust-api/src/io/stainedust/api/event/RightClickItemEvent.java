package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RightClickItemEvent {
    public static final String EVENT_ID = "RightClickItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemClick < 'a >} */
    public Object click;
    /** Rust: {@code mut & 'a mut mod_api :: InteractionResult} */
    public Object cancellation_result;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RightClickItemEvent() {}
}
