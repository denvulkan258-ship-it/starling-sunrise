package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterSpecialModelRendererEvent {
    public static final String EVENT_ID = "RegisterSpecialModelRendererEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn SpecialModelRenderers} */
    public Object renderers;

    public RegisterSpecialModelRendererEvent() {}
}
