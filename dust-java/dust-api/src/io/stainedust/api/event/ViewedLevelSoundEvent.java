package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ViewedLevelSoundEvent {
    public static final String EVENT_ID = "ViewedLevelSoundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code & 'a Identifier} */
    public Object sound;
    /** Rust: {@code SoundSource} */
    public Object source;
    /** Rust: {@code [f64 ; 3]} */
    public Object position;
    /** Rust: {@code f32} */
    public float volume;
    /** Rust: {@code f32} */
    public float pitch;
    /** Rust: {@code i64} */
    public long seed;
    /** Rust: {@code mut & 'a mut Option < [f64 ; 3] >} */
    public Object play_at;

    public ViewedLevelSoundEvent() {}
}
