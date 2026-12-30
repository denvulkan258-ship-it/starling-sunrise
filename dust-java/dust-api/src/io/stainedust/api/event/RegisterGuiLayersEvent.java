package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterGuiLayersEvent {
    public static final String EVENT_ID = "RegisterGuiLayersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn GuiLayerRegistrar} */
    public Object layers;

    public RegisterGuiLayersEvent() {}
}
