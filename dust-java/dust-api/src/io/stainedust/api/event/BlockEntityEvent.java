package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityEvent {
    public static final String EVENT_ID = "BlockEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code BlockState} */
    public Object state;

    public BlockEntityEvent() {}
}
