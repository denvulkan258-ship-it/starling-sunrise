package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderFogEvent {
    public static final String EVENT_ID = "RenderFogEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code f32} */
    public float partial;
    /** Rust: {@code [f64 ; 3]} */
    public Object camera;
    /** Rust: {@code mod_api :: client :: fog :: FogType} */
    public Object fog_type;
    /** Rust: {@code mut & 'a mut mod_api :: client :: fog :: FogData} */
    public Object fog;

    public RenderFogEvent() {}
}
