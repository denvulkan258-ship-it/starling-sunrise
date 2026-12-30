package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerItemCooldownEvent {
    public static final String EVENT_ID = "PlayerItemCooldownEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code i32} */
    public int ticks;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PlayerItemCooldownEvent() {}
}
