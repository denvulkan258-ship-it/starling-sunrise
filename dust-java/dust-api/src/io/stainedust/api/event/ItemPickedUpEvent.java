package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ItemPickedUpEvent {
    public static final String EVENT_ID = "ItemPickedUpEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code ItemEntityRef} */
    public Object item;
    /** Rust: {@code mut & 'a mut TriState} */
    public Object can_pickup;

    public ItemPickedUpEvent() {}
}
