package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class SubstituteInlineImagesEvent {
    public static final String EVENT_ID = "SubstituteInlineImagesEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String run;
    /** Rust: {@code mut & 'a mut Vec < InlineImageReplacement >} */
    public Object images;

    public SubstituteInlineImagesEvent() {}
}
