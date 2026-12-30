package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderPlayerPostEvent {
    public static final String EVENT_ID = "RenderPlayerPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a MobRender < 'a >} */
    public Object player;
    /** Rust: {@code & 'a PlayerRender < 'a >} */
    public Object who;
    /** Rust: {@code Option < & 'a dyn FrameModel >} */
    public Object model;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;

    public RenderPlayerPostEvent() {}
}
