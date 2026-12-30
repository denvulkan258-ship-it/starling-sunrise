package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ExtractBlockScreenEffectEvent {
    public static final String EVENT_ID = "ExtractBlockScreenEffectEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: BlockScreenEffect} */
    public Object effect;
    /** Rust: {@code mod_api :: BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code f32} */
    public float partial_tick;
    /** Rust: {@code f32} */
    public float player_partial_tick;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ExtractBlockScreenEffectEvent() {}
}
