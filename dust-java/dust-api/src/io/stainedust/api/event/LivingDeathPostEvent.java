package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDeathPostEvent {
    public static final String EVENT_ID = "LivingDeathPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a str} */
    public String damage_type;
    /** Rust: {@code u32} */
    public int attacker;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < u128 >} */
    public Object credited_player;
    /** Rust: {@code Option < & 'a str >} */
    public Object message_key;

    public LivingDeathPostEvent() {}
}
