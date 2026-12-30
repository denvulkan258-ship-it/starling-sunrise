package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderLivingPostEvent {
    public static final String EVENT_ID = "RenderLivingPostEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a MobRender < 'a >} */
    public Object entity;
    /** Rust: {@code Option < & 'a dyn FrameModel >} */
    public Object model;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;

    public RenderLivingPostEvent() {}
}
