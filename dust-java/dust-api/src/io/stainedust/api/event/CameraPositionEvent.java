package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CameraPositionEvent {
    public static final String EVENT_ID = "CameraPositionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code f32} */
    public float partial;
    /** Rust: {@code mut & 'a mut mod_api :: CameraPosition} */
    public Object position;

    public CameraPositionEvent() {}
}
