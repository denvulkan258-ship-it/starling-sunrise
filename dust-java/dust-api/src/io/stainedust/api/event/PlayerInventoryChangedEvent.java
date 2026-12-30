package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerInventoryChangedEvent {
    public static final String EVENT_ID = "PlayerInventoryChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a [Option < ItemStack >]} */
    public Object stacks;

    public PlayerInventoryChangedEvent() {}
}
