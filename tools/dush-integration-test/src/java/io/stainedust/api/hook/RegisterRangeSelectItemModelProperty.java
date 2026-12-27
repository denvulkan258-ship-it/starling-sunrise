package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the numeric `minecraft:range_dispatch` item model properties a mod adds (NeoForge's `RegisterRangeSelectItemModelPropertyEvent`). Asked once at start on the client, before resources load. Use [`RegisterRangeSelectItemModelPropertyEvent::register`] to bind each property identifier directly to its decode-time factory, which parses the `range_dispatch` node's JSON object once on each load/reload and returns the per-stack numeric callback. Any valid `<namespace>:<path>` identifier (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla property id overrides that built-in when decoding item definitions.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterRangeSelectItemModelProperty {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerRangeSelectItemModelProperty(java.util.List<java.lang.Object> properties, CallbackInfo ci);
}