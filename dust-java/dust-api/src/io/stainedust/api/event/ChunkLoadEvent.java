package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ChunkLoadEvent {
    public static final String EVENT_ID = "ChunkLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 2]} */
    public Object chunk;
    /** Rust: {@code bool} */
    public boolean new_;

    public ChunkLoadEvent() {}
}
