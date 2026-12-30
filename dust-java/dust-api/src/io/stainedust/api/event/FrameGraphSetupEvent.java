package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class FrameGraphSetupEvent {
    public static final String EVENT_ID = "FrameGraphSetupEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a mod_api :: WorldRenderView < 'a >} */
    public Object view;
    /** Rust: {@code mut & 'a mut dyn FrameGraphContext} */
    public Object graph;

    public FrameGraphSetupEvent() {}
}
