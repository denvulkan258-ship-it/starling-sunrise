package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class UseItemOnEvent {
    public static final String EVENT_ID = "UseItemOnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a BlockClick < 'a >} */
    public Object click;

    public UseItemOnEvent() {}
}
