package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class DataPackFilesEvent {
    public static final String EVENT_ID = "DataPackFilesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < (String} */
    public Object files;

    public DataPackFilesEvent() {}
}
