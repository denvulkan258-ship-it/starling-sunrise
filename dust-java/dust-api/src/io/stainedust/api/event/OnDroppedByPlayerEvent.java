package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnDroppedByPlayerEvent {
    public static final String EVENT_ID = "OnDroppedByPlayerEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean all;

    public OnDroppedByPlayerEvent() {}
}
