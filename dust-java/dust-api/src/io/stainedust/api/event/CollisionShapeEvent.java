package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CollisionShapeEvent {
    public static final String EVENT_ID = "CollisionShapeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a CollisionQuery} */
    public Object query;
    /** Rust: {@code mut & 'a mut Option < VoxelShape >} */
    public Object shape;

    public CollisionShapeEvent() {}
}
