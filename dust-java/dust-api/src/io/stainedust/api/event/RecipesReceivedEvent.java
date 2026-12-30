package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RecipesReceivedEvent {
    public static final String EVENT_ID = "RecipesReceivedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a [String]} */
    public Object recipe_types;

    public RecipesReceivedEvent() {}
}
