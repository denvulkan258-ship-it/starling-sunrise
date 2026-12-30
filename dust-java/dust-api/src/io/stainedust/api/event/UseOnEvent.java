package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class UseOnEvent {
    public static final String EVENT_ID = "UseOnEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code [i32 ; 3]} */
    public Object face;
    /** Rust: {@code Hand} */
    public Object hand;
    /** Rust: {@code BlockHit} */
    public Object hit;
    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;

    public UseOnEvent() {}
}
