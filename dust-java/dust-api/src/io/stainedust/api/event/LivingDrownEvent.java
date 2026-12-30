package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDrownEvent {
    public static final String EVENT_ID = "LivingDrownEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code bool} */
    public boolean is_drowning;
    /** Rust: {@code f32} */
    public float damage_amount;
    /** Rust: {@code i32} */
    public int bubble_count;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingDrownEvent() {}
}
