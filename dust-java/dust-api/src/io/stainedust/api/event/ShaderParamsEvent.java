package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ShaderParamsEvent {
    public static final String EVENT_ID = "ShaderParamsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code f32} */
    public float partial;
    /** Rust: {@code mut & 'a mut [[f32 ; 4] ; 8]} */
    public Object params;

    public ShaderParamsEvent() {}
}
