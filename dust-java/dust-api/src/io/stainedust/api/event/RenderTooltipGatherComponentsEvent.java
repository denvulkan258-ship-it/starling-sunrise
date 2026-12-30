package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderTooltipGatherComponentsEvent {
    public static final String EVENT_ID = "RenderTooltipGatherComponentsEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: ItemStack} */
    public Object stack;
    /** Rust: {@code i32} */
    public int screen_width;
    /** Rust: {@code i32} */
    public int screen_height;
    /** Rust: {@code mut & 'a mut Vec < TooltipElement >} */
    public Object elements;
    /** Rust: {@code i32} */
    public int max_width;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderTooltipGatherComponentsEvent() {}
}
