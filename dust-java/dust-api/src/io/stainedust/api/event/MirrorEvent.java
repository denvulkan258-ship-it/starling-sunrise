package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MirrorEvent {
    public static final String EVENT_ID = "MirrorEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code StructureMirror} */
    public Object mirror;
    /** Rust: {@code mut & 'a mut BlockState} */
    public Object mirrored;

    public MirrorEvent() {}
}
