package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CauldronLevelChangedEvent {
    public static final String EVENT_ID = "CauldronLevelChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code i32} */
    public int from_level;
    /** Rust: {@code i32} */
    public int to_level;
    /** Rust: {@code & 'a str} */
    public String reason;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public CauldronLevelChangedEvent() {}
}
