package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the item tint sources a mod adds (NeoForge's `RegisterColorHandlersEvent.ItemTintSources`). Asked once at start on the client, before resources load. Use [`RegisterItemTintSourcesEvent::register`] to bind each tint source identifier directly to its decode-time factory, which parses the tint entry's JSON object once on each load/reload and returns the per-stack ARGB colour callback. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla tint source id overrides that built-in when decoding item definitions.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterItemTintSources {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerItemTintSources(java.util.List<java.lang.Object> sources, CallbackInfo ci);
}