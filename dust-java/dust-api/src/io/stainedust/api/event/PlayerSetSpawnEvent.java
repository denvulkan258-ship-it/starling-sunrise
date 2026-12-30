package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerSetSpawnEvent {
    public static final String EVENT_ID = "PlayerSetSpawnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean forced;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerSetSpawnEvent() {}
}
