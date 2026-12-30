package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CropGrowPreEvent {
    public static final String EVENT_ID = "CropGrowPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code LevelDimension} */
    public Object dimension;
    /** Rust: {@code BlockPos} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code mut & 'a mut TriState} */
    public Object result;

    public CropGrowPreEvent() {}
}
