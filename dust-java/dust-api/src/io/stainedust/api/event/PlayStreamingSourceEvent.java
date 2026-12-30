package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayStreamingSourceEvent {
    public static final String EVENT_ID = "PlayStreamingSourceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a SoundPlay} */
    public Object sound;
    /** Rust: {@code & 'a ChannelRef} */
    public Object channel;

    public PlayStreamingSourceEvent() {}
}
