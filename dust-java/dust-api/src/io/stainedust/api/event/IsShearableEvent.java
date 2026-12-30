package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class IsShearableEvent {
    public static final String EVENT_ID = "IsShearableEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object entity;
    /** Rust: {@code Option < PlayerRef >} */
    public Object player;
    /** Rust: {@code ItemStackView < 'a >} */
    public Object shears;

    public IsShearableEvent() {}
}
