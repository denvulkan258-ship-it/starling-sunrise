package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AnvilUpdateEvent {
    public static final String EVENT_ID = "AnvilUpdateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a mod_api :: item :: menu :: AnvilUpdateInputs < 'a >} */
    public Object inputs;
    /** Rust: {@code mut & 'a mut mod_api :: item :: menu :: AnvilUpdateEdits} */
    public Object edits;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public AnvilUpdateEvent() {}
}
