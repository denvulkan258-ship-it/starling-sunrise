package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnChunkUnloadedEvent {
    public static final String EVENT_ID = "OnChunkUnloadedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockEntityRef} */
    public Object block_entity;
    /** Rust: {@code BlockEntityDataView < 'a >} */
    public Object entity;

    public OnChunkUnloadedEvent() {}
}
