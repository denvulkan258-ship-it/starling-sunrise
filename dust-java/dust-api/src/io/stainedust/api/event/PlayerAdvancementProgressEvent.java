package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerAdvancementProgressEvent {
    public static final String EVENT_ID = "PlayerAdvancementProgressEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String advancement;
    /** Rust: {@code & 'a str} */
    public String criterion;
    /** Rust: {@code ProgressType} */
    public Object progress_type;
    /** Rust: {@code & 'a AdvancementProgress} */
    public Object progress;

    public PlayerAdvancementProgressEvent() {}
}
