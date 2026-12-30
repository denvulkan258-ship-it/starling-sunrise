package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockToolModificationEvent {
    public static final String EVENT_ID = "BlockToolModificationEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a ToolUse} */
    public Object tool;
    /** Rust: {@code mut & 'a mut Option < BlockState >} */
    public Object final_state;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockToolModificationEvent() {}
}
