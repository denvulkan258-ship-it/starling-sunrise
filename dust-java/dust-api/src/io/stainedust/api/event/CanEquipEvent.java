package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanEquipEvent {
    public static final String EVENT_ID = "CanEquipEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a str} */
    public String slot;
    /** Rust: {@code LivingRef} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code bool} */
    public boolean can_equip;

    public CanEquipEvent() {}
}
