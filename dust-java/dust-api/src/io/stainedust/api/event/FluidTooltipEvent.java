package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidTooltipEvent {
    public static final String EVENT_ID = "FluidTooltipEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a FluidStack} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Vec < (Text} */
    public Object lines;

    public FluidTooltipEvent() {}
}
