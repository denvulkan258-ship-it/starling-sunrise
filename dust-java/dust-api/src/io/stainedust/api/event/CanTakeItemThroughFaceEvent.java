package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanTakeItemThroughFaceEvent {
    public static final String EVENT_ID = "CanTakeItemThroughFaceEvent";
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
    /** Rust: {@code Direction} */
    public Object face;

    public CanTakeItemThroughFaceEvent() {}
}
