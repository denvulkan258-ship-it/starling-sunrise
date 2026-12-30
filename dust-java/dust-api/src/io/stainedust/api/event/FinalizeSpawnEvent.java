package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FinalizeSpawnEvent {
    public static final String EVENT_ID = "FinalizeSpawnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code SpawnReason} */
    public Object reason;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code Option < Spawner >} */
    public Object spawner;
    /** Rust: {@code mut & 'a mut Difficulty} */
    public Object difficulty;
    /** Rust: {@code bool} */
    public boolean spawn_cancelled;
    /** Rust: {@code UnspawnedMobEditor < 'a >} */
    public Object mob;
    /** Rust: {@code mut & 'a mut Option < SpawnGroup >} */
    public Object group;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public FinalizeSpawnEvent() {}
}
