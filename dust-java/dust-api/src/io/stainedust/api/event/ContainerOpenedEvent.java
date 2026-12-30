package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ContainerOpenedEvent {
    public static final String EVENT_ID = "ContainerOpenedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ContainerOpenedEvent() {}
}
