package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockSpreadEvent {
    public static final String EVENT_ID = "BlockSpreadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code BlockPos} */
    public Object from;
    /** Rust: {@code BlockPos} */
    public Object to;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockSpreadEvent() {}
}
