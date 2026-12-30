package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DatapackSyncEvent {
    public static final String EVENT_ID = "DatapackSyncEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code PlayerRef} */
    public Object player;
    /** Rust: {@code mut & 'a mut Vec < String >} */
    public Object recipe_types;

    public DatapackSyncEvent() {}
}
