package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DispenseItemEvent {
    public static final String EVENT_ID = "DispenseItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code Direction} */
    public Object facing;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;

    public DispenseItemEvent() {}
}
