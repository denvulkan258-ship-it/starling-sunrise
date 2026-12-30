package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityViewDistanceEvent {
    public static final String EVENT_ID = "BlockEntityViewDistanceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code f64} */
    public double distance;

    public BlockEntityViewDistanceEvent() {}
}
