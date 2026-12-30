package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AddHitEffectsEvent {
    public static final String EVENT_ID = "AddHitEffectsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code Direction} */
    public Object face;
    /** Rust: {@code mut & 'a mut dyn RandomSource} */
    public Object random;

    public AddHitEffectsEvent() {}
}
