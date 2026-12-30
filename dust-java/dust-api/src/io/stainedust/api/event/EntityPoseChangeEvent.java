package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityPoseChangeEvent {
    public static final String EVENT_ID = "EntityPoseChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String from;
    /** Rust: {@code & 'a str} */
    public String to;

    public EntityPoseChangeEvent() {}
}
