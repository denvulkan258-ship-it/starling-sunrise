package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderTooltipTextureEvent {
    public static final String EVENT_ID = "RenderTooltipTextureEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;
    /** Rust: {@code mut & 'a mut Option < Identifier >} */
    public Object texture;
    /** Rust: {@code u32} */
    public int background;
    /** Rust: {@code u32} */
    public int border_top;
    /** Rust: {@code u32} */
    public int border_bottom;

    public RenderTooltipTextureEvent() {}
}
