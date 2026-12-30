package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class StatefulBlockEntityEvent {
    public static final String EVENT_ID = "StatefulBlockEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String block;
    /** Rust: {@code bool} */
    public boolean stateful;

    public StatefulBlockEntityEvent() {}
}
