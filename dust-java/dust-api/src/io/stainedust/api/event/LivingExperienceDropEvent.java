package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingExperienceDropEvent {
    public static final String EVENT_ID = "LivingExperienceDropEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < u128 >} */
    public Object attacking_player;
    /** Rust: {@code i32} */
    public int original;
    /** Rust: {@code i32} */
    public int amount;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingExperienceDropEvent() {}
}
