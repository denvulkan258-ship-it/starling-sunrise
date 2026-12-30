package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CanDropFromExplosionEvent {
    public static final String EVENT_ID = "CanDropFromExplosionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code & 'a ExplosionStart < 'a >} */
    public Object explosion;

    public CanDropFromExplosionEvent() {}
}
