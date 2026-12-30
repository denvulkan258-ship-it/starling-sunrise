package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SpawnChangeEvent {
    public static final String EVENT_ID = "SpawnChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code [f32 ; 2]} */
    public Object angle;

    public SpawnChangeEvent() {}
}
