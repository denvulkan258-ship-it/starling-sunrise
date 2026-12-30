package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnTreeGrowEvent {
    public static final String EVENT_ID = "OnTreeGrowEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut dyn RandomSource} */
    public Object random;

    public OnTreeGrowEvent() {}
}
