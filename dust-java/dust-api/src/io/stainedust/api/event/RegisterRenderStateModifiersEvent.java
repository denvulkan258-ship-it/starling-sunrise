package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterRenderStateModifiersEvent {
    public static final String EVENT_ID = "RegisterRenderStateModifiersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn RenderStateModifiers} */
    public Object modifiers;

    public RegisterRenderStateModifiersEvent() {}
}
