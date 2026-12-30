package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MusicLayersEvent {
    public static final String EVENT_ID = "MusicLayersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < MusicLayer >} */
    public Object layers;

    public MusicLayersEvent() {}
}
