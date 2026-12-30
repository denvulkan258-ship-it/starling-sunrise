package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MapDecorationsEvent {
    public static final String EVENT_ID = "MapDecorationsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: MapInfo < 'a >} */
    public Object map;
    /** Rust: {@code mut & 'a mut Vec < mod_api :: MapDecoration >} */
    public Object decorations;

    public MapDecorationsEvent() {}
}
