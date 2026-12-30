package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class InventoryTickEvent {
    public static final String EVENT_ID = "InventoryTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemKey} */
    public Object item;
    /** Rust: {@code & 'a mod_api :: ItemPlace} */
    public Object place;
    /** Rust: {@code i32} */
    public int slot;
    /** Rust: {@code bool} */
    public boolean selected;

    public InventoryTickEvent() {}
}
