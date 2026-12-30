package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CameraSubmersionEvent {
    public static final String EVENT_ID = "CameraSubmersionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [f64 ; 3]} */
    public Object camera;
    /** Rust: {@code mut & 'a mut mod_api :: client :: fog :: FogType} */
    public Object fog_type;

    public CameraSubmersionEvent() {}
}
