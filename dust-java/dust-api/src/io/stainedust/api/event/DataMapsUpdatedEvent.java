package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DataMapsUpdatedEvent {
    public static final String EVENT_ID = "DataMapsUpdatedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String registry;
    /** Rust: {@code mod_api :: DataMapsUpdateCause} */
    public Object cause;

    public DataMapsUpdatedEvent() {}
}
