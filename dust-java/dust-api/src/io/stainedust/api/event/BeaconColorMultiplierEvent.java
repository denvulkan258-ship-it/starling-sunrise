package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BeaconColorMultiplierEvent {
    public static final String EVENT_ID = "BeaconColorMultiplierEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockPos} */
    public Object beacon_pos;
    /** Rust: {@code mut & 'a mut Option < u32 >} */
    public Object color;

    public BeaconColorMultiplierEvent() {}
}
