package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MusicEvent {
    public static final String EVENT_ID = "MusicEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Option < Music >} */
    public Object music;
    /** Rust: {@code f32} */
    public float volume;

    public MusicEvent() {}
}
