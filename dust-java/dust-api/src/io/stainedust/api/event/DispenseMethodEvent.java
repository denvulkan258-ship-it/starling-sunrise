package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DispenseMethodEvent {
    public static final String EVENT_ID = "DispenseMethodEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code Direction} */
    public Object facing;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;

    public DispenseMethodEvent() {}
}
