package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityMoveEvent {
    public static final String EVENT_ID = "EntityMoveEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code MoveCause} */
    public Object cause;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object delta;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityMoveEvent() {}
}
