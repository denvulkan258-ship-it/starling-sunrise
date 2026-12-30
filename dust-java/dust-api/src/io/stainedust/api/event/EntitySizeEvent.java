package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntitySizeEvent {
    public static final String EVENT_ID = "EntitySizeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object entity;
    /** Rust: {@code mod_api :: Pose} */
    public Object pose;
    /** Rust: {@code [f32 ; 3]} */
    public Object old_size;
    /** Rust: {@code mut & 'a mut [f32 ; 3]} */
    public Object size;

    public EntitySizeEvent() {}
}
