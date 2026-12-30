package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RespawnPositionEvent {
    public static final String EVENT_ID = "RespawnPositionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String entity_type;
    /** Rust: {@code f32} */
    public float orientation;
    /** Rust: {@code mut & 'a mut Option < ([f64 ; 3]} */
    public Object position;

    public RespawnPositionEvent() {}
}
