package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the item model node types a mod adds (NeoForge's `RegisterItemModelsEvent`). Asked once at start on the client, before resources load. Use [`RegisterItemModelsEvent::register`] to bind each type identifier directly to its decode-time factory, which parses the node's JSON object through [`ItemModelConfig`] once on each load/reload, declares any nested child item models through [`ItemModelChildren`], and returns the per-stack callback that pushes [`ItemModelLayer`] choices referencing those child keys. Any valid [`Identifier`] (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla or engine item model type id overrides that built-in when decoding item definitions.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterItemModels {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerItemModels(java.util.List<java.lang.Object> models, CallbackInfo ci);
}