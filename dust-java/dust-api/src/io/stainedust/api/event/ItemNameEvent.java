package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemNameEvent {
    public static final String EVENT_ID = "ItemNameEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < Text >} */
    public Object name;

    public ItemNameEvent() {}
}
