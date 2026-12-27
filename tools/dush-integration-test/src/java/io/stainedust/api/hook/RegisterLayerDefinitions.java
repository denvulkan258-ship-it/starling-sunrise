package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register suppliers for entity model layers (NeoForge's `EntityRenderersEvent.RegisterLayerDefinitions`). Called once at client startup. Use [`RegisterLayerDefinitionsEvent::register`] to bind each layer ID to its supplier; accepted suppliers run once when the layer table is frozen. A supplier panic is logged and shown in a client error toast naming its mod; other suppliers still run. Bake the realized definitions through `ClientHost::bake_layer`. API @API:model_layers@.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterLayerDefinitions {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerLayerDefinitions(java.util.List<java.lang.Object> layers, CallbackInfo ci);
}