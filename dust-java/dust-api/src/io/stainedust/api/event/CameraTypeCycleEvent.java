package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CameraTypeCycleEvent {
    public static final String EVENT_ID = "CameraTypeCycleEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: CameraType} */
    public Object previous;
    /** Rust: {@code mut & 'a mut mod_api :: CameraType} */
    public Object next;

    public CameraTypeCycleEvent() {}
}
