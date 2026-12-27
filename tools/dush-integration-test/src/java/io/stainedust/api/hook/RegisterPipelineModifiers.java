package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register pipeline modifiers once at client startup (NeoForge's `RegisterPipelineModifiersEvent`): call `event.register(modifier)` with each [`PipelineModifier`]. Modifiers are plain data state overrides (blend, depth compare, depth write, depth bias, face culling, colour write mask, polygon mode, primitive topology) applied during world drawing via [`WorldDrawContext::with_pipeline_modifier`]. Duplicate modifier IDs and non-finite depth-bias slope scales fail startup.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterPipelineModifiers {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerPipelineModifiers(java.util.List<java.lang.Object> modifiers, CallbackInfo ci);
}