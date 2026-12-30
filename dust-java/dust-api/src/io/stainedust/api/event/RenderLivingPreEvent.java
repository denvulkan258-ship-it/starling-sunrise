package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderLivingPreEvent {
    public static final String EVENT_ID = "RenderLivingPreEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a MobRender < 'a >} */
    public Object entity;
    /** Rust: {@code mut & 'a mut dyn BlockEntityDrawContext} */
    public Object draw;
    /** Rust: {@code mut & 'a mut dyn FrameModelEdit} */
    public Object model;
    /** Rust: {@code bool} */
    public boolean cancelled;

    public RenderLivingPreEvent() {}
}
