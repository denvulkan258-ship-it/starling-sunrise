package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class IsPrimaryItemForEvent {
    public static final String EVENT_ID = "IsPrimaryItemForEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a str} */
    public String enchantment;
    /** Rust: {@code bool} */
    public boolean primary;

    public IsPrimaryItemForEvent() {}
}
