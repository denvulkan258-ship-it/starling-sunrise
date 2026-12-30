package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GrindstonePlaceEvent {
    public static final String EVENT_ID = "GrindstonePlaceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a mod_api :: item :: menu :: GrindstonePlaceInputs < 'a >} */
    public Object inputs;
    /** Rust: {@code mut & 'a mut mod_api :: item :: menu :: GrindstonePlaceEdits} */
    public Object edits;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public GrindstonePlaceEvent() {}
}
