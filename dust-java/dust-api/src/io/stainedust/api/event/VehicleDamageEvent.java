package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class VehicleDamageEvent {
    public static final String EVENT_ID = "VehicleDamageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code f32} */
    public float damage;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public VehicleDamageEvent() {}
}
