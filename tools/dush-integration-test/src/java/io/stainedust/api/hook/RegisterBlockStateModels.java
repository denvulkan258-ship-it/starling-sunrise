package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the block-state definition types a mod adds (NeoForge's `RegisterBlockStateModels`, its `registerDefinition`). Asked once at start on the client, before resources load. Use [`RegisterBlockStateModelsEvent::register`] to bind each type identifier to its provider callback; a blockstate file whose `neoforge:definition_type` names a registered id invokes that provider directly on every load and reload. Any valid `<namespace>:<path>` identifier is accepted; a later registration for the same id replaces the earlier one.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterBlockStateModels {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerBlockStateModels(java.util.List<java.lang.Object> definitions, CallbackInfo ci);
}