package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RotateEvent {
    public static final String EVENT_ID = "RotateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code StructureRotation} */
    public Object rotation;
    /** Rust: {@code mut & 'a mut BlockState} */
    public Object rotated;

    public RotateEvent() {}
}
