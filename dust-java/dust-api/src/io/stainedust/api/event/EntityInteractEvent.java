package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityInteractEvent {
    public static final String EVENT_ID = "EntityInteractEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;

    public EntityInteractEvent() {}
}
