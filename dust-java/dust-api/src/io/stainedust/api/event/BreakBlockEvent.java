package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BreakBlockEvent {
    public static final String EVENT_ID = "BreakBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code mut & 'a mut Option < u32 >} */
    public Object exp_to_drop;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BreakBlockEvent() {}
}
