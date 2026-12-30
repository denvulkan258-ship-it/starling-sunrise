package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerCloneEvent {
    public static final String EVENT_ID = "PlayerCloneEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code bool} */
    public boolean was_death;
    /** Rust: {@code mod_api :: OriginalPlayer < 'a >} */
    public Object original;

    public PlayerCloneEvent() {}
}
