package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * The models of your world fluids (NeoForge's `RegisterFluidModelsEvent`): call `event.register(model)` with a `FluidModel` per fluid whose look doesn't say all of it. Its sprites are block atlas textures, baked at every resource load from that pack's files; the tint stays the look's. A fluid without one draws its look's sprite on every surface, or water's textures when it has none. Asked at startup and on resource reload before baking, and only on the client.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterFluidModels {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerFluidModels(java.util.List<java.lang.Object> models, CallbackInfo ci);
}