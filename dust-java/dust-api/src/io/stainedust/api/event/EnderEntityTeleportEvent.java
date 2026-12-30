package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EnderEntityTeleportEvent {
    public static final String EVENT_ID = "EnderEntityTeleportEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code [f64 ; 3]} */
    public Object from;
    /** Rust: {@code mut & 'a mut [f64 ; 3]} */
    public Object target;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public EnderEntityTeleportEvent() {}
}
