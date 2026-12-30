package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class GuiLayerPreEvent {
    public static final String EVENT_ID = "GuiLayerPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String layer;
    /** Rust: {@code mut & 'a mut dyn DrawContext} */
    public Object draw;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public GuiLayerPreEvent() {}
}
