package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class BreakProgressPositionsEvent {
    public static final String EVENT_ID = "BreakProgressPositionsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code u8} */
    public int progress;
    /** Rust: {@code mut & 'a mut Vec < BlockPos >} */
    public Object positions;

    public BreakProgressPositionsEvent() {}
}
