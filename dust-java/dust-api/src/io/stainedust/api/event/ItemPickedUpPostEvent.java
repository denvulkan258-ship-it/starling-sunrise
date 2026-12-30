package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemPickedUpPostEvent {
    public static final String EVENT_ID = "ItemPickedUpPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code ItemEntityRef} */
    public Object item;
    /** Rust: {@code & 'a ItemStack} */
    public Object original;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object remaining;

    public ItemPickedUpPostEvent() {}
}
