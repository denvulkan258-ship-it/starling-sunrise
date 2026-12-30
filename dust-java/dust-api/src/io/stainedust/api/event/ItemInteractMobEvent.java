package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemInteractMobEvent {
    public static final String EVENT_ID = "ItemInteractMobEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;

    public ItemInteractMobEvent() {}
}
