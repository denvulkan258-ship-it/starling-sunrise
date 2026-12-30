package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerSaveToFileEvent {
    public static final String EVENT_ID = "PlayerSaveToFileEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a std :: path :: Path} */
    public Object directory;

    public PlayerSaveToFileEvent() {}
}
