package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingUseTotemEvent {
    public static final String EVENT_ID = "LivingUseTotemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingUseTotemEvent() {}
}
