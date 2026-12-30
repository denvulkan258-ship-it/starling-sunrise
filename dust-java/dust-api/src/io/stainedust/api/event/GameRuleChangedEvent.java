package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GameRuleChangedEvent {
    public static final String EVENT_ID = "GameRuleChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String rule;
    /** Rust: {@code GameRuleValue} */
    public Object value;
    /** Rust: {@code Option < PlayerRef >} */
    public Object actor;

    public GameRuleChangedEvent() {}
}
