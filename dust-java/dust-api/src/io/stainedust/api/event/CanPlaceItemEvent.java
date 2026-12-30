package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanPlaceItemEvent {
    public static final String EVENT_ID = "CanPlaceItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ModBlockEntity} */
    public Object entity;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code mod_api :: BlockState} */
    public Object state;
    /** Rust: {@code usize} */
    public int slot;
    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;

    public CanPlaceItemEvent() {}
}
