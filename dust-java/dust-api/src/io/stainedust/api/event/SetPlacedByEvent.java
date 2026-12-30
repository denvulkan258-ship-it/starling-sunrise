package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SetPlacedByEvent {
    public static final String EVENT_ID = "SetPlacedByEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < EntityRef >} */
    public Object placer;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;

    public SetPlacedByEvent() {}
}
