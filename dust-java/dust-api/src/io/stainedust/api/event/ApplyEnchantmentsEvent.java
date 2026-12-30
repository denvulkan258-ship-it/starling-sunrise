package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ApplyEnchantmentsEvent {
    public static final String EVENT_ID = "ApplyEnchantmentsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a [(std :: sync :: Arc < str >} */
    public Object enchantments;
    /** Rust: {@code mut & 'a mut ItemStack} */
    public Object result;

    public ApplyEnchantmentsEvent() {}
}
