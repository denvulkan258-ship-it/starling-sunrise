package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ScreenFilesDroppedEvent {
    public static final String EVENT_ID = "ScreenFilesDroppedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ScreenView < 'a >} */
    public Object screen;
    /** Rust: {@code & 'a [std :: path :: PathBuf]} */
    public Object paths;

    public ScreenFilesDroppedEvent() {}
}
