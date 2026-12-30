package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemSmeltedEvent {
    public static final String EVENT_ID = "ItemSmeltedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code u32} */
    public int amount_removed;

    public ItemSmeltedEvent() {}
}
