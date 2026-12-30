package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class InventoryMoveItemEvent {
    public static final String EVENT_ID = "InventoryMoveItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object source;
    /** Rust: {@code [i32 ; 3]} */
    public Object destination;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public InventoryMoveItemEvent() {}
}
