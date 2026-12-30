package io.stainedust.api.hook;

import io.stainedust.api.DustApi;
import io.stainedust.api.Side;
import io.stainedust.api.callback.CallbackInfo;

/**
 * Register pipeline modifiers once at client startup (NeoForge's `RegisterPipelineModifiersEvent`): call `event.register(modifier)` with each [`PipelineModifier`]. Modifiers are plain data state overrides (blend, depth compare, depth write, depth bias, face culling, colour write mask, polygon mode, primitive topology) applied during world drawing via [`WorldDrawContext::with_pipeline_modifier`]. Duplicate modifier IDs and non-finite depth-bias slope scales fail startup.
 */
public final class RegisterPipelineModifiers {
    public static final String ID = "register_pipeline_modifiers";
    public static final Side SIDE = Side.CLIENT;
    public static final String CONTRACT = "collect";
    public static final boolean CANCELLABLE = false;
    public static final int VERSION = 0;
    public static final String OWNER_TRAIT = "Hooks";
    public static final String EVENT = "event:RegisterPipelineModifiersEvent";

    private RegisterPipelineModifiers() {}

    public static CallbackInfo fire(Object... args) {
        return DustApi.dispatch(ID, args);
    }
}
