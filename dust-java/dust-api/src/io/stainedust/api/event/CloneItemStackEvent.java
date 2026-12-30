package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CloneItemStackEvent {
    public static final String EVENT_ID = "CloneItemStackEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code bool} */
    public boolean include_data;
    /** Rust: {@code PlayerRef} */
    public Object player;

    public CloneItemStackEvent() {}
}
