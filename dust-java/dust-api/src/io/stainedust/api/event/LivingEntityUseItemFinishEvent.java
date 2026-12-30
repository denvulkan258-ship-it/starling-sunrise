package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingEntityUseItemFinishEvent {
    public static final String EVENT_ID = "LivingEntityUseItemFinishEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code i32} */
    public int duration;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object result;

    public LivingEntityUseItemFinishEvent() {}
}
