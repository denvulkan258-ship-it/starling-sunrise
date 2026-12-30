package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class PotionSplashEvent {
    public static final String EVENT_ID = "PotionSplashEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code [f64 ; 3]} */
    public Object pos;

    public PotionSplashEvent() {}
}
