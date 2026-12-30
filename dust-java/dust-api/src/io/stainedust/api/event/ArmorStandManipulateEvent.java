package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ArmorStandManipulateEvent {
    public static final String EVENT_ID = "ArmorStandManipulateEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code i32} */
    public int stand_id;
    /** Rust: {@code & 'a str} */
    public String slot;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ArmorStandManipulateEvent() {}
}
