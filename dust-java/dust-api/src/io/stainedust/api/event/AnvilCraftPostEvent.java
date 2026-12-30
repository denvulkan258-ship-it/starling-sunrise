package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AnvilCraftPostEvent {
    public static final String EVENT_ID = "AnvilCraftPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a mod_api :: item :: menu :: AnvilCraftInputs < 'a >} */
    public Object inputs;

    public AnvilCraftPostEvent() {}
}
