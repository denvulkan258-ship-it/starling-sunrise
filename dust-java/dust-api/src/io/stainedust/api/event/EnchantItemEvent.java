package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnchantItemEvent {
    public static final String EVENT_ID = "EnchantItemEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a ItemStack} */
    public Object item;
    /** Rust: {@code i32} */
    public int levels;

    public EnchantItemEvent() {}
}
