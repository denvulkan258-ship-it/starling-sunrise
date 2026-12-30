package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MobSpawnPositionCheckEvent {
    public static final String EVENT_ID = "MobSpawnPositionCheckEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code SpawnReason} */
    public Object reason;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code Option < Spawner >} */
    public Object spawner;
    /** Rust: {@code UnspawnedMobView < 'a >} */
    public Object mob;
    /** Rust: {@code mut & 'a mut SpawnCheck} */
    public Object result;

    public MobSpawnPositionCheckEvent() {}
}
