package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AttackEntityEvent {
    public static final String EVENT_ID = "AttackEntityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code i32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public AttackEntityEvent() {}
}
