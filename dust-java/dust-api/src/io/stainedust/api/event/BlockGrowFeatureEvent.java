package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockGrowFeatureEvent {
    public static final String EVENT_ID = "BlockGrowFeatureEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code mut & 'a mut Option < String >} */
    public Object feature;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockGrowFeatureEvent() {}
}
