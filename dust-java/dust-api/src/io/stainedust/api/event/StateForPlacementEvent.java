package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class StateForPlacementEvent {
    public static final String EVENT_ID = "StateForPlacementEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a PlacementContext} */
    public Object context;
    /** Rust: {@code mod_api :: FluidState} */
    public Object fluid;

    public StateForPlacementEvent() {}
}
