package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class HighlightTipEvent {
    public static final String EVENT_ID = "HighlightTipEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Text} */
    public Object name;

    public HighlightTipEvent() {}
}
