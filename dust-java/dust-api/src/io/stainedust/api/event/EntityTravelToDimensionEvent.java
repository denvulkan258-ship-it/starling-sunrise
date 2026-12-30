package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityTravelToDimensionEvent {
    public static final String EVENT_ID = "EntityTravelToDimensionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String cause;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityTravelToDimensionEvent() {}
}
