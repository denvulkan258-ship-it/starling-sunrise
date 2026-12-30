package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class AlterGroundEvent {
    public static final String EVENT_ID = "AlterGroundEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a [[i32 ; 3]]} */
    public Object logs;
    /** Rust: {@code & 'a [[i32 ; 3]]} */
    public Object leaves;
    /** Rust: {@code & 'a [[i32 ; 3]]} */
    public Object roots;
    /** Rust: {@code & 'a [[i32 ; 3]]} */
    public Object positions;
    /** Rust: {@code mut & 'a mut GroundProvider} */
    public Object provider;

    public AlterGroundEvent() {}
}
