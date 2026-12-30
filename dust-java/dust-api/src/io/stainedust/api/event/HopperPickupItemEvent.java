package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class HopperPickupItemEvent {
    public static final String EVENT_ID = "HopperPickupItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code u32} */
    public int count;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public HopperPickupItemEvent() {}
}
