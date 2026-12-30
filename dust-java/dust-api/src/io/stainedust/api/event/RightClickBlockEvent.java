package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RightClickBlockEvent {
    public static final String EVENT_ID = "RightClickBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a BlockClick < 'a >} */
    public Object click;
    /** Rust: {@code mut & 'a mut TriState} */
    public Object use_block;
    /** Rust: {@code mut & 'a mut TriState} */
    public Object use_item;
    /** Rust: {@code mut & 'a mut mod_api :: InteractionResult} */
    public Object cancellation_result;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RightClickBlockEvent() {}
}
