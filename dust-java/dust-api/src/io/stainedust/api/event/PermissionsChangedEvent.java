package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PermissionsChangedEvent {
    public static final String EVENT_ID = "PermissionsChangedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code Option < i32 >} */
    public Object player_entity_id;
    /** Rust: {@code & 'a str} */
    public String name;
    /** Rust: {@code PermissionLevel} */
    public Object old;
    /** Rust: {@code PermissionLevel} */
    public Object new_;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public PermissionsChangedEvent() {}
}
