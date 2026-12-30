package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class IsCombineRepairableEvent {
    public static final String EVENT_ID = "IsCombineRepairableEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean repairable;

    public IsCombineRepairableEvent() {}
}
