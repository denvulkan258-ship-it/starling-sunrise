package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityJoinLevelEvent {
    public static final String EVENT_ID = "EntityJoinLevelEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean loaded_from_disk;
    /** Rust: {@code EntityRef} */
    public Object subject;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EntityJoinLevelEvent() {}
}
