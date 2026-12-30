package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class EntityConstructingEvent {
    public static final String EVENT_ID = "EntityConstructingEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: Holder} */
    public Object holder;
    /** Rust: {@code & 'a str} */
    public String kind;

    public EntityConstructingEvent() {}
}
