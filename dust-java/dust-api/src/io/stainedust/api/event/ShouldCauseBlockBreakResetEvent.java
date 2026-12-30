package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ShouldCauseBlockBreakResetEvent {
    public static final String EVENT_ID = "ShouldCauseBlockBreakResetEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object held;
    /** Rust: {@code bool} */
    public boolean reset;

    public ShouldCauseBlockBreakResetEvent() {}
}
