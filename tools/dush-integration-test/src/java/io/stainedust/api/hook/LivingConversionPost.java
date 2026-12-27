package io.stainedust.api.hook;

import io.stainedust.api.Side;
import io.stainedust.api.DustHook;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.SideAnnotation;
/**
 * A mob converted into another type (NeoForge's `LivingConversionEvent.Post`): `converted` replaces `entity`. Fires after the finalized new mob joined the level and before the old mob is removed, for the conversions `living_conversion_pre` tells.
 */
@SideAnnotation(Side.SERVER)
public interface LivingConversionPost {
    @DustHook(phase = DustHook.Phase.LISTEN)
    void livingConversionPost(java.lang.Integer entity, java.lang.String kind, java.lang.Integer converted, java.lang.String convertedkind, CallbackInfo ci);
}