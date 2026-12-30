package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class HeldItemTintEvent {
    public static final String EVENT_ID = "HeldItemTintEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code f32} */
    public float partial_tick;

    public HeldItemTintEvent() {}
}
