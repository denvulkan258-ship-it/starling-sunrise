package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityDropItemEvent {
    public static final String EVENT_ID = "EntityDropItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code i32} */
    public int count;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;

    public EntityDropItemEvent() {}
}
