package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FurnaceSmeltEvent {
    public static final String EVENT_ID = "FurnaceSmeltEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code [i32 ; 3]} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String item;
    /** Rust: {@code & 'a str} */
    public String result;

    public FurnaceSmeltEvent() {}
}
