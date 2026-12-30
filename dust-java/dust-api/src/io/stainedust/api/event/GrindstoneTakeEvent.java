package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GrindstoneTakeEvent {
    public static final String EVENT_ID = "GrindstoneTakeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a mod_api :: item :: menu :: GrindstoneTakeInputs < 'a >} */
    public Object inputs;
    /** Rust: {@code mut & 'a mut mod_api :: item :: menu :: GrindstoneTakeEdits} */
    public Object edits;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public GrindstoneTakeEvent() {}
}
