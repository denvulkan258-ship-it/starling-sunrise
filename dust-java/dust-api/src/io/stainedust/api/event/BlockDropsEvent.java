package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockDropsEvent {
    public static final String EVENT_ID = "BlockDropsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < u128 >} */
    public Object breaker;
    /** Rust: {@code Option < EntityRef >} */
    public Object breaker_entity;
    /** Rust: {@code Option < BlockEntityRef >} */
    public Object block_entity;
    /** Rust: {@code Option < & 'a Compound >} */
    public Object block_entity_data;
    /** Rust: {@code Option < ItemStackView < 'a > >} */
    public Object tool;
    /** Rust: {@code PreparedBlockDrops < 'a >} */
    public Object drops;
    /** Rust: {@code u32} */
    public int experience;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BlockDropsEvent() {}
}
