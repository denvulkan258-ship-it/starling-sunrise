package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerToggleEntityAgeLockEvent {
    public static final String EVENT_ID = "PlayerToggleEntityAgeLockEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code bool} */
    public boolean locked;

    public PlayerToggleEntityAgeLockEvent() {}
}
