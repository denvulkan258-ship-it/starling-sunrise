package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingEntityUseItemStartEvent {
    public static final String EVENT_ID = "LivingEntityUseItemStartEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code i32} */
    public int duration;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingEntityUseItemStartEvent() {}
}
