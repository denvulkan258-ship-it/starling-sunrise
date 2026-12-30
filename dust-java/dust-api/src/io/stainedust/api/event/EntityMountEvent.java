package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityMountEvent {
    public static final String EVENT_ID = "EntityMountEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code u32} */
    public int vehicle;
    /** Rust: {@code & 'a str} */
    public String vehicle_kind;
    /** Rust: {@code bool} */
    public boolean mounting;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityMountEvent() {}
}
