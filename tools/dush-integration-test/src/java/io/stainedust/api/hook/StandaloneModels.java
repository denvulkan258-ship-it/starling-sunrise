package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Models no blockstate names, registered once on the client before resources load. Use [`StandaloneModelsEvent::register_model`] for plain files or [`StandaloneModelsEvent::register`] to bind a baker and its file dependencies. Every resource load rebakes both from the active pack files. Failed bakes publish no model and log the registering mod. Look up results through `RenderAssets::model` in or after `model_baking_completed`.
 */
@SideAnnotation(Side.CLIENT)
public interface StandaloneModels {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void standaloneModels(java.util.List<java.lang.Object> registrations, CallbackInfo ci);
}