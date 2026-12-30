package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDeathEvent {
    public static final String EVENT_ID = "LivingDeathEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code Option < & 'a mod_api :: ItemStack >} */
    public Object weapon;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingDeathEvent() {}
}
