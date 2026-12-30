package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityEnterBlockEvent {
    public static final String EVENT_ID = "EntityEnterBlockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String block;

    public EntityEnterBlockEvent() {}
}
