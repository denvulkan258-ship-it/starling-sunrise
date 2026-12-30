package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class NoteBlockChangeEvent {
    public static final String EVENT_ID = "NoteBlockChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a NoteBlockChange} */
    public Object context;
    /** Rust: {@code i32} */
    public int new_note;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public NoteBlockChangeEvent() {}
}
