package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingHealEvent {
    public static final String EVENT_ID = "LivingHealEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a LivingView < 'a >} */
    public Object healed;
    /** Rust: {@code f32} */
    public float amount;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingHealEvent() {}
}
