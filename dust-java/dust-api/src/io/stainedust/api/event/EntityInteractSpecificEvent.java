package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityInteractSpecificEvent {
    public static final String EVENT_ID = "EntityInteractSpecificEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;
    /** Rust: {@code [f64 ; 3]} */
    public Object location;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityInteractSpecificEvent() {}
}
