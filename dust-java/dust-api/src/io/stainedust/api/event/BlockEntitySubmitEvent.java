package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BlockEntitySubmitEvent {
    public static final String EVENT_ID = "BlockEntitySubmitEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockEntityDataView < 'a >} */
    public Object entity;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;

    public BlockEntitySubmitEvent() {}
}
