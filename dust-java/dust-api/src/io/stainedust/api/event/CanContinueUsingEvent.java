package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanContinueUsingEvent {
    public static final String EVENT_ID = "CanContinueUsingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a ItemStack} */
    public Object held;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code bool} */
    public boolean can_continue;

    public CanContinueUsingEvent() {}
}
