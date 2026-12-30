package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MobSpawnPlacementCheckEvent {
    public static final String EVENT_ID = "MobSpawnPlacementCheckEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code SpawnReason} */
    public Object reason;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean default_result;
    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code mut & 'a mut dyn RandomSource} */
    public Object random;
    /** Rust: {@code mut & 'a mut SpawnCheck} */
    public Object result;

    public MobSpawnPlacementCheckEvent() {}
}
