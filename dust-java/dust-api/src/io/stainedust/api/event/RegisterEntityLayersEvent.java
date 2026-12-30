package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterEntityLayersEvent {
    public static final String EVENT_ID = "RegisterEntityLayersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn EntityLayers} */
    public Object layers;

    public RegisterEntityLayersEvent() {}
}
