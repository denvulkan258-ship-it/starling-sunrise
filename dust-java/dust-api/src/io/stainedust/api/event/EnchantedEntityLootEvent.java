package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnchantedEntityLootEvent {
    public static final String EVENT_ID = "EnchantedEntityLootEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LivingRef} */
    public Object entity;
    /** Rust: {@code & 'a HurtSource < 'a >} */
    public Object source;
    /** Rust: {@code Option < EntityRef >} */
    public Object attacker;
    /** Rust: {@code & 'a Identifier} */
    public Object enchantment;
    /** Rust: {@code u32} */
    public int level;

    public EnchantedEntityLootEvent() {}
}
