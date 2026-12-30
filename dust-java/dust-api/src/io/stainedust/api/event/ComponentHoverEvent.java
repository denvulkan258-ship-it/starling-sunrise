package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ComponentHoverEvent {
    public static final String EVENT_ID = "ComponentHoverEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mut & 'a mut dyn DrawContext} */
    public Object draw;
    /** Rust: {@code & 'a TextHover} */
    public Object hover;
    /** Rust: {@code i32} */
    public int x;
    /** Rust: {@code i32} */
    public int y;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public ComponentHoverEvent() {}
}
