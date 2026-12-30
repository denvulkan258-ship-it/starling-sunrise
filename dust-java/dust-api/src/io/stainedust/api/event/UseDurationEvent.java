package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class UseDurationEvent {
    public static final String EVENT_ID = "UseDurationEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code i32} */
    public int duration;

    public UseDurationEvent() {}
}
