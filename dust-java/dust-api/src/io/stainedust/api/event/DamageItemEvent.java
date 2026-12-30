package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DamageItemEvent {
    public static final String EVENT_ID = "DamageItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < LivingRef >} */
    public Object entity;
    /** Rust: {@code i32} */
    public int amount;
    /** Rust: {@code bool} */
    public boolean break_now;

    public DamageItemEvent() {}
}
