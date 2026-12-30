package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnchantmentLevelSetEvent {
    public static final String EVENT_ID = "EnchantmentLevelSetEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a mod_api :: item :: stations :: EnchantmentRow < 'a >} */
    public Object offer;
    /** Rust: {@code i32} */
    public int level;

    public EnchantmentLevelSetEvent() {}
}
