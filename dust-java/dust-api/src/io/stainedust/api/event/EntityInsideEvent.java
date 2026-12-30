package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityInsideEvent {
    public static final String EVENT_ID = "EntityInsideEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean precise;

    public EntityInsideEvent() {}
}
