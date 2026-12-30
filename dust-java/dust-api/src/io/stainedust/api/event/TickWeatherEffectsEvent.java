package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class TickWeatherEffectsEvent {
    public static final String EVENT_ID = "TickWeatherEffectsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code i64} */
    public long game_time;
    /** Rust: {@code [f64 ; 3]} */
    public Object camera;
    /** Rust: {@code f32} */
    public float rain;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public TickWeatherEffectsEvent() {}
}
