package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RecipeBookCategoriesEvent {
    public static final String EVENT_ID = "RecipeBookCategoriesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < RecipeBookCategory >} */
    public Object categories;

    public RecipeBookCategoriesEvent() {}
}
