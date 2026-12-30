package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingConversionPostEvent {
    public static final String EVENT_ID = "LivingConversionPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u32} */
    public int entity;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code u32} */
    public int converted;
    /** Rust: {@code & 'a str} */
    public String converted_kind;

    public LivingConversionPostEvent() {}
}
