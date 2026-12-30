package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterCauldronFluidContentEvent {
    public static final String EVENT_ID = "RegisterCauldronFluidContentEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn CauldronFluidContents} */
    public Object contents;

    public RegisterCauldronFluidContentEvent() {}
}
