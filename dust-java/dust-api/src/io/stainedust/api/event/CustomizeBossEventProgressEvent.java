package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class CustomizeBossEventProgressEvent {
    public static final String EVENT_ID = "CustomizeBossEventProgressEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: ClientBossBar} */
    public Object bar;
    /** Rust: {@code i32} */
    public int x;
    /** Rust: {@code i32} */
    public int y;
    /** Rust: {@code i32} */
    public int increment;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public CustomizeBossEventProgressEvent() {}
}
