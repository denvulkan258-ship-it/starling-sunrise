package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityPortalEvent {
    public static final String EVENT_ID = "EntityPortalEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;

    public EntityPortalEvent() {}
}
