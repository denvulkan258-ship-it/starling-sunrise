package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanPerformActionEvent {
    public static final String EVENT_ID = "CanPerformActionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code ItemStackView < 'a >} */
    public Object stack;
    /** Rust: {@code & 'a str} */
    public String ability;
    /** Rust: {@code bool} */
    public boolean can_perform;

    public CanPerformActionEvent() {}
}
