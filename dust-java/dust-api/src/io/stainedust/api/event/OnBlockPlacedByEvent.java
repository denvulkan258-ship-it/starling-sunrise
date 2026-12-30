package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class OnBlockPlacedByEvent {
    public static final String EVENT_ID = "OnBlockPlacedByEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a ItemStack} */
    public Object stack;
    /** Rust: {@code Option < PlayerRef >} */
    public Object placer;
    /** Rust: {@code LevelRef} */
    public Object level;
    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code BlockState} */
    public Object state;
    /** Rust: {@code BlockFace} */
    public Object face;
    /** Rust: {@code [f64 ; 3]} */
    public Object click;

    public OnBlockPlacedByEvent() {}
}
