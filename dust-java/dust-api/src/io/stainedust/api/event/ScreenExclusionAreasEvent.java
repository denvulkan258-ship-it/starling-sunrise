package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenExclusionAreasEvent {
    public static final String EVENT_ID = "ScreenExclusionAreasEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code mut & 'a mut Vec < [f32 ; 4] >} */
    public Object areas;

    public ScreenExclusionAreasEvent() {}
}
