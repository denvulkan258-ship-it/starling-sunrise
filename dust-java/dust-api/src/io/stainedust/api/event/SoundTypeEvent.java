package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SoundTypeEvent {
    public static final String EVENT_ID = "SoundTypeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code Option < (u32} */
    public Object entity;
    /** Rust: {@code BlockSoundCause} */
    public Object cause;
    /** Rust: {@code mut & 'a mut BlockSoundType} */
    public Object sound;

    public SoundTypeEvent() {}
}
