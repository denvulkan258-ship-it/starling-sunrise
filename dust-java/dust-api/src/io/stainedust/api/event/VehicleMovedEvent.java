package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class VehicleMovedEvent {
    public static final String EVENT_ID = "VehicleMovedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [f64 ; 3]} */
    public Object from;
    /** Rust: {@code [f64 ; 3]} */
    public Object to;

    public VehicleMovedEvent() {}
}
