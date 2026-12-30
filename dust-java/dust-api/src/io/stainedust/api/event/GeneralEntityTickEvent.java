package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GeneralEntityTickEvent {
    public static final String EVENT_ID = "GeneralEntityTickEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code mod_api :: EntityServerScope < 'a >} */
    public Object subject;

    public GeneralEntityTickEvent() {}
}
