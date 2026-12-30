package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnShearedEvent {
    public static final String EVENT_ID = "OnShearedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object entity;
    /** Rust: {@code Option < PlayerRef >} */
    public Object player;
    /** Rust: {@code ItemStackView < 'a >} */
    public Object shears;
    /** Rust: {@code mut & 'a mut Vec < ItemStack >} */
    public Object drops;

    public OnShearedEvent() {}
}
