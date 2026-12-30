package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderTooltipPreEvent {
    public static final String EVENT_ID = "RenderTooltipPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code Option < & 'a ItemStack >} */
    public Object stack;
    /** Rust: {@code & 'a [mod_api :: PreparedTooltipComponent]} */
    public Object components;
    /** Rust: {@code mut & 'a mut TooltipPlace} */
    public Object place;
    /** Rust: {@code [f32 ; 2]} */
    public Object screen;
    /** Rust: {@code & 'a dyn mod_api :: ClientTooltipPositioner} */
    public Object positioner;
    /** Rust: {@code mut & 'a mut Identifier} */
    public Object font;
    /** Rust: {@code mut & 'a mut dyn DrawContext} */
    public Object draw;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderTooltipPreEvent() {}
}
