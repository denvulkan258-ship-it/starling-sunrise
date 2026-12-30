package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CameraDistanceEvent {
    public static final String EVENT_ID = "CameraDistanceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code f32} */
    public float partial;
    /** Rust: {@code bool} */
    public boolean mirrored;
    /** Rust: {@code & 'a mod_api :: client :: camera :: CameraEntity} */
    public Object entity;
    /** Rust: {@code f32} */
    public float distance;

    public CameraDistanceEvent() {}
}
