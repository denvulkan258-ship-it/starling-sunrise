package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnDestroyedByPlayerEvent {
    public static final String EVENT_ID = "OnDestroyedByPlayerEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object tool;
    /** Rust: {@code bool} */
    public boolean will_harvest;

    public OnDestroyedByPlayerEvent() {}
}
