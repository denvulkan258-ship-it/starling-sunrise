package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BrewingStartEvent {
    public static final String EVENT_ID = "BrewingStartEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String ingredient;

    public BrewingStartEvent() {}
}
