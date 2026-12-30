package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemAttributeModifierEvent {
    public static final String EVENT_ID = "ItemAttributeModifierEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code mut & 'a mut ItemAttributeModifiers} */
    public Object modifiers;

    public ItemAttributeModifierEvent() {}
}
