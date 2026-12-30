package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayLevelSoundAtEntityEvent {
    public static final String EVENT_ID = "PlayLevelSoundAtEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code EntityRef} */
    public Object entity;
    /** Rust: {@code mut & 'a mut Identifier} */
    public Object sound;
    /** Rust: {@code mut & 'a mut SoundSource} */
    public Object source;
    /** Rust: {@code f32} */
    public float volume;
    /** Rust: {@code f32} */
    public float pitch;
    /** Rust: {@code f32} */
    public float original_volume;
    /** Rust: {@code f32} */
    public float original_pitch;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayLevelSoundAtEntityEvent() {}
}
