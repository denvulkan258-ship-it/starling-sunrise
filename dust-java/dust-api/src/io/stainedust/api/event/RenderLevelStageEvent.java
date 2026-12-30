package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class RenderLevelStageEvent {
    public static final String EVENT_ID = "RenderLevelStageEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code mod_api :: RenderLevelStage} */
    public Object stage;
    /** Rust: {@code & 'a mod_api :: WorldRenderView < 'a >} */
    public Object view;
    /** Rust: {@code mut & 'a mut dyn RenderLevelStageContext} */
    public Object context;

    public RenderLevelStageEvent() {}
}
