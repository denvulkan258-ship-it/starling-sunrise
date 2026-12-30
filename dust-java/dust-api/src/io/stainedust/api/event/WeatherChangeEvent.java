package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class WeatherChangeEvent {
    public static final String EVENT_ID = "WeatherChangeEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i32} */
    public int clear_ticks;
    /** Rust: {@code i32} */
    public int weather_ticks;
    /** Rust: {@code bool} */
    public boolean raining;
    /** Rust: {@code bool} */
    public boolean thundering;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public WeatherChangeEvent() {}
}
