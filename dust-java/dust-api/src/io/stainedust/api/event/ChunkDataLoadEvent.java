package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ChunkDataLoadEvent {
    public static final String EVENT_ID = "ChunkDataLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut ChunkDiskData} */
    public Object data;

    public ChunkDataLoadEvent() {}
}
