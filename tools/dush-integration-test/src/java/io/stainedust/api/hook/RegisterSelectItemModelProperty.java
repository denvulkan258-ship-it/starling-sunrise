package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * Register the categorical `minecraft:select` item model properties a mod adds (NeoForge's `RegisterSelectItemModelPropertyEvent`). Asked once at start on the client, before resources load. Use [`RegisterSelectItemModelPropertyEvent::register`] to bind each property identifier directly to its decode-time factory, which parses the `select` node's JSON object once on each load/reload and returns both the per-case `when` value decoder (`&Tag -> Result<T, String>`) and the per-stack categorical callback (`-> Option<T>`). Any valid [`Identifier`] (including `minecraft:`) is accepted; a later registration for the same id replaces the earlier one (last-writer-wins), and registering a built-in vanilla property id overrides that built-in when decoding item definitions.
 */
@SideAnnotation(Side.CLIENT)
public interface RegisterSelectItemModelProperty {
    @DustHook(phase = DustHook.Phase.COLLECT)
    void registerSelectItemModelProperty(java.util.List<java.lang.Object> properties, CallbackInfo ci);
}