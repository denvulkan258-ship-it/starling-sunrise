package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockIgniteEvent {
    public static final String EVENT_ID = "BlockIgniteEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String cause;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockIgniteEvent() {}
}
