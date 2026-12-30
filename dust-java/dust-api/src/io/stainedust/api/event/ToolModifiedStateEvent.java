package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ToolModifiedStateEvent {
    public static final String EVENT_ID = "ToolModifiedStateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a ToolUse} */
    public Object tool;
    /** Rust: {@code mut & 'a mut Option < BlockState >} */
    public Object final_state;

    public ToolModifiedStateEvent() {}
}
