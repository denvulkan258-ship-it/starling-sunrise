package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LevelSaveEvent {
    public static final String EVENT_ID = "LevelSaveEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;

    public LevelSaveEvent() {}
}
