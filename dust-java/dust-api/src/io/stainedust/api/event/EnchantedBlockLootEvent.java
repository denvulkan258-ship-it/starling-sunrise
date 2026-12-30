package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnchantedBlockLootEvent {
    public static final String EVENT_ID = "EnchantedBlockLootEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object tool;
    /** Rust: {@code & 'a Identifier} */
    public Object enchantment;
    /** Rust: {@code u32} */
    public int level;
    /** Rust: {@code Option < EntityRef >} */
    public Object entity;

    public EnchantedBlockLootEvent() {}
}
