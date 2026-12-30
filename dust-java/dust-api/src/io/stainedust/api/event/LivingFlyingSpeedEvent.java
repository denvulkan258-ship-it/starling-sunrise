package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingFlyingSpeedEvent {
    public static final String EVENT_ID = "LivingFlyingSpeedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a LivingView < 'a >} */
    public Object living;
    /** Rust: {@code f32} */
    public float speed;

    public LivingFlyingSpeedEvent() {}
}
