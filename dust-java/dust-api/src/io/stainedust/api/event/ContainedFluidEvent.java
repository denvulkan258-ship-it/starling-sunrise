package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ContainedFluidEvent {
    public static final String EVENT_ID = "ContainedFluidEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < mod_api :: FluidKey >} */
    public Object fluid;

    public ContainedFluidEvent() {}
}
