package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EmptyContentsEvent {
    public static final String EVENT_ID = "EmptyContentsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < PlayerRef >} */
    public Object player;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code Option < (BlockPos} */
    public Object hit;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;

    public EmptyContentsEvent() {}
}
