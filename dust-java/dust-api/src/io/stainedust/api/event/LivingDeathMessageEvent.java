package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDeathMessageEvent {
    public static final String EVENT_ID = "LivingDeathMessageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object message;

    public LivingDeathMessageEvent() {}
}
