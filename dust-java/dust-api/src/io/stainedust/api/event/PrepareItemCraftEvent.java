package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PrepareItemCraftEvent {
    public static final String EVENT_ID = "PrepareItemCraftEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;

    public PrepareItemCraftEvent() {}
}
