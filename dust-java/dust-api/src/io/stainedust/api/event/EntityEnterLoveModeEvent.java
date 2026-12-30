package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityEnterLoveModeEvent {
    public static final String EVENT_ID = "EntityEnterLoveModeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code Option < u128 >} */
    public Object player;

    public EntityEnterLoveModeEvent() {}
}
