package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CraftingRemainderEvent {
    public static final String EVENT_ID = "CraftingRemainderEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object remainder;

    public CraftingRemainderEvent() {}
}
