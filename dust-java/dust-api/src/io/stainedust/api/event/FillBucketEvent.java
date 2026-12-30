package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FillBucketEvent {
    public static final String EVENT_ID = "FillBucketEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public FillBucketEvent() {}
}
