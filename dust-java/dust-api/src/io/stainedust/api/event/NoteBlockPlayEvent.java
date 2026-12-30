package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class NoteBlockPlayEvent {
    public static final String EVENT_ID = "NoteBlockPlayEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code mut & 'a mut NoteInstrument} */
    public Object instrument;
    /** Rust: {@code i32} */
    public int note;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public NoteBlockPlayEvent() {}
}
