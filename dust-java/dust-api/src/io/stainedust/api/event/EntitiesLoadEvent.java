package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntitiesLoadEvent {
    public static final String EVENT_ID = "EntitiesLoadEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 2]} */
    public Object chunk;
    /** Rust: {@code usize} */
    public int count;

    public EntitiesLoadEvent() {}
}
