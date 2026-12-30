package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RecipeBookGhostEvent {
    public static final String EVENT_ID = "RecipeBookGhostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code & 'a str} */
    public String recipe;
    /** Rust: {@code & 'a RecipeBookDisplay} */
    public Object display;
    /** Rust: {@code mut & 'a mut Vec < GhostSlot >} */
    public Object ghosts;

    public RecipeBookGhostEvent() {}
}
