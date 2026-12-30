package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SectionVisibilityEvent {
    public static final String EVENT_ID = "SectionVisibilityEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a SectionVisibilityInput} */
    public Object input;

    public SectionVisibilityEvent() {}
}
