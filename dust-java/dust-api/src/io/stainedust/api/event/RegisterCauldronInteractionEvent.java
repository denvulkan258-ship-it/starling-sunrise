package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterCauldronInteractionEvent {
    public static final String EVENT_ID = "RegisterCauldronInteractionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn CauldronInteractions} */
    public Object interactions;

    public RegisterCauldronInteractionEvent() {}
}
