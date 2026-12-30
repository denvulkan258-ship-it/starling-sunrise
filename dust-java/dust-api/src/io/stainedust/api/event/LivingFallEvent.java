package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingFallEvent {
    public static final String EVENT_ID = "LivingFallEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code f64} */
    public double distance;
    /** Rust: {@code f32} */
    public float multiplier;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingFallEvent() {}
}
