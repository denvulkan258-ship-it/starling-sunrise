package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FoodLevelChangedEvent {
    public static final String EVENT_ID = "FoodLevelChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code i32} */
    public int from;
    /** Rust: {@code i32} */
    public int to;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public FoodLevelChangedEvent() {}
}
