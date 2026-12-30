package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register render pipelines and custom render types once at client startup (NeoForge's `RegisterRenderPipelinesEvent`; 1.21.1 mods used `RegisterShadersEvent`): call `event.register(pipeline)` with each [`RenderPipeline`] and `event.register_render_type(setup)` with each [`RenderSetup`]. `event.compute_pipeline(pipeline)` with each [`ComputePipeline`] (a GLSL compute shader `assets/<ns>/shaders/compute/<path>.csh`, its [`BindGroupLayout`] and defines). Each pipeline carries a [`PipelineState`] (blend including [`PipelineBlend::Opaque`] and [`PipelineBlend::Custom`], optional [`DepthState`] with [`DepthCompare`] and depth bias, culling, colour write mask, polygon mode, and [`PrimitiveTopology`]), optional multi-target [`ColorTargetState`] slots up to [`MAX_COLOR_TARGETS`] (8), optional `.order_independent()` opt-in for [`RenderLevelStage::OitTranslucent`], optional separate vertex shader and defines. Each [`RenderSetup`] wraps a registered mod or vanilla pipeline ID with texture bindings, lightmap/overlay toggles, crumbling/sorting/solid-phase flags, [`LayeringTransform`], [`TextureTransform`], and [`OutlineProperty`]. The game builds them with its own at startup and again on every resource reload. Any valid [`Identifier`] is accepted, and duplicate mod IDs fail startup, regardless of required or optional policy. Collisions with vanilla are checked in the corresponding required or optional table (and custom render types are checked against [`BUILTIN_RENDER_TYPE_IDS`]). An unavailable vanilla pipeline table fails startup registration. Non-finite depth bias slope scales, colour target indices `>= 8`, and differing blend functions across active colour targets fail startup registration. A required pipeline whose shader (or OIT variant when `.order_independent()`) is missing or doesn't build fails the load: the game does not start, and a reload fails and keeps the previous resources. An [optional](RenderPipeline::optional()) one is logged and resolves to [`RenderPipelineError::Invalid`].
 */
public final class RegisterRenderPipelines {
    public static final String ID = "register_render_pipelines";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 6;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterRenderPipelinesEvent";

    private RegisterRenderPipelines() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
