package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExpDropEvent {
    public static final String EVENT_ID = "ExpDropEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < BlockEntityRef >} */
    public Object block_entity;
    /** Rust: {@code Option < EntityRef >} */
    public Object breaker;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object tool;

    public ExpDropEvent() {}
}
