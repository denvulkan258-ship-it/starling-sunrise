package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanFitInsideContainerItemsEvent {
    public static final String EVENT_ID = "CanFitInsideContainerItemsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean fits;

    public CanFitInsideContainerItemsEvent() {}
}
