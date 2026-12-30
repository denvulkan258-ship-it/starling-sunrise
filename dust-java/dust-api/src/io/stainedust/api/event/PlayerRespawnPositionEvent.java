package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerRespawnPositionEvent {
    public static final String EVENT_ID = "PlayerRespawnPositionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code LevelDimension} */
    public Object original_level;
    /** Rust: {@code [f64 ; 3]} */
    public Object original_position;
    /** Rust: {@code bool} */
    public boolean missing_respawn_block;
    /** Rust: {@code bool} */
    public boolean from_end_fight;
    /** Rust: {@code mut & 'a mut LevelDimension} */
    public Object level;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object position;
    /** Rust: {@code f32} */
    public float yaw;
    /** Rust: {@code f32} */
    public float pitch;
    /** Rust: {@code bool} */
    public boolean copy_original_spawn_position;

    public PlayerRespawnPositionEvent() {}
}
