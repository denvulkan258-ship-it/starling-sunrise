package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ModContainerViewersEvent {
    public static final String EVENT_ID = "ModContainerViewersEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code u32} */
    public int viewers;
    /** Rust: {@code u32} */
    public int previous;

    public ModContainerViewersEvent() {}
}
