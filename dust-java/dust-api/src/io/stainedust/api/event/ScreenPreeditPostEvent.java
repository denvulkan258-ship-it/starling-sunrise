package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenPreeditPostEvent {
    public static final String EVENT_ID = "ScreenPreeditPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code & 'a str} */
    public String full_text;
    /** Rust: {@code usize} */
    public int caret_position;
    /** Rust: {@code & 'a [String]} */
    public Object blocks;
    /** Rust: {@code usize} */
    public int focused_block;

    public ScreenPreeditPostEvent() {}
}
