package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AnimalTameEvent {
    public static final String EVENT_ID = "AnimalTameEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object tamer;
    /** Rust: {@code i32} */
    public int tamer_entity_id;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public AnimalTameEvent() {}
}
