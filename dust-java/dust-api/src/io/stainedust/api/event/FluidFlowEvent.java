package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FluidFlowEvent {
    public static final String EVENT_ID = "FluidFlowEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String fluid;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object flow;

    public FluidFlowEvent() {}
}
