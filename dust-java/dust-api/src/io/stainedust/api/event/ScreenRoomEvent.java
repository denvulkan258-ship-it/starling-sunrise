package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenRoomEvent {
    public static final String EVENT_ID = "ScreenRoomEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code f32} */
    public float left;
    /** Rust: {@code f32} */
    public float right;

    public ScreenRoomEvent() {}
}
