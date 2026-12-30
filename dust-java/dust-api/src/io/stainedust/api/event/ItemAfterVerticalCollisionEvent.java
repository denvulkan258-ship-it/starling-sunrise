package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemAfterVerticalCollisionEvent {
    public static final String EVENT_ID = "ItemAfterVerticalCollisionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code bool} */
    public boolean client;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code [i32 ; 3]} */
    public Object block_pos;
    /** Rust: {@code [f64 ; 3]} */
    public Object item_pos;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object stack;

    public ItemAfterVerticalCollisionEvent() {}
}
