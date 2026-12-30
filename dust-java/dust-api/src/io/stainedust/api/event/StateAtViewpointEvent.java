package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class StateAtViewpointEvent {
    public static final String EVENT_ID = "StateAtViewpointEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code [f64 ; 3]} */
    public Object viewpoint;
    /** Rust: {@code mut & 'a mut BlockState} */
    public Object seen;

    public StateAtViewpointEvent() {}
}
