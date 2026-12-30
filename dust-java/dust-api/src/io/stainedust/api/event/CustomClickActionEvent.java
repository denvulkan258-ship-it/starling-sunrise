package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CustomClickActionEvent {
    public static final String EVENT_ID = "CustomClickActionEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code i32} */
    public int player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code & 'a str} */
    public String id;
    /** Rust: {@code Option < & 'a Tag >} */
    public Object payload;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public CustomClickActionEvent() {}
}
