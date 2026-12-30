package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PotentialSpawnsEvent {
    public static final String EVENT_ID = "PotentialSpawnsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code & 'a str} */
    public String category;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code mut & 'a mut Vec < SpawnEntry >} */
    public Object entries;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PotentialSpawnsEvent() {}
}
