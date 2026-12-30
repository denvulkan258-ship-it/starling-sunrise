package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class UseAnimationEvent {
    public static final String EVENT_ID = "UseAnimationEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut UseAnimation} */
    public Object animation;

    public UseAnimationEvent() {}
}
