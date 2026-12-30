package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class LivingModelPosedEvent {
    public static final String EVENT_ID = "LivingModelPosedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a EntityRenderState} */
    public Object entity;
    /** Rust: {@code & 'a str} */
    public String layer;
    /** Rust: {@code mut & 'a mut dyn FrameModelPoseEdit} */
    public Object model;

    public LivingModelPosedEvent() {}
}
