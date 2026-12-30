package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemCraftedEvent {
    public static final String EVENT_ID = "ItemCraftedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String recipe;
    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code & 'a [Option < ItemStack >]} */
    public Object inputs;

    public ItemCraftedEvent() {}
}
