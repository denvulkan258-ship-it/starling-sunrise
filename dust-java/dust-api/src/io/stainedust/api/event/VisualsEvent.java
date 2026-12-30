package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class VisualsEvent {
    public static final String EVENT_ID = "VisualsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut Vec < BlockRim >} */
    public Object rims;
    /** Rust: {@code mut & 'a mut Vec < ColoredLight >} */
    public Object lights;

    public VisualsEvent() {}
}
