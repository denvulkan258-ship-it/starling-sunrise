package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterDimensionTransitionScreenEvent {
    public static final String EVENT_ID = "RegisterDimensionTransitionScreenEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < mod_api :: DimensionTransitionScreen >} */
    public Object screens;

    public RegisterDimensionTransitionScreenEvent() {}
}
