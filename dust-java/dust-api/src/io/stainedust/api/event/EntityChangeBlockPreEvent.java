package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityChangeBlockPreEvent {
    public static final String EVENT_ID = "EntityChangeBlockPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < u32 >} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object from;
    /** Rust: {@code BlockState} */
    public Object to;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityChangeBlockPreEvent() {}
}
