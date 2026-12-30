package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExplosionStartEvent {
    public static final String EVENT_ID = "ExplosionStartEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ExplosionStart < 'a >} */
    public Object explosion;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ExplosionStartEvent() {}
}
