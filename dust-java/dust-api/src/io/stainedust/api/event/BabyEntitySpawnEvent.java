package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BabyEntitySpawnEvent {
    public static final String EVENT_ID = "BabyEntitySpawnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int parent;
    /** Rust: {@code u32} */
    public int partner;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code BabyEntitySpawnChild < 'a >} */
    public Object child;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BabyEntitySpawnEvent() {}
}
