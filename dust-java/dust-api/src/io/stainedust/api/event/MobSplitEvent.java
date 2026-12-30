package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MobSplitEvent {
    public static final String EVENT_ID = "MobSplitEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String dimension;
    /** Rust: {@code u32} */
    public int parent;
    /** Rust: {@code & 'a str} */
    public String kind;
    /** Rust: {@code i32} */
    public int size;
    /** Rust: {@code i32} */
    public int child_size;
    /** Rust: {@code MobSplitChildren < 'a >} */
    public Object children;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public MobSplitEvent() {}
}
