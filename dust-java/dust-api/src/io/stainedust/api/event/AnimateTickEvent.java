package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AnimateTickEvent {
    public static final String EVENT_ID = "AnimateTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code mut & 'a mut dyn RandomSource} */
    public Object random;

    public AnimateTickEvent() {}
}
