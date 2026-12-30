package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingTravelEvent {
    public static final String EVENT_ID = "LivingTravelEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code TravelMode} */
    public Object mode;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object input;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object velocity;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingTravelEvent() {}
}
