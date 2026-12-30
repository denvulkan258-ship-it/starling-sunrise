package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerLoadFromFileEvent {
    public static final String EVENT_ID = "PlayerLoadFromFileEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a std :: path :: Path} */
    public Object directory;

    public PlayerLoadFromFileEvent() {}
}
