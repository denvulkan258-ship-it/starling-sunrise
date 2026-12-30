package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerEnchantItemEvent {
    public static final String EVENT_ID = "PlayerEnchantItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a ItemStack} */
    public Object item;
    /** Rust: {@code & 'a [(std :: sync :: Arc < str >} */
    public Object enchantments;

    public PlayerEnchantItemEvent() {}
}
