package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class IngredientEvent {
    public static final String EVENT_ID = "IngredientEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code & 'a sunrise_core :: nbt :: Compound} */
    public Object data;

    public IngredientEvent() {}
}
