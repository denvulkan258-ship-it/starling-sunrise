package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ReleaseUsingEvent {
    public static final String EVENT_ID = "ReleaseUsingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < i32 >} */
    public Object entity;
    /** Rust: {@code i32} */
    public int time_left;
    /** Rust: {@code bool} */
    public boolean used;

    public ReleaseUsingEvent() {}
}
