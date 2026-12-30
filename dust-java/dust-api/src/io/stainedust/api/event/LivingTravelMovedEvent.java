package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingTravelMovedEvent {
    public static final String EVENT_ID = "LivingTravelMovedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code TravelMode} */
    public Object mode;
    /** Rust: {@code [f64 ; 3]} */
    public Object moved;
    /** Rust: {@code bool} */
    public boolean on_ground_before;
    /** Rust: {@code bool} */
    public boolean on_ground;
    /** Rust: {@code bool} */
    public boolean jumping;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object velocity;

    public LivingTravelMovedEvent() {}
}
