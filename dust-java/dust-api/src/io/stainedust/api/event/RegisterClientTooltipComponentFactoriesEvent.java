package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RegisterClientTooltipComponentFactoriesEvent {
    public static final String EVENT_ID = "RegisterClientTooltipComponentFactoriesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn mod_api :: ClientTooltipComponentFactoriesRegistrar} */
    public Object factories;

    public RegisterClientTooltipComponentFactoriesEvent() {}
}
