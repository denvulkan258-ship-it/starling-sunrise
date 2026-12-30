package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntityRenderBoundingBoxEvent {
    public static final String EVENT_ID = "BlockEntityRenderBoundingBoxEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockEntityDataView < 'a >} */
    public Object entity;
    /** Rust: {@code mut & 'a mut [f32 ; 6]} */
    public Object bounds;

    public BlockEntityRenderBoundingBoxEvent() {}
}
