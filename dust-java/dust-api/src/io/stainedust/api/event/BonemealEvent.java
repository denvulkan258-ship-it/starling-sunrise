package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BonemealEvent {
    public static final String EVENT_ID = "BonemealEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code Option < u128 >} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BonemealSource} */
    public Object source;
    /** Rust: {@code mut & 'a mut Option < ItemStack >} */
    public Object stack;
    /** Rust: {@code bool} */
    public boolean valid_bonemeal_target;
    /** Rust: {@code bool} */
    public boolean successful;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public BonemealEvent() {}
}
