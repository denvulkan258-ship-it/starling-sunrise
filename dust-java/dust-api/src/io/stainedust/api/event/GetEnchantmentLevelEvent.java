package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GetEnchantmentLevelEvent {
    public static final String EVENT_ID = "GetEnchantmentLevelEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code Option < & 'a Identifier >} */
    public Object target;
    /** Rust: {@code mut & 'a mut ItemEnchantments} */
    public Object enchantments;

    public GetEnchantmentLevelEvent() {}
}
