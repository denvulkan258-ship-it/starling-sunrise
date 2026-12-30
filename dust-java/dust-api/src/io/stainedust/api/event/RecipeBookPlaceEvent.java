package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RecipeBookPlaceEvent {
    public static final String EVENT_ID = "RecipeBookPlaceEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code & 'a str} */
    public String recipe;
    /** Rust: {@code bool} */
    public boolean use_max_items;
    /** Rust: {@code bool} */
    public boolean creative;
    /** Rust: {@code mut & 'a mut RecipeBookPlacement} */
    public Object placement;

    public RecipeBookPlaceEvent() {}
}
