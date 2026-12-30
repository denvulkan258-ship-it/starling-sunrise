package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingDropsEvent {
    public static final String EVENT_ID = "LivingDropsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code bool} */
    public boolean recently_hit;
    /** Rust: {@code mut & 'a mut Vec < ItemDrop >} */
    public Object drops;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public LivingDropsEvent() {}
}
