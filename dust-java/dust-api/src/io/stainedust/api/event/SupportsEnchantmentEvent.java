package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SupportsEnchantmentEvent {
    public static final String EVENT_ID = "SupportsEnchantmentEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a str} */
    public String enchantment;

    public SupportsEnchantmentEvent() {}
}
