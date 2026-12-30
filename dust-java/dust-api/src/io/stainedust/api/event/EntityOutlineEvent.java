package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityOutlineEvent {
    public static final String EVENT_ID = "EntityOutlineEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity_id;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code mut & 'a mut Option < u32 >} */
    public Object outline;

    public EntityOutlineEvent() {}
}
