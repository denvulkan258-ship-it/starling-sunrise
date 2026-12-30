package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CreateSpawnPositionEvent {
    public static final String EVENT_ID = "CreateSpawnPositionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut [i32 ; 3]} */
    public Object position;
    /** Rust: {@code mut & 'a mut [f32 ; 2]} */
    public Object rotation;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public CreateSpawnPositionEvent() {}
}
