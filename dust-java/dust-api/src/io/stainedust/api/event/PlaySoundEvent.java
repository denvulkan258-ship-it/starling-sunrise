package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlaySoundEvent {
    public static final String EVENT_ID = "PlaySoundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u64} */
    public long instance;
    /** Rust: {@code bool} */
    public boolean starting;
    /** Rust: {@code & 'a SoundPlay} */
    public Object original;
    /** Rust: {@code mut & 'a mut Option < SoundPlay >} */
    public Object sound;

    public PlaySoundEvent() {}
}
