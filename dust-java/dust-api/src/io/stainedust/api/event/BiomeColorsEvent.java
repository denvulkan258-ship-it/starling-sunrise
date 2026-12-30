package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BiomeColorsEvent {
    public static final String EVENT_ID = "BiomeColorsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String biome;
    /** Rust: {@code mut & 'a mut BiomeColors} */
    public Object colors;

    public BiomeColorsEvent() {}
}
