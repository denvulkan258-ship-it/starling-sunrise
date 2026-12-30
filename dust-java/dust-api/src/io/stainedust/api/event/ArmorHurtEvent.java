package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ArmorHurtEvent {
    public static final String EVENT_ID = "ArmorHurtEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code mut & 'a mut Vec < mod_api :: ArmorHurt >} */
    public Object entries;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ArmorHurtEvent() {}
}
