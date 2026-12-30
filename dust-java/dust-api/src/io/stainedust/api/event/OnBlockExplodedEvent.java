package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnBlockExplodedEvent {
    public static final String EVENT_ID = "OnBlockExplodedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < BlockEntityRef >} */
    public Object block_entity;
    /** Rust: {@code & 'a ExplosionStart < 'a >} */
    public Object explosion;

    public OnBlockExplodedEvent() {}
}
