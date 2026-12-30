package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PlayerNameFormatEvent {
    public static final String EVENT_ID = "PlayerNameFormatEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a Text} */
    public Object username;
    /** Rust: {@code mut & 'a mut Text} */
    public Object displayname;

    public PlayerNameFormatEvent() {}
}
