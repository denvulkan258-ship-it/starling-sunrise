package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerItemMendEvent {
    public static final String EVENT_ID = "PlayerItemMendEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code u32} */
    public int repair;
    /** Rust: {@code u32} */
    public int experience;

    public PlayerItemMendEvent() {}
}
