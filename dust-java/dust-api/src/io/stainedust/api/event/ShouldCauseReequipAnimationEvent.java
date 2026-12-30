package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ShouldCauseReequipAnimationEvent {
    public static final String EVENT_ID = "ShouldCauseReequipAnimationEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object old;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code bool} */
    public boolean slot_changed;
    /** Rust: {@code bool} */
    public boolean reequip;

    public ShouldCauseReequipAnimationEvent() {}
}
